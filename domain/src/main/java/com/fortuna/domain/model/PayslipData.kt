
package com.fortuna.domain.model

data class PayslipData(
    val employer: String,
    val baseSalary: Long,
    val otherIncome: Long,
    val position: String,
    val pensionRegime: String,
    val sector: String,
    val entryDateIso: String
)
