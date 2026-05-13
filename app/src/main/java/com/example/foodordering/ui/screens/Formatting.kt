package com.example.foodordering.ui.screens

import java.text.NumberFormat
import java.util.Locale

/**
 * Format an integer rupiah amount as "Rp 25.000".
 */
fun formatRupiah(amount: Int): String {
    val localeId = Locale("in", "ID")
    val nf = NumberFormat.getNumberInstance(localeId)
    return "Rp ${nf.format(amount)}"
}
