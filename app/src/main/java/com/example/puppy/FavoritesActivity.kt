
package com.example.puppy

import android.os.Bundle
import android.graphics.Color
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton

class FavoritesActivity : AppCompatActivity() {

    private val favoritePets = mutableListOf(
        Pet("Bella", "Amigable y muy tierna.", "🐶", 5, true),
        Pet("Simba", "Le gusta explorar cada rincón.", "🦁", 4, true),
        Pet("Molly", "Tranquila y compañera.", "🐱", 5, true),
        Pet("Toby", "Activo y juguetón.", "🐕", 4, true),
        Pet("Kira", "Le encantan los paseos al aire libre.", "🐾", 5, true)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_favorites)

        // Configurar la barra superior
        val toolbar = findViewById<MaterialToolbar>(R.id.favoritesToolbar)
        setSupportActionBar(toolbar)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        toolbar.setNavigationOnClickListener {
            finish()
        }

        // Configurar la lista de mascotas
        val recycler = findViewById<RecyclerView>(R.id.recyclerFavorites)
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = PetAdapter(favoritePets)

        // Crear botón para regresar a MainActivity
        val backButton = MaterialButton(this).apply {
            text = "NAVEGAR HACIA ATRÁS"
            textSize = 16f
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(239, 83, 68))

            setOnClickListener {
                finish()
            }
        }

        // Agregar botón a la pantalla
        val root = findViewById<ViewGroup>(
            android.R.id.content
        ).getChildAt(0) as ViewGroup

        root.addView(
            backButton,
            ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )
    }
}
