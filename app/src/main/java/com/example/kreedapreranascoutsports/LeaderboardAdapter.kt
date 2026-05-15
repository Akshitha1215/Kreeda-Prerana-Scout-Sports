package com.example.kreedapreranascoutsports

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class LeaderboardAdapter(private val list: List<Student>) :
    RecyclerView.Adapter<LeaderboardAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.nameText)
        val score: TextView = view.findViewById(R.id.scoreText)
        val badge: TextView = view.findViewById(R.id.badgeText)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_student, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val student = list[position]

        holder.name.text = student.name
        holder.score.text = student.score.toString()

        // 🏆 BADGE SYSTEM
        holder.badge.text = BadgeUtils.getBadge(student.score)

        // 🎨 TOP 3 COLORS
        when (position) {
            0 -> holder.itemView.setBackgroundColor(Color.parseColor("#4CAF50"))
            1 -> holder.itemView.setBackgroundColor(Color.parseColor("#2196F3"))
            2 -> holder.itemView.setBackgroundColor(Color.parseColor("#F44336"))
            else -> holder.itemView.setBackgroundColor(Color.DKGRAY)
        }
    }

    override fun getItemCount(): Int = list.size
}