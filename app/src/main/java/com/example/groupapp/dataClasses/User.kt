package com.example.groupapp.dataClasses

data class User(val username: String? = null,
                val email: String? = null,
                val password: String? = null,
                val listOfGroups: ArrayList<Group> = ArrayList()
)