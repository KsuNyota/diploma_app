package com.example.e_helper

import android.content.ContentValues.TAG
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.e_helper.Connection.Problem
import com.example.e_helper.Connection.adapter
import com.example.e_helper.Connection.contextAdapter
import com.example.e_helper.databinding.FragmentQuestionsAdminBinding
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore


class QuestionsAdminFragment : Fragment() {
    private var userId: String? = null
    private lateinit var adapter: adapter
    private lateinit var binding: FragmentQuestionsAdminBinding
    private val db = Firebase.firestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        userId = arguments?.getString("userId")
        adapter = adapter(userId ?: "")
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentQuestionsAdminBinding.inflate(inflater, container, false)
        getData()
        return binding.root
    }

    private fun getData() {
        db.collection("User_problems")
            .get()
            .addOnSuccessListener { result ->
                val problems = ArrayList<Problem>()
                for (document in result) {
                    val problem = Problem(
                        document.getString("DepartmentUserName") ?: "",
                        document.getString("PatronymicUser") ?: "",
                        document.getString("SurnameUser") ?: "",
                        document.getString("problemDescription") ?: "",
                        document.getString("userName") ?: "",
                        document.getString("Stairs") ?: "",
                        document.getString("ClassNumber") ?: "",
                        document.getString("imageURL"),
                        document.getString("idUser") ?: "",
                        document.getString("formattedTime") ?: ""
                    )
                    problems.add(problem)
                }
                requireActivity().runOnUiThread { updateRecyclerView(problems) }
            }
            .addOnFailureListener {
                Log.e("QuestionsAdminFragment", "Error getting data", it)
            }
    }

    private fun updateRecyclerView(problems: List<Problem>) {
        adapter.addProblems(problems)
        binding.listRecycle1.layoutManager = LinearLayoutManager(requireContext())
        binding.listRecycle1.adapter = adapter
    }
}