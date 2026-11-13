
package com.example.actividad3

import android.os.Bundle
import android.os.CountDownTimer
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Credenciales válidas (hardcodeadas)
    private val usuarioCorrecto = "admin"
    private val passwordCorrecto = "1234"

    // Contador de intentos
    private var intentosRestantes = 3

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Enlazar vistas
        val etUsuario = findViewById<EditText>(R.id.etUsuario)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnIngresar = findViewById<Button>(R.id.btnIngresar)
        val tvIntentos = findViewById<TextView>(R.id.tvIntentos)

        tvIntentos.text = "Intentos restantes: $intentosRestantes"

        btnIngresar.setOnClickListener {
            val userText = etUsuario.text.toString()
            val passText = etPassword.text.toString()

            if (userText == usuarioCorrecto && passText == passwordCorrecto) {
                // Éxito
                Toast.makeText(this, "¡Inicio de sesión exitoso!", Toast.LENGTH_SHORT).show()
                tvIntentos.text = "Acceso concedido"
                btnIngresar.isEnabled = false
                etUsuario.isEnabled = false
                etPassword.isEnabled = false
            } else {
                // Fallo: reducimos contador
                intentosRestantes--
                tvIntentos.text = "Intentos restantes: $intentosRestantes"
                Toast.makeText(this, "Credenciales incorrectas", Toast.LENGTH_SHORT).show()

                // Si se agotan los intentos, inhabilitar y activar el temporizador
                if (intentosRestantes <= 0) {
                    etUsuario.isEnabled = false
                    etPassword.isEnabled = false
                    btnIngresar.isEnabled = false
                    Toast.makeText(this, "Bloqueado por superar los intentos", Toast.LENGTH_LONG).show()

                    // Temporizador de 10 segundos (10000 ms) contando cada 1 segundo (1000 ms)
                    object : CountDownTimer(10000, 1000) {
                        override fun onTick(millisUntilFinished: Long) {
                            val segundosRestantes = millisUntilFinished / 1000
                            tvIntentos.text = "Bloqueado. Espera ${segundosRestantes}s"
                        }

                        override fun onFinish() {
                            // Reiniciamos los intentos y volvemos a habilitar los inputs
                            intentosRestantes = 3
                            etUsuario.isEnabled = true
                            etPassword.isEnabled = true
                            btnIngresar.isEnabled = true
                            tvIntentos.text = "Intentos restantes: $intentosRestantes"
                            Toast.makeText(this@MainActivity, "Inténtalo de nuevo", Toast.LENGTH_SHORT).show()
                        }
                    }.start()
                }
            }
        }
    }
}