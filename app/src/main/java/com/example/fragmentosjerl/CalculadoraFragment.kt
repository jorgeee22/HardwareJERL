package com.example.fragmentosjerl

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

class CalculadoraFragment : Fragment(R.layout.fragment_calculadora) {

    private lateinit var pantalla: TextView
    private var textoPantalla = ""
    private var numeroAnterior = 0
    private var operador = ""

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        pantalla = view.findViewById(R.id.Pantalla)

        val botonesNumeros = listOf(
            R.id.btn0 to "0",
            R.id.btn1 to "1",
            R.id.btn2 to "2",
            R.id.btn3 to "3",
            R.id.btn4 to "4",
            R.id.btn5 to "5",
            R.id.btn6 to "6",
            R.id.btn7 to "7",
            R.id.btn8 to "8",
            R.id.btn9 to "9"
        )

        val btnPlus = view.findViewById<Button>(R.id.btnMas)
        val btnMinus = view.findViewById<Button>(R.id.btnLess)
        val btnMul = view.findViewById<Button>(R.id.btnX)
        val btnDivide = view.findViewById<Button>(R.id.btnDivide)
        val btnEqual = view.findViewById<Button>(R.id.btnEqual)
        val btnClear = view.findViewById<Button>(R.id.btnClear)
        val btnDot = view.findViewById<Button>(R.id.Dot)
        val btnPop = view.findViewById<Button>(R.id.Pop)

        btnPlus.setOnClickListener { selectOperator("+") }
        btnMinus.setOnClickListener { selectOperator("-") }
        btnMul.setOnClickListener { selectOperator("*") }
        btnDivide.setOnClickListener { selectOperator("÷") }
        btnEqual.setOnClickListener { calcularResultado() }
        btnClear.setOnClickListener { clearScreen() }
        btnDot.setOnClickListener { addDecimal() }
        btnPop.setOnClickListener { deleteLast() }

        for ((id, valor) in botonesNumeros) {
            view.findViewById<Button>(id).setOnClickListener {
                addNumber(valor)
            }
        }
    }

    private fun addNumber(numero: String) {
        textoPantalla = if (textoPantalla == "0") numero else textoPantalla + numero
        pantalla.text = textoPantalla
    }

    private fun selectOperator(op: String) {
        if (textoPantalla.isNotEmpty()) {
            numeroAnterior = textoPantalla.toDouble().toInt()
            operador = op
            textoPantalla = ""
            pantalla.text = "0"
        }
    }

    private fun calcularResultado() {
        if (textoPantalla.isEmpty()) return

        val numeroActual = textoPantalla.toFloat()
        val anterior = numeroAnterior.toFloat()
        val resultado = when (operador) {
            "+" -> anterior + numeroActual
            "-" -> anterior - numeroActual
            "*" -> anterior * numeroActual
            "÷" -> anterior / numeroActual
            else -> 0f
        }

        pantalla.text = resultado.toString()
        textoPantalla = resultado.toString()
        operador = ""
    }

    private fun clearScreen() {
        textoPantalla = ""
        numeroAnterior = 0
        operador = ""
        pantalla.text = "0"
    }

    private fun addDecimal() {
        if (!textoPantalla.contains(".")) {
            textoPantalla = if (textoPantalla.isEmpty()) "0." else "$textoPantalla."
            pantalla.text = textoPantalla
        }
    }

    private fun deleteLast() {
        if (textoPantalla.isNotEmpty()) {
            textoPantalla = textoPantalla.dropLast(1)
            pantalla.text = if (textoPantalla.isEmpty()) "0" else textoPantalla
        }
    }
}