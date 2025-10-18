package com.example.practica1moviles22200136.presentation.pages

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.practica1moviles22200136.data.clas.Gender
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WaterCalculatorScreen(navController: NavController) {
    val backgroundColor = Color(0xFF121212)
    val surfaceColor = Color(0xFF1E1E1E)
    val accentColor = Color(0xFF64B5F6)
    val textColor = Color.White
    val mutedText = Color(0xFFB3B3B3)

    var name by remember { mutableStateOf("") }
    var weight by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf<Gender?>(null) }
    var result by remember { mutableStateOf("") }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    MaterialTheme(colorScheme = darkColorScheme(
        primary = accentColor,
        background = backgroundColor,
        surface = surfaceColor,
        onPrimary = Color.Black,
        onBackground = textColor,
        onSurface = textColor
    )) {
        Scaffold(
            containerColor = backgroundColor,
            topBar = {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = backgroundColor,
                        titleContentColor = textColor,
                        navigationIconContentColor = textColor
                    ),
                    title = { Text("Calculadora de consumo de agua") },
                    navigationIcon = {
                        IconButton(onClick = { navController.navigate("home") }) {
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
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {


                Card(
                    colors = CardDefaults.cardColors(containerColor = surfaceColor),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {

                        OutlinedTextField(
                            value = name,
                            onValueChange = { name = it },
                            label = { Text("Nombre de la persona") },
                            singleLine = true,
                            leadingIcon = {
                                Icon(Icons.Default.Person, contentDescription = null)
                            },
                            textStyle = LocalTextStyle.current.copy(color = textColor),
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = accentColor,
                                unfocusedBorderColor = Color(0xFF3A3A3A),
                                focusedLabelColor = accentColor,
                                cursorColor = accentColor
                            ),
                            keyboardOptions = KeyboardOptions(
                                capitalization = KeyboardCapitalization.Words
                            )
                        )


                        OutlinedTextField(
                            value = weight,
                            onValueChange = { input ->
                                // Acepta números y un solo punto decimal
                                val cleaned = input.replace(',', '.')
                                if (cleaned.count { it == '.' } <= 1 &&
                                    cleaned.all { it.isDigit() || it == '.' } || cleaned.isBlank()
                                ) {
                                    weight = cleaned
                                }
                            },
                            label = { Text("Peso corporal (kg)") },
                            placeholder = { Text("Ej. 70.5") },
                            singleLine = true,
                            leadingIcon = {
                                Icon(Icons.Default.Person, contentDescription = null)
                            },
                            textStyle = LocalTextStyle.current.copy(color = textColor),
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = accentColor,
                                unfocusedBorderColor = Color(0xFF3A3A3A),
                                focusedLabelColor = accentColor,
                                cursorColor = accentColor
                            ),
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Decimal
                            )
                        )


                        Text("Género", color = mutedText, style = MaterialTheme.typography.labelLarge)
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            GenderChip(
                                label = "Masculino",
                                selected = gender == Gender.MALE,
                                onClick = { gender = Gender.MALE },
                                icon = Icons.Default.Person
                            )
                            GenderChip(
                                label = "Femenino",
                                selected = gender == Gender.FEMALE,
                                onClick = { gender = Gender.FEMALE },
                                icon = Icons.Default.Person
                            )
                            GenderChip(
                                label = "Sin especificar",
                                selected = gender == Gender.UNSPECIFIED,
                                onClick = { gender = Gender.UNSPECIFIED },
                                icon = Icons.Default.Person
                            )
                        }


                        Button(
                            onClick = {
                                val weightValue = weight.toDoubleOrNull()
                                when {
                                    name.isBlank() || weight.isBlank() || gender == null -> {
                                        scope.launch {
                                            snackbarHostState.showSnackbar("Todos los campos son obligatorios")
                                        }
                                    }
                                    weightValue == null || weightValue !in 5.0..200.0 -> {
                                        scope.launch {
                                            snackbarHostState.showSnackbar("El peso debe estar entre 5 y 200 kg.")
                                        }
                                    }
                                    else -> {
                                        val recommendedLiters =
                                            weightValue * 0.035 * (gender?.factor ?: 1.0)
                                        result = "${name} debe beber aproximadamente " +
                                                "%.2f litros de agua al día".format(recommendedLiters)
                                    }
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = accentColor)
                        ) {
                            Icon(Icons.Default.Person, contentDescription = null)
                            Spacer(Modifier.width(8.dp))
                            Text("Calcular", color = Color.Black, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }


                AnimatedVisibility(visible = result.isNotBlank()) {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = surfaceColor),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier.fillMaxWidth(),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Default.Person,
                                contentDescription = null,
                                tint = accentColor
                            )
                            Text(
                                text = result,
                                style = MaterialTheme.typography.bodyLarge.copy(
                                    fontWeight = FontWeight.Medium
                                )
                            )
                        }
                    }
                }

            }
        }
    }
}

@Composable
private fun GenderChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    icon: ImageVector
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text(label) },
        leadingIcon = {
            if (selected) {
                Icon(icon, contentDescription = null)
            }
        },
        shape = RoundedCornerShape(12.dp),
        border = FilterChipDefaults.filterChipBorder(
            enabled = true,
            selected = selected,
            borderWidth = 1.dp,
        ),
        colors = FilterChipDefaults.filterChipColors(
            containerColor = Color(0xFF1E1E1E),
            selectedContainerColor = Color(0xFF2A2A2A),
            labelColor = Color.White,
            selectedLabelColor = Color.White,
            iconColor = Color(0xFF64B5F6),
            selectedLeadingIconColor = Color(0xFF64B5F6)
        )
    )
}


