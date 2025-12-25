package com.example.autolocation

import android.content.Intent
import android.view.ContextMenu
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.AppCompatActivity

open class AdminNav : AppCompatActivity() {

    override fun onCreateContextMenu(
        menu: ContextMenu?,
        v: View?,
        menuInfo: ContextMenu.ContextMenuInfo?
    ) {
        super.onCreateContextMenu(menu, v, menuInfo)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {

        menu?.add(Menu.NONE, Menu.FIRST, 0, "Main Menu")
        menu?.add(Menu.NONE, Menu.FIRST + 1, 1, "Liste de voitures")
        menu?.add(Menu.NONE, Menu.FIRST + 2, 2, "Liste de clients")
        menu?.add(Menu.NONE, Menu.FIRST + 3, 3, "Liste de reservation")
        menu?.add(Menu.NONE, Menu.FIRST + 4, 4, "Logout")

        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            Menu.FIRST -> {
                val intent = Intent(this, AdminMainMenu::class.java)
                startActivity(intent)
                return true
            }
            Menu.FIRST + 1 -> {
                val intent = Intent(this, AdminListeVoiture::class.java)
                startActivity(intent)
                return true
            }
            Menu.FIRST + 2 -> {
                val intent = Intent(this, AdminListeClient::class.java)
                startActivity(intent)
                return true
            }
            Menu.FIRST + 3 -> {
                val intent = Intent(this, AdminListeReservation::class.java)
                startActivity(intent)
                return true
            }
            Menu.FIRST + 4 -> {
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                return true
            }
        }
        return super.onOptionsItemSelected(item)
    }
}
