package com.example.e_helper

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.view.WindowManager
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.setFlags(
            WindowManager.LayoutParams.FLAG_FULLSCREEN,
            WindowManager.LayoutParams.FLAG_FULLSCREEN
        )
        setContentView(R.layout.activity_main)

        val sharedPref = getSharedPreferences("AppPrefs", Context.MODE_PRIVATE)
        val userId = sharedPref.getString("userId", null)
        val role = sharedPref.getString("role", null)

        if (userId != null && role != null) {
            // Пользователь уже вошел, переходим к соответствующему экрану
            val intent = if (role == "Role1") {
                Intent(this, MainAdministratorActivity::class.java)
            } else {
                Intent(this, MainUserActivity::class.java)
            }
            intent.putExtra("userId", userId)
            startActivity(intent)
            finish() // Закрываем MainActivity
        } else {
            // Пользователь не вошел, показываем экран авторизации
            Handler().postDelayed({
                val i = Intent(this@MainActivity,
                    AuthorizationActivity::class.java)
                startActivity(i)
                finish()
            }, 3000)
        }
    }
}

