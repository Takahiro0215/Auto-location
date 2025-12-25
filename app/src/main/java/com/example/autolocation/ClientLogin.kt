package com.example.autolocation

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ClientLogin : AppCompatActivity() {

    private lateinit var etTelephone: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var btnNewClient: Button

    private lateinit var gateWay: LocationDBGateWay

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_client_login)

        etTelephone = findViewById(R.id.etTelephone)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        btnNewClient = findViewById(R.id.btnNewClient)

        gateWay = LocationDBGateWay(this)
        gateWay.openDB()

        btnLogin.setOnClickListener {
            val telephone = etTelephone.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (telephone.isBlank() || password.isBlank()) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val client = gateWay.getClientByPhone(telephone)
            if (client == null) {
                Toast.makeText(this, "Téléphone non enregistré", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (client.password != password) {
                Toast.makeText(this, "Mot de passe incorrect", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Toast.makeText(this, "Connexion réussie", Toast.LENGTH_SHORT).show()

            val intent = Intent(this, ClientMainMenu::class.java)
            intent.putExtra("clientId", client.id)
            intent.putExtra("client", client)
            startActivity(intent)
            finish()
        }

        btnNewClient.setOnClickListener {
            val intent = Intent(this, ClientRegister::class.java)
            startActivity(intent)
        }
    }
}