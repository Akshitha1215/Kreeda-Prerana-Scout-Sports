package com.example.kreedapreranascoutsports

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class EventActivity : AppCompatActivity() {

    private lateinit var etEventName: EditText
    private lateinit var etEventDate: EditText
    private lateinit var etVenue: EditText
    private lateinit var btnAddEvent: Button
    private lateinit var recyclerEvents: RecyclerView

    private lateinit var database: DatabaseReference

    private val eventList =
        ArrayList<Event>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_event)

        etEventName =
            findViewById(R.id.etEventName)

        etEventDate =
            findViewById(R.id.etEventDate)

        etVenue =
            findViewById(R.id.etVenue)

        btnAddEvent =
            findViewById(R.id.btnAddEvent)

        recyclerEvents =
            findViewById(R.id.recyclerEvents)

        recyclerEvents.layoutManager =
            LinearLayoutManager(this)

        database = FirebaseDatabase
            .getInstance()
            .getReference("events")

        btnAddEvent.setOnClickListener {

            addEvent()
        }

        loadEvents()
    }

    private fun addEvent() {

        val eventName =
            etEventName.text.toString().trim()

        val eventDate =
            etEventDate.text.toString().trim()

        val venue =
            etVenue.text.toString().trim()

        if (eventName.isEmpty()
            || eventDate.isEmpty()
            || venue.isEmpty()
        ) {

            Toast.makeText(
                this,
                "Enter All Fields",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        val eventId =
            database.push().key

        if (eventId == null) {

            Toast.makeText(
                this,
                "Failed to Generate ID",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        val event = Event(
            id = eventId,
            eventName = eventName,
            eventDate = eventDate,
            venue = venue
        )

        database.child(eventId)
            .setValue(event)
            .addOnSuccessListener {

                Toast.makeText(
                    this,
                    "Event Added Successfully",
                    Toast.LENGTH_SHORT
                ).show()

                etEventName.text.clear()
                etEventDate.text.clear()
                etVenue.text.clear()
            }
    }

    private fun loadEvents() {

        database.addValueEventListener(
            object : ValueEventListener {

                override fun onDataChange(
                    snapshot: DataSnapshot
                ) {

                    eventList.clear()

                    for (data in snapshot.children) {

                        val event =
                            data.getValue(
                                Event::class.java
                            )

                        if (event != null) {

                            eventList.add(event)
                        }
                    }

                    recyclerEvents.adapter =
                        EventAdapter(
                            eventList,
                            database
                        )
                }

                override fun onCancelled(
                    error: DatabaseError
                ) {

                    Toast.makeText(
                        this@EventActivity,
                        error.message,
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        )
    }
}