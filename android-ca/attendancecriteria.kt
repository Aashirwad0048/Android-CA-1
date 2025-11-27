package com.example.firstproject

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class attendancecriteria : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_attendancecriteria)
        val etName: EditText = findViewById(R.id.etName)
        val etReg: EditText = findViewById(R.id.etReg)
        val etTotal: EditText = findViewById(R.id.etTotal)
        val etAttended: EditText = findViewById(R.id.etAttended)
        val btnCheck: Button = findViewById(R.id.btnCheck)
        val tvResult: TextView = findViewById(R.id.tvResult)

        btnCheck.setOnClickListener {

            val name = etName.text.toString()
            val reg = etReg.text.toString()
            val totalStr = etTotal.text.toString()
            val attendedStr = etAttended.text.toString()

            if (name == "" || reg == "" || totalStr == "" || attendedStr == "") {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            } else {
                val total = totalStr.toInt()
                val attended = attendedStr.toInt()

                if (total <= 0) {
                    Toast.makeText(this, "Total must be greater than 0", Toast.LENGTH_SHORT).show()
                } else if (attended < 0) {
                    Toast.makeText(this, "Attended cannot be negative", Toast.LENGTH_SHORT).show()
                } else if (attended > total) {
                    Toast.makeText(this, "Invalid input: attended > total", Toast.LENGTH_SHORT).show()
                } else {
                    val percent = (attended * 100) / total
                    if (percent >= 75) {
                        tvResult.text = "Eligible"
                    } else {
                        tvResult.text = "Non-Eligible"
                    }
                }
            }
        }
    }
    }