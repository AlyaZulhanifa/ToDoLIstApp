package com.example.todolistapp.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.todolistapp.navigation.Screen
import com.example.todolistapp.ui.TaskViewModel


@OptIn(ExperimentalAnimationApi::class)
@Composable
fun TaskListScreen(navController: NavController, viewModel: TaskViewModel) {
    var rotated by remember { mutableStateOf(false) }
    val rotation by animateFloatAsState(if (rotated) 360f else 0f, label = "fabRotation")

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    rotated = !rotated
                    navController.navigate(Screen.Add.route)
                },
                containerColor = Color(0xFF4CAF50)
            ) {
                Icon(
                    Icons.Default.Add,
                    contentDescription = "Tambah Tugas",
                    tint = Color.White,
                    modifier = Modifier.rotate(rotation)
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(Color(0xFFF9FBE7))
        ) {
            // 🟦 Kotak Judul Aplikasi
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Color(0xFFB3E5FC),
                        RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp)
                    )
                    .padding(vertical = 20.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "📝 To-Do List",
                    fontWeight = FontWeight.Bold,
                    fontSize = 26.sp,
                    color = Color(0xFF01579B)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // 📋 Daftar Tugas dengan animasi kemunculan
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp)
            ) {
                items(viewModel.tasks) { task ->
                    var isChecked by remember { mutableStateOf(false) }

                    AnimatedVisibility(
                        visible = true,
                        enter = fadeIn(animationSpec = tween(500)) + slideInVertically(initialOffsetY = { 50 }),
                        exit = fadeOut(animationSpec = tween(300)) + slideOutVertically(targetOffsetY = { 50 })
                    ) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp)
                                .clickable {
                                    navController.navigate(Screen.Detail.createRoute(task.id))
                                },
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFE1F5FE))
                        ) {
                            Row(
                                modifier = Modifier
                                    .padding(16.dp)
                                    .fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Checkbox(
                                    checked = isChecked,
                                    onCheckedChange = { isChecked = it },
                                    colors = CheckboxDefaults.colors(
                                        checkedColor = Color(0xFF388E3C)
                                    )
                                )

                                Spacer(modifier = Modifier.width(8.dp))

                                Column {
                                    Text(
                                        text = task.title,
                                        style = MaterialTheme.typography.titleLarge.copy(
                                            fontWeight = if (isChecked) FontWeight.Normal else FontWeight.Bold,
                                            color = if (isChecked) Color.Gray else Color.Black
                                        )
                                    )
                                    Text(
                                        text = task.deadline,
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            color = if (isChecked) Color.Gray else Color.DarkGray
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
