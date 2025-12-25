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

class AdminAjouterVoiture : AdminNav() {

    private lateinit var etNom: EditText
    private lateinit var etAnnee: EditText
    private lateinit var etCouleur: EditText
    private lateinit var etImmatriculation: EditText
    private lateinit var etImage: EditText
    private lateinit var btnRegister: Button
    private lateinit var gateWay: LocationDBGateWay

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_admin_ajouter_voiture)

        etNom = findViewById(R.id.etNom)
        etAnnee = findViewById(R.id.etAnnee)
        etCouleur = findViewById(R.id.etCouleur)
        etImmatriculation = findViewById(R.id.etImmatriculation)
        etImage = findViewById(R.id.etImage)
        btnRegister = findViewById(R.id.btnRegister)

        gateWay = LocationDBGateWay(this)
        gateWay.openDB()

        btnRegister.setOnClickListener {
            val nom = etNom.text.toString().trim()
            val annee = etAnnee.text.toString().toIntOrNull() //convertir en Int. Si ne peut pas convertir en int, ça sera null.
            val couleur = etCouleur.text.toString().trim()
            val immatriculation = etImmatriculation.text.toString().trim()
            val imageName = etImage.text.toString().trim()


            if (nom.isBlank() || annee == null || couleur.isBlank() || immatriculation.isBlank() || imageName.isBlank()) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            //si le nom d'image n'est pas trouvé, imageResId sera 0.
            val imageResId = resources.getIdentifier(imageName, "drawable", packageName)
            if (imageResId == 0) {
                Toast.makeText(this, "Image introuvable", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            gateWay.addVoiture(nom, annee, couleur, immatriculation, imageResId)
            Toast.makeText(this, "Voiture enregistrée", Toast.LENGTH_SHORT).show()

            val intent = Intent(this, AdminMainMenu::class.java)
            startActivity(intent)

            finish()
        }
    }

    override fun onDestroy() {
        gateWay.closeDB()
        super.onDestroy()
    }
}