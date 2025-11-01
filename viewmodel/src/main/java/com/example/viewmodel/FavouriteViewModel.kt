package com.example.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.network.Course
import com.example.network.CourseApi
import com.example.network.FormattedCourse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class FavouriteViewModel @Inject constructor(val shared: Shared, val api: CourseApi) : ViewModel() {
  private val _courseFiltr = MutableStateFlow<List<FormattedCourse>>(listOf())
    val courseFiltr: StateFlow<List<FormattedCourse>> = _courseFiltr.asStateFlow()
  fun filtrCousrse() {
    viewModelScope.launch {
      val allCourse = api.getCourse()
      val filte = allCourse.courses.filter { course -> shared.checkFavourite(course.id) }.map {
          course -> FormattedCourse(
        id = course.id, title = course.title,
        text = course.text,
        rate = course.rate,
        hasLike = course.hasLike,
        publishDate = course.publishDate,
        formattedDate = formatDate(course.startDate),
        formattedPrice = formatPrice(course.price)

      )
      }
      _courseFiltr.value = filte
    }

  }

  private fun formatPrice(price: String): String {
   return if ("₽" in price ) {
     price
   } else {
     "$price ₽"
   }
  }

  private fun formatDate(startDate: String): String {
 val parths = startDate.split("-")
    val year = parths[0]
    val month = parths[1].toInt()
    val day = parths[2]
    val monthNames = listOf(
      "янв", "фев", "мар", "апр", "май", "июн",
      "июл", "авг", "сен", "окт", "ноя", "дек"
    )
    return "$day ${monthNames[month - 1 ]} $year"
  }


}