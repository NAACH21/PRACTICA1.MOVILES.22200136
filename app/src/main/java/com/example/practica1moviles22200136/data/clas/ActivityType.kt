package com.example.practica1moviles22200136.data.clas

enum class ActivityType(val label: String, val caloriesPerMin: Int) {
    RUN("Correr", 10),
    WALK("Caminar", 5),
    SWIM("Nadar", 8),
    CYCLE("Ciclismo", 7),
    YOGA("Yoga", 4);

    override fun toString() = label
}