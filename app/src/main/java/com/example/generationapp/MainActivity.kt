package com.example.generationapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

   // declare my variable
    var birthday = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // gae id from my activity main
        val editYear = findViewById<EditText>(R.id.editYear)
        val txtDisplay = findViewById<TextView>(R.id.txtDisplay)
        val btnResult = findViewById<Button>(R.id.btnResult)

        // added button
        btnResult?.setOnClickListener {

            //Read from thr editText, convert to string then integer
            birthday = editYear.text.toString().toInt()
            
            when (birthday){
                in 1949..1964 -> txtDisplay.text = "Baby Boomer"
                in 1964..1980 -> txtDisplay.text = "Generation "
                in 1981..1994  -> txtDisplay.text = "Millennial"
                in 1997.. 2012 -> txtDisplay.text ="Generation z"
                in 2013..2025 -> txtDisplay.text =" Generaton Alpha"
                else -> txtDisplay.text = "Please enter the valid brirth year"

            }
        }



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}