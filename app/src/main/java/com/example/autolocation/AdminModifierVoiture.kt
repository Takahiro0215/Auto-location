package com.example.autolocation

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AdminModifierVoiture : AdminNav() {

    private lateinit var etNom: EditText
    private lateinit var etAnnee: EditText
    private lateinit var etCouleur: EditText
    private lateinit var etImmatriculation: EditText
    private lateinit var etImage: EditText
    private lateinit var btnEnregistrer: Button
    private lateinit var gateWay: LocationDBGateWay
    private lateinit var voiture: Voiture

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_admin_modifier_voiture)

        etNom = findViewById(R.id.etNom)
        etAnnee = findViewById(R.id.etAnnee)
        etCouleur = findViewById(R.id.etCouleur)
        etImmatriculation = findViewById(R.id.etImmatriculation)
        etImage = findViewById(R.id.etImage)
        btnEnregistrer = findViewById(R.id.btnEnregistrer)

        gateWay = LocationDBGateWay(this)
        gateWay.openDB()

        //recevoir les infos de voiture depuis la page precedente pour utiliser(voiture.nom etc...)
        voiture = intent.getSerializableExtra("voiture") as Voiture

        //mettre les infor dans EditText
        etNom.setText(voiture.nom)
        etAnnee.setText(voiture.annee.toString())
        etCouleur.setText(voiture.couleur)
        etImmatriculation.setText(voiture.immatriculation)

        //recuperer voiture.image et convertir en nom
        val imageName = resources.getResourceEntryName(voiture.image)
        etImage.setText(imageName)

        btnEnregistrer.setOnClickListener {
            val nom = etNom.text.toString()
            val annee = etAnnee.text.toString().toIntOrNull()
            val couleur = etCouleur.text.toString()
            val immat = etImmatriculation.text.toString()
            val imageName = etImage.text.toString()
            val imageResId = resources.getIdentifier(imageName, "drawable", packageName) //convertir le nom d'image en int.(le nom introuvable sera 0)

            if (nom.isBlank() || annee == null || couleur.isBlank() || immat.isBlank() || imageName.isBlank()) {
                Toast.makeText(this, "Veuillez remplir tous les champs correctement", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (imageResId == 0) {
                Toast.makeText(this, "Nom de l'image incorrect", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            gateWay.updateVoiture(voiture.nom, nom, annee, couleur, immat, imageResId) //voiture.nom est le nom precedent
            Toast.makeText(this, "Voiture mise à jour", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        gateWay.closeDB()
    }
}