package com.example.e_helper.Connection

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.e_helper.databinding.FormaallusersBinding
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.QuerySnapshot


class FormaAdapter(): RecyclerView.Adapter<FormaAdapter.NewHolder>() {
    private val List = ArrayList<formaItem>()
    private lateinit var snapshots: QuerySnapshot


    class NewHolder(item: View) : RecyclerView.ViewHolder(item) {
        val binding = FormaallusersBinding.bind(item)



        fun bind(news: formaItem) = with(binding) {
            textViewDepartment.text = news.Department_ID
            textViewSurname.text = news.Surname
            textViewName.text = news.Name
            textViewPatronymic.text = news.Patronymic


        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(com.example.e_helper.R.layout.formaallusers, parent, false)
        return NewHolder(view)
    }

    override fun getItemCount(): Int {
        return List.size
    }

    override fun onBindViewHolder(holder: NewHolder, position: Int) {
        val currentItem = List[position]
        holder.bind(currentItem)

    }

    fun addNews(news: formaItem) {
        List.add(news)
        notifyDataSetChanged()
    }

    /*fun deleteItem(position: Int) {
        if (position in 0 until List.size) {
            val item = List[position]
            val docId = item.id
            FirebaseFirestore.getInstance().collection("Users").document(docId).delete()
                .addOnSuccessListener {
                    List.removeAt(position)
                    notifyItemRemoved(position)
                    notifyItemRangeChanged(position, List.size)
                }
                .addOnFailureListener {
                    // Обработка ошибки удаления
                }
        }
    }*/

    fun updateData(newSnapshots: QuerySnapshot) {
        snapshots = newSnapshots
        List.clear()
        for (document in newSnapshots.documents) {
            val data = formaItem(
                document.getString("Department_ID")!!,
                document.getString("Name")!!,
                document.getString("Surname")!!,
                document.getString("Patronymic")!!
            )
            List.add(data)
        }
        notifyDataSetChanged()
    }
}