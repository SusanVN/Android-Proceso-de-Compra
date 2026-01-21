package com.otterdev.examen01

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.snackbar.Snackbar

class DetallePedido : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalle_pedido)

        val clienteName = intent.getStringExtra("nombre") ?: "Sin Nombre"
        val direccion = intent.getStringExtra("direccion") ?: "Sin dirección"
        val dni = intent.getStringExtra("Dni") ?: "Sin DNI"

        val etProducto= findViewById<EditText>(R.id.etProducto)
        val etCantidad=findViewById<EditText>(R.id.etCantidad)
        val etInstrucciones=findViewById<EditText>(R.id.etInstrucciones)
        val btnContinuar=findViewById<Button>(R.id.btnContinuar)

        btnContinuar.setOnClickListener{
            val productoName= etProducto.text.toString().trim()
            val cantidad= etCantidad.text.toString().trim()
            val instrucciones= etInstrucciones.text.toString().trim()

            if (productoName.isNotEmpty()&&cantidad.isNotEmpty()){
                //navegar a la tercera pantalla

                val intent= Intent(this, Confirmacion::class.java)

                intent.putExtra("nombre", clienteName)
                intent.putExtra("direccion",direccion)
                intent.putExtra("Dni",dni)
                intent.putExtra("nombreProducto", productoName)
                intent.putExtra("cantidad",cantidad)
                intent.putExtra("instruccionesProducto",instrucciones)
                startActivity(intent)

            }else{
                //mensajes flotantes
                val rootView=findViewById<View>(android.R.id.content)
                Snackbar.make(rootView, "Por favor, completar los campos Producto y Cantidad",
                    Snackbar.LENGTH_SHORT).show()

            }
        }
    }
}
