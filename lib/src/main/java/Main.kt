package com.example.tugascrudkotlin

import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)
    val repo = repositoryBarang()
    var running = true

    while (running) {
        println("\n=== CRUD BARANG CONSOLE (OOP) ===")
        println("1. Tambah Data")
        println("2. List Data")
        println("3. Edit Nama")
        println("4. Hapus Data")
        println("5. Show Data (Key, Value)")
        println("6. Keluar")
        print("Pilih menu: ")

        when (scanner.nextLine()) {
            "1" -> {
                print("ID: ")
                val id = scanner.nextLine().toIntOrNull() ?: 0
                print("Nama: ")
                val nama = scanner.nextLine()
                print("Stok: ")
                val stok = scanner.nextLine().toIntOrNull() ?: 0

                val detail = detailBarang()
                detail.stok = stok
                repo.tambah(barangData(id, nama), detail)
                println("Data berhasil disimpan.")
            }
            "2" -> {
                val data = repo.ambilSemua()
                if (data.isEmpty()) println("Database kosong.")
                data.forEachIndexed { i, p ->
                    println("${i + 1}. [${p.first.id}] ${p.first.nama} | Stok: ${p.second.stok}")
                }
            }
            "3" -> {
                print("Nomor urut edit: ")
                val index = (scanner.nextLine().toIntOrNull() ?: 0) - 1
                print("Nama baru: ")
                val namaBaru = scanner.nextLine()
                if (repo.updateNama(index, namaBaru)) println("Update sukses.")
                else println("Gagal update.")
            }
            "4" -> {
                print("Nomor urut hapus: ")
                val index = (scanner.nextLine().toIntOrNull() ?: 0) - 1
                if (repo.hapus(index)) println("Data dihapus.")
                else println("Gagal hapus.")
            }
            "5" -> {
                println("--- Detail Key-Value (ArrayList) ---")
                repo.ambilSemua().forEach { (key, value) ->
                    println("Key (Data Class): $key")
                    println("Value (Class): Stok=${value.stok}, Deskripsi=${value.deskripsi ?: "Kosong"}")
                }
            }
            "6" -> running = false
            else -> println("Pilihan salah.")
        }
    }
}