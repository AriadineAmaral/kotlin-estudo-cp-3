package br.com.fiap.doceria.repository

import br.com.fiap.doceria.models.DocePublisher
import br.com.fiap.doceria.R

val Bolo = DocePublisher(nome = "Bolos", R.drawable.cake)
val Cookie = DocePublisher(nome = "Cookies", R.drawable.cookie)
val Brownie = DocePublisher(nome = "Brownies", R.drawable.brownie)
val Docinho = DocePublisher(nome = "Docinhos", R.drawable.brigadeiro)

fun getAllDocesPublishers(): List<DocePublisher> {
    return listOf(
        Bolo,
        Cookie,
        Brownie,
        Docinho

    )
}