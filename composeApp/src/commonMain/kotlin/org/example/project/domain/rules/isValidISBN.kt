package org.example.project.domain.rules

fun isValidISBN(isbnRaw: String): Boolean {

    val isbn = isbnRaw.replace("-", "")
    // ISBN-10 kontrolü
    if (isbn.length == 10) {
        val sum = isbn.substring(0, 9).mapIndexed { index, char ->
            char.toString().toInt() * (index + 1)
        }.sum()
        val checkDigit = isbn[9]
        val calculatedCheckDigit = if (sum % 11 == 10) 'X' else (sum % 11 + '0'.code).toChar()
        return checkDigit == calculatedCheckDigit
    }

    // ISBN-13 kontrolü
    if (isbn.length == 13) {
        val sum = isbn.substring(0, 12).mapIndexed { index, char ->
            char.toString().toInt() * if (index % 2 == 0) 1 else 3
        }.sum()
        val calculatedCheckDigit = (10 - (sum % 10)) % 10
        return isbn[12].toString().toInt() == calculatedCheckDigit
    }

    return false
}