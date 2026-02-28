package com.example.acogedor

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class SegundaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.segundo_main)

        val boton = findViewById<Button>(R.id.b1)

        boton.setOnClickListener {
            // Abrir TercerActivity
            val intent = Intent(this, TercerActivity::class.java)
            startActivity(intent)
        }
    }
}

