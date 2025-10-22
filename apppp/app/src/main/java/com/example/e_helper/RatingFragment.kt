package com.example.e_helper

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.e_helper.Connection.AdapterRating
import com.example.e_helper.Connection.Rating
import com.example.e_helper.Connection.RatingData
import com.example.e_helper.databinding.FragmentRatingBinding
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await


class RatingFragment : Fragment() {
    private val adapter = AdapterRating()
    lateinit var binding: FragmentRatingBinding
    val db = Firebase.firestore

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentRatingBinding.inflate(inflater, container, false)
        getData()
        return binding.root
    }

    private fun getData() {
        lifecycleScope.launch {
            val ratings = mutableMapOf<String, RatingData>()
            val result = db.collection("Rating").get().await()
            for (document in result) {
                val idUser = document.getString("idUser")!!
                val stars = document.getDouble("StarsCount")?.toFloat() ?: 0f
                val name = document.getString("NameIT") ?: ""
                val surname = document.getString("SurnameIT") ?: ""
                val patronymic = document.getString("PatronymicIT") ?: ""
                val ratingData = ratings[idUser] ?: RatingData(idUser, surname, name, patronymic, 0f, 0)
                ratingData.stars += stars
                ratingData.count++
                ratings[idUser] = ratingData
            }
            ratings.values.forEach { ratingData ->
                if (ratingData.count != 0) {
                    val data = RatingData(ratingData.idUser, ratingData.surname, ratingData.name, ratingData.patronymic, ratingData.stars/ratingData.count)
                    InitForma(data)
                }
            }
        }
    }

    fun InitForma(data: RatingData) {
        binding.listRecycle1.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
        binding.listRecycle1.adapter = adapter
        adapter.addNews(data)
    }
}