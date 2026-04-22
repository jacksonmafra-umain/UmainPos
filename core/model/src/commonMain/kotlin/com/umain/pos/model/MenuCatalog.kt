package com.umain.pos.model

import kotlinx.serialization.Serializable

@Serializable
enum class CategoryColor { Green, Blue, Red, Yellow, Gray }

@Serializable
data class Category(val id: String, val name: String, val color: CategoryColor)

@Serializable
data class MenuItem(
    val id: String,
    val name: String,
    val categoryId: String,
    val price: Money,
)

object MenuCatalog {
    val categories: List<Category> = listOf(
        Category("appetizers", "Appetizers", CategoryColor.Blue),
        Category("burgers", "Burgers", CategoryColor.Blue),
        Category("stakes", "Stakes", CategoryColor.Gray),
        Category("salads", "Salads", CategoryColor.Gray),
        Category("beer", "Beer", CategoryColor.Blue),
        Category("desserts", "Desserts", CategoryColor.Red),
        Category("drinks", "Drinks", CategoryColor.Yellow),
        Category("bourbon", "Bourbon", CategoryColor.Yellow),
        Category("sides", "Sides", CategoryColor.Gray),
        Category("wine", "Wine", CategoryColor.Gray),
        Category("coffee", "Coffee", CategoryColor.Gray),
        Category("tea", "Tea", CategoryColor.Green),
    )
}
