package com.example.kreedapreranascoutsports

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class LeaderboardFragment : Fragment(R.layout.fragment_leaderboard) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)

        // 📊 Get data from repository
        val students = StudentRepository.getStudents()

        // 🏆 Sort descending (IMPORTANT)
        val sortedList = students.sortedByDescending { it.score }

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = LeaderboardAdapter(sortedList)
    }
}