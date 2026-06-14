package com.ansil.cartify.core.utils

import java.text.NumberFormat
import java.util.Locale

object CurrencyFormatter {

    fun format(
        value: Double
    ): String {

        return NumberFormat
            .getCurrencyInstance(
                Locale("en", "IN")
            )
            .format(value)
    }
}