package com.github.JoaoHotz.spacealert.data

import com.github.JoaoHotz.spacealert.model.AlertaDesastre

object AlertRepository {

    val alertas = listOf(
        AlertaDesastre(
            id = 1,
            titulo = "Incêndio Florestal Amazônia",
            tipo = "Incêndio ",
            gravidade = "CRÍTICO",
            regiao = "Amazônia",
            pais = "Brasil",
            detectadoOnde = "26/05/2026 - 08:14",
            fonteSatelite = "Sentinel-2 (ESA)",
            descricao = "Foco de incêndio de grande extensão detectado na região norte do Pará. Risco de expansão para comunidades indígenas próximas.",
            areaAfetada = "12.400 km²",
            recomendacoes = listOf(
                "Acionar brigadas de combate imediatamente",
                "Alertar comunidades no raio de 80 km",
                "Monitoramento a cada 2h via satélite"
            )
        ),
        AlertaDesastre(
            id = 2,
            titulo = "Enchente no Vale do Rio Doce",
            tipo = "Enchente ",
            gravidade = "ALTO",
            regiao = "Sudeste",
            pais = "Brasil",
            detectadoOnde = "25/05/2026 - 23:50",
            fonteSatelite = "GOES-16 (NASA)",
            descricao = "Nível do Rio Doce atingiu cota máxima. Chuvas de 180mm em 24h detectadas pelos sensores orbitais.",
            areaAfetada = "3.200 km²",
            recomendacoes = listOf(
                "Evacuar zonas de risco nas margens",
                "Ativar plano de contingência municipal",
                "Monitorar barragens da região"
            )
        ),
        AlertaDesastre(
            id = 3,
            titulo = "Deslizamento - Serra Gaúcha",
            tipo = "Deslizamento ",
            gravidade = "ALTO",
            regiao = "Sul",
            pais = "Brasil",
            detectadoOnde = "26/05/2026 - 03:22",
            fonteSatelite = "CBERS-4A (INPE)",
            descricao = "Movimentação de massa detectada em encostas após período de chuvas intensas.",
            areaAfetada = "420 km²",
            recomendacoes = listOf(
                "Interditar vias de acesso às encostas",
                "Acionar Defesa Civil municipal",
                "Instalar sirenes de alerta"
            )
        ),
        AlertaDesastre(
            id = 4,
            titulo = "Seca Severa - Semiárido",
            tipo = "Seca ",
            gravidade = "MÉDIO",
            regiao = "Nordeste",
            pais = "Brasil",
            detectadoOnde = "24/05/2026 - 12:00",
            fonteSatelite = "Aqua/Terra (NASA)",
            descricao = "Índice NDVI indica queda acentuada na vegetação. Reservatórios abaixo de 20%.",
            areaAfetada = "980.000 km²",
            recomendacoes = listOf(
                "Distribuição emergencial de água",
                "Acionar caminhões-pipa",
                "Declarar emergência hídrica"
            )
        ),
        AlertaDesastre(
            id = 5,
            titulo = "Tempestade Tropical - Litoral Sul",
            tipo = "Tempestade ",
            gravidade = "MÉDIO",
            regiao = "Sul",
            pais = "Brasil",
            detectadoOnde = "26/05/2026 - 06:30",
            fonteSatelite = "GOES-16 (NOAA)",
            descricao = "Sistema de baixa pressão com ventos de 95 km/h se deslocando para o litoral gaúcho.",
            areaAfetada = "Costa litorânea - 1.400 km",
            recomendacoes = listOf(
                "Alertar pescadores e embarcações",
                "Suspender operações portuárias",
                "Preparar equipes de resgate costeiro"
            )
        )
    )

    fun buscarPorId(id: Int) = alertas.find { it.id == id }
}