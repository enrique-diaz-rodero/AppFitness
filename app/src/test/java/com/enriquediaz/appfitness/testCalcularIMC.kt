package com.enriquediaz.appfitness

import com.enriquediaz.appfitness.tools.CalcularIMC
import org.junit.Assert
import org.junit.Test

class testCalcularIMC {
    @Test
    fun calcularIMCPesNormal() {
        var pesActual = 75.0
        var alçada = 175
        var imc = CalcularIMC.calcularIMC(pesActual, alçada)
        Assert.assertEquals(24.49, imc,  0.01)
    }

    @Test
    fun calcularIMCPesInferiorCero() {
        var pesActual = -1.0
        var alçada = 175
        var imc = CalcularIMC.calcularIMC(pesActual, alçada)
        Assert.assertEquals(0.0, imc,  0.01)
    }

    @Test
    fun calcularIMCAlçadaInferiorCero() {
        var pesActual = 75.0
        var alçada = -1
        var imc = CalcularIMC.calcularIMC(pesActual, alçada)
        Assert.assertEquals(0.0, imc,  0.01)
    }
}