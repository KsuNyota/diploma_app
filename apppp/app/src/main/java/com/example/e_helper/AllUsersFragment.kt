package com.example.e_helper

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.e_helper.Connection.FormaAdapter
import com.example.e_helper.Connection.formaItem
import com.example.e_helper.databinding.FragmentAllUsersBinding
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore


class AllUsersFragment : Fragment() {
    private val FormaAdapterr = FormaAdapter()
    lateinit var binding: FragmentAllUsersBinding
    val db = Firebase.firestore
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentAllUsersBinding.inflate(inflater, container, false)
        getData()
        binding.buttonAdd.setOnClickListener {
            activity?.let {
                val intent = Intent(it, AddUserActivity::class.java)
                it.startActivity(intent)
            }
        }
        return binding.root
    }


    private fun getData(){
        db.collection("Users")
            .get()
            .addOnSuccessListener { result ->
                for (document in result) {
                    val data = formaItem(
                        document.getString("Department_ID")!!,
                        document.getString("Name")!!,
                        document.getString("Surname")!!,
                        document.getString("Patronymic")!!
                    )
                    getActivity()?.runOnUiThread {
                        InitForma(data)

                    }
                }
            }
    }
    fun InitForma(data: formaItem) {
        binding.listRecycle.layoutManager = LinearLayoutManager(requireContext(),
            LinearLayoutManager.VERTICAL, false)
        binding.listRecycle.adapter = FormaAdapterr
        FormaAdapterr.addNews(data)
    }
}