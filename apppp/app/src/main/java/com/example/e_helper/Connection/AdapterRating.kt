package com.example.e_helper.Connection

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.e_helper.databinding.FormaallusersBinding
import com.example.e_helper.databinding.RatingBinding

class AdapterRating: RecyclerView.Adapter<AdapterRating.NewHolder>() {
    private val List = ArrayList<RatingData>()

    class NewHolder(item: View) : RecyclerView.ViewHolder(item) {
        val binding = RatingBinding.bind(item)

        fun bind(news: RatingData) = with(binding) {
            F.text = news.surname
            I.text = news.name
            O.text = news.patronymic
            stars.text = news.stars.toString()
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(com.example.e_helper.R.layout.rating, parent, false)
        return NewHolder(view)
    }

    override fun getItemCount(): Int {
        return List.size
    }

    override fun onBindViewHolder(holder: NewHolder, position: Int) {
        val currentItem = List[position]
        holder.bind(currentItem)
    }

    fun addNews(news: RatingData) {
        List.add(news)
        notifyDataSetChanged()
    }
}