package com.github.gihxs.sunscore.ui.theme.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.gihxs.sunscore.ui.theme.*

@Composable
fun HomeScreen(onNavigate: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundWhite)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(56.dp))

        Box(
            modifier = Modifier
                .size(88.dp)
                .background(
                    brush = Brush.radialGradient(listOf(SunGreenLight, SunGreen)),
                    shape = RoundedCornerShape(24.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.WbSunny, null, tint = Color.White, modifier = Modifier.size(52.dp))
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text("SunScore", color = SunGreen, fontSize = 38.sp, fontWeight = FontWeight.Black)

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            "Plataforma de viabilidade energética solar com dados de satélites orbitais. Calcule o ROI real do seu sistema fotovoltaico.",
            color = TextSecondary,
            fontSize = 14.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 12.dp)
        )

        Spacer(modifier = Modifier.height(36.dp))

        FeatureCard(
            initial = "S",
            title = "Dados de satélite",
            subtitle = "Irradiação solar precisa para qualquer endereço do Brasil"
        )

        Spacer(modifier = Modifier.height(12.dp))

        FeatureCard(
            initial = "R",
            title = "ROI detalhado",
            subtitle = "Projeção de retorno financeiro mês a mês do seu investimento"
        )

        Spacer(modifier = Modifier.height(12.dp))

        FeatureCard(
            initial = "D",
            title = "Simulação real",
            subtitle = "Dimensionamento baseado no seu consumo e tipo de telhado"
        )

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = onNavigate,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = SunGreen)
        ) {
            Text(
                "Simular meu telhado →",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        }
    }
@Composable
private fun FeatureCard(
    initial: String,
    title: String,
    subtitle: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(CardWhite, RoundedCornerShape(16.dp))
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .background(SunGreenSoft, RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                initial,
                color = SunGreen,
                fontSize = 18.sp,
                fontWeight = FontWeight.Black
            )
        }

        Spacer(modifier = Modifier.width(14.dp))

        Column {
            Text(
                title,
                color = TextPrimary,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                subtitle,
                color = TextSecondary,
                fontSize = 12.sp,
                lineHeight = 17.sp
            )
        }
    }
}
