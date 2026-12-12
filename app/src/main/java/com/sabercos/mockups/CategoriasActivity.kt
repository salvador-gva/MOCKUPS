package com.sabercos.mockups

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class CategoriasActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_categorias)

        findViewById<Button>(R.id.btnVolverCategorias).setOnClickListener {
            finish()
        }
    }
}
