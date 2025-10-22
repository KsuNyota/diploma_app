package com.example.e_helper

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.e_helper.Connection.AdapterUserProblemsDone
import com.example.e_helper.Connection.Done
import com.example.e_helper.Connection.MyAdapterUser
import com.example.e_helper.Connection.adapter
import com.example.e_helper.databinding.FragmentBlankBinding
import com.example.e_helper.databinding.FragmentHomeAdminBinding
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore


class BlankFragment : Fragment() {

    private var userId: String? = null
    private lateinit var adapter: MyAdapterUser
    lateinit var binding: FragmentBlankBinding
    val db = Firebase.firestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        userId = arguments?.getString("IDuser")
        adapter = userId?.let { MyAdapterUser(it, requireContext()) } ?: MyAdapterUser("", requireContext())
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentBlankBinding.inflate(inflater, container, false)
        getData()
        return binding.root
    }

    private fun getData() {
        db.collection("Users_Problems_Done")
            .get()
            .addOnSuccessListener { result ->
                val problems = ArrayList<Done>()
                for (document in result) {
                    val problem = Done(
                        document.getString("idUser")!!,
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
                }
                requireActivity().runOnUiThread { updateRecyclerView(problems) }
            }
            .addOnFailureListener {
                // Handle failure
            }
    }

    private fun updateRecyclerView(problems: List<Done>) {
        adapter.addProblems(problems)
        binding.listRecycle1.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
        binding.listRecycle1.adapter = adapter

    }

}
