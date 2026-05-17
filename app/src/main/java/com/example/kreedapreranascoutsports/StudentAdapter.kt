package com.example.kreedapreranascoutsports

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView

class StudentAdapter(
    private val studentList: List<Student>
) : RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {

    class StudentViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView) {

        val tvRank: TextView =
            itemView.findViewById(R.id.tvRank)

        val tvName: TextView =
            itemView.findViewById(R.id.tvName)

        val tvSport: TextView =
            itemView.findViewById(R.id.tvSport)

        val tvScore: TextView =
            itemView.findViewById(R.id.tvScore)

        val mainLayout: LinearLayout =
            itemView.findViewById(R.id.mainLayout)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): StudentViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.student_item,
                parent,
                false
            )

        return StudentViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: StudentViewHolder,
        position: Int
    ) {

        val student = studentList[position]

        val rank = position + 1

        holder.tvRank.text = rank.toString()

        holder.tvName.text = student.name

        holder.tvSport.text = student.sport

        holder.tvScore.text =
            student.score.toString()

        when(rank) {

            1 -> {
                holder.mainLayout.setBackgroundColor(
                    Color.parseColor("#FFD700")
                )
            }

            2 -> {
                holder.mainLayout.setBackgroundColor(
                    Color.parseColor("#C0C0C0")
                )
            }

            3 -> {
                holder.mainLayout.setBackgroundColor(
                    Color.parseColor("#CD7F32")
                )
            }

            else -> {
                holder.mainLayout.setBackgroundColor(
                    Color.WHITE
                )
            }
        }
    }

    override fun getItemCount(): Int {

        return studentList.size
    }
}