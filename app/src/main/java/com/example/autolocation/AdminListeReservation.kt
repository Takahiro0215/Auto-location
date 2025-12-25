package com.example.autolocation

import android.os.Bundle
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.util.Log

class AdminListeReservation : AdminNav() {

    private lateinit var listView: ListView
    private lateinit var gateWay: LocationDBGateWay

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_admin_liste_reservation)

        listView = findViewById(R.id.lstReservation)

        gateWay = LocationDBGateWay(this)
        gateWay.openDB()

        val reservationList = gateWay.getAllReservations()

        val adapter = ReservationArrayAdapterAdmin(this, R.layout.reservation_admin_layout, reservationList)
        listView.adapter = adapter
    }
}