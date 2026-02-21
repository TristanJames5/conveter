package com.example.converterbyjaylo

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputValue = findViewById<EditText>(R.id.inputValue)
        val radioGramToKg = findViewById<RadioButton>(R.id.radioGramToKg)
        val btnConvert = findViewById<Button>(R.id.btnConvert)
        val resultText = findViewById<TextView>(R.id.resultText)

        btnConvert.setOnClickListener {
            val value = inputValue.text.toString().toDoubleOrNull()
            if (value != null) {
                val result = if (radioGramToKg.isChecked) {
                    value / 1000 // grams to kg
                } else {
                    value * 1000 // kg to grams
                }
                resultText.text = "Result: $result"
            } else {
                Toast.makeText(this, "Please enter a valid number", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
