package com.github.JoaoHotz.spacealert.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.github.JoaoHotz.spacealert.data.AlertRepository
import com.github.JoaoHotz.spacealert.ui.theme.*

@Composable
fun TelaListaAlertas(modifier: Modifier = Modifier, navController: NavController) {

    var filtroSelecionado by remember { mutableStateOf("Todos") }
    val filtros = listOf("Todos", "CRÍTICO", "ALTO", "MÉDIO")

    val alertasFiltrados = if (filtroSelecionado == "Todos") {
        AlertRepository.alertas
    } else {
        AlertRepository.alertas.filter { it.gravidade == filtroSelecionado }
    }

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
                    text = "Alertas Ativos",
                    color = SpaceWhite,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            filtros.forEach { filtro ->
                FilterChip(
                    selected = filtroSelecionado == filtro,
                    onClick = { filtroSelecionado = filtro },
                    label = { Text(filtro, fontSize = 12.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = SpaceAccent,
                        selectedLabelColor = SpaceNavy,
                        containerColor = SpaceCardBg,
                        labelColor = SpaceGray
                    )
                )
            }
        }

        Text(
            text = "${alertasFiltrados.size} alerta(s) encontrado(s)",
            fontSize = 12.sp,
            color = SpaceGray,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(alertasFiltrados) { alerta ->
                val corGravidade = when (alerta.gravidade) {
                    "CRÍTICO" -> GravidadeCritico
                    "ALTO"    -> GravidadeAlto
                    "MÉDIO"   -> GravidadeMedio
                    else      -> GravidadeBaixo
                }
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { navController.navigate("detalheAlerta/${alerta.id}") },
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = SpaceCardBg)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(alerta.tipo, fontSize = 13.sp, color = SpaceGray)
                            Text(
                                text = " ${alerta.gravidade}",
                                fontSize = 11.sp,
                                color = corGravidade,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(alerta.titulo, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = SpaceWhite)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(" ${alerta.regiao}, ${alerta.pais}", fontSize = 13.sp, color = SpaceGray)
                        Spacer(modifier = Modifier.height(8.dp))
                        HorizontalDivider(color = SpaceMidBlue, thickness = 0.5.dp)
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(" ${alerta.fonteSatelite}", fontSize = 11.sp, color = SpaceAccent)
                            Text(alerta.detectadoOnde, fontSize = 11.sp, color = SpaceGray)
                        }
                    }
                }
            }
        }
    }
}