package com.example.e_helper.Connection

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import androidx.transition.Visibility
import com.example.e_helper.R
import com.example.e_helper.databinding.HelpMeBinding
import com.example.e_helper.databinding.MyQuestionsBinding
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.squareup.picasso.Picasso

class MyAdapterUser(private val userId: String, private val context: Context) : RecyclerView.Adapter<MyAdapterUser.NewHolder>() {
    private val list = ArrayList<Done>()
    private val sharedPreferences =
        context.getSharedPreferences("MyPreferences", Context.MODE_PRIVATE)

    inner class NewHolder(item: View) : RecyclerView.ViewHolder(item) {
        private val binding = MyQuestionsBinding.bind(item)

        fun bind(news: Done, position: Int) = with(binding) {
            description.text = news.problemsDescription
            F.text = news.SurnameIT
            I.text = news.NameIT
            O.text = news.PatronymicIT
            news.Image.let {
                Picasso.get()
                    .load(it)
                    .fit()
                    .centerCrop()
                    .error(R.drawable.logo)
                    .into(imageView2)
            }

            val problem = list[position]
            val hasVoted = sharedPreferences.getBoolean(problem.problemsDescription, false)

            if (hasVoted) {
                ratingBar.visibility = View.GONE
                button.visibility = View.GONE
            } else {
                ratingBar.visibility = View.VISIBLE
                button.visibility = View.VISIBLE
            }

            button.setOnClickListener {
                val db = Firebase.firestore
                val dannie = hashMapOf(
                    "idUser" to problem.idUser,
                    "SurnameIT" to problem.SurnameIT,
                    "NameIT" to problem.NameIT,
                    "PatronymicIT" to problem.PatronymicIT,
                    "StarsCount" to ratingBar.rating
                )
                db.collection("Rating")
                    .add(dannie)
                    .addOnSuccessListener {
                        sharedPreferences.edit().putBoolean(problem.problemsDescription, true)
                            .apply()

                        ratingBar.visibility = View.GONE
                        button.visibility = View.GONE

                        notifyDataSetChanged()
                    }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.my_questions, parent, false)
        return NewHolder(view)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(holder: NewHolder, position: Int) {
        holder.bind(list[position], position)
    }

    fun addProblems(problems: List<Done>) {
        list.clear()
        list.addAll(problems)
        notifyDataSetChanged()
    }
}