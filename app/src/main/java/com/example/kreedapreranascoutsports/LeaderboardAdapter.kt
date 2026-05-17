package com.example.kreedapreranascoutsports

import android.app.AlertDialog
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.DatabaseReference

class LeaderboardAdapter(
    private val studentList: List<Student>,
    private val database: DatabaseReference
) : RecyclerView.Adapter<LeaderboardAdapter.ViewHolder>() {

    class ViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView) {

        val tvRank: TextView =
            itemView.findViewById(R.id.tvRank)

        val tvStudent: TextView =
            itemView.findViewById(R.id.tvStudent)

        val cardLeaderboard: CardView =
            itemView.findViewById(R.id.cardLeaderboard)

        val btnDeleteStudent: Button =
            itemView.findViewById(R.id.btnDeleteStudent)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.leaderboard_item,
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

        holder.tvRank.text =
            "#$rank"

        holder.tvStudent.text =
            "👤 " + student.name +
                    "\n🏆 Score : " + student.score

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

        holder.btnDeleteStudent.setOnClickListener {

            AlertDialog.Builder(holder.itemView.context)
                .setTitle("Delete Student")
                .setMessage("Are you sure?")
                .setPositiveButton("Yes") { _, _ ->

                    if (student.id.isNotEmpty()) {

                        database.child(student.id)
                            .removeValue()

                        Toast.makeText(
                            holder.itemView.context,
                            "Deleted Successfully",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
                .setNegativeButton("No", null)
                .show()
        }
    }

    override fun getItemCount(): Int {

        return studentList.size
    }
}