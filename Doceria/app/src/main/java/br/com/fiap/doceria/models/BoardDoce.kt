package br.com.fiap.doceria.models

data class BoardDoce(
    val nome: String,
    val docesPublisher: List<DocePublisher>,
    val img: Int
)
