package com.example.crud

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

class EditCourseActivity : ComponentActivity() {

    private val viewModel: CourseViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val id = intent.getStringExtra("id") ?: ""
        val name = intent.getStringExtra("name") ?: ""
        val duration = intent.getStringExtra("duration") ?: ""
        val desc = intent.getStringExtra("desc") ?: ""

        setContent {
            EditCourseScreen(viewModel, id, name, duration, desc)
        }
    }
}

@Composable
fun EditCourseScreen(viewModel: CourseViewModel, id: String, n: String, d: String, ds: String) {

    var name by remember { mutableStateOf(n) }
    var duration by remember { mutableStateOf(d) }
    var desc by remember { mutableStateOf(ds) }

    val context = LocalContext.current

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        TextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Course Name") },
            modifier = Modifier.fillMaxWidth()
        )

        TextField(
            value = duration,
            onValueChange = { duration = it },
            label = { Text("Duration") },
            modifier = Modifier.fillMaxWidth()
        )

        TextField(
            value = desc,
            onValueChange = { desc = it },
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                viewModel.updateCourse(id, name, duration, desc, context)
                (context as EditCourseActivity).finish()   // ⬅ trở về list
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Changes")
        }

    }
}
