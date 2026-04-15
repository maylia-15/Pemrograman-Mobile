package com.example.tugascrud.data

import com.example.tugascrud.domain.Transaksi

object KeuanganRepository {
    private val daftarTransaksi = mutableListOf<Transaksi>()

    fun tambah(t: Transaksi) = daftarTransaksi.add(t)

    fun tampilkanSemua(): List<Transaksi> = daftarTransaksi.toList()

    fun update(id: Int, judulBaru: String): Boolean {
        val index = daftarTransaksi.indexOfFirst { it.id == id }
        return if (index != -1) {
            val dataLama = daftarTransaksi[index]
            daftarTransaksi[index] = dataLama.copy(judul = judulBaru)
            true
        } else false
    }

    fun hapus(id: Int) = daftarTransaksi.removeIf { it.id == id }
    fun cari(id: Int): Transaksi? = daftarTransaksi.find { it.id == id }
}