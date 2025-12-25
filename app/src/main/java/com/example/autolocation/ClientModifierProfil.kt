package com.example.autolocation

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ClientModifierProfil : ClientNav() {

    private lateinit var imgClient: ImageView
    private lateinit var etNom: EditText
    private lateinit var etPrenom: EditText
    private lateinit var etDateNaissance: EditText
    private lateinit var etTelephone: EditText
    private lateinit var etAdresse: EditText
    private lateinit var etNumeroPermis: EditText
    private lateinit var etImage: EditText
    private lateinit var btnEnregistrer: Button

    private lateinit var gateWay: LocationDBGateWay
    private lateinit var client: Client

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_client_modifier_profil)

        imgClient = findViewById(R.id.imgClient)
        etNom = findViewById(R.id.etNom)
        etPrenom = findViewById(R.id.etPrenom)
        etDateNaissance = findViewById(R.id.etDateNaissance)
        etTelephone = findViewById(R.id.etTelephone)
        etAdresse = findViewById(R.id.etAdresse)
        etNumeroPermis = findViewById(R.id.etNumeroPermis)
        etImage = findViewById(R.id.etImage)
        btnEnregistrer = findViewById(R.id.btnEnregistrer)

        gateWay = LocationDBGateWay(this)
        gateWay.openDB()

        val clientId = intent.getIntExtra("clientId", -1)
        client = gateWay.getClient(clientId)

        loadClientInfo() //remplir les info dans les champs

        btnEnregistrer.setOnClickListener {
            saveChanges()
        }
    }

    private fun loadClientInfo() {
        imgClient.setImageResource(client.image)
        etNom.setText(client.nom)
        etPrenom.setText(client.prenom)
        etDateNaissance.setText(client.dateNaissance)
        etTelephone.setText(client.telephone)
        etAdresse.setText(client.adresse)
        etNumeroPermis.setText(client.numeroPermis)

        val imageName = resources.getResourceEntryName(client.image)
        etImage.setText(imageName)
    }

    private fun saveChanges() {
        val nom = etNom.text.toString().trim()
        val prenom = etPrenom.text.toString().trim()
        val dateN = etDateNaissance.text.toString().trim()
        val telephone = etTelephone.text.toString().trim()
        val adresse = etAdresse.text.toString().trim()
        val permis = etNumeroPermis.text.toString().trim()
        val imageName = etImage.text.toString().trim()
        val imageResId = resources.getIdentifier(imageName, "drawable", packageName)

        if (imageResId == 0) { //si image n'est pas trouvé
            Toast.makeText(this, "Image introuvable", Toast.LENGTH_SHORT).show()
            return
        }

        gateWay.updateClient(
            client.id, nom, prenom, dateN, telephone, adresse, permis, imageResId
        )

        Toast.makeText(this, "Profil mis à jour", Toast.LENGTH_SHORT).show()

        val intent = Intent(this, ClientMainMenu::class.java)
        intent.putExtra("clientId", client.id)
        startActivity(intent)
        finish()
    }

    override fun onDestroy() {
        gateWay.closeDB()
        super.onDestroy()
    }

}