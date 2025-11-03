package com.example.calculadora

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etSalarioBruto = findViewById<EditText>(R.id.etSalarioBruto)
        val etIrpf = findViewById<EditText>(R.id.etIrpf)
        val etDeducciones = findViewById<EditText>(R.id.etDeducciones)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)

        btnCalcular.setOnClickListener {
            val nombre = etNombre.text.toString()
            val salarioBruto = etSalarioBruto.text.toString().toDoubleOrNull() ?: 0.0
            val irpf = etIrpf.text.toString().toDoubleOrNull() ?: 0.0
            val deducciones = etDeducciones.text.toString().toDoubleOrNull() ?: 0.0

            val salarioNeto = salarioBruto - (salarioBruto * irpf / 100) - deducciones

            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("nombre", nombre)
            intent.putExtra("salarioBruto", salarioBruto)
            intent.putExtra("salarioNeto", salarioNeto)
            intent.putExtra("irpf", irpf)
            intent.putExtra("deducciones", deducciones)
            startActivity(intent)
        }
    }
}
