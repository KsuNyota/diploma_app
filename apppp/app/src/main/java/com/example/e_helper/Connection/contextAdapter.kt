package com.example.e_helper.Connection

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.e_helper.databinding.FragmentQuestionsAdminBinding
import com.example.e_helper.databinding.HelpMeBinding
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

class contextAdapter(var context: Context, var list: ArrayList<Problem>):
RecyclerView.Adapter<contextAdapter.ViewHolder>()
{
    class ViewHolder(var binding: HelpMeBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): contextAdapter.ViewHolder {
        val binding = HelpMeBinding.inflate(LayoutInflater.from(context),parent,false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.binding.btnDone.setOnClickListener {
            val db = Firebase.firestore
            db.collection("User_problems").get().addOnSuccessListener {
                result->
                var docId: String? = null
                for (documents in result) {
                    docId = documents.id
                    break
                }
                if(docId!=null){
                    db.collection("User_problems").document().delete()
                    notifyDataSetChanged()
                }
            }


        }
    }

    override fun getItemCount(): Int {
        return list.size
    }

}