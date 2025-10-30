package com.example.recycledviewtest

import android.view.View
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class CategoryViewHolder(view : View): RecyclerView.ViewHolder(view) {
    private val tvCategory : TextView = view.findViewById(R.id.tvCategory)
    private val divider : View = view.findViewById(R.id.divider)
    fun render(category: TaskCategory){
        when (category){
            TaskCategory.Footbal -> {
                tvCategory.text = "Football"
                divider.setBackgroundColor(ContextCompat.getColor(divider.context, R.color.Football_Category))
            }
            TaskCategory.Rugby -> {
                tvCategory.text = "Rugby"
                divider.setBackgroundColor(ContextCompat.getColor(divider.context, R.color.Rugby_Category))
            }
            TaskCategory.Tennis -> {
                tvCategory.text = "Tennis"
                divider.setBackgroundColor(ContextCompat.getColor(divider.context, R.color.Tennis_Category))
            }
            TaskCategory.Other -> {
                tvCategory.text = "Other"
                divider.setBackgroundColor(ContextCompat.getColor(divider.context, R.color.Other_Category))
            }
        }
    }
}