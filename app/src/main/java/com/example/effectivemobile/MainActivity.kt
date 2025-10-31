package com.example.effectivemobile

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

import androidx.lifecycle.lifecycleScope
import com.example.network.FormattedCourse
import com.example.viewmodel.Shared
import com.example.viewmodel.helperView
import kotlinx.coroutines.delay

import kotlinx.coroutines.launch
import javax.inject.Inject

class MainActivity : AppCompatActivity() {
    @Inject
    lateinit var viewModel: helperView
    @Inject
    lateinit var shared: Shared
    private var formatCourse = mutableListOf<FormattedCourse>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.mainactivity)

        (application as MyApplication).appComponent.inject(this)
        color()
        sortBy()
        viewModel.loadCourse()
        observer()
        val vector1: ImageView = findViewById(R.id.vector1)
        vector1.setOnClickListener {
            val intent = Intent(this, FavouriteActivity::class.java)
            startActivity(intent)
        }
    }





    private fun observer() {
        lifecycleScope.launch {
            viewModel.course.collect { courses -> formatCourse.clear()
            formatCourse.addAll(courses)
                showCourse()
            }

        }
    }

    private fun showCourse() {
        val containerOne: RelativeLayout = findViewById(R.id.course_1)
        val containerTwo : RelativeLayout = findViewById(R.id.course_2)
        val containerThree : RelativeLayout = findViewById(R.id.course_3)
        val title1 = findViewById<TextView>(R.id.title)
        val price1 = findViewById<TextView>(R.id.price)
        val text1 = findViewById<TextView>(R.id.description)
        val date1 = findViewById<TextView>(R.id.some_id11)
        val rate1 = findViewById<TextView>(R.id.some_id)

        val title2 = findViewById<TextView>(R.id.title6)
        val price2 = findViewById<TextView>(R.id.price2)
        val text2 = findViewById<TextView>(R.id.description2)
        val date2 = findViewById<TextView>(R.id.some_id2)
        val rate2 = findViewById<TextView>(R.id.some_id10)

        val title3 = findViewById<TextView>(R.id.title2)
        val price3 = findViewById<TextView>(R.id.price_005)
        val text3 = findViewById<TextView>(R.id.description_02)
        val date3 = findViewById<TextView>(R.id.some_id5)
        val rate3 = findViewById<TextView>(R.id.some_id4)

        if (formatCourse.size >= 1 ) {
val course = formatCourse[0]
            val courseId = course.id

title1.text = course.title
            price1.text = course.formattedPrice
            text1.text = course.text
            date1.text = course.formattedDate
            rate1.text = course.rate
            val imageViewsaved: ImageView = findViewById(R.id.imageViewsaved)

           fun updateFavoriteColor() {
               val favoutire = shared.checkFavourite(courseId)
              if (favoutire) {
                  imageViewsaved.setColorFilter(Color.parseColor("#12B956"))
              } else {
                  imageViewsaved.setColorFilter(Color.parseColor("#FFFFFF"))
              }

            }
            updateFavoriteColor()
imageViewsaved.setOnClickListener {

    viewModel.favourite(courseId)
    lifecycleScope.launch {
        delay(100)
        updateFavoriteColor()
    }
}
        }
        if (formatCourse.size >= 2) {
            val course = formatCourse[1]
            val courseId = course.id
            title2.text = course.title
            price2.text = course.formattedPrice
            text2.text = course.text
            date2.text = course.formattedDate
            rate2.text = course.rate
            val imageView10: ImageView = findViewById(R.id.imageView10)
            fun updateFavouriteColor() {
                val favoutire = shared.checkFavourite(courseId)

                if (favoutire) {
                    imageView10.setColorFilter(Color.parseColor("#12B956"))
                } else {
                    imageView10.setColorFilter(Color.parseColor("#FFFFFF"))
                }

            }
            updateFavouriteColor()
            imageView10.setOnClickListener {
             viewModel.favourite(courseId)
                lifecycleScope.launch {
                    delay(100)
                    updateFavouriteColor()
                }
            }
        }
        if (formatCourse.size >= 3 ) {
            val course = formatCourse[2]
            val courseId = course.id
            title3.text = course.title
            price3.text = course.formattedPrice
            text3.text = course.text
            date3.text = course.formattedDate
            rate3.text = course.rate
            val imageView13: ImageView = findViewById(R.id.imageView13)
            fun updateColor() {
                val favoutire = shared.checkFavourite(courseId)
                if (favoutire) {
                    imageView13.setColorFilter(Color.parseColor("#12B956"))
                } else {
                    imageView13.setColorFilter(Color.parseColor("#FFFFFF"))
                }
            }
           updateColor()
            imageView13.setOnClickListener {
                viewModel.favourite(courseId)
                lifecycleScope.launch {
                    delay(100)
                    updateColor()
                }
            }
        }

    }

    private fun sortBy() {
        val imageView: ImageView = findViewById(R.id.imageView)
        imageView.setOnClickListener {
            viewModel.sortBy()
        }
    }

    private fun color() {
        val house: ImageView = findViewById(R.id.house)
        val label_text = findViewById<TextView>(R.id.label_text)
        val state_layer05: RelativeLayout = findViewById(R.id.state_layer05)

        val vector1: ImageView = findViewById(R.id.vector1)
        val label_text_favorite = findViewById<TextView>(R.id.label_text_favorite)

        val vector: ImageView = findViewById(R.id.vector)
        val label_text_account = findViewById<TextView>(R.id.label_text_account)
        fun backround() {
            house.setColorFilter(Color.parseColor("#12B956"))
            label_text.setTextColor(Color.parseColor("#12B956"))
            state_layer05.setBackgroundResource(R.drawable.button_fone)

            vector1.setColorFilter(Color.parseColor("#FFFFFF"))
            label_text_favorite.setTextColor(Color.parseColor("#FFFFFF"))

            vector.setColorFilter(Color.parseColor("#FFFFFF"))
            label_text_account.setTextColor(Color.parseColor("#FFFFFF"))
        }

        backround()
    }

}

