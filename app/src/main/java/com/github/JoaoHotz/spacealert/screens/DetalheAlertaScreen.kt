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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.github.JoaoHotz.spacealert.data.AlertRepository
import com.github.JoaoHotz.spacealert.ui.theme.*

@Composable
fun TelaDetalheAlerta(
    modifier: Modifier = Modifier,
    navController: NavController,
    alertaId: Int
) {
    val alerta = AlertRepository.buscarPorId(alertaId) ?: return

    val corGravidade = when (alerta.gravidade) {
        "CRÍTICO" -> GravidadeCritico
        "ALTO"    -> GravidadeAlto
        "MÉDIO"   -> GravidadeMedio
        else      -> GravidadeBaixo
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
                    text = "Detalhes do Alerta",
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
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(alerta.tipo, fontSize = 28.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(alerta.titulo, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = SpaceWhite)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("${alerta.gravidade}", fontSize = 13.sp, color = corGravidade, fontWeight = FontWeight.Bold)
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = SpaceCardBg)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Localização", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = SpaceAccent)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Região: ${alerta.regiao}", fontSize = 13.sp, color = SpaceGray)
                    Text("País: ${alerta.pais}", fontSize = 13.sp, color = SpaceGray)
                    Text("Detectado em: ${alerta.detectadoOnde}", fontSize = 13.sp, color = SpaceGray)
                    Text("Satélite: ${alerta.fonteSatelite}", fontSize = 13.sp, color = SpaceGray)
                    Text("Área afetada: ${alerta.areaAfetada}", fontSize = 13.sp, color = SpaceGray)
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = SpaceCardBg)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Descrição", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = SpaceAccent)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(alerta.descricao, fontSize = 14.sp, color = SpaceGray, lineHeight = 22.sp)
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = SpaceCardBg)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Recomendações", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = SpaceAccent)
                    Spacer(modifier = Modifier.height(8.dp))
                    alerta.recomendacoes.forEachIndexed { index, rec ->
                        Text(
                            text = "${index + 1}. $rec",
                            fontSize = 14.sp,
                            color = SpaceGray,
                            lineHeight = 22.sp,
                            modifier = Modifier.padding(vertical = 2.dp)
                        )
                    }
                }
            }
        }
    }
}