package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.example.network.CourseApi


import com.example.network.FormattedCourse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


class helperView @Inject constructor(private val api: CourseApi, private val shared: Shared): ViewModel() {
private val _course = MutableStateFlow<List<FormattedCourse>>(listOf())
    val course: StateFlow<List<FormattedCourse>> = _course.asStateFlow()
    fun loadCourse() {
        viewModelScope.launch {
            val apiResponse = api.getCourse()
            val formateDate = apiResponse.courses.map { course -> FormattedCourse(
                id = course.id, title = course.title,
                text = course.text,
                rate = course.rate,
                hasLike = course.hasLike,
                publishDate = course.publishDate,
                formattedDate = formatDate(course.startDate),
                formattedPrice = formatPrice(course.price)

            )}
            _course.value  = formateDate

        }

        }
    fun formatDate(date: String): String {
        val parths = date.split("-")
        val year = parths[0]
        val month = parths[1].toInt()
        val day = parths[2]
       val monthdate=  listOf(
            "янв", "фев", "мар", "апр", "май", "июн",
            "июл", "авг", "сен", "окт", "ноя", "дек")
        return "$day ${monthdate[month - 1] } $year"
    }
    fun formatPrice(price: String) : String {
      return if ("₽" in price) {
          price

      } else {
          "$price ₽"
      }
    }
    fun sortBy() {
        _course.value = course.value.sortedByDescending { it.publishDate }
    }
    fun favourite(courseId: String) {
        viewModelScope.launch {
            val favourite =  shared.checkFavourite(courseId)
            if (favourite) {
                shared.deleteDavourite(courseId)

            } else {
                shared.upFavourite(courseId)
            }
        }
    }
    }
