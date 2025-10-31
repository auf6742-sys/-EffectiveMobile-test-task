package com.example.viewmodel

import android.content.Context
import javax.inject.Inject

class Shared @Inject constructor(val context: Context) {

    val oblacko = context.getSharedPreferences("papka",Context.MODE_PRIVATE)
    fun upFavourite(courseId: String) {
        oblacko.edit().putBoolean("course$courseId",true).apply()
    }
    fun deleteDavourite(courseId: String) {
        oblacko.edit().remove("course$courseId").apply()
    }
    fun checkFavourite(courseId: String): Boolean {

        return oblacko.getBoolean("course$courseId",false)

    }
}