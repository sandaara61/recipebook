package com.example.recipebook.data

enum class RecipeState {
    WANT_TO_COOK,
    COOKING,
    COOKED;

    fun displayName(): String = when (this) {
        WANT_TO_COOK -> "Want to cook"
        COOKING -> "Cooking"
        COOKED -> "Cooked"
    }
}