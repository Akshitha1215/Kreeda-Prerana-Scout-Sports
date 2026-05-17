package com.example.kreedapreranascoutsports

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView

class StudentViewAdapter(
    context: Context,
    private val studentList: List<StudentModel>
) : ArrayAdapter<StudentModel>(context, 0, studentList) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        var itemView = convertView
        if (itemView == null) {
            itemView = LayoutInflater.from(context).inflate(android.R.layout.simple_list_item_2, parent, false)
        }

        val student = getItem(position)

        val text1 = itemView!!.findViewById<TextView>(android.R.id.text1)
        val text2 = itemView!!.findViewById<TextView>(android.R.id.text2)

        text1.text = student?.name
        text2.text = "Sport: ${student?.sport} | Age: ${student?.age} | Category: ${student?.category}"

        return itemView
    }
}
