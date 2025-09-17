package org.example.Model

import org.example.Interface.Consultable
import org.example.model.Document

class Magazine(
    titre: String,
    anneePublication: Int,
    val numero: Int
) : Document(titre, anneePublication), Consultable {

    override fun afficherInfos() {
        println("Magazine: $titre, Numéro: $numero, Année: $anneePublication")
    }

    override fun consulter() {
        println("Vous consultez le magazine '$titre' (n°$numero).")
    }
}