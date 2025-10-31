package com.example.effectivemobile

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Patterns
import android.widget.EditText
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class LoginActivity: AppCompatActivity() {
    private lateinit var buttonemail: EditText
    private lateinit var buttonparol: EditText
    private lateinit var buttonvxod: RelativeLayout
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.loginactivity)
        buttonemail = findViewById(R.id.buttonemail)
        buttonparol = findViewById(R.id.buttonparol)
        buttonvxod = findViewById(R.id.button1)
        val buttonsikVK: RelativeLayout = findViewById(R.id.button001)
        val buttonsikOK: RelativeLayout = findViewById(R.id.button002)
        val staticktext1 = findViewById<TextView>(R.id.AndroidHeadline)
        val staticktext2 = findViewById<TextView>(R.id.AndroidTitlemedium1)
        val staticktext3 = findViewById<TextView>(R.id.AndroidTitlemedium2)
        val staticktext5 = findViewById<TextView>(R.id.action)
        val staticktext6 = findViewById<TextView>(R.id.action2)
buttonvxod.isEnabled = false
        buttonvxod.isClickable = false
buttonvxod.alpha = 0.5f
        val textWatcher = object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                pusk()
            }

            override fun beforeTextChanged(
                s: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {

            }

            override fun onTextChanged(
                s: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {

            }

        }
        buttonemail.addTextChangedListener(textWatcher)
        buttonparol.addTextChangedListener(textWatcher)


        buttonsikVK.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://vk.com/"))
            startActivity(intent)
        }
        buttonsikOK.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW,Uri.parse("https://ok.ru/"))
            startActivity(intent)
        }
        buttonvxod.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }



    }
    private fun check(): Boolean {
      val email = buttonemail.text.toString().trim()
        val password = buttonparol.text.toString().trim()
        return email != "" && password != "" && Patterns.EMAIL_ADDRESS.matcher(email).matches()
                && email.substringBefore("@").all { it.isLetter() }
                && email.substringAfter("@").substringBeforeLast(".").all { it.isLetter() }
                && email.substringAfterLast(".").all { it.isLetter() }
    }
    private fun pusk() {
        val isEnable = check()
        buttonvxod.isEnabled = isEnable
        buttonvxod.isClickable = isEnable
        buttonvxod.alpha = if (isEnable) 1.0f else 0.5f
    }
}