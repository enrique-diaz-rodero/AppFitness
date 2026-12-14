package com.enriquediaz.appfitness

import com.enriquediaz.appfitness.tools.CalcularIMC
import org.junit.Assert.assertEquals
import org.junit.Test

class testCalcularIMC {
    @Test
    fun calcularIMCPesNormal() {
        var pesActual = 75.0
        var alçada = 175
        var imc = CalcularIMC.calcularIMC(pesActual, alçada)
        assertEquals(24.49, imc,  0.01)
    }

    @Test
    fun calcularIMCPesInferiorCero() {
        var pesActual = -1.0
        var alçada = 175
        var imc = CalcularIMC.calcularIMC(pesActual, alçada)
        assertEquals(0.0, imc,  0.01)
    }

    @Test
    fun calcularIMCAlçadaInferiorCero() {
        var pesActual = 75.0
        var alçada = -1
        var imc = CalcularIMC.calcularIMC(pesActual, alçada)
        assertEquals(0.0, imc,  0.01)
    }

    @Test
    fun calcularIMCPesZero() {
        val imc = CalcularIMC.calcularIMC(0.0, 175)
        assertEquals(0.0, imc, 0.01)
    }

    @Test
    fun calcularIMCAlçadaZero() {
        val imc = CalcularIMC.calcularIMC(70.0, 0)
        assertEquals(0.0, imc, 0.01)
    }
}