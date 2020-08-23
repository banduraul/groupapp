package com.example.groupapp.dataClasses

data class Group(val name: String = "",
                 val id: String = "",
                 val users: ArrayList<String> = ArrayList()
)