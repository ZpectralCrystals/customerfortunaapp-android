package com.fortuna.customerfortuna.features.main.requestLoan.flow

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fortuna.customerfortuna.features.main.requestLoan.screens.steps.*
import com.fortuna.domain.usecase.Catalog.CreateIdentiaProcessUseCase
import com.fortuna.domain.usecase.Catalog.CreateIdentiaSelfieProcessUseCase
import com.fortuna.domain.usecase.Catalog.FirmarPdfIdentiaUseCase
import com.fortuna.domain.usecase.Catalog.GetDepartamentosUseCase
import com.fortuna.domain.usecase.Catalog.GetDistritosUseCase
import com.fortuna.domain.usecase.Catalog.GuardarSelfieUseCase
import com.fortuna.domain.usecase.Catalog.GetProvinciasUseCase
import com.fortuna.domain.usecase.Catalog.GetTokenIdentiaUseCase
import com.fortuna.domain.usecase.Main.GetDashboardUseCase
import com.fortuna.domain.usecase.Main.GetEmpresaDatosUseCase
import com.fortuna.domain.model.DashBoard.PrestamoEvaluarRequest
import com.fortuna.domain.model.DashBoard.PrestamoRegistroRequest
import com.fortuna.domain.model.LaborValidationOption
import com.fortuna.domain.util.Result
import com.fortuna.domain.usecase.Main.EvaluarPrestamoUseCase
import com.fortuna.domain.usecase.auth.RefreshSessionUseCase
import com.fortuna.network.util.ApiConstants
import com.fortuna.network.util.TokenStore
import com.fortuna.domain.usecase.Main.RegistrarPrestamoUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import java.util.Base64
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.Calendar
import java.util.GregorianCalendar
import javax.inject.Inject
import org.json.JSONObject

@HiltViewModel
class LoanFlowViewModel @Inject constructor(
    private val getDepartamentosUseCase: GetDepartamentosUseCase,
    private val getProvinciasUseCase: GetProvinciasUseCase,
    private val getDistritosUseCase: GetDistritosUseCase,
    private val getDashboardUseCase: GetDashboardUseCase,
    private val getEmpresaDatosUseCase: GetEmpresaDatosUseCase,
    private val getTokenIdentiaUseCase: GetTokenIdentiaUseCase,
    private val createIdentiaProcessUseCase: CreateIdentiaProcessUseCase,
    private val createIdentiaSelfieProcessUseCase: CreateIdentiaSelfieProcessUseCase,
    private val guardarSelfieUseCase: GuardarSelfieUseCase,
    private val firmarPdfIdentiaUseCase: FirmarPdfIdentiaUseCase,
    private val evaluarPrestamoUseCase: EvaluarPrestamoUseCase,
    private val registrarPrestamoUseCase: RegistrarPrestamoUseCase,
    private val refreshSessionUseCase: RefreshSessionUseCase,
    private val tokenStore: TokenStore
) : ViewModel() {

    companion object {
        private const val TAG = "LOAN_FLOW_VM"
    }

    private val _navEvents = Channel<LoanFlowNavEvent>(Channel.BUFFERED)
    val navEvents = _navEvents.receiveAsFlow()
    private var skipIdentityVerification = false
    private var awaitingConfirmationSelfie = false

    // ============================================================================================
    // STEP 01: RUC VALIDATION (Dinámico: Personal vs Empresa)
    // ============================================================================================
    // ⚠️ CORRECCIÓN: Usamos RucValidationUiState, NO RucEmployerUiState
    private val _step01 = MutableStateFlow(RucValidationUiState())
    val step01: StateFlow<RucValidationUiState> = _step01.asStateFlow()

    fun initRucFlow(option: LaborValidationOption) {
        _step01.update { it.copy(flowType = option) }
        resolveIdentityStepRequirement()
    }

    fun initLaborDataFlow(option: LaborValidationOption) {
        configureStepProgress(skipIdentity = true)
        _step01.update {
            it.copy(
                ruc = "",
                flowType = option,
                isLoading = false,
                error = null,
                isSuccess = true
            )
        }
        _step02.update { current ->
            recomputePayslip(
                current.copy(
                    employer = "",
                    isFromReciboHonorarios = option == LaborValidationOption.RECIBO_HONORARIOS
                )
            )
        }
    }

    private fun resolveIdentityStepRequirement() {
        viewModelScope.launch {
            val userId = tokenStore.getUserId().orEmpty()
            if (userId.isBlank()) {
                configureStepProgress(skipIdentity = false)
                return@launch
            }

            when (val dashboardResult = runDashboardWithRefresh(userId)) {
                is Result.Success -> configureStepProgress(skipIdentity = dashboardResult.data.validado)
                is Result.Error -> configureStepProgress(skipIdentity = false)
            }
        }
    }

    fun onRucChange(input: String) {
        val ruc = input.filter { it.isDigit() }.take(11)
        _step01.update {
            it.copy(ruc = ruc, error = null)
        }
    }

    fun onValidateRuc() {
        val s = _step01.value
        if (s.isLoading) return

        // 1. Validaciones
        if (s.ruc.length != 11) {
            _step01.update { it.copy(error = "El RUC debe tener 11 dígitos.") }
            return
        }

        if (s.flowType == LaborValidationOption.BOLETA && !s.ruc.startsWith("20")) {
            _step01.update { it.copy(error = "El RUC de empresa debe empezar con 20.") }
            return
        }

        if (s.flowType == LaborValidationOption.RECIBO_HONORARIOS && !s.ruc.startsWith("10")) {
            _step01.update { it.copy(error = "El RUC personal debe empezar con 10.") }
            return
        }

        // 2. Ejecutar UseCase
        viewModelScope.launch {
            _step01.update { it.copy(isLoading = true, error = null) }

            when (val result = getEmpresaDatosUseCase(s.ruc)) {
                is Result.Success -> {
                    val employerName = result.data.razonSocial.trim()

                    // Preparamos Step 02
                    _step02.update { current ->
                        recomputePayslip(
                            current.copy(
                                employer = employerName,
                                isFromReciboHonorarios = s.flowType == LaborValidationOption.RECIBO_HONORARIOS
                            )
                        )
                    }

                    _step01.update { it.copy(isLoading = false, isSuccess = true) } // isSuccess dispara navegación local si se usa
                    _navEvents.send(LoanFlowNavEvent.GoStep02Payslip)
                }

                is Result.Error -> {
                    val msg = result.message.ifBlank { "No se pudo validar el RUC." }
                    _step01.update { it.copy(isLoading = false, error = msg) }
                    _navEvents.send(LoanFlowNavEvent.GoLoanNotApproved)
                }
            }
        }
    }

    // ============================================================================================
    // STEP 02: PAYSLIP DATA
    // ============================================================================================
    private val _step02 = MutableStateFlow(PayslipDataUiState())
    val step02: StateFlow<PayslipDataUiState> = _step02.asStateFlow()

    fun onEmployerChange(v: String) = updatePayslip { it.copy(employer = v) }
    fun onBaseSalaryChange(v: String) = updatePayslip { it.copy(baseSalary = v.onlyDigits(8)) }
    fun onOtherIncomeChange(v: String) = updatePayslip { it.copy(otherIncome = v.onlyDigits(8)) }
    fun onPositionChange(v: String) = updatePayslip { it.copy(position = v) }
    fun onPensionRegimeSelected(v: String) = updatePayslip { it.copy(pensionRegime = v) }
    fun onSectorSelected(v: String) = updatePayslip { it.copy(sector = v) }
    fun onDayChange(v: String) = updatePayslip { it.copy(day = v.onlyDigits(2)) }
    fun onMonthChange(v: String) = updatePayslip { it.copy(month = v.onlyDigits(2)) }
    fun onYearChange(v: String) = updatePayslip { it.copy(year = v.onlyDigits(4)) }

    fun onPayslipNext() {
        val s = _step02.value
        if (s.isLoading || !s.canContinue) return
        viewModelScope.launch { _navEvents.send(LoanFlowNavEvent.GoStep03LoanProposal) }
    }

    private fun updatePayslip(reducer: (PayslipDataUiState) -> PayslipDataUiState) {
        _step02.update { current -> recomputePayslip(reducer(current)) }
    }

    private fun recomputePayslip(state: PayslipDataUiState): PayslipDataUiState {
        val dateError = if (state.isFromReciboHonorarios) null else state.getPayslipDateError()
        return state.copy(
            canContinue = state.isPayslipValid(dateError),
            error = dateError
        )
    }

    private fun PayslipDataUiState.isPayslipValid(dateError: String?): Boolean {
        if (isFromReciboHonorarios) {
            return employer.isNotBlank() && baseSalary.isNotBlank() && position.isNotBlank() && sector.isNotBlank()
        }
        return employer.isNotBlank() && baseSalary.isNotBlank() && position.isNotBlank() &&
                pensionRegime.isNotBlank() && sector.isNotBlank() &&
                day.length == 2 && month.length == 2 && year.length == 4 && dateError == null
    }

    private fun PayslipDataUiState.getPayslipDateError(): String? {
        if (day.isBlank() && month.isBlank() && year.isBlank()) return null
        val d = day.toIntOrNull(); val m = month.toIntOrNull(); val y = year.toIntOrNull()
        if (d == null || d !in 1..31) return "Día inválido"
        if (m == null || m !in 1..12) return "Mes inválido"
        val currentYear = Calendar.getInstance().get(Calendar.YEAR)
        if (y == null || y !in 1900..currentYear) return "Año inválido"

        if (day.length == 2 && month.length == 2 && year.length == 4) {
            try {
                val cal = GregorianCalendar(y, m - 1, d).apply { isLenient = false; timeInMillis }
                if (cal.after(Calendar.getInstance())) return "Fecha futura no válida"
            } catch (e: Exception) { return "Fecha inválida" }
        }
        return null
    }

    // ============================================================================================
    // STEP 03: PROPOSAL
    // ============================================================================================
    private val _step03 = MutableStateFlow(LoanProposalUiState())
    val step03: StateFlow<LoanProposalUiState> = _step03.asStateFlow()

    fun setLoanProposalDefaults() {
        _step03.update { it.copy(amount = "40", payDay = "15", installmentType = "Quincenal", isPayDayFixed = true, canIncreaseAmount = true) }
    }

    fun onDecreaseAmount() = updateProposalAmount(-10)
    fun onIncreaseAmount() = updateProposalAmount(10)

    private fun updateProposalAmount(delta: Int) {
        _step03.update { current ->
            val amt = (current.amount.toIntOrNull() ?: 40) + delta
            val safeAmt = amt.coerceIn(40, 50)
            val isFixed = true
            current.copy(
                amount = safeAmt.toString(),
                canDecreaseAmount = safeAmt > 40,
                canIncreaseAmount = safeAmt < 50,
                isPayDayFixed = isFixed,
                payDay = if (isFixed) "15" else current.payDay,
                showSummary = false
            ).validateProposal()
        }
    }

    fun onPaidWithSelected(v: String) = _step03.update { it.copy(paidWith = v, showSummary = false).validateProposal() }
    fun onPayDaySelected(v: String) = _step03.update { it.copy(payDay = v, showSummary = false).validateProposal() }

    fun onLoanProposalSubmit() {
        val s = _step03.value
        if (s.isLoading || !s.canSubmit) return

        viewModelScope.launch {
            if (!s.showSummary) {
                // Simulación cálculo
                _step03.update { it.copy(isLoading = true) }
                val userId = tokenStore.getUserId()?.toIntOrNull() ?: return@launch
                val selectedInstallments = extractInstallments(s.paidWith).toIntOrNull() ?: 1
                val result = runEvaluarPrestamoWithRefresh(
                    PrestamoEvaluarRequest(
                        idUsuario = userId,
                        monto = s.amount.toInt(),
                        cuotas = selectedInstallments
                    )
                )

                if (result is Result.Success) {
                    _step03.update {
                        it.copy(
                            isLoading = false,
                            showSummary = true,
                            firstInstallmentDate = result.data.fechaPago,
                            monthlyInstallment = result.data.cuotaMensual,
                            tea = result.data.tea,
                            tcea = result.data.tcea,
                            closingFee = result.data.comisionCredito,
                            platformFee = result.data.comision,
                            totalToPay = result.data.totalPagar
                        )
                    }
                } else {
                    _step03.update { it.copy(isLoading = false) }
                }
            } else {
                _step03.update { it.copy(isLoading = true) }
                configureStepProgress(skipIdentity = true)
                _step03.update { it.copy(isLoading = false) }
                _navEvents.send(LoanFlowNavEvent.GoStep06CurrentAddress)
            }
        }
    }

    private fun LoanProposalUiState.validateProposal() = copy(canSubmit = paidWith.isNotBlank() && payDay.isNotBlank())

    // ============================================================================================
    // STEPS 04-09 (Simples navigations & States)
    // ============================================================================================
    private val _step04 = MutableStateFlow(IdentityVerificationUiState(step = 4, totalSteps = 8))
    val step04: StateFlow<IdentityVerificationUiState> = _step04.asStateFlow()

    fun onIdentityIntroNext() {
        if (_step04.value.isLoading) return

        viewModelScope.launch {
            _step04.update {
                it.copy(
                    isLoading = true,
                    isUploaded = false,
                    showBackendError = false,
                    backendErrorMessage = null
                )
            }

            when (val tokenResult = getTokenIdentiaUseCase()) {
                is Result.Error -> {
                    _step04.update {
                        it.copy(
                            isLoading = false,
                            showBackendError = true,
                            backendErrorMessage = tokenResult.message
                        )
                    }
                }

                is Result.Success -> {
                    val docId = getDocumentIdFromToken()
                    if (docId.isBlank()) {
                        _step04.update {
                            it.copy(
                                isLoading = false,
                                showBackendError = true,
                                backendErrorMessage = "No se pudo obtener el documento del usuario."
                            )
                        }
                        return@launch
                    }

                    when (val processResult = createIdentiaProcessUseCase(docId)) {
                        is Result.Success -> {
                            _step04.update { it.copy(isLoading = false) }
                            _navEvents.send(
                                LoanFlowNavEvent.LaunchIdentiaFlow(
                                    idSession = processResult.data.idSession,
                                    endPoint = ApiConstants.IDENTIA_BASE_URL
                                )
                            )
                        }

                        is Result.Error -> {
                            _step04.update {
                                it.copy(
                                    isLoading = false,
                                    showBackendError = true,
                                    backendErrorMessage = processResult.message
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    fun onIdentityBiometryResult(response: String?) {
        if (response.isNullOrBlank()) {
            _step04.update {
                it.copy(
                    showBackendError = true,
                    backendErrorMessage = "La biometria no devolvio una respuesta valida."
                )
            }
            return
        }

        Log.d(TAG, "Identia raw response: $response")

        runCatching { JSONObject(response) }
            .onSuccess { json ->
                Log.d(
                    TAG,
                    "Identia parsed response: result=${json.optBoolean("result", false)}, hasData=${json.has("data")}, hasImages=${json.has("images")}"
                )
                if (json.optBoolean("result", false)) {
                    val selfieBase64 = extractSelfieBase64FromIdentiaResponse(json)

                    if (selfieBase64.isNullOrBlank()) {
                        _step04.update {
                            it.copy(
                                isLoading = false,
                                showBackendError = true,
                                backendErrorMessage = "La biometria no devolvio la selfie verificada."
                            )
                        }
                        return@onSuccess
                    }

                    _step04.update {
                        it.copy(
                            isLoading = true,
                            selfieBase64 = selfieBase64,
                            showBackendError = false,
                            backendErrorMessage = null
                        )
                    }

                    viewModelScope.launch {
                        val userId = tokenStore.getUserId()?.toIntOrNull()
                        if (userId == null) {
                            _step04.update {
                                it.copy(
                                    isLoading = false,
                                    showBackendError = true,
                                    backendErrorMessage = "No se pudo identificar al usuario."
                                )
                            }
                            return@launch
                        }

                        when (val saveSelfieResult = guardarSelfieUseCase(userId, selfieBase64)) {
                            is Result.Success -> {
                                _step04.update {
                                    it.copy(
                                        isLoading = false,
                                        isUploaded = true,
                                        selfieBase64 = selfieBase64,
                                        showBackendError = false,
                                        backendErrorMessage = null
                                    )
                                }
                                emitNav(LoanFlowNavEvent.GoStep04IdentitySuccess)
                            }

                            is Result.Error -> {
                                _step04.update {
                                    it.copy(
                                        isLoading = false,
                                        isUploaded = false,
                                        selfieBase64 = selfieBase64,
                                        showBackendError = true,
                                        backendErrorMessage = saveSelfieResult.message
                                    )
                                }
                            }
                        }
                    }
                } else {
                    _step04.update {
                        it.copy(
                            isLoading = false,
                            showBackendError = true,
                            backendErrorMessage = json.optString("message").ifBlank {
                                "La biometria no fue aprobada."
                            }
                        )
                    }
                }
            }
            .onFailure {
                _step04.update {
                    it.copy(
                        isLoading = false,
                        showBackendError = true,
                        backendErrorMessage = "No se pudo interpretar la respuesta de biometria."
                    )
                }
            }
    }

    fun onIdentityBiometryCancelled() {
        _step04.update {
            it.copy(
                isLoading = false,
                showBackendError = true,
                backendErrorMessage = "La biometria fue cancelada."
            )
        }
    }

    fun onIdentityCameraPermissionDenied() {
        _step04.update {
            it.copy(
                isLoading = false,
                showBackendError = true,
                backendErrorMessage = "Debes conceder permiso de camara para continuar."
            )
        }
    }

    fun closeIdentityErrorDialog() {
        _step04.update { it.copy(showBackendError = false, backendErrorMessage = null) }
    }

    fun onIdentitySuccessContinue() = emitNav(LoanFlowNavEvent.GoStep06CurrentAddress)

    private fun emitNav(event: LoanFlowNavEvent) = viewModelScope.launch { _navEvents.send(event) }

    // Step 06 Address
    private val _step06 = MutableStateFlow(CurrentAddressUiState(step = 6, totalSteps = 8))
    val step06 = _step06.asStateFlow()

    fun fetchStep06Departamentos() {
        viewModelScope.launch {
            _step06.update { it.copy(departamentos = getDepartamentosUseCase()) }
        }
    }

    fun onAddressChange(v: String) = _step06.update { it.copy(address = v).validateAddress() }

    fun onDeclaredChange(v: Boolean) = _step06.update { it.copy(isDeclared = v).validateAddress() }

    fun onDepartmentSelected(v: String) {
        viewModelScope.launch {
            _step06.update {
                it.copy(
                    isLoading = true,
                    department = v,
                    province = "",
                    district = "",
                    provincias = emptyList(),
                    distritos = emptyList()
                ).validateAddress()
            }

            val provincias = getProvinciasUseCase(v)
            _step06.update {
                it.copy(
                    isLoading = false,
                    provincias = provincias
                ).validateAddress()
            }
        }
    }

    fun onProvinceSelected(v: String) {
        val department = _step06.value.department
        if (department.isBlank()) return

        viewModelScope.launch {
            _step06.update {
                it.copy(
                    isLoading = true,
                    province = v,
                    district = "",
                    distritos = emptyList()
                ).validateAddress()
            }

            val distritos = getDistritosUseCase(department, v)
            _step06.update {
                it.copy(
                    isLoading = false,
                    distritos = distritos
                ).validateAddress()
            }
        }
    }

    fun onDistrictSelected(v: String) = _step06.update { it.copy(district = v).validateAddress() }

    fun onCurrentAddressContinue() = emitNav(LoanFlowNavEvent.GoStep07AddBankAccount)

    // Step 07 Bank
    private val _step07 = MutableStateFlow(AddBankAccountUiState(step = 6, totalSteps = 8))
    val step07 = _step07.asStateFlow()

    fun onHolderNameChange(v: String) = _step07.update { it.copy(holderName = v).validateBank() }
    fun onBankSelected(v: String) = _step07.update {
        val isOtherBank = v.equals("OTRO", ignoreCase = true)
        it.copy(
            bank = v,
            isOtherBankEnabled = isOtherBank,
            otherBank = if (isOtherBank) it.otherBank else "",
            cci = if (isOtherBank) it.cci else ""
        ).validateBank()
    }
    fun onOtherBankChange(v: String) = _step07.update { it.copy(otherBank = v).validateBank() }
    fun onAccountNumberChange(v: String) = _step07.update { it.copy(accountNumber = v.onlyDigits(20)).validateBank() }
    fun onCciChange(v: String) = _step07.update { it.copy(cci = v.onlyDigits(20)).validateBank() }

    private fun AddBankAccountUiState.validateBank(): AddBankAccountUiState {
        val requiresOtherBank = bank.equals("OTRO", ignoreCase = true)
        val valid = holderName.isNotBlank() &&
            bank.isNotBlank() &&
            accountNumber.length in 10..20 &&
            (!requiresOtherBank || cci.length == 20) &&
            (!requiresOtherBank || otherBank.isNotBlank())
        return copy(canContinue = valid)
    }

    fun onAddBankContinue() = emitNav(LoanFlowNavEvent.GoStep08LoanConfirmation)

    // Step 08 & 09
    private val _step08 = MutableStateFlow(LoanConfirmationUiState())
    val step08 = _step08.asStateFlow()
    private val _step09 = MutableStateFlow(SelfieConfirmationUiState())
    val step09 = _step09.asStateFlow()

    fun syncStep08FromPrevious() {
        val proposal = _step03.value
        val bank = _step07.value
        _step08.update {
            it.copy(
                step = if (skipIdentityVerification) 5 else 6,
                totalSteps = if (skipIdentityVerification) 5 else 6,
                loanAmount = asSoles(proposal.amount),
                installmentAmount = asSoles(proposal.monthlyInstallment),
                installmentType = proposal.installmentType,
                installments = extractInstallments(proposal.paidWith),
                tea = proposal.tea,
                closingFee = asSoles(proposal.closingFee),
                tcea = proposal.tcea,
                bankName = if (bank.bank.equals("OTRO", ignoreCase = true)) bank.otherBank else bank.bank,
                accountNumber = bank.accountNumber,
                cci = bank.cci,
                accountHolder = bank.holderName,
                contractAccepted = false,
                termsAccepted = false,
                canConfirm = false,
                showBackendError = false,
                backendErrorMessage = null
            )
        }
    }

    private fun configureStepProgress(skipIdentity: Boolean) {
        skipIdentityVerification = skipIdentity

        if (skipIdentity) {
            _step01.update { it.copy(step = 1, totalSteps = 5) }
            _step02.update { it.copy(step = 1, totalSteps = 5) }
            _step03.update { it.copy(step = 2, totalSteps = 5) }
            _step06.update { it.copy(step = 3, totalSteps = 5) }
            _step07.update { it.copy(step = 4, totalSteps = 5) }
            _step08.update { it.copy(step = 5, totalSteps = 5) }
            _step09.update { it.copy(step = 5, totalSteps = 5) }
        } else {
            _step01.update { it.copy(step = 1, totalSteps = 6) }
            _step02.update { it.copy(step = 1, totalSteps = 6) }
            _step03.update { it.copy(step = 2, totalSteps = 6) }
            _step04.update { it.copy(step = 3, totalSteps = 6) }
            _step06.update { it.copy(step = 4, totalSteps = 6) }
            _step07.update { it.copy(step = 5, totalSteps = 6) }
            _step08.update { it.copy(step = 6, totalSteps = 6) }
            _step09.update { it.copy(step = 6, totalSteps = 6) }
        }
    }

    fun onContractAcceptedChange(v: Boolean) = _step08.update {
        it.copy(contractAccepted = v).validateLoanConfirmation()
    }

    fun onTermsAcceptedChange(v: Boolean) = _step08.update {
        it.copy(termsAccepted = v).validateLoanConfirmation()
    }

    fun closeLoanConfirmationErrorDialog() {
        _step08.update { it.copy(showBackendError = false, backendErrorMessage = null) }
    }

    fun closeSelfieConfirmationErrorDialog() {
        _step09.update { it.copy(showBackendError = false, backendErrorMessage = null) }
    }

    fun onConfirmLoan() {
        val confirmation = _step08.value
        if (confirmation.isLoading || !confirmation.canConfirm) return

        viewModelScope.launch {
            executeLoanSigningAndRegistration()
        }
    }

    fun onConfirmSelfieStep() {
        val state = _step09.value
        if (state.isLoading) return

        viewModelScope.launch {
            startConfirmationSelfieFlow()
        }
    }

    private suspend fun startConfirmationSelfieFlow() {
        _step09.update { it.copy(isLoading = true, showBackendError = false, backendErrorMessage = null) }

        when (val tokenResult = getTokenIdentiaUseCase()) {
            is Result.Error -> {
                awaitingConfirmationSelfie = false
                _step09.update {
                    it.copy(
                        isLoading = false,
                        showBackendError = true,
                        backendErrorMessage = tokenResult.message
                    )
                }
            }

            is Result.Success -> {
                val docId = getDocumentIdFromToken()
                if (docId.isBlank()) {
                    awaitingConfirmationSelfie = false
                    _step09.update {
                        it.copy(
                            isLoading = false,
                            showBackendError = true,
                            backendErrorMessage = "No se pudo obtener el documento del usuario."
                        )
                    }
                    return
                }

                when (val processResult = createIdentiaSelfieProcessUseCase(docId)) {
                    is Result.Success -> {
                        awaitingConfirmationSelfie = true
                        _navEvents.send(
                            LoanFlowNavEvent.LaunchIdentiaFlow(
                                idSession = processResult.data.idSession,
                                endPoint = ApiConstants.IDENTIA_BASE_URL
                            )
                        )
                    }

                    is Result.Error -> {
                        awaitingConfirmationSelfie = false
                        _step09.update {
                            it.copy(
                                isLoading = false,
                                showBackendError = true,
                                backendErrorMessage = processResult.message
                            )
                        }
                    }
                }
            }
        }
    }

    private suspend fun executeLoanSigningAndRegistration() {
        val userId = tokenStore.getUserId()?.toIntOrNull()
        if (userId == null) {
            _step08.update {
                it.copy(
                    isLoading = false,
                    showBackendError = true,
                    backendErrorMessage = "No se pudo identificar al usuario."
                )
            }
            _step09.update {
                it.copy(
                    isLoading = false,
                    showBackendError = true,
                    backendErrorMessage = "No se pudo identificar al usuario."
                )
            }
            return
        }

        val step02 = _step02.value
        val step03 = _step03.value
        val step06 = _step06.value
        val step07 = _step07.value

        _step08.update { it.copy(isLoading = true, showBackendError = false, backendErrorMessage = null) }
        _step09.update { it.copy(isLoading = true, showBackendError = false, backendErrorMessage = null) }

        when (
            val registerResult = runRegistrarPrestamoWithRefresh(
                PrestamoRegistroRequest(
                    idUsuario = userId,
                    monto = step03.amount.toIntOrNull() ?: 0,
                    cuotas = extractInstallments(step03.paidWith).toIntOrNull() ?: 1,
                    rucEmpleador = "",
                    razonSocialEmpleador = step02.employer,
                    sueldoMensual = step02.baseSalary.toDoubleOrNull() ?: 0.0,
                    otrosIngresos = step02.otherIncome.toDoubleOrNull() ?: 0.0,
                    cargo = step02.position,
                    regimenPensionario = step02.pensionRegime,
                    rubro = step02.sector,
                    fechaIngreso = buildEntryDate(step02),
                    departamento = step06.department,
                    provincia = step06.province,
                    distrito = step06.district,
                    domicilio = step06.address,
                    titular = step07.holderName,
                    banco = step07.bank,
                    otroBanco = step07.otherBank,
                    cuenta = step07.accountNumber,
                    cci = if (step07.isOtherBankEnabled) step07.cci else ""
                )
            )
        ) {
            is Result.Success -> {
                _step08.update { it.copy(isLoading = false) }
                _step09.update { it.copy(isLoading = false, isConfirmed = true) }
                emitNav(LoanFlowNavEvent.GoLoanSuccess)
            }

            is Result.Error -> {
                _step08.update {
                    it.copy(
                        isLoading = false,
                        showBackendError = true,
                        backendErrorMessage = registerResult.message
                    )
                }
                _step09.update {
                    it.copy(
                        isLoading = false,
                        showBackendError = true,
                        backendErrorMessage = registerResult.message
                    )
                }
            }
        }
    }

    fun onConfirmLoanBiometryResult(response: String?) {
        if (!awaitingConfirmationSelfie) return

        if (response.isNullOrBlank()) {
            awaitingConfirmationSelfie = false
            _step09.update {
                it.copy(
                    isLoading = false,
                    showBackendError = true,
                    backendErrorMessage = "La biometria no devolvio una respuesta valida."
                )
            }
            return
        }

        Log.d(TAG, "Identia confirmation raw response: $response")

        runCatching { JSONObject(response) }
            .onSuccess { json ->
                Log.d(
                    TAG,
                    "Identia confirmation parsed response: result=${json.optBoolean("result", false)}, hasData=${json.has("data")}, hasImages=${json.has("images")}"
                )

                if (!json.optBoolean("result", false)) {
                    awaitingConfirmationSelfie = false
                    _step09.update {
                        it.copy(
                            isLoading = false,
                            showBackendError = true,
                            backendErrorMessage = json.optString("message").ifBlank {
                                "La biometria no fue aprobada."
                            }
                        )
                    }
                    return@onSuccess
                }

                val selfieBase64 = extractSelfieBase64FromIdentiaResponse(json)
                if (selfieBase64.isNullOrBlank()) {
                    awaitingConfirmationSelfie = false
                    _step09.update {
                        it.copy(
                            isLoading = false,
                            showBackendError = true,
                            backendErrorMessage = "La biometria no devolvio la selfie verificada."
                        )
                    }
                    return@onSuccess
                }

                viewModelScope.launch {
                    val userId = tokenStore.getUserId()?.toIntOrNull()
                    if (userId == null) {
                        awaitingConfirmationSelfie = false
                        _step09.update {
                            it.copy(
                                isLoading = false,
                                showBackendError = true,
                                backendErrorMessage = "No se pudo identificar al usuario."
                            )
                        }
                        return@launch
                    }

                    when (val saveSelfieResult = guardarSelfieUseCase(userId, selfieBase64)) {
                        is Result.Success -> {
                            awaitingConfirmationSelfie = false
                            executeLoanSigningAndRegistration()
                        }

                        is Result.Error -> {
                            awaitingConfirmationSelfie = false
                            _step09.update {
                                it.copy(
                                    isLoading = false,
                                    showBackendError = true,
                                    backendErrorMessage = saveSelfieResult.message
                                )
                            }
                        }
                    }
                }
            }
            .onFailure {
                awaitingConfirmationSelfie = false
                _step09.update {
                    it.copy(
                        isLoading = false,
                        showBackendError = true,
                        backendErrorMessage = "No se pudo interpretar la respuesta de biometria."
                    )
                }
            }
    }

    fun onConfirmLoanBiometryCancelled() {
        if (!awaitingConfirmationSelfie) return
        awaitingConfirmationSelfie = false
        _step09.update {
            it.copy(
                isLoading = false,
                showBackendError = true,
                backendErrorMessage = "La biometria fue cancelada."
            )
        }
    }

    fun onConfirmLoanCameraPermissionDenied() {
        _step09.update {
            it.copy(
                isLoading = false,
                showBackendError = true,
                backendErrorMessage = "Debes conceder permiso de camara para continuar."
            )
        }
    }

    private fun String.onlyDigits(max: Int) = filter { it.isDigit() }.take(max)

    private fun CurrentAddressUiState.validateAddress(): CurrentAddressUiState {
        val valid = department.isNotBlank() &&
            province.isNotBlank() &&
            district.isNotBlank() &&
            address.length > 5 &&
            isDeclared

        return copy(canContinue = valid)
    }

    private fun LoanConfirmationUiState.validateLoanConfirmation(): LoanConfirmationUiState {
        return copy(canConfirm = contractAccepted && termsAccepted)
    }

    private fun extractSelfieBase64FromIdentiaResponse(json: JSONObject): String? {
        val data = json.optJSONObject("data")
        val images = json.optJSONObject("images")
        val dataImages = data?.optJSONObject("images")
        val processData = json.optJSONObject("process_data")
        val processImages = processData?.optJSONObject("images")
        val ocrValue = processData
            ?.optJSONObject("ocr")
            ?.optJSONObject("value")

        val rawSelfieBase64 = listOfNotNull(
            images?.optString("selfie"),
            dataImages?.optString("selfie"),
            data?.optString("selfie"),
            processImages?.optString("selfie"),
            processData?.optString("selfie"),
            ocrValue?.optString("portrait")
        ).firstOrNull { !it.isNullOrBlank() }

        Log.d(
            TAG,
            "Identia selfie lookup: images=${!images?.optString("selfie").isNullOrBlank()}, dataImages=${!dataImages?.optString("selfie").isNullOrBlank()}, data=${!data?.optString("selfie").isNullOrBlank()}, processImages=${!processImages?.optString("selfie").isNullOrBlank()}, processData=${!processData?.optString("selfie").isNullOrBlank()}, ocrPortrait=${!ocrValue?.optString("portrait").isNullOrBlank()}"
        )

        return rawSelfieBase64?.substringAfter("base64,", missingDelimiterValue = rawSelfieBase64)
    }

    private suspend fun getDocumentIdFromToken(): String {
        val token = tokenStore.getToken()
            .orEmpty()
            .removePrefix("Bearer ")
            .trim()

        if (token.isBlank()) return ""

        val parts = token.split(".")
        if (parts.size < 2) return ""

        return runCatching {
            val payload = String(Base64.getUrlDecoder().decode(parts[1]))
            JSONObject(payload).optString("sub").filter { it.isDigit() }
        }.getOrDefault("")
    }

    private fun extractInstallments(value: String): String {
        return value.filter { it.isDigit() }.ifBlank { "1" }
    }

    private fun buildEntryDate(step02: PayslipDataUiState): String {
        if (step02.day.isBlank() || step02.month.isBlank() || step02.year.isBlank()) return ""
        return "${step02.day}-${step02.month}-${step02.year}"
    }

    private fun asSoles(value: String): String {
        val trimmed = value.trim()
        if (trimmed.isBlank()) return "S/0.00"
        return if (trimmed.startsWith("S/", ignoreCase = true)) trimmed else "S/$trimmed"
    }

    private suspend fun runDashboardWithRefresh(userId: String): Result<com.fortuna.domain.model.DashBoard.Dashboard> {
        val firstAttempt = getDashboardUseCase(userId)
        if (firstAttempt !is Result.Error || firstAttempt.message != "HTTP 403") {
            return firstAttempt
        }

        return refreshAndRetry { getDashboardUseCase(userId) }
    }

    private suspend fun runEvaluarPrestamoWithRefresh(
        request: PrestamoEvaluarRequest
    ): Result<com.fortuna.domain.model.DashBoard.PrestamoEvaluacionResult> {
        val firstAttempt = evaluarPrestamoUseCase(request)
        if (firstAttempt !is Result.Error || firstAttempt.message != "HTTP 403") {
            return firstAttempt
        }

        return refreshAndRetry { evaluarPrestamoUseCase(request) }
    }

    private suspend fun runRegistrarPrestamoWithRefresh(
        request: PrestamoRegistroRequest
    ): Result<com.fortuna.domain.model.DashBoard.PrestamoRegistroResult> {
        val firstAttempt = registrarPrestamoUseCase(request)
        if (firstAttempt !is Result.Error || firstAttempt.message != "HTTP 403") {
            return firstAttempt
        }

        return refreshAndRetry { registrarPrestamoUseCase(request) }
    }

    private suspend fun <T> refreshAndRetry(retryCall: suspend () -> Result<T>): Result<T> {
        val dni = getDocumentIdFromToken()
        if (dni.isBlank()) {
            return Result.Error("Sesión expirada")
        }

        return when (refreshSessionUseCase(dni)) {
            is com.fortuna.domain.model.AuthResult.Success -> retryCall()
            is com.fortuna.domain.model.AuthResult.Error -> Result.Error("Sesión expirada")
        }
    }
}
