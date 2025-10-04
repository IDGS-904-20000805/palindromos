package com.example.palindromos.PrincipalActicity

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.palindromos.R

class resultadoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_resultado)

        val tvPalindromo = findViewById<TextView>(R.id.tvPalindromo)
        val tvOriginal = findViewById<TextView>(R.id.tvOriginal)
        val tvVolteado = findViewById<TextView>(R.id.tvVolteado)
        val tvVocales = findViewById<TextView>(R.id.tvVocales)
        val tvConsonantes = findViewById<TextView>(R.id.tvConsonante)


        val palabra = intent.getStringExtra("palabra").orEmpty()
        val palindromoCheck = intent.getBooleanExtra("palindromoCheck", false)

        if (palindromoCheck) {
            tvPalindromo.text = "$palabra es un palindromo"
            tvOriginal.text = "Original: $palabra"
            tvVolteado.text = "Reversa: ${palabra.reversed()}"

            val vocales = palabra.lowercase().filter { it in "aeiou" }
            val consonantes = palabra.lowercase().filter { it in "bcdfghjklmnñpqrstvwxyz" }

            tvVocales.text = "vocales: $vocales (${vocales.length})"
            tvConsonantes.text = "consonantes: ${consonantes.length}"
        } else {
            tvPalindromo.text = "$palabra no es un palindromo"

        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}