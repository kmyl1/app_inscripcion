package com.example.app_inscripcion.Viewer

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.app_inscripcion.Contract.InscripContract
import com.example.app_inscripcion.Presenter.InscripPresenter
import com.example.app_inscripcion.R

class MainActivity : AppCompatActivity(), InscripContract.Viewer {

    private lateinit var presenter: InscripPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) // asegúrate que coincide con tu layout

        presenter = InscripPresenter(this)

        // Views (asegúrate que estos IDs existen en tu layout)
        val edtProm = findViewById<EditText>(R.id.etPromedio)
        val edtPago = findViewById<EditText>(R.id.etPago)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val btnVer = findViewById<Button>(R.id.btnVer)
        val spCarrera = findViewById<Spinner>(R.id.spCarrera)
        val adapter = ArrayAdapter.createFromResource(
            this,
            R.array.lista_carreras,
            android.R.layout.simple_spinner_item
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spCarrera.adapter = adapter

// Cuando necesites obtener la carrera seleccionada:
        val carreraSeleccionada = spCarrera.selectedItem.toString()


        // Si tu spinner no está poblado, poder poblarlo aquí:
        // val adapter = ArrayAdapter.createFromResource(this, R.array.carreras_array, android.R.layout.simple_spinner_item)
        // spnCarrera.adapter = adapter

        btnCalcular.setOnClickListener {
            val prom = edtProm.text.toString().toFloatOrNull() ?: -1f
            val pago = edtPago.text.toString().toFloatOrNull() ?: 0f
            presenter.calcBeca(prom, pago)
        }

        // Botón para ver la pantalla de resultados (MainActivityVen)
        btnVer.setOnClickListener {
            val prom = edtProm.text.toString()
            val pago = edtPago.text.toString()
            val carrera = spCarrera.selectedItem?.toString() ?: ""
            val intent = Intent(this, MainActivityVen::class.java)
            intent.putExtra("promedio", prom)
            intent.putExtra("pago", pago)
            intent.putExtra("carrera", carrera)
            startActivity(intent)
        }
    }

    // Estas dos funciones implementan InscripContract.Viewer
    override fun showBeca(beca: Float) {
        // Muestra en un Toast y también en un diálogo o TextView si quieres
        Toast.makeText(this, "Pago final: ${"%.2f".format(beca)}", Toast.LENGTH_LONG).show()
    }

    override fun showError(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_LONG).show()
    }
}
