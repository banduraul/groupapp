package com.example.groupapp.loggedin

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.groupapp.dataClasses.Group
import com.example.groupapp.dataClasses.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.DocumentChange
import com.google.firebase.firestore.FirebaseFirestore

class LoggedInViewModel : ViewModel() {
    private lateinit var firestore: FirebaseFirestore
    val groupListLiveData = MutableLiveData<ArrayList<Group>>(ArrayList())

    private fun registerGroupLiveListener() {
        firestore = FirebaseFirestore.getInstance()
        firestore.collection("users").addSnapshotListener { value, error ->
            if (error != null) {
                Log.w("GROUPS_DATA_ERROR", error.localizedMessage!!)
            }
            value?.let {
                val groupList = ArrayList<Group>()
                val userUUID = FirebaseAuth.getInstance().currentUser!!.uid
                for (dc in it.documentChanges) {
                    when (dc.type) {
                        DocumentChange.Type.ADDED -> {
                            if (dc.document.id == userUUID) {
                                val user = dc.document.toObject(User::class.java)
                                groupList.addAll(user.listOfGroups)
                            }

                        }
                        DocumentChange.Type.MODIFIED -> {
                            if (dc.document.id == userUUID) {
                                val user = dc.document.toObject(User::class.java)
                                groupList.addAll(user.listOfGroups)
                            }
                        }
                        DocumentChange.Type.REMOVED -> Log.d("GROUP_REMOVED", dc.document.toString())
                    }
                }
                groupListLiveData.postValue(groupList)
            }
        }
    }

    init {
        registerGroupLiveListener()
    }
}