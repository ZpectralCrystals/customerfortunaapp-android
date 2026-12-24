
package com.fortuna.customerfortuna.di

import com.fortuna.domain.usecase.CalculateGuaranteeSummaryUseCase
import com.fortuna.domain.usecase.DeleteAccountUseCase
import com.fortuna.domain.usecase.auth.LoginUseCase
import com.fortuna.domain.usecase.register.RegisterUseCase
import com.fortuna.domain.usecase.RequestLoanUseCase
import com.fortuna.domain.usecase.ResetPasswordUseCase
import com.fortuna.domain.usecase.register.SendRecoverySmsUseCase
import com.fortuna.domain.usecase.SubmitGuaranteeLoanUseCase
import com.fortuna.domain.usecase.ValidateOtpUseCase

import com.fortuna.domain.repository.AuthRepository
import com.fortuna.domain.repository.CatalogRepository
import com.fortuna.domain.repository.GuaranteeRepository
import com.fortuna.domain.repository.LoanRepository
import com.fortuna.domain.repository.MainRepository
import com.fortuna.domain.repository.PasswordRecoveryRepository
import com.fortuna.domain.repository.PointsRepository
import com.fortuna.domain.repository.RegisterRepository
import com.fortuna.domain.repository.UserRepository
import com.fortuna.domain.usecase.Catalog.GetDepartamentosUseCase
import com.fortuna.domain.usecase.Catalog.GetDistritosUseCase
import com.fortuna.domain.usecase.Catalog.GetProvinciasUseCase
import com.fortuna.domain.usecase.Catalog.CreateIdentiaProcessUseCase
import com.fortuna.domain.usecase.Catalog.CreateIdentiaSelfieProcessUseCase
import com.fortuna.domain.usecase.Catalog.FirmarPdfIdentiaUseCase
import com.fortuna.domain.usecase.Catalog.GuardarSelfieUseCase
import com.fortuna.domain.usecase.Catalog.GetTokenIdentiaUseCase
import com.fortuna.domain.usecase.Main.GetDashboardUseCase
import com.fortuna.domain.usecase.Main.GetEmpresaDatosUseCase
import com.fortuna.domain.usecase.Main.EvaluarPrestamoUseCase
import com.fortuna.domain.usecase.Main.GetPrestamoCalificaUseCase
import com.fortuna.domain.usecase.Main.GetPrestamoValidacionUseCase
import com.fortuna.domain.usecase.Main.RegistrarPrestamoUseCase
import com.fortuna.domain.usecase.Points.EvaluatePointsUseCase
import com.fortuna.domain.usecase.Points.GuaranteePointsUseCase
import com.fortuna.domain.usecase.Points.RechargePointsUseCase
import com.fortuna.domain.usecase.auth.LoginGeneralUseCase
import com.fortuna.domain.usecase.recovery.ChangePasswordUseCase
import com.fortuna.domain.usecase.recovery.RequestRecoverySmsUseCase
import com.fortuna.domain.usecase.recovery.ValidateRecoverySmsUseCase
import com.fortuna.domain.usecase.auth.RefreshSessionUseCase
import com.fortuna.domain.usecase.register.GetUserDataByDniUseCase
import com.fortuna.domain.usecase.register.ValidateSmsRegisterUseCase

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    @Singleton
    fun provideCalculateGuaranteeSummaryUseCase(
        repository: GuaranteeRepository
    ): CalculateGuaranteeSummaryUseCase {
        return CalculateGuaranteeSummaryUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideSubmitGuaranteeLoanUseCase(
        repository: GuaranteeRepository
    ): SubmitGuaranteeLoanUseCase {
        return SubmitGuaranteeLoanUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideRequestLoanUseCase(
        repository: LoanRepository
    ): RequestLoanUseCase {
        return RequestLoanUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideLoginUseCase(
        repository: AuthRepository
    ): LoginUseCase {
        return LoginUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideLoginGeneralUseCase(
        repository: AuthRepository
    ): LoginGeneralUseCase {
        return LoginGeneralUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideRefreshSessionUseCase(
        repository: AuthRepository
    ): RefreshSessionUseCase {
        return RefreshSessionUseCase(repository)
    }


    @Provides
    @Singleton
    fun provideValidateOtpUseCase(
        repository: RegisterRepository
    ): ValidateOtpUseCase {
        return ValidateOtpUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideSendRecoverySmsUseCase(
        repository: RegisterRepository
    ): SendRecoverySmsUseCase {
        return SendRecoverySmsUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideValidateSmsCodeUseCase(
        repository: RegisterRepository
    ): ValidateSmsRegisterUseCase {
        return ValidateSmsRegisterUseCase(repository)
    }

    @Provides
    fun provideGetUserDataByDniUseCase(
        repository: RegisterRepository
    ): GetUserDataByDniUseCase {
        return GetUserDataByDniUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideResetPasswordUseCase(
        repository: AuthRepository
    ): ResetPasswordUseCase {
        return ResetPasswordUseCase(repository)
    }

    @Provides
    fun provideGetDepartamentosUseCase(
        repository: CatalogRepository
    ): GetDepartamentosUseCase = GetDepartamentosUseCase(repository)

    @Provides
    fun provideGetProvinciasUseCase(
        repository: CatalogRepository
    ): GetProvinciasUseCase = GetProvinciasUseCase(repository)

    @Provides
    fun provideGetDistritosUseCase(
        repository: CatalogRepository
    ): GetDistritosUseCase = GetDistritosUseCase(repository)

    @Provides
    fun provideGetTokenIdentiaUseCase(
        repository: CatalogRepository
    ): GetTokenIdentiaUseCase = GetTokenIdentiaUseCase(repository)

    @Provides
    fun provideCreateIdentiaProcessUseCase(
        repository: CatalogRepository
    ): CreateIdentiaProcessUseCase = CreateIdentiaProcessUseCase(repository)

    @Provides
    fun provideCreateIdentiaSelfieProcessUseCase(
        repository: CatalogRepository
    ): CreateIdentiaSelfieProcessUseCase = CreateIdentiaSelfieProcessUseCase(repository)

    @Provides
    fun provideFirmarPdfIdentiaUseCase(
        repository: CatalogRepository
    ): FirmarPdfIdentiaUseCase = FirmarPdfIdentiaUseCase(repository)

    @Provides
    fun provideGuardarSelfieUseCase(
        repository: CatalogRepository
    ): GuardarSelfieUseCase = GuardarSelfieUseCase(repository)

    @Provides
    fun provideRegisterUseCase(
        repository: RegisterRepository
    ): RegisterUseCase = RegisterUseCase(repository)

    @Provides
    @Singleton
    fun provideGetDashboardUseCase(
        repository: MainRepository
    ): GetDashboardUseCase = GetDashboardUseCase(repository)

    @Provides
    @Singleton
    fun provideGetEmpresaDatosUseCase(
        repository: MainRepository
    ): GetEmpresaDatosUseCase = GetEmpresaDatosUseCase(repository)

    @Provides
    @Singleton
    fun provideEvaluarPrestamoUseCase(
        repository: MainRepository
    ): EvaluarPrestamoUseCase = EvaluarPrestamoUseCase(repository)

    @Provides
    @Singleton
    fun provideRegistrarPrestamoUseCase(
        repository: MainRepository
    ): RegistrarPrestamoUseCase = RegistrarPrestamoUseCase(repository)

    @Provides
    @Singleton
    fun provideGetPrestamoCalificaUseCase(
        repository: MainRepository
    ): GetPrestamoCalificaUseCase = GetPrestamoCalificaUseCase(repository)

    @Provides
    @Singleton
    fun provideGetPrestamoValidacionUseCase(
        repository: MainRepository
    ): GetPrestamoValidacionUseCase = GetPrestamoValidacionUseCase(repository)

    @Provides
    @Singleton
    fun provideRechargePointsUseCase(
        repository: PointsRepository
    ): RechargePointsUseCase = RechargePointsUseCase(repository)

    @Provides
    @Singleton
    fun provideEvaluatePointsUseCase(
        repository: PointsRepository
    ): EvaluatePointsUseCase = EvaluatePointsUseCase(repository)

    @Provides
    @Singleton
    fun provideGuaranteePointsUseCase(
        repository: PointsRepository
    ): GuaranteePointsUseCase = GuaranteePointsUseCase(repository)

    @Provides
    @Singleton
    fun provideRequestRecoverySmsUseCase(
        repository: PasswordRecoveryRepository
    ): RequestRecoverySmsUseCase = RequestRecoverySmsUseCase(repository)

    @Provides
    @Singleton
    fun provideValidateRecoverySmsUseCase(
        repository: PasswordRecoveryRepository
    ): ValidateRecoverySmsUseCase = ValidateRecoverySmsUseCase(repository)

    @Provides
    @Singleton
    fun provideChangePasswordUseCase(
        repository: PasswordRecoveryRepository
    ): ChangePasswordUseCase = ChangePasswordUseCase(repository)

    @Provides
    @Singleton
    fun provideDeleteAccountUseCase(
        repository: UserRepository
    ): DeleteAccountUseCase = DeleteAccountUseCase(repository)
}
