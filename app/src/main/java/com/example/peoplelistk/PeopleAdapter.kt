package com.example.peoplelistk

import android.content.Context
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.LinearLayout
import android.widget.TextView

class PeopleAdapter(
    private val context: Context,
    private val people: List<Person>
) : BaseAdapter() {

    var selectedPosition: Int = -1
        set(value) {
            field = value
            notifyDataSetChanged()
        }

    override fun getCount(): Int = people.size

    override fun getItem(position: Int): Person = people[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view: View
        val holder: ViewHolder

        if (convertView == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_person, parent, false)
            holder = ViewHolder(
                container = view.findViewById(R.id.itemContainer),
                tvFullName = view.findViewById(R.id.tvFullName)
            )
            view.tag = holder
        } else {
            view = convertView
            holder = view.tag as ViewHolder
        }

        val person = getItem(position)
        holder.tvFullName.text = person.toString()

        if (position == selectedPosition) {
            holder.container.setBackgroundColor(Color.parseColor("#BBDEFB"))
        } else {
            holder.container.setBackgroundColor(Color.TRANSPARENT)
        }

        return view
    }

    private class ViewHolder(
        val container: LinearLayout,
        val tvFullName: TextView
    )
}