package com.example.practica1moviles22200136.presentation.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.practica1moviles22200136.data.model.CarModel
import com.example.practica1moviles22200136.presentation.pages.Surface
import java.text.NumberFormat
import java.util.Locale

val CatalogCar = listOf(
    CarModel(
        "Chevrolet",
        "Camaro",
        220100.99,
        "https://www.topgear.com/sites/default/files/cars-car/carousel/2019/01/2018-chevrolet-camaro-zl1-033.jpg"
    ),
    CarModel(
        "Pagani",
        "Huayra",
        500999.99,
        "https://www.topgear.com/sites/default/files/cars-car/image/2016/08/rh_huayrabc-67.jpg"
    ),
    CarModel(
        "Chevrolet",
        "Corvvette",
        220100.99,
        "https://www.topgear.com/sites/default/files/cars-car/image/2019/03/2019-chevrolet-corvette-zr1-011.jpg"
    ),
    CarModel(
        "Aston Martin",
        "Valkyrie",
        888666.99,
        "https://www.topgear.com/sites/default/files/2023/03/1-Aston-Martin-Valkyrie.jpg"
    ),
    CarModel(
        "Ford",
        "Mustang",
        220100.99,
        "https://www.topgear.com/sites/default/files/cars-car/image/2024/12/54196859052_9249719e93_o.jpg"
    ),
    CarModel(
        "Ferrari",
        "f80",
        999999.99,
        "https://www.topgear.com/sites/default/files/2025/07/1-Ferrari-F80-review-2025.jpg"
    ),
    CarModel(
        "Porsche",
        "911",
        558888.99,
        "https://www.topgear.com/sites/default/files/cars-car/carousel/2020/12/pcgb20_0591_fine.jpg"
    ),
    )

private val Bg = Color(0xFF121212)
private val Surface = Color(0xFF1E1E1E)
private val Accent = Color(0xFF64B5F6)
private val TextOn = Color(0xFFFFFFFF)
private val TextMuted = Color(0xFFB3B3B3)

@Composable
fun SportsCarCatalog(navController: NavController) {
    val currency = remember { NumberFormat.getCurrencyInstance(Locale("es", "PE")) }
    val total = CatalogCar.sumOf { it.precio }
    Spacer(modifier = Modifier.height(64.dp))
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Bg)
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(64.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Spacer(Modifier.width(4.dp))
            IconButton(onClick = { navController.navigate("home") }) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Regresar",
                    tint = TextOn
                )
            }
            Spacer(Modifier.width(4.dp))
            Text(
                "Catálogo de autos deportivos",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold),
                color = TextOn
            )
        }

        Spacer(Modifier.height(12.dp))

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(CatalogCar) { product ->
                ProductCard(product = product)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Total: ${currency.format(total)}",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = TextOn,
            modifier = Modifier.align(Alignment.End)
        )
    }
}

@Composable
fun ProductCard(product: CarModel) {
    val currency = remember { NumberFormat.getCurrencyInstance(Locale("es", "PE")) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(6.dp, RoundedCornerShape(20.dp)),
        colors = CardDefaults.cardColors(containerColor = Surface),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        // Mantengo tu Row con imagen + texto, solo mejoro estilos
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(110.dp)
                    .clip(RoundedCornerShape(16.dp))
            ) {
                AsyncImage(
                    model = product.imagUrl,
                    contentDescription = "Imagen del producto",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                // Degradado sutil para dar contraste si pones texto encima algún día
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, Color(0x33000000))
                            )
                        )
                )
            }

            Column(modifier = Modifier.padding(start = 16.dp)) {
                Text(
                    product.marca,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = TextOn,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    product.modelo,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextMuted,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(6.dp))
                Surface(
                    color = Color(0xFF222222),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = currency.format(product.precio),
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Medium),
                        color = Accent,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }
        }
    }
}