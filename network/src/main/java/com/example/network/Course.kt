package com.example.network

data class Course(
    val id: String,
    val title: String,
    val text: String,
    val price: String,
    val rate: String,
val startDate: String,
val hasLike:  Boolean,
val publishDate: String

)
data class CourseList (
    val courses: List<Course>
)
