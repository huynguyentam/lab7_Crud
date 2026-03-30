package com.example.crud

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.google.firebase.firestore.FirebaseFirestore

class CourseViewModel : ViewModel() {

    var courseList = mutableStateListOf<Course?>()
        private set

    private val db = FirebaseFirestore.getInstance()
    private val ref = db.collection("Courses")

    fun loadCourses() {
        ref.get().addOnSuccessListener { snap ->
            courseList.clear()
            for (doc in snap.documents) {
                val c = doc.toObject(Course::class.java)
                c?.id = doc.id
                courseList.add(c)
            }
        }
    }

    fun addCourse(name: String, duration: String, desc: String, context: Context) {
        val course = Course(name, duration, desc)

        ref.add(course)
            .addOnSuccessListener {
                Toast.makeText(context, "Course added!", Toast.LENGTH_SHORT).show()
                loadCourses()
            }
    }

    fun deleteCourse(id: String, context: Context) {
        ref.document(id).delete()
            .addOnSuccessListener {
                Toast.makeText(context, "Deleted!", Toast.LENGTH_SHORT).show()
                loadCourses()
            }
    }

    fun updateCourse(id: String, name: String, duration: String, desc: String, context: Context) {
        val data = mapOf(
            "courseName" to name,
            "courseDuration" to duration,
            "courseDescription" to desc
        )

        ref.document(id).update(data)
            .addOnSuccessListener {
                Toast.makeText(context, "Updated!", Toast.LENGTH_SHORT).show()
                loadCourses()
            }
    }
}
