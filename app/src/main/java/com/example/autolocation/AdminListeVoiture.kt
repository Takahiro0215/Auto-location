package com.example.autolocation

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AdminListeVoiture : AdminNav() {

    private lateinit var listView: ListView
    private lateinit var btnAjouterVoiture: Button
    private lateinit var voitureArrayList: ArrayList<Voiture>
    private lateinit var gateWay: LocationDBGateWay

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_admin_liste_voiture)

        listView = findViewById(R.id.lstVoiture)
        btnAjouterVoiture = findViewById(R.id.btnAjouterVoiture)

        gateWay = LocationDBGateWay(this)
        gateWay.openDB()
        voitureArrayList = gateWay.getAllVoitures() //recuperer toutes les voitures

        val adapter = VoitureArrayAdapter(this, R.layout.mon_layout, voitureArrayList)
        listView.adapter = adapter

        listView.setOnItemLongClickListener { _, _, index, _ ->
            val voiture = voitureArrayList[index]
            val intent = Intent(this, VoitureDetail::class.java)
            intent.putExtra("voiture", voiture) //envoyer les infos de voiture
            startActivity(intent)
            true
        }

        btnAjouterVoiture.setOnClickListener {
            val intent = Intent(this, AdminAjouterVoiture::class.java)
            startActivity(intent)
        }
    }
}