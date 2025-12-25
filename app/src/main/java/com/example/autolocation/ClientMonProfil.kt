package com.example.autolocation

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ClientMonProfil : ClientNav() {

    private lateinit var imgClient: ImageView
    private lateinit var tvClientName: TextView
    private lateinit var tvClientPhone: TextView
    private lateinit var tvClientAdresse: TextView
    private lateinit var tvClientDateNaissance: TextView
    private lateinit var tvClientNumeroPermis: TextView
    private lateinit var btnModifier: Button

    private lateinit var gateWay: LocationDBGateWay
    private lateinit var client: Client

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_client_mon_profil)

        imgClient = findViewById(R.id.imgClient)
        tvClientName = findViewById(R.id.tvClientName)
        tvClientPhone = findViewById(R.id.tvClientPhone)
        tvClientAdresse = findViewById(R.id.tvClientAdresse)
        tvClientDateNaissance = findViewById(R.id.tvClientDateNaissance)
        tvClientNumeroPermis = findViewById(R.id.tvClientNumeroPermis)
        btnModifier = findViewById<Button>(R.id.btnModifierProfil)

        gateWay = LocationDBGateWay(this)
        gateWay.openDB()

        val clientId = intent.getIntExtra("clientId", -1)
        client = gateWay.getClient(clientId)

        imgClient.setImageResource(client.image)
        tvClientName.text = "Nom: ${client.nom} ${client.prenom}"
        tvClientPhone.text = "Téléphone: ${client.telephone}"
        tvClientAdresse.text = "Adresse: ${client.adresse}"
        tvClientDateNaissance.text = "Date de naissance: ${client.dateNaissance}"
        tvClientNumeroPermis.text = "Numéro de permis: ${client.numeroPermis}"

        btnModifier.setOnClickListener {
            val intent = Intent(this, ClientModifierProfil::class.java)
            intent.putExtra("clientId", clientId)
            startActivity(intent)
        }
    }
}