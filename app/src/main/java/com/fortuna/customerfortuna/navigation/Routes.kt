
package com.fortuna.customerfortuna.navigation

sealed class Route(val route: String) {

    object Auth : Route("auth")
    object Main : Route("main")
    object Profile : Route("profile")

    object ProfileMenu : Route("profile/menu")
    object ProfileMyData : Route("profile/my-data")

    object ProfileEditEmail : Route("profile/edit-email")
    object ProfileVerifyEmail : Route("profile/verify-email")

    object ProfileEditPhone : Route("profile/edit-phone")
    object ProfileVerifyPhone : Route("profile/verify-phone")

    object ProfileChangePassword : Route("profile/change-password")
    object ProfileDeleteAccount : Route("profile/delete-account")

    object AuthLogin : Route("auth_login")
    object AuthRegister : Route("auth_register")
    object AuthRecover : Route("auth_recover")

    object Login : Route("login") {
        const val MESSAGE_ARG = "MYDATA_MESSAGE"
    }
    object LoginPassword : Route("login/password")

    object Home : Route("home")

    object MisPrestamosDetail : Route("home/mis-prestamos-detail")

    object RegisterEmail : Route("register/email")
    object RegisterPhone : Route("register/phone")
    object VerifyPhone : Route("register/verify-phone")
    object CreatePassword : Route("register/create-password")
    object ValidateIdentity : Route("register/validate-identity")

    object RecoverPassword : Route("recover/password")
    object RecoverOtp : Route("recover/otp")
    object RecoverChangePassword : Route("recover/change-password")

    object GuaranteeGraph : Route("guarantee")
    object GuaranteeAmount : Route("guarantee/amount")
    object GuaranteeLoanDetails : Route("guarantee/loan-details")

    object GuaranteeAddBankAccount : Route("guarantee/add-bank-account")
    object GuaranteeSuccess : Route("guarantee/success")

    object LoanGraph : Route("loan")

    object LoanRequest : Route("loan/request")

    object LoanValidation : Route("loan/validation")

    object LoanResultFirstStep : Route("loan/result/first-step")
    object LoanResultPersonal : Route("loan/result/personal")
    object LoanNotApproved : Route("loan/result/not-approved")

    object LoanLaborValidation : Route("loan/labor/validation")

    object LoanStep01RucEmployer : Route("loan/steps/01-ruc-employer")
    object LoanStep02PayslipData : Route("loan/steps/02-payslip-data")
    object LoanStep03LoanProposal : Route("loan/steps/03-loan-proposal")

    object LoanStep04IdentityIntro : Route("loan/steps/04-identity-intro")
    object LoanStep04IdentitySuccess : Route("loan/steps/04-identity-success")

    object LoanStep05FaceIntro : Route("loan/steps/05-face-intro")
    object LoanStep05FaceSuccess : Route("loan/steps/05-face-success")

    object LoanStep06CurrentAddress : Route("loan/steps/06-current-address")
    object LoanStep07AddBankAccount : Route("loan/steps/07-add-bank-account")
    object LoanStep08LoanConfirmation : Route("loan/steps/08-loan-confirmation")
    object LoanStep09SelfieConfirmation : Route("loan/steps/09-selfie-confirmation")

    object LoanSuccess : Route("loan/success")

    object PointsRechargeGraph : Route("points_recharge_graph")
    object PointsRechargeAmount : Route("points_recharge_amount")
    object PointsRechargeStep2 : Route("points_recharge_step2")

    object PaymentGuide : Route("more/payment-guide")

}
