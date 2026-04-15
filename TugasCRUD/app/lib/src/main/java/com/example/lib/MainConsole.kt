package com.example.tugascrud.presentation

import com.example.tugascrud.domain.Dompet
import com.example.tugascrud.domain.Transaksi
import com.example.tugascrud.data.KeuanganRepository


fun main() {
    val dompet = Dompet()

    while (true) {
        println("\n--- APLIKASI KEUANGAN (CONSOLE) ---")
        println("1. Tambah Transaksi")
        println("2. List Semua Transaksi")
        println("3. Edit Judul Transaksi")
        println("4. Hapus Transaksi")
        println("5. Show Detail (Cari ID)")
        println("0. Keluar")
        print("Pilih menu: ")

        val input = readLine()?.toIntOrNull() ?: continue

        when (input) {
            1 -> {
                print("ID: "); val id = readLine()?.toIntOrNull() ?: 0
                print("Nama Transaksi: "); val judul = readLine() ?: "Tanpa Nama"
                print("Jumlah (Rp): "); val nominal = readLine()?.toDoubleOrNull() ?: 0.0
                print("Catatan (Boleh Kosong): "); val note = readLine().let { if (it.isNullOrBlank()) null else it }

                KeuanganRepository.tambah(Transaksi(id, judul, nominal, note))
                dompet.saldo += nominal
                println("Berhasil! Saldo saat ini: ${dompet.saldo}")
            }
            2 -> {
                val list = KeuanganRepository.tampilkanSemua()
                if (list.isEmpty()) println("Belum ada data.")
                else list.forEach { println("[ID: ${it.id}] ${it.judul} - Rp${it.jumlah} (${it.catatan ?: "Tidak ada catatan"})") }
            }
            3 -> {
                print("Masukkan ID yang akan diubah: "); val id = readLine()?.toIntOrNull() ?: 0
                print("Judul Baru: "); val judulBaru = readLine() ?: ""
                if (KeuanganRepository.update(id, judulBaru)) println("Data diperbarui!") else println("ID tidak ketemu.")
            }
            4 -> {
                print("Masukkan ID yang akan dihapus: "); val id = readLine()?.toIntOrNull() ?: 0
                if (KeuanganRepository.hapus(id)) println("Data terhapus.") else println("Gagal hapus.")
            }
            5 -> {
                print("Cari ID: "); val id = readLine()?.toIntOrNull() ?: 0
                val hasil = KeuanganRepository.cari(id)
                println("Hasil: ${hasil?.judul ?: "Data transaksi tidak ditemukan"}")
            }
            0 -> break
        }
    }
}