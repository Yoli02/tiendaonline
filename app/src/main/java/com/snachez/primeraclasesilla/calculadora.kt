package com.snachez.primeraclasesilla

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class calculadora: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val n1=findViewById<EditText>(R.id.txt_n1)
        val n2=findViewById<EditText>(R.id.txt_n2)
        val r=findViewById<TextView>(R.id.txt_r)
        val btn_sumar=findViewById<Button>(R.id.btn_sumar)
        val btn_r=findViewById<Button>(R.id.btn_restar)
        val btn_multi=findViewById<Button>(R.id.btn_multiplicar)
        val btn_divi=findViewById<Button>(R.id.btn_dividir)

        //boton sumar

        btn_sumar.setOnClickListener {
            val num1 = n1.text.toString().toIntOrNull() ?: 0
            val num2 = n2.text.toString().toIntOrNull() ?: 0
            val resultado = sumar(num1, num2)
            r.text = "La suma es: $resultado"
        }
        //boton restar

        btn_r.setOnClickListener {
            val num1 = n1.text.toString().toIntOrNull() ?: 0
            val num2 = n2.text.toString().toIntOrNull() ?: 0
            val resultado2 = restar(num1, num2)
            r.text = "La resta es: $resultado2"
        }
        //boton multiplicar

        btn_multi.setOnClickListener {
            val num1 = n1.text.toString().toIntOrNull() ?: 0
            val num2 = n2.text.toString().toIntOrNull() ?: 0
            val resultado3 = multiplicar(num1, num2)
            r.text = "La multiplicacion es: $resultado3"
        }
        //boton dividir

        btn_divi.setOnClickListener {
            val num1 = n1.text.toString().toIntOrNull() ?: 0
            val num2 = n2.text.toString().toIntOrNull() ?: 0
            val resultado4 = dividir(num1, num2)
            r.text = "La divicion es: $resultado4"
        }

    }
    private fun sumar(a: Int, b: Int): Int {
        return a + b
    }

    private fun restar(a: Int, b: Int): Int {
        return a - b
    }

    private fun multiplicar(a: Int, b: Int): Int {
        return a * b
    }

    private fun dividir(a: Int, b: Int): Int {
        return a / b
    }
}