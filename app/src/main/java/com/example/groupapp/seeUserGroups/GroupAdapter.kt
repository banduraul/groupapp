package com.example.groupapp.seeUserGroups

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.groupapp.R
import com.example.groupapp.dataClasses.Group

class GroupAdapter(private val clickListener: GroupsListClickListener) : RecyclerView.Adapter<GroupViewHolder>() {
    private val groups: ArrayList<Group> = ArrayList()

    interface GroupsListClickListener {
        fun groupItemClicked(group: Group)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GroupViewHolder {
       val view = LayoutInflater.from(parent.context)
           .inflate(R.layout.group_view_holder, parent, false)
        return GroupViewHolder(view)
    }

    override fun onBindViewHolder(holder: GroupViewHolder, position: Int) {
        holder.groupPositionTextView.text = (position + 1).toString()
        holder.groupInfoTextView.text = groups[position].name
        holder.itemView.setOnClickListener { clickListener.groupItemClicked(groups[position]) }
    }

    override fun getItemCount(): Int {
        return groups.size
    }

    fun setData(groupList: ArrayList<Group>) {
        groups.clear()
        groups.addAll(groupList)
        notifyDataSetChanged()
    }
}