package com.example.peoplelistk

import android.os.Bundle
import android.widget.AdapterView
import android.widget.Button
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var firstNames: Array<String>
    private lateinit var lastNames: Array<String>

    private val peopleList = mutableListOf<Person>()
    private lateinit var adapter: PeopleAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        firstNames = resources.getStringArray(R.array.first_names)
        lastNames = resources.getStringArray(R.array.last_names)

        repeat(15) {
            peopleList.add(generateRandomPerson())
        }

        val lvPeople = findViewById<ListView>(R.id.lvPeople)
        adapter = PeopleAdapter(this, peopleList)
        lvPeople.adapter = adapter

        val btnAddPerson = findViewById<Button>(R.id.btnAddPerson)
        btnAddPerson.setOnClickListener {
            peopleList.add(generateRandomPerson())
            adapter.notifyDataSetChanged()
            lvPeople.post {
                lvPeople.smoothScrollToPosition(peopleList.size - 1)
            }
        }

        lvPeople.onItemClickListener = AdapterView.OnItemClickListener { _, _, position, _ ->
            adapter.selectedPosition = if (adapter.selectedPosition == position) {
                -1
            } else {
                position
            }
        }
    }

    private fun generateRandomPerson(): Person {
        val randomFirstName = firstNames[Random.nextInt(firstNames.size)]
        val randomLastName = lastNames[Random.nextInt(lastNames.size)]
        return Person(randomFirstName, randomLastName)
    }
}