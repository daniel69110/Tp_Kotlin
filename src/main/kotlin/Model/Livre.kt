package org.example.Model

import org.example.Enum.Genre
import org.example.Exception.DocumentDejaEmprunteException
import org.example.Exception.DocumentNonEmprunteException
import org.example.Interface.Consultable
import org.example.Interface.Empruntable
import org.example.model.Document

class Livre(
    titre: String,
    anneePublication: Int,
    val auteur: String,
    val nbPages: Int,
    val genre: Genre
) : Document(titre, anneePublication), Empruntable, Consultable {

    override var estEmprunte: Boolean = false

    constructor(titre: String, auteur: String, genre: Genre)
            : this(titre, 0, auteur, 100, genre)

    override fun emprunter() {
        if (!estEmprunte) {
            estEmprunte = true
            println("Le livre '$titre' a été emprunté.")
        } else {
            throw DocumentDejaEmprunteException("Erreur : Le livre '$titre' est déjà emprunté.")
        }
    }

    override fun rendre() {
        if (estEmprunte) {
            estEmprunte = false
            println("Le livre '$titre' a été rendu.")
        } else {
            throw DocumentNonEmprunteException("Erreur : Le livre '$titre' n'était pas emprunté.")
        }
    }

    override fun afficherInfos() {
        println("Livre: $titre, Auteur: $auteur, Pages: $nbPages, Année: $anneePublication, Genre: $genre")
    }

    override fun consulter() {
        println("Vous consultez le livre '$titre'.")
    }
}