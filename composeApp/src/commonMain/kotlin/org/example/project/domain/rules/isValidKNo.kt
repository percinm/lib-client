package org.example.project.domain.rules

fun isValidKNo(kNo: String?): Boolean {

    if (kNo.isNullOrBlank()) return false

    if (kNo.length != 11) return false

    if (kNo[0] <= '0') return false

    return (kNo.last().code % 2 == 0)
}