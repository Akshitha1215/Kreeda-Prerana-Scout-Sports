package com.example.kreedapreranascoutsports

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment

class HomeFragment : Fragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val studentBtn = view.findViewById<Button>(R.id.studentBtn)
        val teacherBtn = view.findViewById<Button>(R.id.teacherBtn)

        studentBtn.setOnClickListener {
            startActivity(Intent(requireContext(), StudentLoginActivity::class.java))
        }

        teacherBtn.setOnClickListener {
            startActivity(Intent(requireContext(), TeacherLoginActivity::class.java))
        }
    }
}