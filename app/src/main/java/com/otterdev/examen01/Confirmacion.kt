package com.otterdev.examen01

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.snackbar.Snackbar

class Confirmacion : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_confirmacion)

        val clienteName = intent.getStringExtra("nombre") ?: "Sin nombre"
        val direccion = intent.getStringExtra("direccion") ?: "Sin dirección"
        val dni = intent.getStringExtra("Dni") ?: "Sin DNI"
        val nameProducto=intent.getStringExtra("nombreProducto")?:"Sin nombre de producto"
        val cantidad=intent.getStringExtra("cantidad")?:"Sin cantidad"
        val instruccionesProducto=intent.getStringExtra("instruccionesProducto")?:"Sin instrucciones"


        val tvName=findViewById<TextView>(R.id.tvName)
        val tvDireccion=findViewById<TextView>(R.id.tvDireccion)
        val tvDni=findViewById<TextView>(R.id.tvDni)
        val tvProducto=findViewById<TextView>(R.id.tvProducto)
        val tvCantidad=findViewById<TextView>(R.id.tvCantidad)
        val tvInstrucciones=findViewById<TextView>(R.id.tvInstrucciones)


        tvName.text=clienteName
        tvDireccion.text=direccion
        tvDni.text=dni
        tvProducto.text=nameProducto
        tvCantidad.text=cantidad
        tvInstrucciones.text=instruccionesProducto


        //Botones
        val btnModificar=findViewById<Button>(R.id.btnModificarDatos)
        val btnConfirmar=findViewById<Button>(R.id.btnConfirmarPedido)

        btnModificar.setOnClickListener {
            val intent= Intent(this, MainActivity::class.java)
            intent.flags=Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
        }

        btnConfirmar.setOnClickListener {

            val rootView=findViewById<View>(android.R.id.content)
            Snackbar.make(rootView, "¡Pedido enviado correctamente!",
                Snackbar.LENGTH_SHORT).show()
        }



    }
}