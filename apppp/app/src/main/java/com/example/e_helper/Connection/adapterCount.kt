package com.example.e_helper.Connection

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.e_helper.R
import com.example.e_helper.databinding.CountDoneBinding
import com.example.e_helper.databinding.DonequestionsBinding
import com.squareup.picasso.Picasso

class adapterCount(): RecyclerView.Adapter<adapterCount.NewHolder>() {
    private val List = ArrayList<UserDone>()
    class NewHolder(item: View) : RecyclerView.ViewHolder(item) {
        val binding = CountDoneBinding.bind(item)

        fun bind(userDone: UserDone) = with(binding) {
            Fi.text = userDone.SurnameIT
            Ii.text = userDone.NameIT
            Oi.text = userDone.PatronymicIT
            count.text = userDone.counts.toString()
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.count_done, parent, false)
        return NewHolder(view)
    }

    override fun getItemCount(): Int {
        return List.size
    }

    override fun onBindViewHolder(holder: NewHolder, position: Int) {
        holder.bind(List[position])
    }

    fun addCount(problems: List<UserDone>) {
        List.clear()
        List.addAll(problems)
        notifyDataSetChanged()
    }

}