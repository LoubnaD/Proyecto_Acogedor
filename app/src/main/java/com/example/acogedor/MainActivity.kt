package com.example.acogedor


import android.content.Intent
import android.view.animation.AnimationUtils

import androidx.compose.animation.core.animate
import android.os.Handler

import android.os.Bundle
import android.os.Looper
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val circulo = findViewById<ImageView>(R.id.circulo)
        val titulo = findViewById<TextView>(R.id.titulo)

        // Empezar desde pequeño
        circulo.scaleX = 0f
        circulo.scaleY = 0f
        titulo.scaleX = 0f
        titulo.scaleY = 0f

        circulo.post {
            // Obtener dimensiones de la pantalla
            val screenWidth = resources.displayMetrics.widthPixels.toFloat()
            val screenHeight = resources.displayMetrics.heightPixels.toFloat()

            val centerX = circulo.x + circulo.width / 2f
            val centerY = circulo.y + circulo.height / 2f

            // Calcular distancias a las 4 esquinas
            val distTopLeft = Math.hypot(centerX.toDouble(), centerY.toDouble())
            val distTopRight = Math.hypot((screenWidth - centerX).toDouble(), centerY.toDouble())
            val distBottomLeft = Math.hypot(centerX.toDouble(), (screenHeight - centerY).toDouble())
            val distBottomRight =
                Math.hypot((screenWidth - centerX).toDouble(), (screenHeight - centerY).toDouble())

            val maxDistance =
                maxOf(distTopLeft, distTopRight, distBottomLeft, distBottomRight).toFloat()

            // Escala final del círculo (multiplicador para cubrir toda la pantalla)
            val escalaCirculo = (maxDistance * 2.2f) / circulo.width
            // Escala final del título (ajústalo a tu gusto)
            val escalaTitulo = 2f

            // Animar el círculo
            circulo.animate()
                .scaleX(escalaCirculo)
                .scaleY(escalaCirculo)
                .setDuration(1300)
                .start()

            // Animar el título
            titulo.animate()
                .scaleX(escalaTitulo)
                .scaleY(escalaTitulo)
                .setDuration(1200)
                .start()
        }
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, SegundaActivity::class.java)
            startActivity(intent)
            finish() // opcional: cierra MainActivity
        }, 3000) // 3000 ms = 3 segundos
    }
}