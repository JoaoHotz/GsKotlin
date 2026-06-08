package com.github.JoaoHotz.spacealert.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.github.JoaoHotz.spacealert.ui.theme.*

@Composable
fun TelaSobre(modifier: Modifier = Modifier, navController: NavController) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(SpaceNavy)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(SpaceDeepBlue)
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "←",
                    color = SpaceAccent,
                    fontSize = 20.sp,
                    modifier = Modifier
                        .clickable { navController.popBackStack() }
                        .padding(end = 12.dp)
                )
                Text(
                    text = "Sobre o Projeto",
                    color = SpaceWhite,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = SpaceCardBg)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp).fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("🛰️", fontSize = 48.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "SpaceAlert",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = SpaceAccent
                    )
                    Text(
                        text = "Monitor de Desastres",
                        fontSize = 14.sp,
                        color = SpaceGray
                    )
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = SpaceCardBg)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Sobre", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = SpaceAccent)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "O SpaceAlert monitora desastres naturais em tempo real utilizando dados de satélites espaciais, conectando a tecnologia da economia espacial à proteção de comunidades vulneráveis na Terra.",
                        fontSize = 14.sp,
                        color = SpaceGray,
                        lineHeight = 22.sp
                    )
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = SpaceCardBg)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Satélites", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = SpaceAccent)
                    Spacer(modifier = Modifier.height(8.dp))
                    listOf(
                        "NASA — GOES-16, Aqua, Terra",
                        "ESA — Sentinel-2, Sentinel-5P",
                        "INPE — CBERS-4A",
                        "NOAA — GOES-16"
                    ).forEach {
                        Text("• $it", fontSize = 13.sp, color = SpaceGray, modifier = Modifier.padding(vertical = 2.dp))
                    }
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = SpaceCardBg)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("ODS Relacionados", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = SpaceAccent)
                    Spacer(modifier = Modifier.height(8.dp))
                    listOf(
                        "ODS 9 — Indústria, Inovação e Infraestrutura",
                        "ODS 11 — Cidades e Comunidades Sustentáveis",
                        "ODS 13 — Ação Contra a Mudança Climática"
                    ).forEach {
                        Text("• $it", fontSize = 13.sp, color = SpaceGray, modifier = Modifier.padding(vertical = 2.dp))
                    }
                }
            }

            Text(
                text = "FIAP — Global Solution 2026.1\nSpace Connect — Indústria Espacial",
                fontSize = 11.sp,
                color = SpaceGray.copy(alpha = 0.5f),
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}