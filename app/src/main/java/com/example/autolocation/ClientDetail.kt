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

class ClientDetail : AdminNav() {

    private lateinit var imgClient: ImageView
    private lateinit var tvClientName: TextView
    private lateinit var tvClientPhone: TextView
    private lateinit var tvClientAdresse: TextView
    private lateinit var tvClientDateNaissance: TextView
    private lateinit var tvClientNumeroPermis: TextView
    private lateinit var btnDeleteClient: Button

    private lateinit var gateWay: LocationDBGateWay
    private lateinit var client: Client

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_client_detail)

        imgClient = findViewById(R.id.imgClient)
        tvClientName = findViewById(R.id.tvClientName)
        tvClientPhone = findViewById(R.id.tvClientPhone)
        tvClientAdresse = findViewById(R.id.tvClientAdresse)
        tvClientDateNaissance = findViewById(R.id.tvClientDateNaissance)
        tvClientNumeroPermis = findViewById(R.id.tvClientNumeroPermis)
        btnDeleteClient = findViewById(R.id.btnDeleteClient)

        gateWay = LocationDBGateWay(this)
        gateWay.openDB()

        //recuperer les infos de client
        client = intent.getSerializableExtra("client") as Client
        //executer si client n'est pas null
        client?.let {
            imgClient.setImageResource(it.image) //it.image = client.image
            tvClientName.text = "Nom: ${it.nom} ${it.prenom}"
            tvClientPhone.text = "Téléphone: ${it.telephone}"
            tvClientAdresse.text = "Adresse: ${it.adresse}"
            tvClientDateNaissance.text = "Date de naissance: ${it.dateNaissance}"
            tvClientNumeroPermis.text = "Numéro de permis: ${it.numeroPermis}"
        }

        btnDeleteClient.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Supprimer ce client ?")
                .setMessage("Cette action est irréversible. Voulez-vous continuer ?")
                .setPositiveButton("Supprimer") { _, _ ->

                    gateWay.deleteClient(client.id)

                    Toast.makeText(this, "Client supprimé", Toast.LENGTH_SHORT).show()

                    val intent = Intent(this, AdminMainMenu::class.java)
                    startActivity(intent)
                    finish()
                }
                .setNegativeButton("Annuler", null)
                .show()
        }
    }
}