package com.example.kreedapreranascoutsports

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.google.firebase.auth.FirebaseAuth

class ProfileFragment : Fragment(R.layout.fragment_profile) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val nameText = view.findViewById<TextView>(R.id.profileName)
        val emailText = view.findViewById<TextView>(R.id.profileEmail)
        val logoutBtn = view.findViewById<Button>(R.id.logoutBtn)

        val user = FirebaseAuth.getInstance().currentUser

        if (user != null) {
            emailText.text = user.email
            nameText.text = user.email?.split("@")?.get(0) ?: "Student"
        }

        logoutBtn.setOnClickListener {

            FirebaseAuth.getInstance().signOut()

            startActivity(
                Intent(requireContext(), MainActivity::class.java)
            )

            requireActivity().finish()
        }
    }
}