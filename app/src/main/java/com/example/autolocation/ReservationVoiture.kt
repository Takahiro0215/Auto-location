package com.example.autolocation

import android.R
import java.io.Serializable

class ReservationVoiture (
    val reservationId: Int,
    val voitureId: Int,
    val voitureNom: String,
    val voitureImage: Int,
    val dateDebut: String,
    val dateFin: String,
    val statut: String,
    val nomClient: String
) : Serializable