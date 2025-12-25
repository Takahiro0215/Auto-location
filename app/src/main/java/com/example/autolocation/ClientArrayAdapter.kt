package com.example.autolocation

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView

class ClientArrayAdapter (
    private val context: Context,
    private val resource: Int,
    private val clients: ArrayList<Client>
) : ArrayAdapter<Client>(context, resource, clients) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(resource, parent, false)

        val client = clients[position]

        val imgClient = view.findViewById<ImageView>(R.id.img)
        val tvClientName = view.findViewById<TextView>(R.id.lblName)

        imgClient.setImageResource(client.image)
        tvClientName.text = "${client.nom} ${client.prenom}"

        return view

        return super.getView(position, convertView, parent)
    }
}