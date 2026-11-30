package com.example.calculadoraimc

import com.example.calculadoraimc.datasource.Calculations
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CalculationsTest {

    private fun calcular(height: String, weight: String): Pair<String, Boolean> {
        var resultado: Pair<String, Boolean>? = null
        Calculations.calculateIMC(height, weight) { mensagem, erro ->
            resultado = mensagem to erro
        }
        return resultado!!
    }

    @Test
    fun campos_vazios_retornam_erro() {
        assertEquals("Preencha todos os campos!" to true, calcular("", ""))
        assertEquals("Preencha todos os campos!" to true, calcular("170", ""))
        assertEquals("Preencha todos os campos!" to true, calcular("", "70"))
    }

    @Test
    fun valor_invalido_retorna_erro() {
        assertEquals("Valores inválidos!" to true, calcular("170", "abc"))
        assertEquals("Valores inválidos!" to true, calcular("0", "70"))
    }

    @Test
    fun peso_normal() {
        val (mensagem, erro) = calcular("175", "70")
        assertFalse(erro)
        assertTrue(mensagem.endsWith("Peso Normal"))
    }

    @Test
    fun sobrepeso_com_virgula_no_peso() {
        val (mensagem, erro) = calcular("177", "82,98")
        assertFalse(erro)
        assertTrue(mensagem.endsWith("Sobrepeso"))
    }

    @Test
    fun valores_entre_faixas_nao_caem_em_obesidade_morbida() {
        // IMC ~ 24,98: está entre 24,9 e 25,0 e deve ser Peso Normal
        val (mensagem, _) = calcular("170", "72,2")
        assertTrue(mensagem.endsWith("Peso Normal"))
    }

    @Test
    fun classifica_demais_faixas() {
        assertTrue(calcular("170", "50").first.endsWith("Abaixo do peso"))
        assertTrue(calcular("170", "95").first.endsWith("Obesidade (Grau 1)"))
        assertTrue(calcular("170", "105").first.endsWith("Obesidade Severa (Grau 2)"))
        assertTrue(calcular("170", "130").first.endsWith("Obesidade Mórbida (Grau 3)"))
    }
}
