package com.example.recycledviewtest

import android.widget.CheckBox

data class Task(val name: String, val category: TaskCategory, var checked: Boolean? = null)