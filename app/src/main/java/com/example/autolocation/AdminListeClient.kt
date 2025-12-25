package com.example.autolocation

import android.content.Intent
import android.os.Bundle
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AdminListeClient : AdminNav() {

    private lateinit var listView: ListView
    private lateinit var clientArrayList: ArrayList<Client>
    private lateinit var gateWay: LocationDBGateWay

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_admin_liste_client)

        listView = findViewById(R.id.lstClient)

        gateWay = LocationDBGateWay(this)
        gateWay.openDB()
        clientArrayList = gateWay.getAllClients() //recuperer tous les clients

        val adapter = ClientArrayAdapter(this, R.layout.mon_layout, clientArrayList)
        listView.adapter = adapter

        listView.setOnItemLongClickListener { _, _, index, _ ->
            val client = clientArrayList[index]
            val intent = Intent(this, ClientDetail::class.java)
            intent.putExtra("client", client) //envoyer les infos de client
            startActivity(intent)
            true
        }
    }
}