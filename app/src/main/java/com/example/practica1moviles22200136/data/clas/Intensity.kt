package com.example.practica1moviles22200136.data.clas

enum class Intensity(val label: String, val factor: Double) {
    LOW("Baja", 0.8),
    MEDIUM("Media", 1.0),
    HIGH("Alta", 1.2);

    override fun toString() = label
}
