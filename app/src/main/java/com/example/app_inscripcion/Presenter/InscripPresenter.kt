package com.example.app_inscripcion.Presenter

import com.example.app_inscripcion.Contract.InscripContract
import com.example.app_inscripcion.Model.InscripModel

class InscripPresenter(private val viewer: InscripContract.Viewer) : InscripContract.Presenter {

    private val model: InscripContract.Model = InscripModel()

    override fun calcBeca(prom: Float, pago: Float) {
        if (!model.validacion(prom)) {
            viewer.showError("Promedio inválido (debe estar entre 0.0 y 10.0)")
            return
        }
        val resultado = model.calcBeca(prom, pago)
        viewer.showBeca(resultado)
    }
}
