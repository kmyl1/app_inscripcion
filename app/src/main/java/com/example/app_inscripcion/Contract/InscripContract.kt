package com.example.app_inscripcion.Contract

interface InscripContract {
    interface Model {
        fun calcBeca(prom: Float, pago: Float): Float
        fun validacion(prom: Float): Boolean
    }

    interface Viewer {
        fun showBeca(beca: Float)
        fun showError(msg: String)
    }

    interface Presenter {
        fun calcBeca(prom: Float, pago: Float)
    }
}
