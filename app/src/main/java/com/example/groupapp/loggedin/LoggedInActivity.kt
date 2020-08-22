package com.example.groupapp.loggedin

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.*
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.groupapp.R
import com.example.groupapp.dataClasses.Group
import com.example.groupapp.createGroup.CreateGroupActivity
import com.google.firebase.auth.FirebaseAuth

class LoggedInActivity : AppCompatActivity(), LifecycleObserver {
    private lateinit var groupsRecyclerView: RecyclerView
    private lateinit var noGroupsTextView: TextView
    private lateinit var viewModel: LoggedInViewModel
    private lateinit var groupListObserver: Observer<ArrayList<Group>>
    private lateinit var adapter: GroupAdapter
    private lateinit var createGroupBtn: Button
    private lateinit var joinGroupBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_logged_in)

        lifecycle.addObserver(this)

        viewModel = ViewModelProvider(this).get(LoggedInViewModel::class.java)

        groupsRecyclerView = findViewById(R.id.userGroups_recyclerview)
        groupsRecyclerView.layoutManager = LinearLayoutManager(this)
        adapter = GroupAdapter()
        groupsRecyclerView.adapter = adapter

        noGroupsTextView = findViewById(R.id.noGroupsTextView)

        createGroupBtn = findViewById(R.id.buttonCreateGroup)
        createGroupBtn.setOnClickListener { startActivity(Intent(this, CreateGroupActivity::class.java)) }

        joinGroupBtn = findViewById(R.id.buttonJoinGroup)
        joinGroupBtn.setOnClickListener { Toast.makeText(this, "You want to join a createGroup!", Toast.LENGTH_SHORT).show() }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    fun initObservers() {
        groupListObserver = Observer {
            adapter.setData(it)
            if (it.isEmpty()) {
                noGroupsTextView.visibility = View.VISIBLE
            } else {
                noGroupsTextView.visibility = View.INVISIBLE
            }
        }

        viewModel.groupListLiveData.observe(this, groupListObserver)
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    fun removeObservers() {
        viewModel.groupListLiveData.removeObserver(groupListObserver)
    }

    override fun onBackPressed() {
        super.onBackPressed()
        FirebaseAuth.getInstance().signOut()
    }
}