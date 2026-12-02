package com.example.peoplelistk
data class Person(
    val firstName: String,
    val lastName: String
) {
    override fun toString(): String = "$firstName $lastName"
}