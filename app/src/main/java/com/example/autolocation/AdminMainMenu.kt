package com.example.autolocation

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AdminMainMenu : AdminNav() {

    private lateinit var btnListeVoiture: Button
    private lateinit var btnListeClient: Button
    private lateinit var btnListeReservation: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_admin_main_menu)

        btnListeVoiture = findViewById(R.id.btnListeVoiture)
        btnListeClient = findViewById(R.id.btnListeClient)
        btnListeReservation = findViewById(R.id.btnListeReservation)

        btnListeVoiture.setOnClickListener {
            val intent = Intent(this, AdminListeVoiture::class.java)
            startActivity(intent)
        }

        btnListeClient.setOnClickListener {
            val intent = Intent(this, AdminListeClient::class.java)
            startActivity(intent)
        }
        btnListeReservation.setOnClickListener {
            val intent = Intent(this, AdminListeReservation::class.java)
            startActivity(intent)
        }

    }
}