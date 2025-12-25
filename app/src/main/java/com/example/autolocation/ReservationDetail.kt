package com.example.autolocation

import android.media.Image
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.time.TestTimeSource

class ReservationDetail : ClientNav() {

    private lateinit var imgVoiture: ImageView
    private lateinit var tvNomVoiture: TextView
    private lateinit var tvDates: TextView
    private lateinit var tvStatut: TextView
    private lateinit var btnPayer: Button
    private lateinit var btnCancel: Button

    private lateinit var gateWay: LocationDBGateWay
    private lateinit var reservation: ReservationVoiture

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_reservation_detail)

        imgVoiture = findViewById(R.id.imgVoiture)
        tvNomVoiture = findViewById(R.id.tvNomVoiture)
        tvDates = findViewById(R.id.tvDates)
        tvStatut = findViewById(R.id.tvStatut)
        btnPayer = findViewById(R.id.btnPayer)
        btnCancel = findViewById(R.id.btnCancel)

        gateWay = LocationDBGateWay(this)
        gateWay.openDB()

        reservation = intent.getSerializableExtra("reservation") as ReservationVoiture

        updateUI()

        btnPayer.setOnClickListener {
            Toast.makeText(this, "Paiement effectué avec succés", Toast.LENGTH_LONG).show()
            finish()
        }

        btnCancel.setOnClickListener {
            gateWay.cancelReservation(reservation.reservationId)
            Toast.makeText(this, "Réservation annulée", Toast.LENGTH_LONG).show()
            finish()
        }
    }

    private fun updateUI() {
        imgVoiture.setImageResource(reservation.voitureImage)
        tvNomVoiture.text = reservation.voitureNom
        tvDates.text = "Du ${reservation.dateDebut} au ${reservation.dateFin}"
        tvStatut.text = "Statut : ${reservation.statut}"
    }

    override fun onDestroy() {
        super.onDestroy()
        gateWay.closeDB()
    }
}