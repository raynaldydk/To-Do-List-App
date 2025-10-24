package com.example.todolist.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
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
                title = {
                    Text(
                        text = "Daftar Kegiatan Budi",
                        color = Color.Black
                    )
                }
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
                .background(color = Color(0xFF4E6190))
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            // Input Fields
            OutlinedTextField(
                value = taskName,
                onValueChange = { taskName = it },
                label = {
                    Text(
                        text = "Nama kegiatan",
                        color = Color.Black
                    ) },
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFE1E2ED), shape=RoundedCornerShape(8.dp))
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = taskDate,
                onValueChange = { taskDate = it },
                label = {
                    Text(
                        text = "Tanggal (dd:mm:yyyy - Hours:Minute)",
                        color = Color.Black) },
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFE1E2ED), shape=RoundedCornerShape(8.dp))
            )

            Spacer(Modifier.height(16.dp))

            // List Tasks
            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                items(tasks) { task ->
                    TaskItem(
                        task = task,
                        onCheckedChange = { viewModel.toggleDone(task) },
                        onDelete = { viewModel.deleteTask(task.id) }
                    )
                }
            }
        }
    }
}
