package com.example.recipebook.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

object RecipeRepository {
    private val _recipes = MutableStateFlow(initialRecipes())
    val recipes: StateFlow<List<Recipe>> = _recipes.asStateFlow()

    fun updateRecipeState(recipeId: Int, newState: RecipeState) {
        _recipes.update { currentList ->
            currentList.map { recipe ->
                if (recipe.id == recipeId) recipe.copy(state = newState) else recipe
            }
        }
    }

    private fun initialRecipes(): List<Recipe> = listOf(
        Recipe(
            id = 1,
            name = "Spaghetti Carbonara",
            description = "Classic Italian pasta with eggs, cheese, pancetta, and pepper.",
            ingredients = listOf("200g spaghetti", "100g pancetta", "2 eggs", "50g pecorino cheese", "black pepper"),
            prepTime = "20 min",
            difficulty = "Medium",
            category = "Pasta",
            state = RecipeState.WANT_TO_COOK
        ),
        Recipe(
            id = 2,
            name = "Chicken Caesar Salad",
            description = "Fresh romaine lettuce, grilled chicken, croutons, and Caesar dressing.",
            ingredients = listOf("Romaine lettuce", "200g chicken breast", "croutons", "Caesar dressing", "parmesan"),
            prepTime = "15 min",
            difficulty = "Easy",
            category = "Salad",
            state = RecipeState.COOKING
        ),
        Recipe(
            id = 3,
            name = "Chocolate Lava Cake",
            description = "Warm chocolate cake with a gooey molten center.",
            ingredients = listOf("100g dark chocolate", "50g butter", "2 eggs", "30g sugar", "20g flour"),
            prepTime = "25 min",
            difficulty = "Hard",
            category = "Dessert",
            state = RecipeState.COOKED
        ),
        Recipe(
            id = 4,
            name = "Vegetable Stir Fry",
            description = "Quick stir-fry with broccoli, bell peppers, and soy sauce.",
            ingredients = listOf("Broccoli", "bell peppers", "carrots", "soy sauce", "garlic", "ginger"),
            prepTime = "15 min",
            difficulty = "Easy",
            category = "Vegan",
            state = RecipeState.WANT_TO_COOK
        ),
        Recipe(
            id = 5,
            name = "Beef Tacos",
            description = "Ground beef tacos with salsa, cheese, and sour cream.",
            ingredients = listOf("500g ground beef", "taco shells", "lettuce", "cheese", "salsa", "sour cream"),
            prepTime = "30 min",
            difficulty = "Medium",
            category = "Mexican",
            state = RecipeState.COOKING
        )
    )
}