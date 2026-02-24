package com.example.purush2

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)

        val recipeList = listOf(
            Recipe(
                "Pizza",
                "Cheese, Tomato, Flour",
                "Bake at 200°C for 20 minutes",
                "https://images.unsplash.com/photo-1600891964599-f61ba0e24092"
            ),
            Recipe(
                "Burger",
                "Bun, Patty, Lettuce",
                "Grill patty and assemble",
                "https://images.unsplash.com/photo-1550547660-d9450f859349"
            ),
            Recipe(
                "Pasta",
                "Pasta, Sauce, Cheese",
                "Boil pasta and mix with sauce",
                "https://images.unsplash.com/photo-1525755662778-989d0524087e"
            )
        )

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = RecipeAdapter(recipeList)
    }
}