package com.example.autolocation

import android.app.DatePickerDialog
import android.icu.util.Calendar
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.datepicker.MaterialDatePicker
import com.google.android.material.datepicker.CalendarConstraints
import com.google.android.material.datepicker.DateValidatorPointForward


class ClientVoitureDetail : ClientNav() {

    private lateinit var ivImage: ImageView
    private lateinit var tvNom: TextView
    private lateinit var tvAnnee: TextView
    private lateinit var tvCouleur: TextView
    private lateinit var tvImmatriculation: TextView

    private lateinit var etDateDebut: EditText
    private lateinit var etDateFin: EditText
    private lateinit var tvError: TextView
    private lateinit var btnReserver: Button

    private lateinit var gateWay: LocationDBGateWay
    private lateinit var voiture: Voiture
    private lateinit var reservedDays: ArrayList<Long>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_client_voiture_detail)

        ivImage = findViewById(R.id.ivImage)
        tvNom = findViewById(R.id.tvNom)
        tvAnnee = findViewById(R.id.tvAnnee)
        tvCouleur = findViewById(R.id.tvCouleur)
        tvImmatriculation = findViewById(R.id.tvImmatriculation)
        etDateDebut = findViewById(R.id.etDateDebut)
        etDateFin = findViewById(R.id.etDateFin)
        tvError = findViewById(R.id.tvError)
        btnReserver = findViewById(R.id.btnReserver)

        gateWay = LocationDBGateWay(this)
        gateWay.openDB()

        voiture = intent.getSerializableExtra("voiture") as Voiture
        reservedDays = gateWay.getAllReservedDays(voiture.id) //recuperer toutes les dates des reservation
        updateUI() //remplir les infos dans les chmaps

        //ouvrir datePicker
        etDateDebut.setOnClickListener { showMaterialDatePicker(etDateDebut) }
        etDateFin.setOnClickListener { showMaterialDatePicker(etDateFin) }

        //verifier si la voiture est dispo ou non
        etDateDebut.setOnFocusChangeListener { _, _ -> checkAvailability() }
        etDateFin.setOnFocusChangeListener { _, _ -> checkAvailability() }

        btnReserver.setOnClickListener {
            val debut = etDateDebut.text.toString()
            val fin = etDateFin.text.toString()

            if (debut.isBlank() || fin.isBlank()) {
                Toast.makeText(this, "Veuillez sélectionner les dates", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!gateWay.isCarAvailable(voiture.id, debut, fin)) {
                Toast.makeText(this, "La voiture n'est pas disponible", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            gateWay.addReservation(idClient = clientId, idVoiture = voiture.id, dateDebut = debut, dateFin = fin, statut = "confirmée")

            Toast.makeText(this, "Réservation réussie", Toast.LENGTH_LONG).show()
            finish()
        }
    }

    private fun updateUI() {
        ivImage.setImageResource(voiture.image)
        tvNom.text = voiture.nom
        tvAnnee.text = "Année : ${voiture.annee}"
        tvCouleur.text = "Couleur : ${voiture.couleur}"
        tvImmatriculation.text = "Immatriculation : ${voiture.immatriculation}"
    }

    private fun showMaterialDatePicker(target: EditText) {

        //invalidé les dates qui sont dèjà reservée
        val constraints = CalendarConstraints.Builder()
            .setValidator(CustomDateValidator(reservedDays))
            .build()

        //créer datePicker
        val datePicker =
            MaterialDatePicker.Builder.datePicker()
                .setTitleText("Choisissez une date")
                .setCalendarConstraints(constraints)
                .build()

        datePicker.addOnPositiveButtonClickListener { selection ->

            //si les dates sont déjà reservée
            if(reservedDays.contains(selection)) {
                Toast.makeText(this, "Cette date est déjà réservée", Toast.LENGTH_SHORT).show()
                return@addOnPositiveButtonClickListener
            }

            //creer un calenderier de utc
            val utcCal = java.util.Calendar.getInstance(java.util.TimeZone.getTimeZone("UTC"))
            utcCal.timeInMillis = selection

            //recuper année, mois et jour (le mois commence 0:janvier)
            val y = utcCal.get(java.util.Calendar.YEAR)
            val m = utcCal.get(java.util.Calendar.MONTH) + 1
            val d = utcCal.get(java.util.Calendar.DAY_OF_MONTH)

            //convertir date en comme 2000-01-01
            val picked = "%04d-%02d-%02d".format(y, m, d)
            target.setText(picked)

            checkAvailability()
        }

        datePicker.show(supportFragmentManager, "DATE_PICKER")
    }


    private fun checkAvailability() {
        val debut = etDateDebut.text.toString()
        val fin = etDateFin.text.toString()

        if (debut.isBlank() || fin.isBlank()) return

        val available = gateWay.isCarAvailable(voiture.id, debut, fin)

        if (!available) {
            tvError.text = "Cette voiture n'est pas disponible aux dates sélectionnées"
            btnReserver.isEnabled = false
        } else {
            tvError.text = ""
            btnReserver.isEnabled = true
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        gateWay.closeDB()
    }
}