package com.example.tugascrudkotlin

// Syarat: Pengelolaan ArrayList (Mutable)
class repositoryBarang {
    private val database = ArrayList<Pair<barangData, detailBarang>>()

    fun tambah(data: barangData, detail: detailBarang) {
        database.add(Pair(data, detail))
    }

    fun ambilSemua(): ArrayList<Pair<barangData, detailBarang>> {
        return database
    }

    fun updateNama(index: Int, namaBaru: String): Boolean {
        return if (index in database.indices) {
            val dataLama = database[index].first
            // Syarat: Copy pada data class untuk mengubah properti immutable
            val dataBaru = dataLama.copy(nama = namaBaru)
            database[index] = Pair(dataBaru, database[index].second)
            true
        } else false
    }

    fun hapus(index: Int): Boolean {
        return if (index in database.indices) {
            database.removeAt(index)
            true
        } else false
    }
}