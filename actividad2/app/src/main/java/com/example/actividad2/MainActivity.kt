package com.example.actividad2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Enlazar vistas
        val etNumero1 = findViewById<EditText>(R.id.etNumero1)
        val etNumero2 = findViewById<EditText>(R.id.etNumero2)
        val btnSumar = findViewById<Button>(R.id.btnSumar)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)

        // Evento del botón
        btnSumar.setOnClickListener {
            // Obtener texto y convertir a Double (maneja decimales y vacíos con seguridad)
            val num1 = etNumero1.text.toString().toDoubleOrNull() ?: 0.0
            val num2 = etNumero2.text.toString().toDoubleOrNull() ?: 0.0

            val suma = num1 + num2

            // Mostrar resultado
            tvResultado.text = "Resultado: $suma"
        }
    }
}