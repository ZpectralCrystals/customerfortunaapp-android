package com.fortuna.customerfortuna.utils

fun maskEmailLikeMock(email: String): String {
    val e = email.trim()
    val at = e.indexOf('@')
    if (at <= 0 || at >= e.lastIndex) return e

    val name = e.substring(0, at)
    val domain = e.substring(at)

    val keep = 9
    val tail = if (name.length > keep) name.takeLast(keep) else name
    return "***$tail$domain"
}
