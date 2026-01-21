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

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val etName= findViewById<EditText>(R.id.etName)
        val etDireccion=findViewById<EditText>(R.id.etDireccion)
        val etDni=findViewById<EditText>(R.id.etDni)
        val btnNext=findViewById<Button>(R.id.btnNext)

        btnNext.setOnClickListener{
            val clienteName= etName.text.toString().trim()
            val direccion= etDireccion.text.toString().trim()
            val dni= etDni.text.toString().trim()

            if (clienteName.isNotEmpty()&&direccion.isNotEmpty()&&dni.isNotEmpty()){
                //navegar a la segunda pantalla

                val intent= Intent(this, DetallePedido::class.java)
                intent.putExtra("nombre", clienteName)
                intent.putExtra("direccion",direccion)
                intent.putExtra("Dni",dni)
                startActivity(intent)

            }else{
                //mensajes flotantes
                val rootView=findViewById<View>(android.R.id.content)
                Snackbar.make(rootView, "Completa todos los campos.", Snackbar.LENGTH_SHORT).show()


            }
        }


    }
}

