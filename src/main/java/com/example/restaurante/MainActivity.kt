package com.example.restaurante

import android.os.Bundle
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged
import com.example.restaurante.modelo.CuentaMesa
import com.example.restaurante.modelo.ItemMenu
import com.example.restaurante.modelo.ItemMesa

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        fun formatearPesos(monto: Int): String {
            return "$" + "%,d".format(monto).replace(",", ".")
        }

        val plato1 = ItemMenu("Pastel de Choclo", 12000)
        val plato2 = ItemMenu("Cazuela", 10000)
        val pedido1 = ItemMesa(plato1, 0)
        val pedido2 = ItemMesa(plato2, 0)

        val cuenta = CuentaMesa(pedido1, pedido2, true)

        val cantidad1 = findViewById<EditText>(R.id.Cantidad2)
        val cantidad2 = findViewById<EditText>(R.id.Cantidad1)
        val Subtotal1 = findViewById<TextView>(R.id.SubTotal2)
        val Subtotal2 = findViewById<TextView>(R.id.SubTotal1)
        val Sinpropina = findViewById<TextView>(R.id.SinPropina)
        val swPropina = findViewById<Switch>(R.id.SwPropina)
        val propina = findViewById<TextView>(R.id.Propina)
        val total = findViewById<TextView>(R.id.tvTotal)

        fun actualizarPantalla() {
            pedido1.cantidad = cantidad1.text.toString().toIntOrNull() ?: 0
            pedido2.cantidad = cantidad2.text.toString().toIntOrNull() ?: 0
            cuenta.aceptarPropina = swPropina.isChecked

            Subtotal1.text = formatearPesos(pedido1.calcularSubtotal())
            Subtotal2.text = formatearPesos(pedido2.calcularSubtotal())
            Sinpropina.text = formatearPesos(cuenta.calcularTotalSinPropina())
            propina.text = formatearPesos(cuenta.calcularPropina())
            total.text = formatearPesos(cuenta.calcularTotalConPropina())
        }

        cantidad1.doAfterTextChanged {
            actualizarPantalla()
        }
        cantidad2.doAfterTextChanged {
            actualizarPantalla()
        }
        swPropina.setOnCheckedChangeListener { _, _ ->
            actualizarPantalla()
        }

        actualizarPantalla()
    }
}