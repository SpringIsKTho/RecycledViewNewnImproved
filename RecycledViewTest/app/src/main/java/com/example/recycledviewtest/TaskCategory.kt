package com.example.recycledviewtest

sealed class TaskCategory {
    object Footbal : TaskCategory()
    object Rugby : TaskCategory()
    object Tennis : TaskCategory()
    object Other : TaskCategory()
}