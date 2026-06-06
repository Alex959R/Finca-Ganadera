package com.example.fincaganadera

data class DatosFinca(

    val vacas: Int,
    val litros: Double,
    val valorLitro: Double,
    val costoAlimento: Double
) {
    fun litrosProduccion(): Double {
       return vacas * litros;

    }

    fun gananciasDiarias(): Double {

        val totalLitros = litrosProduccion()

        return  totalLitros * valorLitro


    }

    fun gastosDiarios(): Double {

        return  vacas * costoAlimento


    }

    fun utilidadDiaria(): Double{

        return  gananciasDiarias() -gastosDiarios()

    }


    fun mensajeRentabilidad(): String {

        val utilidad = utilidadDiaria()
        return when  {
            utilidad < 0 -> "NO RENTABLE"
            utilidad == 0.0 -> " PUNTO DE EQUILIBRIO"
            else ->"Rentable"

        }
    }
}









