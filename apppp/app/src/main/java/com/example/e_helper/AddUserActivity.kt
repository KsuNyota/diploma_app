package com.example.e_helper

import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.e_helper.databinding.ActivityAddUserBinding
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

class AddUserActivity : AppCompatActivity() {
    lateinit var binding: ActivityAddUserBinding

    var isEditMode: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddUserBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }

    fun canalClick(view: View) {
        val intent = Intent(this, AllUsersFragment::class.java)
        startActivity(intent)
    }

    fun addUserClick(view: View) {
        if (binding.rbUser.isChecked || binding.rbAdmin.isChecked) {
            if(binding.spinnerDepartments.selectedItem!=null){
            if (!TextUtils.isEmpty(binding.eSurname.text.toString())) {
                if (!TextUtils.isEmpty(binding.eName.text.toString())) {
                    if (!TextUtils.isEmpty(binding.eLogin.text.toString())) {
                        if (!TextUtils.isEmpty(binding.ePass.text.toString())) {
                            var db = Firebase.firestore
                            if (binding.rbAdmin.isChecked) {
                                val dannie = hashMapOf(
                                    "Surname" to binding.eSurname.text.toString(),
                                    "Name" to binding.eName.text.toString(),
                                    "Patronymic" to binding.ePatronymic.text.toString(),
                                    "Login" to binding.eLogin.text.toString(),
                                    "Password" to binding.ePass.text.toString(),
                                    "Department_ID" to binding.spinnerDepartments.selectedItem.toString(),
                                    "Role_ID" to "Role1"
                                )
                                db.collection("Users")
                                    .add(dannie)
                                    .addOnSuccessListener { documentReference ->
                                        Toast.makeText(
                                            this,
                                            "Пользователь успешно добавлен",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                                    .addOnFailureListener { e ->
                                        Toast.makeText(
                                            this,
                                            "Ошибка отправки данных на сервер",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                            }
                            if (binding.rbUser.isChecked) {
                                val dannie = hashMapOf(
                                    "Surname" to binding.eSurname.text.toString(),
                                    "Name" to binding.eName.text.toString(),
                                    "Patronymic" to binding.ePatronymic.text.toString(),
                                    "Login" to binding.eLogin.text.toString(),
                                    "Password" to binding.ePass.text.toString(),
                                    "Department_ID" to binding.spinnerDepartments.selectedItem.toString(),
                                    "Role_ID" to "Role2"
                                )
                                db.collection("Users")
                                    .add(dannie)
                                    .addOnSuccessListener { documentReference ->
                                        Toast.makeText(
                                            this,
                                            "Пользователь успешно добавлен",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                        val intent = Intent(this, AllUsersFragment::class.java)
                                        startActivity(intent)
                                    }
                                    .addOnFailureListener { e ->
                                        Toast.makeText(
                                            this,
                                            "Ошибка отправки данных на сервер",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                            }
                        }else{
                            Toast.makeText(
                                this,
                                "Введите пароль",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }else{
                        Toast.makeText(
                            this,
                            "Введите логин",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }else{
                    Toast.makeText(
                        this,
                        "Введите имя",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
            else{
                Toast.makeText(
                    this,
                    "Введите фамилию",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
        else{
            Toast.makeText(
                this,
                "Выберите отдел",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
        else {
            Toast.makeText(
                this,
                "Выберите роль",
                Toast.LENGTH_SHORT
            ).show()}
    }
}
