package com.example.todolist.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todolist.viewmodel.TaskViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskListScreen(viewModel: TaskViewModel) {
    val tasks by viewModel.tasks.collectAsState()

    var taskName by remember { mutableStateOf("") }
    var taskDate by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Daftar Kegiatan Budi") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    if (taskName.isNotBlank() && taskDate.isNotBlank()) {
                        viewModel.addTask(taskName, taskDate)
                        taskName = ""
                        taskDate = ""
                    }
                }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Tambah Task")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            // Input Fields
            OutlinedTextField(
                value = taskName,
                onValueChange = { taskName = it },
                label = { Text("Nama kegiatan") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = taskDate,
                onValueChange = { taskDate = it },
                label = { Text("Tanggal (dd:mm:yyyy - Hours:Minute)") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            // List Tasks
            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                items(tasks) { task ->
                    TaskItem(
                        task = task,
                        onCheckedChange = { viewModel.toggleDone(task) }
                    )
                }
            }
        }
    }
}
