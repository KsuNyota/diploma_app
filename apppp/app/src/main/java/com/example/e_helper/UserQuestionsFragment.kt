package com.example.e_helper

import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import com.example.e_helper.databinding.FragmentAllUsersBinding
import com.example.e_helper.databinding.FragmentUserQuestionsBinding
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.google.firebase.messaging.RemoteMessage
import com.google.firebase.messaging.messaging
import com.google.firebase.storage.FirebaseStorage
import com.google.firebase.storage.StorageReference
import com.google.firebase.storage.storage
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


class UserQuestionsFragment : Fragment() {
    lateinit var binding: FragmentUserQuestionsBinding
    var imageUri: Uri? = null
    var imageUrl: String? = null
    var bitmap: Bitmap? = null
    val db = Firebase.firestore


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentUserQuestionsBinding.inflate(inflater, container, false)

        binding.buttonPhoto.setOnClickListener {
            PickImageFromGalary()
            binding.imgView.visibility = View.VISIBLE
        }
        binding.addproblem.setOnClickListener {
            val userId = arguments?.getString("userId")
            val problemDescription = binding.problem.text.toString()
            val cl = binding.classs.text.toString() + " кабинет"
            val st = binding.stairs.text.toString() + " этаж"
            if (!userId.isNullOrEmpty()) {
                db.collection("Users").document(userId)
                    .get()
                    .addOnSuccessListener { userDocument ->
                        val userName = userDocument.getString("Name")
                        val surname = userDocument.getString("Surname")
                        val patronymic = userDocument.getString("Patronymic")
                        val department = userDocument.getString("Department_ID")
                        if (!userName.isNullOrEmpty()) {
                            val problemData = hashMapOf(
                                "idUser" to userId,
                                "userName" to userName,
                                "SurnameUser" to surname,
                                "PatronymicUser" to patronymic,
                                "DepartmentUserName" to department,
                                "problemDescription" to problemDescription,
                                "ClassNumber" to cl,
                                "Stairs" to st,
                                "timestamp" to System.currentTimeMillis()

                            )

                            if (imageUri != null) {
                                val storageRef =
                                    Firebase.storage.reference.child("images/${userId}/${System.currentTimeMillis()}")
                                val uploadTask = storageRef.putFile(imageUri!!)
                                uploadTask.continueWithTask { task ->
                                    if (!task.isSuccessful) {
                                        task.exception?.let {
                                            throw it
                                        }
                                    }
                                    storageRef.downloadUrl
                                }.addOnCompleteListener { task ->
                                    if (task.isSuccessful) {
                                        val downloadUri = task.result
                                        imageUrl = downloadUri.toString()
                                        problemData["imageURL"] = imageUrl

                                        val timestamp = problemData["timestamp"] as Long
                                        val formattedTime = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(timestamp))
                                        problemData["formattedTime"] = formattedTime


                                        db.collection("User_problems")
                                            .add(problemData)
                                            .addOnSuccessListener { documentReference ->
                                                Toast.makeText(
                                                    activity,
                                                    "Проблема успешно добавлена",
                                                    Toast.LENGTH_SHORT
                                                ).show()
                                                binding.problem.text = null
                                                binding.stairs.text = null
                                                binding.classs.text = null
                                                binding.imgView.setImageBitmap(null)
                                            }
                                            .addOnFailureListener { e ->
                                                Toast.makeText(
                                                    activity,
                                                    "Ошибка при добавлении проблемы в Firestore: $e",
                                                    Toast.LENGTH_SHORT
                                                ).show()
                                            }
                                    }
                                }
                            } else {
                                problemData["imageURL"] = null
                                db.collection("User_problems")
                                    .add(problemData)
                                    .addOnSuccessListener { documentReference ->
                                        Toast.makeText(
                                            activity,
                                            "Проблема успешно добавлена",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                        binding.problem.text = null
                                        binding.stairs.text = null
                                        binding.classs.text = null

                                    }
                                    .addOnFailureListener { e ->
                                        Toast.makeText(
                                            activity,
                                            "Ошибка при добавлении проблемы в Firestore: $e",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                            }
                        }
                    }
            }
        }


        return binding.root
    }

    private fun PickImageFromGalary(){
        val intent = Intent()
        intent.type = "image/*"
        intent.action = Intent.ACTION_GET_CONTENT

        activityResultLauncher.launch(Intent.createChooser(intent, "Select Picture"))
    }







    val activityResultLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            result.data?.let { data ->
                data.data?.let { uri ->
                    imageUri = data.data
                    bitmap = MediaStore.Images.Media.getBitmap(
                        activity?.contentResolver,
                        imageUri
                    )
                }
                if(imageUri!=null){
                    binding.imgView.setImageBitmap(bitmap)
                }
            }
        }
    }
}
