package com.example.groupapp.group

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.groupapp.R
import com.example.groupapp.dataClasses.Group

class GroupActivity : AppCompatActivity() {
    private lateinit var group: Group

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        group = intent.getParcelableExtra("GROUP_INFO")!!
        title = group.name
        supportActionBar?.let {
            it.subtitle = "id: ${group.id}"
        }

        setContentView(R.layout.activity_group)
    }
}