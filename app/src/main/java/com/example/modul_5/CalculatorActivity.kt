package com.example.modul_5

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class CalculatorActivity : AppCompatActivity() {

    private lateinit var etNumber1: EditText
    private lateinit var etNumber2: EditText
    private lateinit var btnAdd: Button
    private lateinit var btnSubtract: Button
    private lateinit var btnMultiply: Button
    private lateinit var btnDivide: Button
    private lateinit var btnClear: Button
    private lateinit var tvResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calculator)

        // Inisialisasi semua view
        etNumber1 = findViewById(R.id.etNumber1)
        etNumber2 = findViewById(R.id.etNumber2)
        btnAdd = findViewById(R.id.btnAdd)
        btnSubtract = findViewById(R.id.btnSubtract)
        btnMultiply = findViewById(R.id.btnMultiply)
        btnDivide = findViewById(R.id.btnDivide)
        btnClear = findViewById(R.id.btnClear)
        tvResult = findViewById(R.id.tvResult)

        // Setup listener
        setupListeners()
    }

    private fun setupListeners() {
        btnAdd.setOnClickListener {
            calculate('+')
        }

        btnSubtract.setOnClickListener {
            calculate('-')
        }

        btnMultiply.setOnClickListener {
            calculate('*')
        }

        btnDivide.setOnClickListener {
            calculate('/')
        }

        btnClear.setOnClickListener {
            clearAll()
        }
    }

    private fun calculate(operator: Char) {
        val num1Str = etNumber1.text.toString()
        val num2Str = etNumber2.text.toString()

        if (num1Str.isEmpty() || num2Str.isEmpty()) {
            showToast("Harap isi kedua angka!")

            if (num1Str.isEmpty()) {
                etNumber1.error = "Isi angka pertama"
            }
            if (num2Str.isEmpty()) {
                etNumber2.error = "Isi angka kedua"
            }
            return
        }

        try {
            val num1 = num1Str.toDouble()
            val num2 = num2Str.toDouble()
            val result: Double

            when (operator) {
                '+' -> result = num1 + num2
                '-' -> result = num1 - num2
                '*' -> result = num1 * num2
                '/' -> {
                    if (num2 == 0.0) {
                        showToast("Tidak bisa membagi dengan nol!")
                        tvResult.text = "Error"
                        tvResult.setTextColor(Color.RED)
                        return
                    }
                    result = num1 / num2
                }
                else -> return
            }

            // Format hasil
            val formattedResult = if (result % 1 == 0.0) {
                result.toInt().toString()
            } else {
                String.format("%.2f", result)
            }

            tvResult.text = formattedResult
            tvResult.setTextColor(ContextCompat.getColor(this, R.color.teal_700))

            // Animasi sederhana
            tvResult.animate()
                .scaleX(1.2f)
                .scaleY(1.2f)
                .setDuration(150)
                .withEndAction {
                    tvResult.animate()
                        .scaleX(1f)
                        .scaleY(1f)
                        .setDuration(150)
                }

        } catch (e: NumberFormatException) {
            showToast("Format angka tidak valid!")
            tvResult.text = "Error"
            tvResult.setTextColor(Color.RED)
        }
    }

    private fun clearAll() {
        etNumber1.text.clear()
        etNumber2.text.clear()
        tvResult.text = "0"
        tvResult.setTextColor(ContextCompat.getColor(this, R.color.teal_700))
        etNumber1.error = null
        etNumber2.error = null
        etNumber1.requestFocus()
        showToast("Data telah dihapus")
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}