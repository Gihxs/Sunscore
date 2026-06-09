package com.github.gihxs.sunscore.ui.theme.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.gihxs.sunscore.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SimulationScreen(
    onBack: () -> Unit,
    onGenerateReport: (String, Double) -> Unit
) {
    var address by remember { mutableStateOf("") }
    var roofSize by remember { mutableStateOf("40") }
    var selectedPlan by remember { mutableStateOf("Residencial") }

    Column(
        modifier = Modifier.fillMaxSize().background(BackgroundWhite)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, null, tint = TextPrimary)
            }
            Text("Nova Simulação", color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 20.sp)
        }

        Column(
            modifier = Modifier
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text("Endereço do imóvel", color = TextSecondary, fontSize = 13.sp)
            Spacer(modifier = Modifier.height(6.dp))
            OutlinedTextField(
                value = address,
                onValueChange = { address = it },
                placeholder = { Text("Ex: Av. Paulista, 1000 - SP", color = TextSecondary) },
                modifier = Modifier.fillMaxWidth(),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = SunGreen,
                    unfocusedBorderColor = Color(0xFFBDBDBD),
                    focusedTextColor = TextPrimary,
                    unfocusedTextColor = TextPrimary
                )
            )

            Spacer(modifier = Modifier.height(20.dp))
            Text("Área do telhado (m²)", color = TextSecondary, fontSize = 13.sp)
            Spacer(modifier = Modifier.height(6.dp))
            OutlinedTextField(
                value = roofSize,
                onValueChange = { roofSize = it },
                placeholder = { Text("Ex: 40", color = TextSecondary) },
                modifier = Modifier.fillMaxWidth(),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = SunGreen,
                    unfocusedBorderColor = Color(0xFFBDBDBD),
                    focusedTextColor = TextPrimary,
                    unfocusedTextColor = TextPrimary
                )
            )

            Spacer(modifier = Modifier.height(20.dp))
            Text("Tipo de instalação", color = TextSecondary, fontSize = 13.sp)
            Spacer(modifier = Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Residencial", "Comercial", "Industrial").forEach { plan ->
                    FilterChip(
                        selected = plan == selectedPlan,
                        onClick = { selectedPlan = plan },
                        label = { Text(plan, fontSize = 12.sp) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = SunGreen,
                            selectedLabelColor = BackgroundWhite,
                            containerColor = CardWhite,
                            labelColor = TextSecondary
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = SunGreenSoft)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Fontes orbitais utilizadas:", color = GreenProfit, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    listOf(
                        "NASA POWER — Radiação solar direta",
                        "ESA Sentinel-5P — Índice de aerossóis",
                        "NOAA SWPC — Clima espacial",
                        "MODIS/Terra — Temperatura de superfície",
                        "GOES-16 — Cobertura de nuvens"
                    ).forEach {
                        Text("• $it", color = TextSecondary, fontSize = 12.sp)
                        Spacer(modifier = Modifier.height(2.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
            Button(
                onClick = {
                    val size = roofSize.toDoubleOrNull() ?: 40.0
                    onGenerateReport(address, size)
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = SunGreen
                ),
                enabled = address.isNotBlank()
            ) {
                Text(
                    "Gerar Relatório Orbital",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}