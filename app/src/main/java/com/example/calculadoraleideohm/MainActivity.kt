package com.example.calculadoraleideohm

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val editR = findViewById<EditText>(R.id.editResistencia)
        val editI = findViewById<EditText>(R.id.editCorrente)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val txtRes = findViewById<TextView>(R.id.txtResultadoOhm)

        btnCalcular.setOnClickListener {

            val resistencia = editR.text.toString().toDoubleOrNull() ?: 0.0
            val corrente = editI.text.toString().toDoubleOrNull() ?: 0.0

            val tensao = resistencia * corrente

            txtRes.text = "Tensão: $tensao V"
        }
    }
}