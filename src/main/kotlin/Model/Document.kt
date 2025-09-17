package org.example.model

abstract class Document(
    val titre: String,
    val anneePublication: Int
) {

    abstract fun afficherInfos()
}
