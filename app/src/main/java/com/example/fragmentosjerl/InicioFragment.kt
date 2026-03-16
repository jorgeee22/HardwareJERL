package com.example.fragmentosjerl


import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.zxing.qrcode.encoder.QRCode
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanOptions

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [InicioFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class InicioFragment : Fragment(R.layout.fragment_inicio) {

    lateinit var tvQRLeido: TextView
    private val barcodeLauncher = registerForActivityResult(
        ScanContract()
    ) { result ->
        if (result.contents != null) {
            tvQRLeido.text = result.contents
        }
    }

    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        tvQRLeido = view.findViewById<TextView>(R.id.tvQRLeido)
        val btnQR = view.findViewById<Button>(R.id.btnQR)
        val tvUbicacion = view.findViewById<TextView>(R.id.tvUbicacion)
        val btnGPS = view.findViewById<Button>(R.id.btnGPS)

        btnQR.setOnClickListener {
            leerQR()
        }

        btnGPS.setOnClickListener {
            (activity as MainActivity).obtenerUbicacion { ubicacionObtenida ->
                tvUbicacion.text =
                    ubicacionObtenida.toString()
            }
        }

    }
        fun leerQR() {
            val options = ScanOptions()
            options.setDesiredBarcodeFormats(ScanOptions.QR_CODE)
            options.setPrompt("Escanea un código QR")
            options.setCameraId(0)
            options.setBeepEnabled(false)
            options.setOrientationLocked(false)

            barcodeLauncher.launch(options)
        }
    }
