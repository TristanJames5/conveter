package com.example.converterbyjaylo;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText inputValue = findViewById(R.id.inputValue);
        RadioButton radioGramToKg = findViewById(R.id.radioGramToKg);
        Button btnConvert = findViewById(R.id.btnConvert);
        TextView resultText = findViewById(R.id.resultText);

        btnConvert.setOnClickListener(v -> {
            String inputText = inputValue.getText().toString();
            if (!inputText.isEmpty()) {
                try {
                    double value = Double.parseDouble(inputText);
                    double result;
                    if (radioGramToKg.isChecked()) {
                        result = value / 1000; // grams to kg
                    } else {
                        result = value * 1000; // kg to grams
                    }
                    resultText.setText("Result: " + result);
                } catch (NumberFormatException e) {
                    Toast.makeText(this, "Please enter a valid number", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Please enter a value", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
