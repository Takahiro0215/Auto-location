package com.example.autolocation

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ClientMainMenu : ClientNav() {

    private  lateinit var btnProfil: Button
    private lateinit var btnListeVoiture: Button
    private lateinit var btnListeReservation: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_client_main_menu)

        btnProfil = findViewById(R.id.btnProfil)
        btnListeVoiture = findViewById(R.id.btnListeVoiture)
        btnListeReservation = findViewById(R.id.btnListeReservation)

        clientId = intent.getIntExtra("clientId", -1)

        btnProfil.setOnClickListener {
            val intent = Intent(this, ClientMonProfil::class.java)
            intent.putExtra("clientId", clientId)
            startActivity(intent)
        }

        btnListeVoiture.setOnClickListener {
            val intent = Intent(this, ClientListeVoiture::class.java)
            intent.putExtra("clientId", clientId)
            startActivity(intent)
        }

        btnListeReservation.setOnClickListener {
            val intent = Intent(this, ClientListeReservation::class.java)
            intent.putExtra("clientId", clientId)
            startActivity(intent)
        }

    }
}