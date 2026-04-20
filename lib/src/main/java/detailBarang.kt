package com.example.tugascrudkotlin

// Syarat: Class Biasa & Custom Setter/Getter
class detailBarang {
    var stok: Int = 0
        get() = field
        set(value) {
            field = if (value < 0) 0 else value
        }

    // Syarat: Nullable & Null Safety
    var deskripsi: String? = null
}