package com.example.e_helper

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.firestore

class AuthorizationActivity : AppCompatActivity() {
    private lateinit var eLog: EditText
    private lateinit var pass: EditText

    val db = Firebase.firestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_authorization)
        init()

    }

    private fun init() {
        eLog = findViewById(R.id.login)
        pass = findViewById(R.id.passw)
    }

    fun onClickAuth(view: View) {
        if (!TextUtils.isEmpty(eLog.text.toString()) &&
            !TextUtils.isEmpty(pass.text.toString())
        ) {
            db.collection("Users")
                .whereEqualTo("Login", eLog.text.toString())
                .whereEqualTo("Password", pass.text.toString())
                .get()
                .addOnSuccessListener { result ->
                    var userId: String? = null
                    var role: String? = null
                    for (documents in result) {
                        userId = documents.id
                        role = documents.getString("Role_ID")
                        break
                    }
                    if (userId != null && role != null) {
                        val sharedPref = getSharedPreferences("AppPrefs",
                            Context.MODE_PRIVATE)
                        with(sharedPref.edit()) {
                            putString("userId", userId)
                            putString("role", role)
                            apply()
                        }
                        val intent = if (role == "Role1") {
                            Intent(this,
                                MainAdministratorActivity::class.java)
                        } else {
                            Intent(this, MainUserActivity::class.java)
                        }
                        intent.putExtra("userId", userId)
                        startActivity(intent)
                    } else {
                        Toast.makeText(this, "Неверные данные для входа!",
                            Toast.LENGTH_LONG).show()
                    }
                }
        } else {
            Toast.makeText(this, "Заполните все поля!",
                Toast.LENGTH_SHORT).show()
        }
    }
}



