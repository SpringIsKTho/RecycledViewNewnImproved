package com.example.recycledviewtest

import android.view.View
import android.widget.CheckBox
import android.widget.CompoundButton
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class TaskViewHolder(view : View): RecyclerView.ViewHolder(view) {
    private var tvTask : TextView = view.findViewById(R.id.tvTask)
    private var cbTask : CheckBox = view.findViewById(R.id.cbTask)
    fun render(task : Task){
        tvTask.text = task.name
        cbTask.setOnCheckedChangeListener { _, isChecked ->
            task.checked = true;
        }
        if(task.checked == true){
            tvTask.setBackgroundColor(ContextCompat.getColor(tvTask.context, R.color.red))
        }
    }
}