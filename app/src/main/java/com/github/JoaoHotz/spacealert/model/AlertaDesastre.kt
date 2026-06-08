package com.github.JoaoHotz.spacealert.model

data class AlertaDesastre(
    val id: Int,
    val titulo: String,
    val tipo: String,
    val gravidade: String,
    val regiao: String,
    val pais: String,
    val detectadoOnde: String,
    val fonteSatelite: String,
    val descricao: String,
    val areaAfetada: String,
    val recomendacoes: List<String>
)