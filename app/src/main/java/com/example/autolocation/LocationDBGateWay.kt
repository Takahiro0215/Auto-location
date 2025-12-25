package com.example.autolocation

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView

class LocationDBGateWay(context: Context) :
    SQLiteOpenHelper(context, "LocationDB", null, 1) {

    private lateinit var db: SQLiteDatabase

    override fun onCreate(sqLiteDatabase: SQLiteDatabase) {

        //ceer les tables
        val myQuery = "CREATE TABLE IF NOT EXISTS Admin(username TEXT, password TEXT)"
        sqLiteDatabase?.execSQL(myQuery);

        val myQueryV = "CREATE TABLE IF NOT EXISTS Voiture(id INTEGER PRIMARY KEY AUTOINCREMENT, nom TEXT, annee INTEGER, couleur TEXT, immatriculation TEXT, image INTEGER)"
        sqLiteDatabase?.execSQL(myQueryV);

        val myQueryC = "CREATE TABLE IF NOT EXISTS Client(id INTEGER PRIMARY KEY AUTOINCREMENT, nom TEXT, prenom TEXT, password TEXT, dateNaissance TEXT, numeroPermis TEXT, telephone TEXT, adresse TEXT, image INTEGER)"
        sqLiteDatabase?.execSQL(myQueryC)

        val myQueryR = "CREATE TABLE IF NOT EXISTS Reservation(id INTEGER PRIMARY KEY AUTOINCREMENT, idClient INTEGER, idVoiture INTEGER, dateDebut TEXT, dateFin TEXT, statut TEXT)"
        sqLiteDatabase?.execSQL(myQueryR)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        //recreer les tables
        db.execSQL("DROP TABLE IF EXISTS Admin")
        db.execSQL("DROP TABLE IF EXISTS Voiture")
        db.execSQL("DROP TABLE IF EXISTS Client")
        db.execSQL("DROP TABLE IF EXISTS Reservation")
        onCreate(db)
    }

    fun openDB() {
        db = writableDatabase
    }

    fun closeDB() {
        db.close()
    }

    //Admin
    fun addAdmin(username: String, password: String) {
        val cv = ContentValues().apply {
            put("username", username)
            put("password", password)
        }
        db.insert("Admin", null, cv)
    }

    fun getAdminFromUsername(username: String): Admin? {
        val cursor: Cursor = db.rawQuery("SELECT * FROM Admin WHERE username = ?", arrayOf(username))
        if (cursor.moveToFirst()) {
            val admin = Admin(
                username = cursor.getString(cursor.getColumnIndexOrThrow("username")),
                password = cursor.getString(cursor.getColumnIndexOrThrow("password"))
            )
            cursor.close()
            return admin
        }
        cursor.close()
        return null
    }

    //Voiture
    fun addVoiture(nom: String, annee: Int, couleur: String, immatriculation: String, image: Int) {
        val cv = ContentValues().apply {
            put("nom", nom)
            put("annee", annee)
            put("couleur", couleur)
            put("immatriculation", immatriculation)
            put("image", image)
        }
        db.insert("Voiture", null, cv)
    }

    fun getAllVoitures(): ArrayList<Voiture> {
        val list = ArrayList<Voiture>()
        val cursor: Cursor = db.rawQuery("SELECT * FROM Voiture", null)
        if (cursor.moveToFirst()) {
            do {
                val voiture = Voiture(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    nom = cursor.getString(cursor.getColumnIndexOrThrow("nom")),
                    annee = cursor.getInt(cursor.getColumnIndexOrThrow("annee")),
                    couleur = cursor.getString(cursor.getColumnIndexOrThrow("couleur")),
                    immatriculation = cursor.getString(cursor.getColumnIndexOrThrow("immatriculation")),
                    image = cursor.getInt(cursor.getColumnIndexOrThrow("image"))
                )
                list.add(voiture)
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }

    fun updateVoiture(oldNom: String, newNom: String, annee: Int, couleur: String, immatriculation: String, image: Int) {
        val contentValues = ContentValues().apply {
            put("nom", newNom)
            put("annee", annee)
            put("couleur", couleur)
            put("immatriculation", immatriculation)
            put("image", image)
        }

        db.update(
            "Voiture",
            contentValues,
            "nom = ?",
            arrayOf(oldNom)
        )
    }

    fun deleteVoitureByNom(nom: String) {
        db.delete(
            "Voiture",
            "nom = ?",
            arrayOf(nom)
        )
    }

    //Client
    fun addClient(nom: String, prenom: String, password: String, dateNaissance: String, numeroPermis: String, telephone: String, adresse: String, image: Int) {
        val cv = ContentValues().apply {
            put("nom", nom)
            put("prenom", prenom)
            put("password", password)
            put("dateNaissance", dateNaissance)
            put("numeroPermis", numeroPermis)
            put("telephone", telephone)
            put("adresse", adresse)
            put("image", image)
        }
        db.insert("Client", null, cv)
    }

    fun getClient(id: Int): Client {
        val cursor: Cursor = db.rawQuery("SELECT * FROM Client WHERE id = ?", arrayOf(id.toString()))

        if (cursor.moveToFirst()) {
            val client = Client(
                id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                nom = cursor.getString(cursor.getColumnIndexOrThrow("nom")),
                prenom = cursor.getString(cursor.getColumnIndexOrThrow("prenom")),
                password = cursor.getString(cursor.getColumnIndexOrThrow("password")),
                dateNaissance = cursor.getString(cursor.getColumnIndexOrThrow("dateNaissance")),
                numeroPermis = cursor.getString(cursor.getColumnIndexOrThrow("numeroPermis")),
                telephone = cursor.getString(cursor.getColumnIndexOrThrow("telephone")),
                adresse = cursor.getString(cursor.getColumnIndexOrThrow("adresse")),
                image = cursor.getInt(cursor.getColumnIndexOrThrow("image"))
            )
            cursor.close()
            return client
        } else {
            cursor.close()
            throw Exception("Client with ID $id not found")
        }
    }

    fun getClientByPhone(telephone: String): Client? {
        val cursor = db.rawQuery(
            "SELECT * FROM Client WHERE telephone = ?",
            arrayOf(telephone)
        )
        return if (cursor.moveToFirst()) {
            val client = Client(
                id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                nom = cursor.getString(cursor.getColumnIndexOrThrow("nom")),
                prenom = cursor.getString(cursor.getColumnIndexOrThrow("prenom")),
                password = cursor.getString(cursor.getColumnIndexOrThrow("password")),
                dateNaissance = cursor.getString(cursor.getColumnIndexOrThrow("dateNaissance")),
                numeroPermis = cursor.getString(cursor.getColumnIndexOrThrow("numeroPermis")),
                telephone = cursor.getString(cursor.getColumnIndexOrThrow("telephone")),
                adresse = cursor.getString(cursor.getColumnIndexOrThrow("adresse")),
                image = cursor.getInt(cursor.getColumnIndexOrThrow("image"))
            )
            cursor.close()
            client
        } else {
            cursor.close()
            null
        }
    }

    fun getAllClients(): ArrayList<Client> {
        val list = ArrayList<Client>()
        val cursor = db.rawQuery("SELECT * FROM Client", null)
        if (cursor.moveToFirst()) {
            do {
                val client = Client(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    nom = cursor.getString(cursor.getColumnIndexOrThrow("nom")),
                    prenom = cursor.getString(cursor.getColumnIndexOrThrow("prenom")),
                    password = cursor.getString(cursor.getColumnIndexOrThrow("password")),
                    dateNaissance = cursor.getString(cursor.getColumnIndexOrThrow("dateNaissance")),
                    numeroPermis = cursor.getString(cursor.getColumnIndexOrThrow("numeroPermis")),
                    telephone = cursor.getString(cursor.getColumnIndexOrThrow("telephone")),
                    adresse = cursor.getString(cursor.getColumnIndexOrThrow("adresse")),
                    image = cursor.getInt(cursor.getColumnIndexOrThrow("image"))
                )
                list.add(client)
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }

    fun updateClient(id: Int, nom: String, prenom: String, dateNaissance: String, telephone: String, adresse: String, numeroPermis: String, image: Int) {
        val cv = ContentValues().apply {
            put("nom", nom)
            put("prenom", prenom)
            put("dateNaissance", dateNaissance)
            put("telephone", telephone)
            put("adresse", adresse)
            put("numeroPermis", numeroPermis)
            put("image", image)
        }
        db.update("Client", cv, "id = ?", arrayOf(id.toString()))
    }

    fun deleteClient(clientId: Int): Boolean {
        return try {
            db.delete("Client", "id = ?", arrayOf(clientId.toString()))
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }



    //Reservation
    fun addReservation(idClient: Int, idVoiture: Int, dateDebut: String, dateFin: String, statut: String) {
        val cv = ContentValues().apply {
            put("idClient", idClient)
            put("idVoiture", idVoiture)
            put("dateDebut", dateDebut)
            put("dateFin", dateFin)
            put("statut", statut)
        }
        db.insert("Reservation", null, cv)
    }

    fun isCarAvailable(idVoiture: Int, newStart: String, newEnd: String): Boolean {
        val query = "SELECT * FROM Reservation WHERE idVoiture = ? AND statut = 'confirmée' AND (dateDebut <= ? AND dateFin >= ?)" //verfier si les dates sont prises
        val cursor = db.rawQuery(query, arrayOf(idVoiture.toString(), newEnd, newStart))
        val exists = cursor.count > 0 //il compte les jours double
        cursor.close()
        return !exists //si les jours sont double, il n'est pas dispo
    }

    fun getReservationsByClient(clientId: Int): ArrayList<ReservationVoiture> {
        val list = ArrayList<ReservationVoiture>()

        val query = "SELECT R.id, R.dateDebut, R.dateFin, R.statut, V.id AS voitureId, V.nom, V.image FROM Reservation R INNER JOIN Voiture V ON R.idVoiture = V.id WHERE R.idClient = ? ORDER BY R.dateDebut ASC"

        val cursor = db.rawQuery(query, arrayOf(clientId.toString()))

        if (cursor.moveToFirst()) {
            do {
                val item = ReservationVoiture(
                    reservationId = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    voitureId = cursor.getInt(cursor.getColumnIndexOrThrow("voitureId")),
                    voitureNom = cursor.getString(cursor.getColumnIndexOrThrow("nom")),
                    voitureImage = cursor.getInt(cursor.getColumnIndexOrThrow("image")),
                    dateDebut = cursor.getString(cursor.getColumnIndexOrThrow("dateDebut")),
                    dateFin = cursor.getString(cursor.getColumnIndexOrThrow("dateFin")),
                    statut = cursor.getString(cursor.getColumnIndexOrThrow("statut")),
                    nomClient = ""
                )
                list.add(item)
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }

    fun getAllReservations(): ArrayList<ReservationVoiture> {
        val list = ArrayList<ReservationVoiture>()

        val query = "SELECT R.id AS reservationId, V.id AS voitureId, V.nom AS voitureNom, V.image AS voitureImage, R.dateDebut, R.dateFin, R.statut, C.nom || ' ' || C.prenom AS nomClient FROM Reservation R INNER JOIN Voiture V ON R.idVoiture = V.id INNER JOIN Client C ON R.idClient = C.id ORDER BY R.dateDebut ASC"

        val cursor = db.rawQuery(query, null)

        if (cursor.moveToFirst()) {
            do {
                val item = ReservationVoiture(
                    //parcourir r.id, v.id, v.nom etc.....
                    reservationId = cursor.getInt(cursor.getColumnIndexOrThrow("reservationId")),
                    voitureId = cursor.getInt(cursor.getColumnIndexOrThrow("voitureId")),
                    voitureNom = cursor.getString(cursor.getColumnIndexOrThrow("voitureNom")),
                    voitureImage = cursor.getInt(cursor.getColumnIndexOrThrow("voitureImage")),
                    dateDebut = cursor.getString(cursor.getColumnIndexOrThrow("dateDebut")),
                    dateFin = cursor.getString(cursor.getColumnIndexOrThrow("dateFin")),
                    statut = cursor.getString(cursor.getColumnIndexOrThrow("statut")),
                    nomClient = cursor.getString(cursor.getColumnIndexOrThrow("nomClient"))
                )
                list.add(item)
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }

    fun getAllReservedDays(idVoiture: Int): ArrayList<Long> {
        val reservedDays = ArrayList<Long>()
        //recuperer dateDebut et dateFin avec confirmé
        val cursor = db.rawQuery("SELECT dateDebut, dateFin FROM Reservation WHERE idVoiture = ? AND statut = 'confirmée'", arrayOf(idVoiture.toString()))

        if (cursor.moveToFirst()) {
            do {
                //convertir les date en milliseconde
                val debut = cursor.getString(0)
                val fin = cursor.getString(1)

                val start = dateToUtcMillis(debut)
                val end = dateToUtcMillis(fin)

                //calculer un jour en milliseconde
                var day = start
                val oneDay = 24 * 60 * 60 * 1000L

                //boucle la date jusqu'à la dateFin
                while (day <= end) {
                    reservedDays.add(day) //add un jour à reserveDays
                    day += oneDay //add +1 jour
                }

            } while (cursor.moveToNext())
        }
        cursor.close()

        return reservedDays
    }

    private fun dateToUtcMillis(date: String): Long {
        val parts = date.split("-")
        val y = parts[0].toInt()
        val m = parts[1].toInt() - 1 //dans le calenderier 0 = janvier
        val d = parts[2].toInt()

        //creer un calenderier avec l'heure UTC
        val cal = java.util.Calendar.getInstance(java.util.TimeZone.getTimeZone("UTC"))
        cal.set(y, m, d, 0, 0, 0)
        cal.set(java.util.Calendar.MILLISECOND, 0)

        return cal.timeInMillis
    }

    fun cancelReservation(reservationId: Int) {
        val cv = ContentValues().apply {
            put("statut", "annulée")
        }

        db.update("Reservation", cv, "id = ?", arrayOf(reservationId.toString())
        )
    }
}