package com.fortuna.customerfortuna.features.auth.recover

/**
 * One-shot events for the password recovery flow.
 * Used with SharedFlow to ensure events are never lost and navigation is reliable.
 */
sealed class RecoverEvent {
    // Step 1 -> Step 2: Navigate to OTP screen
    object NavigateToOtp : RecoverEvent()
    
    // Step 2 -> Step 3: Navigate to change password screen
    object NavigateToChangePassword : RecoverEvent()
    
    // Step 3 success: Navigate back to login
    object NavigateToLogin : RecoverEvent()
}
