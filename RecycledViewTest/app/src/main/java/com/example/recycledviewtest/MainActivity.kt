package com.example.recycledviewtest

import android.app.Dialog
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    val categories = listOf(
        TaskCategory.Footbal,
        TaskCategory.Rugby,
        TaskCategory.Tennis
    )

    val tasks = mutableListOf(
        Task("Football task", TaskCategory.Footbal, null),
        Task("Rugby task", TaskCategory.Rugby, null),
        Task("Tennis task", TaskCategory.Tennis, null),
    )
    lateinit var fabAddTask: FloatingActionButton
    lateinit var fabCheckCategory: FloatingActionButton
    lateinit var categoryAdapter: CategoryAdapter
    lateinit var taskAdapter: TaskAdapter
    lateinit var rvCategory: RecyclerView
    lateinit var rvTask: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        initComponents()
        initUI()
        initListeners()
    }

    fun initComponents(){
        fabAddTask = findViewById(R.id.fabAddTask)
        fabCheckCategory = findViewById(R.id.fabCheckCategory)
        rvCategory = findViewById(R.id.rvCategory)
        rvTask = findViewById(R.id.rvTask)
    }

    fun initUI(){
        categoryAdapter = CategoryAdapter(categories)
        rvCategory.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvCategory.adapter = categoryAdapter

        taskAdapter = TaskAdapter(tasks)
        rvTask.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        rvTask.adapter = taskAdapter
    }

    fun updateList(){
        categoryAdapter.notifyDataSetChanged()
        taskAdapter.notifyDataSetChanged()
    }

    fun initListeners(){
        fabAddTask.setOnClickListener {
            showDialog()
        }

        fabCheckCategory.setOnClickListener {
            checkTasks()
        }
    }

    fun showDialog(){
        val dialog = Dialog(this)
        dialog.setContentView(R.layout.dialog_layout)
        val etTask: EditText = dialog.findViewById(R.id.etTask)
        val rgTask: RadioGroup = dialog.findViewById(R.id.rgTask)
        val btnAddTask : Button = dialog.findViewById(R.id.btnAddTask)
        btnAddTask.setOnClickListener {
            val currentTask = etTask.text.toString()
            if (currentTask.isNotEmpty()){
                val checkedId = rgTask.checkedRadioButtonId
                val selectedRb : RadioButton = dialog.findViewById(checkedId)
                val currentCategory = when(selectedRb.text){
                    getString(R.string.Football) -> TaskCategory.Footbal
                    getString(R.string.Rugby) -> TaskCategory.Rugby
                    getString(R.string.Tennis) -> TaskCategory.Tennis
                    else -> TaskCategory.Other
                }
                tasks.add(Task(currentTask, currentCategory, null))
                updateList()
                dialog.hide()
            }
        }
        dialog.show()
    }

    fun checkTasks(){
        updateList()
    }
}