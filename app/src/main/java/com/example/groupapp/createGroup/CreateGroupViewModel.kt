package com.example.groupapp.createGroup

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.groupapp.dataClasses.Group
import com.example.groupapp.dataClasses.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import java.util.*

class CreateGroupViewModel: ViewModel() {
    val groupNameLiveData = MutableLiveData<String>()
    val responseStatusLiveData = MutableLiveData<Boolean>()
    val responseErrorMessageLiveData = MutableLiveData<String>()

    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()

    fun createGroup() {
        firestore.collection("users").document(FirebaseAuth.getInstance().currentUser!!.uid).get().addOnCompleteListener { userTask ->
            if (userTask.isSuccessful) {
                userTask.result?.let { documentSnapshot ->
                    val uniqueId = UUID.randomUUID().toString().replace("-", "")
                    val group =
                        Group(
                            name = groupNameLiveData.value!!,
                            id = uniqueId.substring(0, 6)
                    )
                    documentSnapshot.toObject(User::class.java)?.let { user ->
                        group.users.add(user.id)
                        user.listOfGroups.add(group.id)
                        firestore.collection("groups").document(uniqueId).set(group).addOnCompleteListener { collectionTask ->
                            if (collectionTask.isSuccessful) {
                                firestore.collection("users").document(FirebaseAuth.getInstance().currentUser!!.uid).set(user).addOnCompleteListener { userTask1 ->
                                    if (userTask1.isSuccessful) {
                                        responseStatusLiveData.postValue(true)
                                    } else {
                                        responseStatusLiveData.postValue(false)
                                        userTask1.exception?.let { responseErrorMessageLiveData.postValue(it.localizedMessage) }
                                    }
                                }
                            } else {
                                responseStatusLiveData.postValue(false)
                                collectionTask.exception?.let { responseErrorMessageLiveData.postValue(it.localizedMessage) }
                            }
                        }
                    }
                }
            } else {
                responseStatusLiveData.postValue(false)
                userTask.exception?.let { responseErrorMessageLiveData.postValue(it.localizedMessage) }
            }
        }
    }
}