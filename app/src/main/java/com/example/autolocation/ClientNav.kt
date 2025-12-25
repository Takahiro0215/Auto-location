package com.example.autolocation

import android.content.Intent
import android.view.ContextMenu
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.AppCompatActivity

open class ClientNav : AppCompatActivity() {

    protected var clientId: Int = -1

    override fun onStart() {
        super.onStart()
        clientId = intent.getIntExtra("clientId", -1)
    }

    override fun onCreateContextMenu(
        menu: ContextMenu?,
        v: View?,
        menuInfo: ContextMenu.ContextMenuInfo?
    ) {
        super.onCreateContextMenu(menu, v, menuInfo)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {

        menu?.add(Menu.NONE, Menu.FIRST, 0, "Main Menu")
        menu?.add(Menu.NONE, Menu.FIRST + 1, 1, "Mon profil")
        menu?.add(Menu.NONE, Menu.FIRST + 2, 2, "Liste de voitures")
        menu?.add(Menu.NONE, Menu.FIRST + 3, 3, "Liste de réservation")
        menu?.add(Menu.NONE, Menu.FIRST + 4, 4, "Logout")

        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {

            Menu.FIRST -> {
                navigate(ClientMainMenu::class.java)
                return true
            }

            Menu.FIRST + 1 -> {
                navigate(ClientMonProfil::class.java)
                return true
            }

            Menu.FIRST + 2 -> {
                navigate(ClientListeVoiture::class.java)
                return true
            }

            Menu.FIRST + 3 -> {
                navigate(ClientListeReservation::class.java)
                return true
            }

            // 🚪 Logout
            Menu.FIRST + 4 -> {
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish()
                return true
            }
        }
        return super.onOptionsItemSelected(item)
    }

    private fun navigate(target: Class<*>) {
        val intent = Intent(this, target)
        intent.putExtra("clientId", clientId)
        startActivity(intent)
    }
}