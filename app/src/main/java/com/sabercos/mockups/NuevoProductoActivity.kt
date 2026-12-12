package com.sabercos.mockups

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class NuevoProductoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_nuevo_producto)

        findViewById<Button>(R.id.btnGuardarProducto).setOnClickListener {
            Toast.makeText(this, "Producto guardado", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
