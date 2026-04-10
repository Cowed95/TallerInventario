package com.example.tallerlistas

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ── Paleta nueva (tema claro esmeralda/ámbar) ────────────────────────────────
val Esmeralda       = Color(0xFF059669)
val EsmeraldaClaro  = Color(0xFFD1FAE5)
val AmbarFondo      = Color(0xFFFEF3C7)
val TextPrimario    = Color(0xFF064E3B)
val TextSecundario  = Color(0xFF6B7280)
val FondoApp        = Color(0xFFF9FAFB)
val FondoCard       = Color(0xFFFFFFFF)
val Borde           = Color(0xFFE5E7EB)

@Composable
fun HomeScreen(
    viewModel: ProductoViewModel,
    onNavigateRegister: () -> Unit,
    onNavigateList: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val total = uiState.productos.size

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FondoApp)
            .padding(horizontal = 24.dp)
    ) {
        Spacer(Modifier.height(64.dp))

        Text(
            "INVENTARIO",
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            color = Esmeralda,
            letterSpacing = 1.5.sp
        )
        Spacer(Modifier.height(6.dp))
        Text(
            "Mis\nproductos",
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimario,
            lineHeight = 40.sp
        )
        Spacer(Modifier.height(8.dp))
        Text(
            "Gestiona tu catálogo fácilmente",
            fontSize = 14.sp,
            color = TextSecundario
        )
        Spacer(Modifier.height(14.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(999.dp),
                color = EsmeraldaClaro
            ) {
                Text(
                    "$total artículo${if (total != 1) "s" else ""}",
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF065F46)
                )
            }
            Text("4 categorías", fontSize = 12.sp, color = TextSecundario)
        }

        Spacer(Modifier.height(48.dp))

        HomeActionRow(
            icon     = "✚",
            iconBg   = EsmeraldaClaro,
            title    = "Registrar producto",
            subtitle = "Agrega un nuevo artículo",
            onClick  = onNavigateRegister
        )
        Spacer(Modifier.height(10.dp))
        HomeActionRow(
            icon     = "☰",
            iconBg   = AmbarFondo,
            title    = "Ver inventario",
            subtitle = "Consulta tus productos ($total)",
            onClick  = onNavigateList
        )

        Spacer(Modifier.height(48.dp))
        Text(
            "4 categorías disponibles  •  v2.0 ViewModel",
            fontSize = 12.sp,
            color = TextSecundario.copy(alpha = 0.5f)
        )
    }
}

@Composable
fun HomeActionRow(
    icon: String,
    iconBg: Color,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Card(
        onClick    = onClick,
        modifier   = Modifier.fillMaxWidth(),
        shape      = RoundedCornerShape(10.dp),
        colors     = CardDefaults.cardColors(containerColor = FondoCard),
        border     = BorderStroke(0.5.dp, Borde),
        elevation  = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier            = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment   = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Surface(
                shape    = RoundedCornerShape(8.dp),
                color    = iconBg,
                modifier = Modifier.size(38.dp)
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier         = Modifier.fillMaxSize()
                ) {
                    Text(icon, fontSize = 18.sp)
                }
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(title,    fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = TextPrimario)
                Text(subtitle, fontSize = 12.sp, color = TextSecundario)
            }
            Text("›", fontSize = 20.sp, color = TextSecundario)
        }
    }
}