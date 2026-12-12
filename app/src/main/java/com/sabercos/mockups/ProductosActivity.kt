package com.sabercos.mockups

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class ProductosActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_productos)

        val btnCategorias = findViewById<Button>(R.id.btnCategorias)
        btnCategorias.setOnClickListener {
            startActivity(Intent(this, CategoriasActivity::class.java))
        }

        val btnNuevoProducto = findViewById<Button>(R.id.btnNuevoProducto)
        btnNuevoProducto.setOnClickListener {
            startActivity(Intent(this, NuevoProductoActivity::class.java))
        }

        val item1 = findViewById<LinearLayout>(R.id.itemProducto1)
        item1.setOnClickListener {
            val intent = Intent(this, DetalleActivity::class.java)
            intent.putExtra("nombre", "Auriculares")
            intent.putExtra("precio", "20 €")
            intent.putExtra("descripcion", "Descripción: Auriculares básicos con cable.")
            intent.putExtra("imagen", R.drawable.auricular)
            startActivity(intent)
        }

        val item2 = findViewById<LinearLayout>(R.id.itemProducto2)
        item2.setOnClickListener {
            val intent = Intent(this, DetalleActivity::class.java)
            intent.putExtra("nombre", "Mochila")
            intent.putExtra("precio", "15 €")
            intent.putExtra("descripcion", "Descripción: Mochila escolar resistente con varios bolsillos.")
            intent.putExtra("imagen", R.drawable.mochila)
            startActivity(intent)
        }
    }
}
