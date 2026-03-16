package com.example.fragmentosjerl

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment

class IMCFragment : Fragment(R.layout.fragment_i_m_c) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etPeso = view.findViewById<EditText>(R.id.etPeso)
        val etAltura = view.findViewById<EditText>(R.id.etAltura)
        val btnCalcular = view.findViewById<Button>(R.id.btnCalcular)
        val tvResultado = view.findViewById<TextView>(R.id.tvResultado)

        btnCalcular.setOnClickListener {
            val peso = etPeso.text.toString().toFloatOrNull()
            val altura = etAltura.text.toString().toFloatOrNull()

            if (peso != null && altura != null && altura > 0) {
                val imc = peso / (altura * altura)
                tvResultado.text = "IMC: %.2f".format(imc)


                (activity as MainActivity).mostrarMensaje("IMC calculado correctamente")
            } else {
                tvResultado.text = "Datos inválidos"
            }
        }
    }
}