package com.example.purush2

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class RecipeAdapter(private val recipeList: List<Recipe>) :
    RecyclerView.Adapter<RecipeAdapter.RecipeViewHolder>() {

    class RecipeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.txtTitle)
        val ingredients: TextView = itemView.findViewById(R.id.txtIngredients)
        val instructions: TextView = itemView.findViewById(R.id.txtInstructions)
        val image: ImageView = itemView.findViewById(R.id.imgRecipe)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecipeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_recipe, parent, false)
        return RecipeViewHolder(view)
    }

    override fun onBindViewHolder(holder: RecipeViewHolder, position: Int) {
        val recipe = recipeList[position]

        holder.title.text = recipe.title
        holder.ingredients.text = "Ingredients: ${recipe.ingredients}"
        holder.instructions.text = "Instructions: ${recipe.instructions}"

        Glide.with(holder.itemView.context)
            .load(recipe.imageUrl)
            .into(holder.image)
    }

    override fun getItemCount(): Int = recipeList.size
}