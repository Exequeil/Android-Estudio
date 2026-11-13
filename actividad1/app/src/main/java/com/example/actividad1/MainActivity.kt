package com.example.actividad1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.view.View
import android.widget.Button
import android.widget.TextView


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnMostrar = findViewById<Button>(R.id.btnMostrar)
        val tvMensaje = findViewById<TextView>(R.id.tvMensaje)

        btnMostrar.setOnClickListener {
            tvMensaje.visibility = View.VISIBLE
        }
    }
}