package com.example.kreedapreranascoutsports

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView

class StudentLeaderboardAdapter(
    private val studentList: List<Student>
) : RecyclerView.Adapter<
        StudentLeaderboardAdapter.ViewHolder>() {

    class ViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView) {

        val tvRank: TextView =
            itemView.findViewById(R.id.tvRank)

        val tvStudent: TextView =
            itemView.findViewById(R.id.tvStudent)

        val cardLeaderboard: CardView =
            itemView.findViewById(
                R.id.cardLeaderboard
            )
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view =
            LayoutInflater.from(parent.context)
                .inflate(
                    R.layout.student_leaderboard_item,
                    parent,
                    false
                )

        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val student =
            studentList[position]

        val rank = position + 1

        holder.tvRank.text = "#$rank"

        holder.tvStudent.text =
            "👤 ${student.name}\n🏆 Score : ${student.score}"

        when (position) {

            0 -> holder.cardLeaderboard
                .setCardBackgroundColor(
                    Color.parseColor("#4CAF50")
                )

            1 -> holder.cardLeaderboard
                .setCardBackgroundColor(
                    Color.parseColor("#2196F3")
                )

            2 -> holder.cardLeaderboard
                .setCardBackgroundColor(
                    Color.parseColor("#F44336")
                )

            else -> holder.cardLeaderboard
                .setCardBackgroundColor(
                    Color.WHITE
                )
        }
    }

    override fun getItemCount():
            Int {

        return studentList.size
    }
}