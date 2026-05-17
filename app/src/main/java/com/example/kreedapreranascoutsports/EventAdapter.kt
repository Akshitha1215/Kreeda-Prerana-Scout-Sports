package com.example.kreedapreranascoutsports

import android.app.AlertDialog
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.DatabaseReference

class EventAdapter(
    private val eventList: List<Event>,
    private val database: DatabaseReference
) : RecyclerView.Adapter<EventAdapter.ViewHolder>() {

    class ViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView) {

        val tvEvent: TextView =
            itemView.findViewById(R.id.tvEvent)

        val btnDeleteEvent: Button =
            itemView.findViewById(R.id.btnDeleteEvent)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.event_item,
                parent,
                false
            )

        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val event =
            eventList[position]

        holder.tvEvent.text =
            "🏆 " + event.eventName +
                    "\n📅 " + event.eventDate +
                    "\n📍 " + event.venue

        holder.btnDeleteEvent.setOnClickListener {

            AlertDialog.Builder(holder.itemView.context)
                .setTitle("Delete Event")
                .setMessage("Are you sure?")
                .setPositiveButton("Yes") { _, _ ->

                    if (event.id.isNotEmpty()) {

                        database.child(event.id)
                            .removeValue()

                        Toast.makeText(
                            holder.itemView.context,
                            "Event Deleted",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
                .setNegativeButton("No", null)
                .show()
        }
    }

    override fun getItemCount(): Int {

        return eventList.size
    }
}