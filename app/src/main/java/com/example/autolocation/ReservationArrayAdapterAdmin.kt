package com.example.autolocation

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView

class ReservationArrayAdapterAdmin(
    context: Context,
    private val layoutResId: Int,
    private val list: ArrayList<ReservationVoiture>
) : ArrayAdapter<ReservationVoiture>(context, layoutResId, list) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(layoutResId, parent, false)

        val img = view.findViewById<ImageView>(R.id.imgVoiture)
        val tvNom = view.findViewById<TextView>(R.id.tvNomVoiture)
        val tvClient = view.findViewById<TextView>(R.id.tvNomClient)
        val tvDates = view.findViewById<TextView>(R.id.tvDates)
        val tvStatut = view.findViewById<TextView>(R.id.tvStatut)

        val item = list[position]

        img.setImageResource(item.voitureImage)
        tvNom.text = item.voitureNom
        tvClient.text = item.nomClient
        tvDates.text = "Du ${item.dateDebut} au ${item.dateFin}"
        tvStatut.text = "Statut : ${item.statut}"

        return view
    }
}