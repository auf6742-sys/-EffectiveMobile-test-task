package com.example.effectivemobile

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.ImageView

import android.widget.RelativeLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.network.FormattedCourse
import com.example.viewmodel.FavouriteViewModel
import com.example.viewmodel.Shared
import kotlinx.coroutines.launch
import javax.inject.Inject

class FavouriteActivity: AppCompatActivity() {
    @Inject
     lateinit var viewModel: FavouriteViewModel

    @Inject
    lateinit var shared: Shared
    private var formatCourse = mutableListOf<FormattedCourse>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.favouriteactivity)
        (application as MyApplication).appComponent.inject(this)
        viewModel.filtrCousrse()
        observer()
        color()

    }

    private fun color() {
        val house: ImageView = findViewById(R.id.house)
       house.setColorFilter(Color.parseColor("#FFFFFF"))
        val state_layer_favorite : RelativeLayout = findViewById(R.id.state_layer_favorite)


        val vector1: ImageView = findViewById(R.id.vector1)
        val label_text_favorite = findViewById<TextView>(R.id.label_text_favorite)
        vector1.setColorFilter(Color.parseColor("#12B956"))
        label_text_favorite.setTextColor(Color.parseColor("#12B956"))
        state_layer_favorite.setBackgroundResource(R.drawable.button_fone)
        house.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

    }

    private fun observer() {
        lifecycleScope.launch {
            viewModel.courseFiltr.collect { filte ->
                formatCourse.clear()
                formatCourse.addAll(filte)

                update()
            }
        }
    }

    private fun update() {
        val containerOne: RelativeLayout = findViewById(R.id.course_1)
        val containerTwo: RelativeLayout = findViewById(R.id.course_2)
        val containerThree: RelativeLayout = findViewById(R.id.course_3)

        containerOne.visibility = View.GONE
        containerTwo.visibility = View.GONE
        containerThree.visibility = View.GONE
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
        if (formatCourse.size >= 1) {
            val course = formatCourse[0]


            title1.text = course.title
            price1.text = course.formattedPrice
            text1.text = course.text
            date1.text = course.formattedDate
            rate1.text = course.rate
            val imageViewsaved: ImageView = findViewById(R.id.imageViewsaved)
            imageViewsaved.setColorFilter(Color.parseColor("#12B956"))
            containerOne.visibility = View.VISIBLE
        }
        if (formatCourse.size >= 2) {
            val course = formatCourse[1]


            title2.text = course.title
            price2.text = course.formattedPrice
            text2.text = course.text
            date2.text = course.formattedDate
            rate2.text = course.rate
            val imageView10: ImageView = findViewById(R.id.imageView10)
            imageView10.setColorFilter(Color.parseColor("#12B956"))
            containerTwo.visibility = View.VISIBLE
        }
        if (formatCourse.size >= 3) {
            val course = formatCourse[2]


            title3.text = course.title
            price3.text = course.formattedPrice
            text3.text = course.text
            date3.text = course.formattedDate
            rate3.text = course.rate
            val imageView13: ImageView = findViewById(R.id.imageView13)
            imageView13.setColorFilter(Color.parseColor("#12B956"))
            containerThree.visibility = View.VISIBLE
        }
    }
}