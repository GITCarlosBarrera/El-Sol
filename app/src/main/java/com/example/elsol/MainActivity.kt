package com.example.elsol

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import androidx.appcompat.widget.Toolbar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        setSupportActionBar(findViewById(R.id.toolbar))

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val solarList = mutableListOf<SolarItem>(
            SolarItem("corona solar", R.drawable.corona_solar),
            SolarItem("erupción solar", R.drawable.erupcionsolar),
            SolarItem("espículas", R.drawable.espiculas),
            SolarItem("filamentos", R.drawable.filamentos),
            SolarItem("magnetosfera", R.drawable.magnetosfera),
            SolarItem("mancha solar", R.drawable.manchasolar)
        )

        val recyclerView = findViewById<RecyclerView>(R.id.recycleview)
        recyclerView.layoutManager = androidx.recyclerview.widget.GridLayoutManager(this, 2)
        val adapter = SolarAdapter(solarList)
        recyclerView.adapter = adapter

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        toolbar.setOnMenuItemClickListener { item ->
            when(item.itemId) {
                R.id.action_compare -> {
                    val intent = Intent(this, ComparePlanetsActivity::class.java)
                    startActivity(intent)
                    true
                }
                else -> false
            }
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }
}