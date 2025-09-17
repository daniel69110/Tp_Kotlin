package org.example

import org.example.Enum.Genre
import org.example.Model.Livre
import org.example.Model.Magazine
import org.example.model.Document

fun main() {
    val livre1 = Livre("The Witcher", 1993, "Andrzej Sapkowski", 320, Genre.FANTASTIQUE)
    val livre2 = Livre("Harry Potter", "J.K. Rowling", Genre.ROMAN) // constructeur secondaire
    val livre3 = Livre("Dune", 1965, "Frank Herbert", 412, Genre.SCIENCE_FICTION)


    val magazine1 = Magazine("Canard PC", 2023, 420)
    val magazine2 = Magazine("Science & Vie", 2023, 120)
    val magazine3 = Magazine("National Geographic", 2023, 75)


    println("Livres créés :")
    println(livre1.titre)
    println(livre2.titre)
    println(livre3.titre)

    println("Magazines créés :")
    println(magazine1.titre)
    println(magazine2.titre)
    println(magazine3.titre)

    val documents: MutableList<Document> = mutableListOf(
        livre1, livre2, livre3,
        magazine1, magazine2, magazine3
    )

    println("les documents:")
    documents.forEach { it.afficherInfos() }
}