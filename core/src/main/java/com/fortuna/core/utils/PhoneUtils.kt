package com.fortuna.core.utils

fun maskPhone(phone: String): String {
    val digits = phone.filter { it.isDigit() }
    val last2 = digits.takeLast(2)
    return "***$last2"
}
