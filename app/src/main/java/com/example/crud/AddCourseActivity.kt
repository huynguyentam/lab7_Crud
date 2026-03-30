package com.example.crud

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class AddCourseActivity : ComponentActivity() {

    private val viewModel: CourseViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AddCourseScreen(viewModel)
        }
    }
}

@Composable
fun AddCourseScreen(viewModel: CourseViewModel) {
    val context = LocalContext.current

    var name by remember { mutableStateOf("") }
    var duration by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        TextField(value = name, onValueChange = { name = it }, label = { Text("Course name") }, modifier = Modifier.fillMaxWidth())
        TextField(value = duration, onValueChange = { duration = it }, label = { Text("Course duration") }, modifier = Modifier.fillMaxWidth())
        TextField(value = desc, onValueChange = { desc = it }, label = { Text("Course description") }, modifier = Modifier.fillMaxWidth())

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                if (name.isNotEmpty() && duration.isNotEmpty() && desc.isNotEmpty()) {
                    viewModel.addCourse(name, duration, desc, context)
                    (context as AddCourseActivity).finish()
                } else {
                    Toast.makeText(context, "Fill all fields", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add Course")
        }

    }
}
