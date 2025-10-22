package com.example.e_helper.Connection

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.e_helper.R
import com.example.e_helper.databinding.DonequestionsBinding
import com.example.e_helper.databinding.FormaallusersBinding
import com.squareup.picasso.Picasso

class AdapterUserProblemsDone(): RecyclerView.Adapter<AdapterUserProblemsDone.NewHolder>() {
    private val List = ArrayList<Done>()
    class NewHolder(item: View) : RecyclerView.ViewHolder(item) {
        val binding = DonequestionsBinding.bind(item)



        fun bind(news: Done) = with(binding) {
            dep.text = news.DepartmentUserName
            F.text = news.SurnameUser
            I.text = news.userName
            O.text = news.PatronymicUser
            descr.text = news.problemsDescription
            news.Image.let {
                Picasso.get()
                    .load(it)
                    .fit()
                    .centerCrop()
                    .error(R.drawable.logo)
                    .into(imageSet)
            }

        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.donequestions, parent, false)
        return NewHolder(view)
    }

    override fun getItemCount(): Int {
        return List.size
    }

    override fun onBindViewHolder(holder: NewHolder, position: Int) {
        holder.bind(List[position])
    }
    fun addProblems(problems: List<Done>) {
        List.clear()
        List.addAll(problems)
        notifyDataSetChanged()
    }

}