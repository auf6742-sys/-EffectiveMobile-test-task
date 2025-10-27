package com.example.effectivemobile

import android.content.Intent
import android.os.Bundle
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity


class OnboardingActivity :  AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.onbording)
        val statetext = findViewById<TextView>(R.id.title)
        val button1: RelativeLayout = findViewById(R.id.button1)
        val button2:RelativeLayout = findViewById(R.id.button2)
        val button3: RelativeLayout = findViewById(R.id.button3)
        val button4: RelativeLayout = findViewById(R.id.button4)
        val button5: RelativeLayout = findViewById(R.id.button5)
        val button6: RelativeLayout = findViewById(R.id.button6)
        val button7: RelativeLayout = findViewById(R.id.buttongif)
        val button8: RelativeLayout = findViewById(R.id.buttongif2)
        val button9:RelativeLayout = findViewById(R.id.buttongif3)
        val button10: RelativeLayout = findViewById(R.id.buttonvxod)
        val button11: RelativeLayout = findViewById(R.id.state_layer)
        val button12: RelativeLayout = findViewById(R.id.buttonff)
        val button13: RelativeLayout = findViewById(R.id.state_layer2)
        val button14: RelativeLayout = findViewById(R.id.button8)
        val button15: RelativeLayout= findViewById(R.id.button9)
        val button16: RelativeLayout = findViewById(R.id.state_layer10)
        val button17: RelativeLayout = findViewById(R.id.button11)
        val buttonvxod: RelativeLayout = findViewById(R.id.button)

        button1.setOnClickListener { }
        button2.setOnClickListener { }
        button3.setOnClickListener { }
        button4.setOnClickListener { }
        button5.setOnClickListener { }
        button6.setOnClickListener { }
        button7.setOnClickListener { }
        button8.setOnClickListener { }
        button9.setOnClickListener { }
        button10.setOnClickListener { }
        button11.setOnClickListener { }
        button12.setOnClickListener { }
        button13.setOnClickListener { }
        button14.setOnClickListener { }
        button15.setOnClickListener { }
        button16.setOnClickListener { }
        button17.setOnClickListener { }

        buttonvxod.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }

    }
}