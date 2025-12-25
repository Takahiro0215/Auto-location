package com.example.autolocation

import android.content.Intent
import android.os.Bundle
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ClientListeReservation : ClientNav() {

    private lateinit var listView: ListView
    private lateinit var gateWay: LocationDBGateWay
    private lateinit var reservationList: ArrayList<ReservationVoiture>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_client_liste_reservation)

        listView = findViewById(R.id.lstReservation)
        val clientId = intent.getIntExtra("clientId", -1) //si le client n'est pas trouvé, retourne -1

        gateWay = LocationDBGateWay(this)
        gateWay.openDB()

        reservationList = gateWay.getReservationsByClient(clientId)

        val adapter = ReservationArrayAdapter(this, R.layout.reservation_layout, reservationList)
        listView.adapter = adapter

        listView.setOnItemLongClickListener { _, _, index, _ ->
            val item = reservationList[index]
            val intent = Intent(this, ReservationDetail::class.java)
            intent.putExtra("reservation", item)
            startActivity(intent)
            true
        }
    }
}