package com.example.techlounge

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    var count = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val display = findViewById<TextView>(R.id.countText)
        val btnIn = findViewById<Button>(R.id.btnIn)
        val btnOut = findViewById<Button>(R.id.btnOut)

        btnIn.setOnClickListener {
            count++
            display.text = count.toString()
        }

        btnOut.setOnClickListener {
            if (count > 0) {
                count--
                display.text = count.toString()
            }
        }
    }
}