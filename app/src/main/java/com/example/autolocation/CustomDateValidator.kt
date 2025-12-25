package com.example.autolocation

import android.os.Parcel
import android.os.Parcelable
import com.google.android.material.datepicker.CalendarConstraints

class CustomDateValidator (
    //verifier si les dates sont dispo ou pas
    private val reservedDays: List<Long> = emptyList()
) : CalendarConstraints.DateValidator {

    //convertir milliseconde en date
    //si la date est prise, retourne false
    override fun isValid(date: Long): Boolean {
        val utcCal = java.util.Calendar.getInstance(java.util.TimeZone.getTimeZone("UTC"))
        utcCal.timeInMillis = date
        //ignorer l'heure. utiliser seulement date
        utcCal.set(java.util.Calendar.HOUR_OF_DAY, 0)
        utcCal.set(java.util.Calendar.MINUTE, 0)
        utcCal.set(java.util.Calendar.SECOND, 0)
        utcCal.set(java.util.Calendar.MILLISECOND, 0)

        val utcDate = utcCal.timeInMillis

        //si retourne true, client peut choisir
        return !reservedDays.contains(utcDate)
    }

    //verifier combiend de jours on contient avec milliseconde
    override fun writeToParcel(dest: Parcel, flags: Int) {
        dest.writeInt(reservedDays.size)
        reservedDays.forEach { day ->
            dest.writeLong(day)
        }
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<CustomDateValidator> {
        override fun createFromParcel(parcel: Parcel): CustomDateValidator {
            val size = parcel.readInt()
            val list = ArrayList<Long>(size)

            repeat(size) {
                list.add(parcel.readLong())
            }
            return CustomDateValidator(list)
        }

        override fun newArray(size: Int): Array<CustomDateValidator?> {
            return arrayOfNulls(size)
        }
    }
}

//CustomDateValidator est un validateur urilisé pour empêcher la sélection des dates déjà réservées.

//L'implémentation de Parcelable est nécessaire pour que le Material DatePicker puisse restaurer le validateur
//en cas de rotation de l'écran ou de recreation de l'activité.