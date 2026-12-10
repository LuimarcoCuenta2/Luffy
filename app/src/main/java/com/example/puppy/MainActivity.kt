
package com.example.puppy

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {

    private val pets = mutableListOf(
        Pet("Max", "Un compañero alegre y lleno de energía.", "🐶", 4),
        Pet("Luna", "Cariñosa, tranquila y muy juguetona.", "🐱", 5),
        Pet("Rocky", "Le encanta correr y salir a pasear.", "🐕", 3),
        Pet("Milo", "Pequeño, curioso y muy amigable.", "🐈", 4),
        Pet("Nala", "Una amiga dulce que ama los mimos.", "🐕‍🦺", 2),
        Pet("Coco", "Divertido y siempre dispuesto a jugar.", "🐩", 5)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Configurar la barra superior
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        // Configurar la lista de mascotas
        val recycler = findViewById<RecyclerView>(R.id.recyclerPets)
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = PetAdapter(pets)

        // Crear botón visible para navegar
        val navigateButton = MaterialButton(this).apply {
            text = "NAVEGAR"
            textSize = 16f
            setTextColor(android.graphics.Color.WHITE)
            setBackgroundColor(android.graphics.Color.rgb(239, 83, 68))
            setPadding(32, 16, 32, 16)

            setOnClickListener {
                openFavorites()
            }
        }

        // Insertar el botón en la pantalla
        val root = findViewById<android.view.ViewGroup>(
            android.R.id.content
        ).getChildAt(0) as android.view.ViewGroup

        root.addView(
            navigateButton,
            android.view.ViewGroup.LayoutParams(
                android.view.ViewGroup.LayoutParams.MATCH_PARENT,
                android.view.ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    // Navegar a FavoritesActivity
    private fun openFavorites() {
        val intent = Intent(this, FavoritesActivity::class.java)
        startActivity(intent)
    }
}
