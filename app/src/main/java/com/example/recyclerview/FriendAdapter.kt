package com.example.recyclerview

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.recyclerview.databinding.ActivityListitemBinding

class FriendAdapter(
    private val friendList: List<Friend>
) : RecyclerView.Adapter<FriendAdapter.FriendViewHolder>(){
    inner class FriendViewHolder(val binding: ActivityListitemBinding):
            RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int):
     FriendViewHolder{

        val binding = ActivityListitemBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return FriendViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FriendViewHolder, position: Int) {
        val friend = friendList[position]
        holder.binding.nameTV.text = friend.name
        holder.binding.descriptionTV.text = friend.description
        holder.binding.waterIV.setImageResource(friend.imageRes)
    }

    override fun getItemCount(): Int = friendList.size
    }




