package com.example.tallerlistas

import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    viewModel: ProductoViewModel,
    onBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    var nombre           by remember { mutableStateOf("") }
    var precio           by remember { mutableStateOf("") }
    var tipoSeleccionado by remember { mutableStateOf<TipoProducto?>(null) }

    LaunchedEffect(uiState.registroExitoso) {
        if (uiState.registroExitoso) {
            nombre           = ""
            precio           = ""
            tipoSeleccionado = null
            delay(2600)
            viewModel.consumirRegistroExitoso()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FondoApp)
            .verticalScroll(rememberScrollState())
    ) {
        TopAppBar(
            title = {
                Text(
                    "Nuevo producto",
                    fontWeight = FontWeight.Bold,
                    color      = TextPrimario,
                    fontSize   = 20.sp
                )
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
            colors = TopAppBarDefaults.topAppBarColors(containerColor = FondoApp)
        )

        Column(
            modifier            = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            // ── Banner de éxito ───────────────────────────────────────────
            AnimatedVisibility(
                visible = uiState.registroExitoso,
                enter   = slideInVertically() + fadeIn(),
                exit    = slideOutVertically() + fadeOut()
            ) {
                Row(
                    modifier          = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color(0xFFD1FAE5))
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier         = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(Esmeralda),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Default.Check,
                            contentDescription = null,
                            tint               = Color.White,
                            modifier           = Modifier.size(18.dp)
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(
                            "¡Producto registrado!",
                            fontWeight = FontWeight.SemiBold,
                            color      = Color(0xFF065F46)
                        )
                        Text(
                            "El artículo fue agregado correctamente.",
                            fontSize = 12.sp,
                            color    = Color(0xFF065F46).copy(alpha = 0.7f)
                        )
                    }
                }
            }

            // ── Sección: Información ──────────────────────────────────────
            SectionLabel("Información del producto")

            StyledTextField(
                value         = nombre,
                onValueChange = {
                    nombre = it
                    viewModel.limpiarErrorNombre()
                },
                label       = "Nombre del producto",
                placeholder = "Ej. Audífonos Sony WH-1000XM5",
                isError     = uiState.errorNombre != null,
                errorMsg    = uiState.errorNombre ?: ""
            )

            StyledTextField(
                value         = precio,
                onValueChange = {
                    precio = it
                    viewModel.limpiarErrorPrecio()
                },
                label           = "Precio",
                placeholder     = "0.00",
                isError         = uiState.errorPrecio != null,
                errorMsg        = uiState.errorPrecio ?: "",
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                prefix          = "$ "
            )

            // ── Sección: Tipo ─────────────────────────────────────────────
            SectionLabel("Categoría")

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier              = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    TipoProducto.entries.take(2).forEach { tipo ->
                        TipoCard(
                            tipo     = tipo,
                            selected = tipoSeleccionado == tipo,
                            modifier = Modifier.weight(1f),
                            onClick  = {
                                tipoSeleccionado = tipo
                                viewModel.limpiarErrorTipo()
                            }
                        )
                    }
                }
                Row(
                    modifier              = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    TipoProducto.entries.drop(2).forEach { tipo ->
                        TipoCard(
                            tipo     = tipo,
                            selected = tipoSeleccionado == tipo,
                            modifier = Modifier.weight(1f),
                            onClick  = {
                                tipoSeleccionado = tipo
                                viewModel.limpiarErrorTipo()
                            }
                        )
                    }
                }
            }

            AnimatedVisibility(visible = uiState.errorTipo != null) {
                Text(
                    uiState.errorTipo ?: "",
                    color    = MaterialTheme.colorScheme.error,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(start = 4.dp)
                )
            }

            Spacer(Modifier.height(4.dp))

            // ── Botón guardar ─────────────────────────────────────────────
            Button(
                onClick  = { viewModel.registrarProducto(nombre, precio, tipoSeleccionado) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape    = RoundedCornerShape(10.dp),
                colors   = ButtonDefaults.buttonColors(containerColor = Esmeralda)
            ) {
                Text(
                    "Guardar producto",
                    fontWeight = FontWeight.SemiBold,
                    fontSize   = 15.sp,
                    color      = Color.White
                )
            }

            Spacer(Modifier.height(32.dp))
        }
    }
}

@Composable
fun SectionLabel(text: String) {
    Text(
        text          = text.uppercase(),
        fontSize      = 11.sp,
        fontWeight    = FontWeight.SemiBold,
        color         = TextSecundario,
        letterSpacing = 1.2.sp
    )
}

@Composable
fun StyledTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    isError: Boolean = false,
    errorMsg: String = "",
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    prefix: String = ""
) {
    Column {
        OutlinedTextField(
            value           = value,
            onValueChange   = onValueChange,
            label           = { Text(label, color = TextSecundario) },
            placeholder     = { Text(placeholder, color = TextSecundario.copy(alpha = 0.4f)) },
            prefix          = if (prefix.isNotEmpty()) {
                { Text(prefix, color = TextSecundario) }
            } else null,
            isError         = isError,
            keyboardOptions = keyboardOptions,
            singleLine      = true,
            modifier        = Modifier.fillMaxWidth(),
            shape           = RoundedCornerShape(10.dp),
            colors          = OutlinedTextFieldDefaults.colors(
                focusedTextColor        = TextPrimario,
                unfocusedTextColor      = TextPrimario,
                focusedBorderColor      = Esmeralda,
                unfocusedBorderColor    = Borde,
                cursorColor             = Esmeralda,
                focusedContainerColor   = FondoCard,
                unfocusedContainerColor = FondoCard,
                errorContainerColor     = Color(0xFFFEF2F2)
            )
        )
        AnimatedVisibility(visible = isError && errorMsg.isNotEmpty()) {
            Text(
                errorMsg,
                color    = MaterialTheme.colorScheme.error,
                fontSize = 11.sp,
                modifier = Modifier.padding(start = 8.dp, top = 2.dp)
            )
        }
    }
}

@Composable
fun TipoCard(
    tipo: TipoProducto,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val borderColor = if (selected) tipo.color else Borde
    val bgColor     = if (selected) tipo.color.copy(alpha = 0.10f) else FondoCard

    Card(
        modifier = modifier
            .height(76.dp)
            .border(
                width  = if (selected) 1.5.dp else 0.5.dp,
                color  = borderColor,
                shape  = RoundedCornerShape(10.dp)
            )
            .clickable { onClick() },
        shape     = RoundedCornerShape(10.dp),
        colors    = CardDefaults.cardColors(containerColor = bgColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier            = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(tipo.emoji, fontSize = 24.sp)
            Spacer(Modifier.height(4.dp))
            Text(
                tipo.label,
                fontSize   = 12.sp,
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                color      = if (selected) tipo.color else TextSecundario
            )
        }
    }
}