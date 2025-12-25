package com.example.autolocation

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AdminLogin : AppCompatActivity() {

    private lateinit var etAdminUsername: EditText
    private lateinit var etAdminPassword: EditText
    private lateinit var btnAdminLogin: Button
    private lateinit var gateWay: LocationDBGateWay

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_admin_login)

        gateWay = LocationDBGateWay(this)
        gateWay.openDB()
//        this.gateWay.addAdmin("admin", "1234")

        etAdminUsername = findViewById(R.id.etAdminUsername)
        etAdminPassword = findViewById(R.id.etAdminPassword)
        btnAdminLogin = findViewById(R.id.btnAdminLogin)

        btnAdminLogin.setOnClickListener { view ->
            val username = etAdminUsername.text.toString().trim()
            val password = etAdminPassword.text.toString().trim()

            //recuperer les infos d'admin
            val admin = gateWay.getAdminFromUsername(username)

            //chercher username et password puis verifier
            if (admin != null && admin.password == password) {
                val intent = Intent(this, AdminMainMenu::class.java)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Nom d'utilisateur ou mot de passe incorrect", Toast.LENGTH_SHORT).show()
            }
        }
    }
}