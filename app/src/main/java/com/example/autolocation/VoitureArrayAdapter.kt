package com.example.autolocation

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView

class VoitureArrayAdapter (
    private val context: Context,
    private val resource: Int,
    private val voitures: ArrayList<Voiture>
) : ArrayAdapter<Voiture>(context, resource, voitures) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(resource, parent, false)

        val voiture = voitures[position]

        val img = view.findViewById<ImageView>(R.id.img)
        val lblName = view.findViewById<TextView>(R.id.lblName)

        lblName.text = voiture.nom
        img.setImageResource(voiture.image)

        return view
    }
}