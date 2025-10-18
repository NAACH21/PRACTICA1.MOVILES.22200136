package com.example.practica1moviles22200136.presentation.pages

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.practica1moviles22200136.data.clas.ActivityType
import com.example.practica1moviles22200136.data.clas.Intensity
import com.example.practica1moviles22200136.data.model.ActivityEntry
import java.time.format.DateTimeFormatter
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhysicalActivityLog(navController: NavController) {

    val backgroundColor = Color(0xFF121212)
    val surfaceColor = Color(0xFF1E1E1E)
    val accentColor = Color(0xFF64B5F6)
    val textColor = Color.White
    val mutedText = Color(0xFFB3B3B3)

    var selectedActivity by remember { mutableStateOf<ActivityType?>(null) }
    var duration by remember { mutableStateOf("") }
    var selectedIntensity by remember { mutableStateOf<Intensity?>(null) }
    var lastResult by remember { mutableStateOf<Double?>(null) }

    val entries = remember { mutableStateListOf<ActivityEntry>() }

    val snackbarHostState = remember { SnackbarHostState() }
    val focusManager = LocalFocusManager.current
    val scope = rememberCoroutineScope()

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = accentColor,
            background = backgroundColor,
            surface = surfaceColor,
            onPrimary = Color.Black,
            onBackground = textColor,
            onSurface = textColor
        )
    ) {
        Scaffold(
            containerColor = backgroundColor,
            topBar = {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = backgroundColor,
                        titleContentColor = textColor,
                        navigationIconContentColor = textColor
                    ),
                    title = { Text("Registro de actividad física") },
                    navigationIcon = {
                        IconButton(onClick = { navController.navigateUp() }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Regresar"
                            )
                        }
                    }
                )
            },
            snackbarHost = { SnackbarHost(snackbarHostState) }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(backgroundColor)
                    .padding(paddingValues)
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                Card(
                    colors = CardDefaults.cardColors(containerColor = surfaceColor),
                    shape = RoundedCornerShape(20.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {

                        var expanded by remember { mutableStateOf(false) }
                        ExposedDropdownMenuBox(
                            expanded = expanded,
                            onExpandedChange = { expanded = !expanded }
                        ) {
                            OutlinedTextField(
                                value = selectedActivity?.label ?: "",
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("Tipo de actividad") },
                                placeholder = { Text("Selecciona una actividad") },
                                leadingIcon = {
                                    Icon(
                                        when (selectedActivity) {
                                            ActivityType.YOGA -> Icons.Default.Check
                                            else -> Icons.Default.Check
                                        },
                                        contentDescription = null
                                    )
                                },
                                trailingIcon = {
                                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                                },
                                modifier = Modifier
                                    .menuAnchor()
                                    .fillMaxWidth(),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = accentColor,
                                    unfocusedBorderColor = Color(0xFF3A3A3A),
                                    focusedLabelColor = accentColor,
                                    cursorColor = accentColor
                                )
                            )
                            ExposedDropdownMenu(
                                expanded = expanded,
                                onDismissRequest = { expanded = false }
                            ) {
                                ActivityType.values().forEach { option ->
                                    DropdownMenuItem(
                                        text = { Text("${option.label} • ${option.caloriesPerMin} cal/min") },
                                        onClick = {
                                            selectedActivity = option
                                            expanded = false
                                        }
                                    )
                                }
                            }
                        }

                        OutlinedTextField(
                            value = duration,
                            onValueChange = { input ->
                                if (input.all { it.isDigit() } || input.isBlank()) {
                                    duration = input
                                }
                            },
                            label = { Text("Duración (minutos)") },
                            placeholder = { Text("Ej. 30") },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = accentColor,
                                unfocusedBorderColor = Color(0xFF3A3A3A),
                                focusedLabelColor = accentColor,
                                cursorColor = accentColor
                            )
                        )

                        Text("Intensidad", color = mutedText, style = MaterialTheme.typography.labelLarge)
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            IntensityChip(
                                label = Intensity.LOW.label,
                                selected = selectedIntensity == Intensity.LOW,
                                onClick = { selectedIntensity = Intensity.LOW }
                            )
                            IntensityChip(
                                label = Intensity.MEDIUM.label,
                                selected = selectedIntensity == Intensity.MEDIUM,
                                onClick = { selectedIntensity = Intensity.MEDIUM }
                            )
                            IntensityChip(
                                label = Intensity.HIGH.label,
                                selected = selectedIntensity == Intensity.HIGH,
                                onClick = { selectedIntensity = Intensity.HIGH }
                            )
                        }

                        Button(
                            onClick = {
                                focusManager.clearFocus()
                                val act = selectedActivity
                                val inten = selectedIntensity
                                val dur = duration.toIntOrNull()

                                scope.launch {
                                    when {
                                        act == null || inten == null || duration.isBlank() -> {
                                            snackbarHostState.showSnackbar("Todos los campos son obligatorios.")
                                        }
                                        dur == null || dur <= 0 -> {
                                            snackbarHostState.showSnackbar("La duración debe ser un entero positivo.")
                                        }
                                        else -> {
                                            val calories =
                                                act.caloriesPerMin * dur * inten.factor
                                            lastResult = calories
                                            entries.add(
                                                ActivityEntry(
                                                    activity = act,
                                                    durationMin = dur,
                                                    intensity = inten,
                                                    calories = calories
                                                )
                                            )
                                            duration = ""
                                            snackbarHostState.showSnackbar("Registro añadido: %.0f cal".format(calories))
                                        }
                                    }
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = accentColor)
                        ) {
                            Icon(Icons.Default.Check, contentDescription = null)
                            Spacer(Modifier.width(8.dp))
                            Text("Agregar registro", color = Color.Black, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }

                AnimatedVisibility(visible = lastResult != null) {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = surfaceColor),
                        shape = RoundedCornerShape(20.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(Icons.Default.Info, contentDescription = null, tint = accentColor)
                            Text(
                                text = "Calorías quemadas: %.0f".format(lastResult ?: 0.0),
                                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium)
                            )
                        }
                    }
                }

                if (entries.isNotEmpty()) {
                    Text(
                        "Registros",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = textColor
                    )
                }
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f, fill = false)
                ) {
                    items(entries) { item ->
                        ActivityItemCard(
                            entry = item,
                            surfaceColor = surfaceColor,
                            accentColor = accentColor
                        )
                    }
                }


            }
        }
    }
}

@Composable
private fun IntensityChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text(label) },
        shape = RoundedCornerShape(12.dp),
        border = FilterChipDefaults.filterChipBorder(
            enabled = true,
            selected = selected,
            borderWidth = 1.dp
        ),
        colors = FilterChipDefaults.filterChipColors(
            containerColor = Color(0xFF1E1E1E),
            selectedContainerColor = Color(0xFF2A2A2A),
            labelColor = Color.White,
            selectedLabelColor = Color.White
        )
    )
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
private fun ActivityItemCard(
    entry: ActivityEntry,
    surfaceColor: Color,
    accentColor: Color
) {
    val formatter = remember { DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm") }
    Card(
        colors = CardDefaults.cardColors(containerColor = surfaceColor),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(2.dp),
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    "${entry.activity.label} • ${entry.intensity.label}",
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    "${entry.durationMin} min • ${entry.activity.caloriesPerMin} cal/min × ${entry.intensity.factor}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFFB3B3B3)
                )
                Text(
                    entry.timestamp.format(formatter),
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF8C8C8C)
                )
            }
            Text(
                text = "%.0f cal".format(entry.calories),
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                color = accentColor
            )
        }
    }
}