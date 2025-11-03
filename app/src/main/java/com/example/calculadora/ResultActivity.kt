package com.example.calculadora

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val nombre = intent.getStringExtra("nombre") ?: "(Sin nombre)"
        val salarioBruto = intent.getDoubleExtra("salarioBruto", 0.0)
        val salarioNeto = intent.getDoubleExtra("salarioNeto", 0.0)
        val irpf = intent.getDoubleExtra("irpf", 0.0)
        val deducciones = intent.getDoubleExtra("deducciones", 0.0)

        val tvResultado = findViewById<TextView>(R.id.tvResultado)
        val textoResultado = """
            Nombre: $nombre
            Salario Bruto: %.2f €
            IRPF: %.2f %%
            Deducciones: %.2f €
            Salario Neto: %.2f €
        """.trimIndent().format(salarioBruto, irpf, deducciones, salarioNeto)

        tvResultado.text = textoResultado
    }
}
