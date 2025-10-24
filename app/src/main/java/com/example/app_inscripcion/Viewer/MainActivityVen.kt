package com.example.app_inscripcion.Viewer

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.app_inscripcion.R

class MainActivityVen : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_ventana) // asegúrate que coincide con tu layout

        val tvProm = findViewById<TextView>(R.id.tvProm)
        val tvCarrera = findViewById<TextView>(R.id.tvCarrera)
        val tvPago = findViewById<TextView>(R.id.tvPago)
        val btnRegresar = findViewById<Button>(R.id.btnRegresar)

        // Leer extras del Intent
        val prom = intent.getStringExtra("promedio") ?: ""
        val pago = intent.getStringExtra("pago") ?: ""
        val carrera = intent.getStringExtra("carrera") ?: ""

        tvProm.text = "Promedio: $prom"
        tvCarrera.text = "Carrera: $carrera"
        tvPago.text = "Pago final: $pago"

        btnRegresar.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
