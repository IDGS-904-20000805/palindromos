package com.example.palindromos.PrincipalActicity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.palindromos.R

class PrincipalActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_principal)

        val btnCheck = findViewById<Button>(R.id.btnCheck)
        val etInput = findViewById<EditText>(R.id.etInput)


        btnCheck.setOnClickListener {
            val input = etInput.text.toString().trim()

            if (input.isEmpty()) {
                Toast.makeText(this, "Ingresa una palabra", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val intent = Intent(this, resultadoActivity::class.java).apply {
                putExtra("palabra", input)
                putExtra("palindromoCheck", palindromoCheck(input))
            }


            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    private fun palindromoCheck(palabra: String): Boolean {
        val palabraMinusculas = palabra.lowercase()
        val textoSinEspacios = palabraMinusculas.replace(" ", "").lowercase()
        val palabraInvertida = textoSinEspacios.reversed()
        return textoSinEspacios == palabraInvertida
    }
}