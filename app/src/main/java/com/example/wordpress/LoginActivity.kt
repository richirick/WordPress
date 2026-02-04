package com.example.wordpress

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        findViewById<Button>(R.id.loginButton).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
            finish()
        }

        findViewById<Button>(R.id.registrationButton).setOnClickListener {
            // Логика регистрации → переход в профиль
            startActivity(Intent(this, ProfileActivity::class.java))
            finish()
        }
    }
}