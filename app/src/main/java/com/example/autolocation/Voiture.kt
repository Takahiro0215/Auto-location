package com.example.autolocation
import java.io.Serializable

class Voiture (
    var id: Int,
    var nom: String,
    var annee: Int,
    var couleur: String,
    var immatriculation: String,
    var image: Int
) : Serializable