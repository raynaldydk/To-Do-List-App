package com.example.todolist.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todolist.model.Task
import com.google.firebase.Firebase
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class TaskViewModel : ViewModel() {

    // Firestore instance modern API
    private val db = Firebase.firestore

    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks

    private var listenerRegistration: ListenerRegistration? = null

    init {
        observeTasks()
    }

    // Update data from firestore
    private fun observeTasks() {
        listenerRegistration = db.collection("tasks")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    println("Firestore Error: ${error.message}")
                    return@addSnapshotListener
                }

                val taskList = snapshot?.documents?.map { doc ->
                    Task(
                        id = doc.id,
                        name = doc.getString("name") ?: "",
                        date = doc.getString("date") ?: "",
                        done = doc.getBoolean("done") ?: false
                    )
                } ?: emptyList()

                _tasks.value = taskList
            }
    }

    // Add new task
    fun addTask(name: String, date: String) {
        val newTask = mapOf(
            "name" to name,
            "date" to date,
            "done" to false
        )

        viewModelScope.launch {
            db.collection("tasks").add(newTask)
                .addOnSuccessListener {
                    println("Task berhasil ditambahkan: ${it.id}")
                }
                .addOnFailureListener { e ->
                    println("Gagal menambahkan task: ${e.message}")
                }
        }
    }

    // Toggle Status Checkbox
    fun toggleDone(task: Task) {
        viewModelScope.launch {
            db.collection("tasks").document(task.id)
                .update("done", !task.done)
                .addOnFailureListener { e ->
                    println("Gagal update task: ${e.message}")
                }
        }
    }

    // delete task
    fun deleteTask(taskId: String) {
        viewModelScope.launch {
            db.collection("tasks").document(taskId)
                .delete()
                .addOnSuccessListener {
                    println("Task berhasil dihapus: $taskId")
                }
                .addOnFailureListener { e ->
                    println("Gagal menghapus task: ${e.message}")
                }
        }
    }


    override fun onCleared() {
        super.onCleared()
        listenerRegistration?.remove()
    }
}