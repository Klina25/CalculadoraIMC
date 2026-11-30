package com.example.calculadoraimc.datasource

import java.util.Locale

object Calculations {

    /**
     * Calcula o IMC (peso / altura²) e devolve, pelo callback [response],
     * a mensagem a ser exibida e se ela representa um erro.
     *
     * @param height altura em centímetros (ex.: "165")
     * @param weight peso em quilos, aceita vírgula ou ponto (ex.: "70,50")
     */
    fun calculateIMC(height: String, weight: String, response: (String, Boolean) -> Unit) {
        if (height.isNotEmpty() && weight.isNotEmpty()) {

            val weightFormatted = weight.replace(",", ".").toDoubleOrNull()
            val heightFormatted = height.toDoubleOrNull()

            if (weightFormatted != null && heightFormatted != null && heightFormatted > 0) {

                val imc = weightFormatted / (heightFormatted / 100 * heightFormatted / 100)
                val imcFormatted = String.format(Locale.getDefault(), "%.2f", imc)

                when {
                    imc < 18.5 -> response("IMC: $imcFormatted\nAbaixo do peso", false)
                    imc < 25.0 -> response("IMC: $imcFormatted\nPeso Normal", false)
                    imc < 30.0 -> response("IMC: $imcFormatted\nSobrepeso", false)
                    imc < 35.0 -> response("IMC: $imcFormatted\nObesidade (Grau 1)", false)
                    imc < 40.0 -> response("IMC: $imcFormatted\nObesidade Severa (Grau 2)", false)
                    else -> response("IMC: $imcFormatted\nObesidade Mórbida (Grau 3)", false)
                }
            } else {
                response("Valores inválidos!", true)
            }
        } else {
            response("Preencha todos os campos!", true)
        }
    }
}
