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

class ClientRegister : AppCompatActivity() {

    private lateinit var etNom: EditText
    private lateinit var etPrenom: EditText
    private lateinit var etPassword: EditText
    private lateinit var etDateNaissance: EditText
    private lateinit var etNumeroPermis: EditText
    private lateinit var etTelephone: EditText
    private lateinit var etAdresse: EditText
    private lateinit var etImage: EditText
    private lateinit var btnRegister: Button

    private lateinit var gateWay: LocationDBGateWay

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_client_register)

        etNom = findViewById(R.id.etNom)
        etPrenom = findViewById(R.id.etPrenom)
        etPassword = findViewById(R.id.etPassword)
        etDateNaissance = findViewById(R.id.etDateNaissance)
        etNumeroPermis = findViewById(R.id.etNumeroPermis)
        etTelephone = findViewById(R.id.etTelephone)
        etAdresse = findViewById(R.id.etAdresse)
        etImage = findViewById(R.id.etImage)
        btnRegister = findViewById(R.id.btnRegister)

        gateWay = LocationDBGateWay(this)
        gateWay.openDB()

        btnRegister.setOnClickListener {
            val nom = etNom.text.toString().trim()
            val prenom = etPrenom.text.toString().trim()
            val password = etPassword.text.toString().trim()
            val dateNaissance = etDateNaissance.text.toString().trim()
            val numeroPermis = etNumeroPermis.text.toString().trim()
            val telephone = etTelephone.text.toString().trim()
            val adresse = etAdresse.text.toString().trim()
            val imageName = etImage.text.toString().trim()

            if (nom.isBlank() || prenom.isBlank() || password.isBlank() ||
                dateNaissance.isBlank() || numeroPermis.isBlank() ||
                telephone.isBlank() || adresse.isBlank() || imageName.isBlank()
            ) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val imageResId = resources.getIdentifier(imageName, "drawable", packageName)
            if (imageResId == 0) {
                Toast.makeText(this, "Nom de l'image incorrect", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            gateWay.addClient(
                nom = nom,
                prenom = prenom,
                password = password,
                dateNaissance = dateNaissance,
                numeroPermis = numeroPermis,
                telephone = telephone,
                adresse = adresse,
                image = imageResId
            )

            Toast.makeText(this, "Inscription réussie", Toast.LENGTH_SHORT).show()

            val intent = Intent(this, ClientLogin::class.java)
            startActivity(intent)
            finish()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        gateWay.closeDB()
    }
}