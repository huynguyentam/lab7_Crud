package com.example.crud

import android.content.Intent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CourseListScreen(viewModel: CourseViewModel) {

    val context = LocalContext.current
    val list = viewModel.courseList

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Course List") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                context.startActivity(Intent(context, AddCourseActivity::class.java))
            }) {
                Text("+")
            }
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            items(list) { course ->

                if (course != null) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp)
                    ) {
                        Column(Modifier.padding(16.dp)) {

                            Text("Name: ${course.courseName}")
                            Text("Duration: ${course.courseDuration}")
                            Text("Description: ${course.courseDescription}")

                            Spacer(modifier = Modifier.height(12.dp))

                            Row {

                                Button(
                                    onClick = {
                                        val intent = Intent(context, EditCourseActivity::class.java)
                                        intent.putExtra("id", course.id)
                                        intent.putExtra("name", course.courseName)
                                        intent.putExtra("duration", course.courseDuration)
                                        intent.putExtra("desc", course.courseDescription)
                                        context.startActivity(intent)
                                    },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text("Edit")
                                }

                                Spacer(modifier = Modifier.width(8.dp))

                                Button(
                                    onClick = {
                                        viewModel.deleteCourse(course.id, context)
                                    },
                                    modifier = Modifier.weight(1f),
                                    colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.error)
                                ) {
                                    Text("Delete")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
