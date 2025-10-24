package com.example.app_inscripcion.Model

import com.example.app_inscripcion.Contract.InscripContract

class InscripModel : InscripContract.Model {
    override fun calcBeca(prom: Float, pago: Float): Float {
        return when {
            prom >= 9f -> pago * 0.60f
            prom >= 8f -> pago * 0.80f
            else -> pago
        }
    }

    // Validación simple: promedio entre 0 y 10 (ajusta según reglas)
    override fun validacion(prom: Float): Boolean {
        return prom >= 0f && prom <= 10f
    }
}
