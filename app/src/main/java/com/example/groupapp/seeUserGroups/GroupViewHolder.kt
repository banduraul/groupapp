package com.example.groupapp.seeUserGroups

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.groupapp.R

class GroupViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    var groupPositionTextView: TextView = itemView.findViewById(R.id.groupNumber)
    var groupInfoTextView: TextView = itemView.findViewById(R.id.groupString)
}