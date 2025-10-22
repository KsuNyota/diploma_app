package com.example.e_helper.Connection

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.e_helper.QuestionsAdminFragment
import com.example.e_helper.R
import com.example.e_helper.databinding.HelpMeBinding
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.squareup.picasso.Picasso
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class adapter(private val userId: String) : RecyclerView.Adapter<adapter.NewHolder>() {
    private val list = ArrayList<Problem>()
    inner class NewHolder(item: View) : RecyclerView.ViewHolder(item) {
        private val binding = HelpMeBinding.bind(item)
        fun bind(problem: Problem, position: Int) {
            with(binding) {
                textView3.text = problem.DepartmentUserName
                F.text = problem.SurnameUser
                I.text = problem.userName
                O.text = problem.PatronymicUser
                descr.text = problem.problemDescription
                stairs.text = problem.Stairs
                classsss.text = problem.Class
                if (problem.ImageUrl != null) {
                    Picasso.get()
                        .load(problem.ImageUrl)
                        .fit()
                        .centerCrop()
                        .error(R.drawable.logo)
                        .into(imageSet)
                } else {
                    problem.ImageUrl = null
                    // Handle case when there is no image
                }
                time.text = problem.formattedTime
            }
            with(binding){
                btnDone.setOnClickListener {
                    val db = Firebase.firestore
                    val problem = list[position]

                    db.collection("User_problems")
                        .whereEqualTo("DepartmentUserName", problem.DepartmentUserName)
                        .whereEqualTo("PatronymicUser", problem.PatronymicUser)
                        .whereEqualTo("SurnameUser", problem.SurnameUser)
                        .whereEqualTo("problemDescription", problem.problemDescription)
                        .whereEqualTo("userName", problem.userName)
                        .whereEqualTo("Stairs", problem.Stairs)
                        .whereEqualTo("ClassNumber", problem.Class)
                        .whereEqualTo("imageURL", problem.ImageUrl)
                        .whereEqualTo("idUser", problem.idUser)

                        .get()
                        .addOnSuccessListener { result ->
                            if (!userId.isNullOrEmpty()) {
                                db.collection("Users").document(userId)
                                    .get()
                                    .addOnSuccessListener { userDocument ->
                                        val userName = userDocument.getString("Name")
                                        val surname = userDocument.getString("Surname")
                                        val patronymic = userDocument.getString("Patronymic")
                                                for (document in result) {
                                                    val dannie = hashMapOf(
                                                        "DepartmentUserName" to problem.DepartmentUserName,
                                                        "PatronymicUser" to problem.PatronymicUser,
                                                        "SurnameUser" to problem.SurnameUser,
                                                        "problemDescription" to problem.problemDescription,
                                                        "userName" to problem.userName,
                                                        "idUser" to userId,
                                                        "NameIT" to userName,
                                                        "SurnameIT" to surname,
                                                        "PatronymicIT" to patronymic,
                                                        "Image" to problem.ImageUrl,
                                                        "IDuser" to problem.idUser
                                                    )
                                                    db.collection("Users_Problems_Done")
                                                        .add(dannie)
                                                        .addOnSuccessListener { _ ->
                                                            db.collection("User_problems").document(document.id)
                                                                .delete()
                                                        }
                                                }
                                                list.removeAt(position)
                                                notifyDataSetChanged()
                                            }

                            }
                        }
                        .addOnFailureListener {
                        }
                }
            }
        }
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.help_me, parent, false)
        return NewHolder(view)
    }
    override fun getItemCount(): Int {
        return list.size
    }
    override fun onBindViewHolder(holder: NewHolder, position: Int) {
        holder.bind(list[position], position)
    }
    fun addProblems(problems: List<Problem>) {
        list.clear()
        list.addAll(problems)
        notifyDataSetChanged()
    }
}

private fun String.asTime(): String {
    val timeFormat = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
    return timeFormat.format(this)
}
