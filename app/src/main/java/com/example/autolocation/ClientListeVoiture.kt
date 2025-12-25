package com.example.autolocation

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ClientListeVoiture : ClientNav() {

    private lateinit var listView: ListView
    private lateinit var voitureArrayList: ArrayList<Voiture>
    private lateinit var gateWay: LocationDBGateWay

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_client_liste_voiture)

        listView = findViewById(R.id.lstVoiture)

        val clientId = intent.getIntExtra("clientId", -1)

        gateWay = LocationDBGateWay(this)
        gateWay.openDB()

        voitureArrayList = gateWay.getAllVoitures()

        val adapter = VoitureArrayAdapter(this, R.layout.mon_layout, voitureArrayList)
        listView.adapter = adapter

        listView.setOnItemLongClickListener { _, _, index, _ ->
            val voiture = voitureArrayList[index]
            val intent = Intent(this, ClientVoitureDetail::class.java)
            intent.putExtra("voiture", voiture)
            intent.putExtra("clientId", clientId)
            startActivity(intent)
            true
        }
    }
}