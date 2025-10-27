package br.com.fiap.doceria.repository

import br.com.fiap.doceria.R
import br.com.fiap.doceria.models.BoardDoce
import br.com.fiap.doceria.models.DocePublisher


fun getAllBoardDoces(): List<BoardDoce> {
    return listOf(
        BoardDoce("Bolo de chocolate", listOf(Bolo), R.drawable.bolo_chocolate),
        BoardDoce("Bolo de coco", listOf(Bolo), R.drawable.bolo_coco),
        BoardDoce("Bolo de doce de leite", listOf(Bolo), R.drawable.bolo_doce_leite),
        BoardDoce("Cookie de chocolate branco",
            listOf(Cookie), R.drawable.cookie_chocolate_branco),
        BoardDoce("Cookie de chocolate",
            listOf(Cookie), R.drawable.cookie_cholcolate),
        BoardDoce("Cookie de doce leite",
            listOf(Cookie), R.drawable.cookie_doce_leite),
        BoardDoce("Brownie de chocolate",
            listOf(Brownie), R.drawable.brownie_2),
        BoardDoce("Brigadeiro de chocolate",
            listOf(Docinho), R.drawable.brigadeiro_2),
        BoardDoce("Beijinho",
            listOf(Docinho), R.drawable.beijinho),
        BoardDoce("Casadinho",
            listOf(Docinho), R.drawable.casadinho),
        )
}

fun getBoardDoceBy(docePublisher:
                    DocePublisher): List<BoardDoce> {
    return getAllBoardDoces().filter {

        it.docesPublisher.contains(docePublisher)
    }
}

fun getBoardDocesBy(nome: String):
        List<BoardDoce> {
    return getAllBoardDoces().filter {
        it.nome.contains(nome, ignoreCase = true)
    }
}