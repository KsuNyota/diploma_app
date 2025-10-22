package com.example.e_helper

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.e_helper.Connection.AdapterUserProblemsDone
import com.example.e_helper.Connection.Done
import com.example.e_helper.Connection.FormaAdapter
import com.example.e_helper.Connection.Problem
import com.example.e_helper.Connection.UserDone
import com.example.e_helper.Connection.adapterCount
import com.example.e_helper.databinding.FragmentAllUsersBinding
import com.example.e_helper.databinding.FragmentHomeAdminBinding
import com.example.e_helper.databinding.FragmentQuestionsAdminBinding
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore


class HomeAdminFragment : Fragment() {

    private val FormaAdapterr = AdapterUserProblemsDone()
    private val FormaAdapterr1 = adapterCount()
    lateinit var binding: FragmentHomeAdminBinding
    val db = Firebase.firestore
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {


        binding = FragmentHomeAdminBinding.inflate(inflater, container, false)
        getData()
        return binding.root
    }
    private fun getData() {
        db.collection("Users_Problems_Done")
            .get()
            .addOnSuccessListener { result ->
                val problems = ArrayList<Done>()
                val problemsMap = HashMap<String, Done>()
                val userCountsMap = HashMap<String, Int>()
                for (document in result) {
                    val userID = document.getString("idUser")!!
                    val problem = Done(
                        userID,
                        document.getString("DepartmentUserName")!!,
                        document.getString("SurnameUser")!!,
                        document.getString("userName")!!,
                        document.getString("PatronymicUser")!!,
                        document.getString("problemDescription")!!,
                        document.getString("Image"),
                        document.getString("SurnameIT")!!,
                        document.getString("NameIT")!!,
                        document.getString("PatronymicIT")!!
                    )
                    problems.add(problem)
                    if (problemsMap.containsKey(userID)) {
                        val existingProblem = problemsMap[userID]!!
                        existingProblem.counts++
                    } else {
                        problemsMap[userID] = problem
                    }
                }
                problemsMap.values.forEach { userProblem ->
                    userCountsMap[userProblem.SurnameIT] =
                        userCountsMap.getOrDefault(userProblem.SurnameIT, 0) + 1
                }
                val userProblemsCountMap = HashMap<String, Int>()
                for (problem in problems) {
                    val userId = problem.idUser
                    userProblemsCountMap[userId] =
                        userProblemsCountMap.getOrDefault(userId, 0) + 1
                }
                updateRecyclerView(problems, userCountsMap, userProblemsCountMap)
            }
            .addOnFailureListener {
                // Handle failure
            }
    }

    private fun updateRecyclerView(problems: List<Done>, userCounts: Map<String,  Int>, userProblemsCountMap: Map<String, Int>) {
        FormaAdapterr.addProblems(problems)
        binding.listRecycle1.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
        binding.listRecycle1.adapter = FormaAdapterr
        val userCountsList = userCounts.map { (surname, _) ->
            val userProblem = problems.find { it.SurnameIT == surname }
            UserDone(
                userProblem?.idUser ?: "",
                userProblem?.SurnameIT ?: "",
                userProblem?.NameIT ?: "",
                userProblem?.PatronymicIT ?: "",
                userProblemsCountMap[userProblem?.idUser] ?: 0
            )
        }
     FormaAdapterr1.addCount(userCountsList)
        binding.listRecycle2.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
       binding.listRecycle2.adapter = FormaAdapterr1
    }
}
