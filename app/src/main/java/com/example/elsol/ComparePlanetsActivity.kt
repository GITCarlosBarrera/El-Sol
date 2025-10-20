package com.example.elsol

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ComparePlanetsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.compare_planets)

        val planets = listOf<Planet>(
            Planet("Mercurio", 0.382, 0.387, 5400),
            Planet("Venus", 0.949, 0.723, 5250),
            Planet("Tierra", 1.0, 1.0, 5520),
            Planet("Marte", 0.53, 1.542, 3960),
            Planet("Júpiter", 11.2, 5.203, 1350),
            Planet("Saturno", 9.41, 9.539, 700),
            Planet("Urano", 3.38, 19.81, 1200),
            Planet("Neptuno", 3.81, 30.07, 1500),
            Planet("Plutón", 0.18, 39.44, 5000)
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, planets)

        val auto1 = findViewById<AutoCompleteTextView>(R.id.autoCompleteTextView)
        val auto2 = findViewById<AutoCompleteTextView>(R.id.autoCompleteTextView2)

        val diameter1 = findViewById<TextView>(R.id.textView3)
        val diameter2 = findViewById<TextView>(R.id.textView4)
        val distance1 = findViewById<TextView>(R.id.textView6)
        val distance2 = findViewById<TextView>(R.id.textView7)
        val density1 = findViewById<TextView>(R.id.textView9)
        val density2 = findViewById<TextView>(R.id.textView10)

        auto1.setAdapter(adapter)
        auto1.setOnClickListener { auto1.showDropDown() }
        auto2.setAdapter(adapter)
        auto2.setOnClickListener { auto2.showDropDown() }

        auto1.setOnItemClickListener { parent, _, position, _ ->
            val planet = parent.getItemAtPosition(position) as Planet
            diameter1.text = planet.diameter.toString()
            distance1.text = planet.sunDistance.toString()
            density1.text = planet.density.toString()
        }

        auto2.setOnItemClickListener { parent, _, position, _ ->
            val planet = parent.getItemAtPosition(position) as Planet
            diameter2.text = planet.diameter.toString()
            distance2.text = planet.sunDistance.toString()
            density2.text = planet.density.toString()
        }
    }
}