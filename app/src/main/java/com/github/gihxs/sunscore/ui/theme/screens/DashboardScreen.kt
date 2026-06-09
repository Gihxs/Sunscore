package com.github.gihxs.sunscore.ui.theme.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.gihxs.sunscore.model.AlertType
import com.github.gihxs.sunscore.model.SolarReport
import com.github.gihxs.sunscore.ui.theme.*
import com.github.gihxs.sunscore.viewmodel.SunScoreUiState
import com.github.gihxs.sunscore.viewmodel.SunScoreViewModel
import java.text.NumberFormat
import java.util.Locale

@Composable
fun DashboardScreen(viewModel: SunScoreViewModel, onBack: () -> Unit) {
    val uiState by viewModel.uiState.collectAsState()

    when (val state = uiState) {
        is SunScoreUiState.Loading -> {
            Box(
                modifier = Modifier.fillMaxSize().background(BackgroundWhite),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator(color = SunGreen)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Consultando satélites orbitais...", color = TextSecondary)
                }
            }
        }
        is SunScoreUiState.Success -> {
            ReportContent(report = state.report, onBack = onBack)
        }
        is SunScoreUiState.Error -> {
            Box(
                modifier = Modifier.fillMaxSize().background(BackgroundWhite),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(24.dp)) {
                    Text("❌", fontSize = 48.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Erro ao gerar relatório", color = TextPrimary, fontWeight = FontWeight.Bold)
                    Text(state.message, color = RedRisk, fontSize = 13.sp)
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(onClick = onBack, colors = ButtonDefaults.buttonColors(containerColor = SunGreen)) {
                        Text("Voltar", color = BackgroundWhite)
                    }
                }
            }
        }
        else -> { onBack() }
    }
}

@Composable
fun ReportContent(report: SolarReport, onBack: () -> Unit) {
    val brl = NumberFormat.getCurrencyInstance(Locale("pt", "BR"))

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(BackgroundWhite)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, null, tint = TextPrimary)
                }
                Column(modifier = Modifier.padding(start = 8.dp)) {
                    Text("Relatório Orbital", color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Text(report.address, color = TextSecondary, fontSize = 12.sp)
                }
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = SunGreenSoft)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("SunScore", color = SunGreen, fontWeight = FontWeight.Black, fontSize = 18.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("${report.riskScore}", color = SunGreen, fontSize = 72.sp, fontWeight = FontWeight.Black)
                    Text("Score de Viabilidade / 100", color = TextSecondary, fontSize = 13.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    LinearProgressIndicator(
                        progress =  report.riskScore / 100f,
                        modifier = Modifier.fillMaxWidth().height(8.dp),
                        color = SunGreen,
                        trackColor = SunGreenSoft
                    )
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
        }

        item {
            Column(modifier = Modifier.padding(horizontal = 24.dp)) {
                Text("Indicadores Financeiros", color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(modifier = Modifier.height(12.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    MetricCard(
                        modifier = Modifier.weight(1f),
                        label = "Payback",
                        value = "${"%.1f".format(report.paybackYears)} anos",
                        icon = Icons.Default.Schedule,
                        color = SunGreen
                    )
                    MetricCard(
                        modifier = Modifier.weight(1f),
                        label = "TIR",
                        value = "${"%.1f".format(report.tirPercent)}%",
                        icon = Icons.Default.TrendingUp,
                        color = GreenProfit
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    MetricCard(
                        modifier = Modifier.weight(1f),
                        label = "Economia/mês",
                        value = brl.format(report.monthlySavings),
                        icon = Icons.Default.Savings,
                        color = GreenProfit
                    )
                    MetricCard(
                        modifier = Modifier.weight(1f),
                        label = "Geração/mês",
                        value = "${"%.0f".format(report.monthlyAvgKwh)} kWh",
                        icon = Icons.Default.ElectricBolt,
                        color = BlueInfo
                    )
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
        }

        item {
            Column(modifier = Modifier.padding(horizontal = 24.dp)) {
                Text("Alertas Orbitais", color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(modifier = Modifier.height(12.dp))
                report.alerts.forEach { alert ->
                    val alertColor = when (alert.type) {
                        AlertType.WARNING -> SunGreen
                        AlertType.INFO -> BlueInfo
                        AlertType.DANGER -> RedRisk
                    }
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = SunGreenSoft)
                    ) {
                        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text(alert.emoji, fontSize = 20.sp)
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(alert.message, color = alertColor, fontSize = 13.sp, lineHeight = 18.sp)
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = SunGreenSoft)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Fontes Orbitais Utilizadas", color = BlueInfo, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    listOf(
                        "NASA POWER — Radiação solar",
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
        }
    }
}

@Composable
fun MetricCard(modifier: Modifier, label: String, value: String, icon: ImageVector, color: Color) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = SunGreenSoft)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Icon(icon, null, tint = color, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(value, color = TextPrimary , fontWeight = FontWeight.Black, fontSize = 20.sp)
            Text(label, color = TextSecondary, fontSize = 11.sp)
        }
    }
}