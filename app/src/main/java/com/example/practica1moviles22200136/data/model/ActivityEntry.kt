package com.example.practica1moviles22200136.data.model

import com.example.practica1moviles22200136.data.clas.ActivityType
import com.example.practica1moviles22200136.data.clas.Intensity
import java.time.LocalDateTime

data class ActivityEntry(
    val activity: ActivityType,
    val durationMin: Int,
    val intensity: Intensity,
    val calories: Double,
    val timestamp: LocalDateTime = LocalDateTime.now()
)