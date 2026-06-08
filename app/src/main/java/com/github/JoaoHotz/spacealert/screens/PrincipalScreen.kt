package com.github.JoaoHotz.spacealert.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.github.JoaoHotz.spacealert.ui.theme.*

@Composable
fun TelaPrincipal(modifier: Modifier = Modifier, navController: NavController) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(SpaceNavy, SpaceDeepBlue, SpaceMidBlue)
                )
            )
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(modifier = Modifier.height(32.dp))

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "🛰️", fontSize = 64.sp)
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "SpaceAlert",
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold,
                    color = SpaceAccent,
                    letterSpacing = 2.sp
                )
                Text(
                    text = "MONITOR DE DESASTRES",
                    fontSize = 12.sp,
                    color = SpaceGray,
                    letterSpacing = 4.sp
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Monitoramento de desastres naturais\ncom dados de satélites espaciais.\nConectando tecnologia espacial\nà proteção humana na Terra.",
                    fontSize = 14.sp,
                    color = SpaceGray,
                    textAlign = TextAlign.Center,
                    lineHeight = 22.sp
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                listOf(
                    Triple("🌍", "5", "Alertas"),
                    Triple("🛰️", "4", "Satélites"),
                    Triple("⚠️", "1", "Críticos")
                ).forEach { (icone, valor, label) ->
                    Card(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = SpaceCardBg)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp).fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(icone, fontSize = 22.sp)
                            Text(valor, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = SpaceAccent)
                            Text(label, fontSize = 10.sp, color = SpaceGray)
                        }
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(
                    onClick = { navController.navigate("listaAlertas") },
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SpaceAccent),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "Ver Alertas de Desastres",
                        color = SpaceNavy,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                }
                OutlinedButton(
                    onClick = { navController.navigate("sobre") },
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = SpaceAccent),
                    border = androidx.compose.foundation.BorderStroke(1.dp, SpaceAccent)
                ) {
                    Text(
                        text = "Sobre o Projeto",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 15.sp
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Dados: NASA · ESA · INPE · NOAA",
                    fontSize = 10.sp,
                    color = SpaceGray.copy(alpha = 0.6f),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}