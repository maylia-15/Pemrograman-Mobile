package com.example.tugascrud.domain

data class Transaksi(
    val id: Int,
    val judul: String,
    val jumlah: Double,
    val catatan: String?
)

class Dompet {
    var saldo: Double = 0.0
        set(value) {
            field = if (value < 0) 0.0 else value
        }
        get() = field
}