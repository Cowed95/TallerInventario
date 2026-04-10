package com.example.tallerlistas

import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductListScreen(
    viewModel: ProductoViewModel,
    onBack: () -> Unit
) {
    val uiState       by viewModel.uiState.collectAsState()
    val productos      = uiState.productos
    val currencyFormat = NumberFormat.getCurrencyInstance(Locale("es", "CO"))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FondoApp)
    ) {
        TopAppBar(
            title = {
                Column {
                    Text(
                        "Inventario",
                        fontWeight = FontWeight.Bold,
                        color      = TextPrimario,
                        fontSize   = 20.sp
                    )
                    Text(
                        "${productos.size} artículo${if (productos.size != 1) "s" else ""}",
                        fontSize = 12.sp,
                        color    = TextSecundario
                    )
                }
            },
            navigationIcon = {
                IconButton(onClick = onBack) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Volver",
                        tint               = TextPrimario
                    )
                }
            },
            actions = {
                if (productos.isNotEmpty()) {
                    val tipoCount = productos.groupBy { it.tipo }
                    tipoCount.keys.take(2).forEach { tipo ->
                        Box(
                            modifier = Modifier
                                .padding(end = 6.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .background(tipo.color.copy(alpha = 0.15f))
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                "${tipo.emoji} ${tipoCount[tipo]?.size}",
                                fontSize = 12.sp,
                                color    = tipo.color
                            )
                        }
                    }
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = FondoApp)
        )

        if (productos.isEmpty()) {
            EmptyState()
        } else {
            val total = productos.sumOf { it.precio }
            TotalSummaryBar(total = total, currencyFormat = currencyFormat)

            LazyColumn(
                contentPadding      = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier            = Modifier.fillMaxSize()
            ) {
                itemsIndexed(
                    items = productos,
                    key   = { _, p -> p.id }
                ) { index, producto ->
                    AnimatedVisibility(
                        visible = true,
                        enter   = slideInVertically(initialOffsetY = { it / 2 }) + fadeIn()
                    ) {
                        ProductCard(
                            producto       = producto,
                            index          = index,
                            currencyFormat = currencyFormat
                        )
                    }
                }
                item { Spacer(Modifier.height(24.dp)) }
            }
        }
    }
}

@Composable
fun TotalSummaryBar(total: Double, currencyFormat: NumberFormat) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 8.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(Color(0xFFFFFBEB))
    ) {
        Row(
            modifier                = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement   = Arrangement.SpaceBetween,
            verticalAlignment       = Alignment.CenterVertically
        ) {
            Text(
                "Total del inventario",
                fontSize = 12.sp,
                color    = Color(0xFF92400E)
            )
            Text(
                currencyFormat.format(total),
                fontSize   = 16.sp,
                fontWeight = FontWeight.Bold,
                color      = Color(0xFF78350F)
            )
        }
    }
}

@Composable
fun ProductCard(
    producto: Producto,
    index: Int,
    currencyFormat: NumberFormat
) {
    Card(
        modifier  = Modifier.fillMaxWidth(),
        shape     = RoundedCornerShape(10.dp),
        colors    = CardDefaults.cardColors(containerColor = FondoCard),
        border    = BorderStroke(0.5.dp, Borde),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier          = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier         = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(producto.tipo.color.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Text(producto.tipo.emoji, fontSize = 22.sp)
            }

            Spacer(Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text       = producto.nombre,
                    fontSize   = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color      = TextPrimario,
                    maxLines   = 2
                )
                Spacer(Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .background(producto.tipo.color.copy(alpha = 0.12f))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text       = producto.tipo.label,
                            fontSize   = 11.sp,
                            color      = producto.tipo.color,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Spacer(Modifier.width(8.dp))
                    Text(
                        "# ${index + 1}",
                        fontSize = 11.sp,
                        color    = TextSecundario.copy(alpha = 0.5f)
                    )
                }
            }

            Spacer(Modifier.width(12.dp))

            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text       = currencyFormat.format(producto.precio),
                    fontSize   = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color      = TextPrimario
                )
                Text("COP", fontSize = 10.sp, color = TextSecundario.copy(alpha = 0.5f))
            }
        }
    }
}

@Composable
fun EmptyState() {
    Column(
        modifier            = Modifier
            .fillMaxSize()
            .padding(40.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("📭", fontSize = 64.sp)
        Spacer(Modifier.height(20.dp))
        Text(
            "Sin productos aún",
            fontSize   = 20.sp,
            fontWeight = FontWeight.Bold,
            color      = TextPrimario
        )
        Spacer(Modifier.height(8.dp))
        Text(
            "Regresa al inicio y registra\ntu primer artículo",
            fontSize   = 14.sp,
            color      = TextSecundario,
            textAlign  = TextAlign.Center,
            lineHeight = 22.sp
        )
    }
}