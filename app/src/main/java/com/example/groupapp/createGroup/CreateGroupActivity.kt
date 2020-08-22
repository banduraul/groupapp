package com.example.groupapp.createGroup

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.*
import com.example.groupapp.R
import com.example.groupapp.databinding.ActivityCreateGroupBinding

class CreateGroupActivity : AppCompatActivity(), LifecycleObserver {
    private lateinit var viewModel: CreateGroupViewModel
    private lateinit var binding: ActivityCreateGroupBinding
    private lateinit var groupNameObserver: Observer<String>
    private lateinit var statusObserver: Observer<Boolean>
    private lateinit var errorObserver: Observer<String>
    private var groupNameFlag = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setTitle(R.string.create_group)

        lifecycle.addObserver(this)

        viewModel = ViewModelProvider(this).get(CreateGroupViewModel::class.java)

        binding = DataBindingUtil.setContentView(this, R.layout.activity_create_group)
        binding.viewModel = viewModel
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    fun removeObservers() {
        viewModel.groupNameLiveData.removeObserver(groupNameObserver)
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    fun initObservers() {
        groupNameObserver = Observer { groupNameFlag = it != "" }
        statusObserver = Observer {
            if (it) {
                onBackPressed()
            }
        }
        errorObserver = Observer { Toast.makeText(this, viewModel.responseErrorMessageLiveData.value!!, Toast.LENGTH_SHORT).show() }

        viewModel.groupNameLiveData.observe(this, groupNameObserver)
        viewModel.responseStatusLiveData.observe(this, statusObserver)
        viewModel.responseErrorMessageLiveData.observe(this, errorObserver)
    }

    fun onCreateGroupClick(view: View) {
        if (groupNameFlag) {
            viewModel.createGroup()
        } else {
            Toast.makeText(this, "Provide a name for the group!", Toast.LENGTH_SHORT).show()
        }
    }
}