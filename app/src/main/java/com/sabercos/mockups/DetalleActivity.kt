package com.sabercos.mockups

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalleActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        val nombre = intent.getStringExtra("nombre") ?: "Auriculares"
        val precio = intent.getStringExtra("precio") ?: "20 €"
        val descripcion = intent.getStringExtra("descripcion") ?: "Descripción: Auriculares básicos con cable."
        val imagen = intent.getIntExtra("imagen", R.drawable.auricular)

        findViewById<TextView>(R.id.tvNombreDetalle).text = nombre
        findViewById<TextView>(R.id.tvPrecioDetalle).text = precio
        findViewById<TextView>(R.id.tvDescripcionDetalle).text = descripcion
        findViewById<ImageView>(R.id.ivImagenDetalle).setImageResource(imagen)

        findViewById<Button>(R.id.btnVolverDetalle).setOnClickListener {
            finish()
        }
    }
}
