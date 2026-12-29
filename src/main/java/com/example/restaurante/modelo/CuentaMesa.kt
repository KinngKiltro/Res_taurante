package com.example.restaurante.modelo

class CuentaMesa(
    val item1: ItemMesa,
    val item2: ItemMesa,
    var aceptarPropina: Boolean = true) {

    fun calcularTotalSinPropina(): Int{
        return item1.calcularSubtotal()+item2.calcularSubtotal()
    }

    fun calcularPropina():Int{
        if(aceptarPropina){
            return (calcularTotalSinPropina() * 0.10).toInt()}
        else {return 0}
    }
    fun calcularTotalConPropina(): Int{
        return calcularTotalSinPropina()+calcularPropina()
    }
}