package com.example.listatarefas.util

import java.time.DateTimeException
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.ResolverStyle

// Valida datas no formato dd/MM/aaaa.
object DateValidator {
    private val datePattern = Regex("^\\d{2}/\\d{2}/\\d{4}$")
    private val formatter = DateTimeFormatter.ofPattern("dd/MM/uuuu")
        .withResolverStyle(ResolverStyle.STRICT)

    fun validate(raw: String): String? {
        val value = raw.trim()

        if (value.isBlank()) {
            return "Informe a data."
        }

        if (!value.contains('/')) {
            return "Use o formato dd/MM/aaaa, com barras. Ex.: 11/06/2026"
        }

        if (!datePattern.matches(value)) {
            return "Formato inválido. Use dd/MM/aaaa."
        }

        return try {
            val date = LocalDate.parse(value, formatter)
            if (date.isBefore(LocalDate.now())) {
                "A data não pode ser no passado."
            } else {
                null
            }
        } catch (_: DateTimeException) {
            "Data inválida. Verifique dia, mês e ano."
        }
    }
}
