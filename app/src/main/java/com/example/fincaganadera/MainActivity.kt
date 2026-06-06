package com.example.fincaganadera

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.fincaganadera.databinding.ActivityMainBinding
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val formatoCOP = NumberFormat.getCurrencyInstance(Locale("es", "CO"))

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnCalcular.setOnClickListener {
            val vacas = binding.etVacas.text.toString().toInt()
            val litros = binding.etLitrosPorVaca.text.toString().toDouble()
            val precio = binding.etPrecio.text.toString().toDouble()
            val costo = binding.etCostoAlimento.text.toString().toDouble()






            val finca = DatosFinca(vacas, litros, precio, costo)

            val totalLitros = finca.litrosProduccion()
            val ganancia = finca.gananciasDiarias()
            val gastos = finca.gastosDiarios()
            val utilidad = finca.utilidadDiaria()
            val rentabilidad = finca.mensajeRentabilidad()

            binding.txtTotalLitros.text = "Total litros: $totalLitros"
            binding.txtGanancia.text = "Ganancia: $$ganancia"
            binding.txtGastos.text = "Gastos: $$gastos"
            binding.txtUtilidad.text = "Utilidad: $$utilidad"
            binding.txtRentabilidad.text = "Estado: $rentabilidad"
        }
    }
}