package com.example.autolocation

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class VoitureDetail : AdminNav() {

    private lateinit var tvNom: TextView
    private lateinit var tvAnnee: TextView
    private lateinit var tvCouleur: TextView
    private lateinit var tvImmatriculation: TextView
    private lateinit var ivImage: ImageView
    private lateinit var btnModifier: Button
    private lateinit var btnSupprimer: Button

    private lateinit var gateWay: LocationDBGateWay
    private lateinit var voiture: Voiture

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_voiture_detail)

        tvNom = findViewById(R.id.tvNom)
        tvAnnee = findViewById(R.id.tvAnnee)
        tvCouleur = findViewById(R.id.tvCouleur)
        tvImmatriculation = findViewById(R.id.tvImmatriculation)
        ivImage = findViewById(R.id.ivImage)
        btnModifier = findViewById(R.id.btnModifier)
        btnSupprimer = findViewById(R.id.btnSupprimer)

        gateWay = LocationDBGateWay(this)
        gateWay.openDB()

        voiture = intent.getSerializableExtra("voiture") as Voiture

        tvNom.text = "Nom: ${voiture.nom}"
        tvAnnee.text = "Année: ${voiture.annee}"
        tvCouleur.text = "Couleur: ${voiture.couleur}"
        tvImmatriculation.text = "Immatriculation: ${voiture.immatriculation}"
        ivImage.setImageResource(voiture.image)

        btnModifier.setOnClickListener {
            val intent = Intent(this, AdminModifierVoiture::class.java)
            intent.putExtra("voiture", voiture)
            startActivity(intent)
            finish()
        }

        btnSupprimer.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Confirmation")
                .setMessage("Voulez-vous vraiment supprimer cette voiture ?")
                .setPositiveButton("Oui") { dialog, _ ->
                    gateWay.deleteVoitureByNom(voiture.nom)
                    Toast.makeText(this, "Voiture supprimée", Toast.LENGTH_SHORT).show()
                    dialog.dismiss()
                    finish()
                }
                .setNegativeButton("Non") { dialog, _ -> dialog.dismiss() }
                .show()
        }
    }
}