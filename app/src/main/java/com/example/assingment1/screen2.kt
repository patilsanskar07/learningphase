package com.example.assingment1

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class screen2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_screen2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val app=findViewById<CardView>(R.id.cardview1)
        app.setOnClickListener {
            val intent= Intent(Intent.ACTION_VIEW)
            intent.data= Uri.parse("https://www.udemy.com/courses/development/mobile-apps/")
            startActivity(intent)
        }
        val web=findViewById<CardView>(R.id.cardview2)
        app.setOnClickListener {
            val intent= Intent(Intent.ACTION_VIEW)
            intent.data= Uri.parse("https://www.udemy.com/topic/web-development/")
            startActivity(intent)
        }
        val aids=findViewById<CardView>(R.id.cardview2)
        aids.setOnClickListener {
            val intent=Intent(Intent.ACTION_VIEW)
            intent.data=Uri.parse("https://www.udemy.com/course/aritificial-intelligence-machine-learning-comprehensive-guide-2024/?couponCode=CP251118BG1")
            startActivity(intent)
        }
        val block=findViewById<CardView>(R.id.cardview4)
        block.setOnClickListener {
            val intent=Intent(Intent.ACTION_VIEW)
            intent.data=Uri.parse("https://www.udemy.com/topic/blockchain/")
            startActivity(intent)
        }
        val call=findViewById<Button>(R.id.button2)
        call.setOnClickListener {
            val intent=Intent(Intent.ACTION_DIAL)
            val phoneNumber="tel:9999999999"
            intent.data=Uri.parse(phoneNumber)
            startActivity(intent)
            val numm= 12

        }
    }
}