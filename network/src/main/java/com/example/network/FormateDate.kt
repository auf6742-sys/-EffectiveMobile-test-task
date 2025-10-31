package com.example.network

data class FormattedCourse(
        val id: String,
        val title: String,
        val text: String,
        val rate: String,
        val formattedPrice: String,
        val formattedDate: String,
        val hasLike: Boolean,
        val publishDate: String
)