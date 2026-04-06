package com.example.izhevskguide.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.izhevskguide.R

data class Category(
    val id: Int,
    @StringRes val nameRes: Int,
    val icon: androidx.compose.ui.graphics.vector.ImageVector? = null
)

data class Place(
    val id: Int,
    val categoryId: Int,
    @StringRes val nameRes: Int,
    @StringRes val descriptionRes: Int,
    @StringRes val addressRes: Int,
    val rating: Float = 0f
)

object DataProvider {

    val categories = listOf(
        Category(1, R.string.category_coffee),
        Category(2, R.string.category_restaurants),
        Category(3, R.string.category_parks),
        Category(4, R.string.category_museums),
        Category(5, R.string.category_shopping)
    )

    val places = listOf(
        Place(1, 1, R.string.coffee_1_name, R.string.coffee_1_desc, R.string.coffee_1_address, 4.5f),
        Place(2, 1, R.string.coffee_2_name, R.string.coffee_2_desc, R.string.coffee_2_address, 4.3f),
        Place(3, 1, R.string.coffee_3_name, R.string.coffee_3_desc, R.string.coffee_3_address, 4.7f),
        Place(4, 1, R.string.coffee_4_name, R.string.coffee_4_desc, R.string.coffee_4_address, 4.2f),
        Place(5, 1, R.string.coffee_5_name, R.string.coffee_5_desc, R.string.coffee_5_address, 4.6f),

        Place(6, 2, R.string.restaurant_1_name, R.string.restaurant_1_desc, R.string.restaurant_1_address, 4.8f),
        Place(7, 2, R.string.restaurant_2_name, R.string.restaurant_2_desc, R.string.restaurant_2_address, 4.4f),
        Place(8, 2, R.string.restaurant_3_name, R.string.restaurant_3_desc, R.string.restaurant_3_address, 4.6f),
        Place(9, 2, R.string.restaurant_4_name, R.string.restaurant_4_desc, R.string.restaurant_4_address, 4.3f),
        Place(10, 2, R.string.restaurant_5_name, R.string.restaurant_5_desc, R.string.restaurant_5_address, 4.5f),

        Place(11, 3, R.string.park_1_name, R.string.park_1_desc, R.string.park_1_address, 4.7f),
        Place(12, 3, R.string.park_2_name, R.string.park_2_desc, R.string.park_2_address, 4.5f),
        Place(13, 3, R.string.park_3_name, R.string.park_3_desc, R.string.park_3_address, 4.4f),
        Place(14, 3, R.string.park_4_name, R.string.park_4_desc, R.string.park_4_address, 4.6f),
        Place(15, 3, R.string.park_5_name, R.string.park_5_desc, R.string.park_5_address, 4.3f),

        Place(16, 4, R.string.museum_1_name, R.string.museum_1_desc, R.string.museum_1_address, 4.8f),
        Place(17, 4, R.string.museum_2_name, R.string.museum_2_desc, R.string.museum_2_address, 4.6f),
        Place(18, 4, R.string.museum_3_name, R.string.museum_3_desc, R.string.museum_3_address, 4.5f),
        Place(19, 4, R.string.museum_4_name, R.string.museum_4_desc, R.string.museum_4_address, 4.4f),
        Place(20, 4, R.string.museum_5_name, R.string.museum_5_desc, R.string.museum_5_address, 4.7f),

        Place(21, 5, R.string.shopping_1_name, R.string.shopping_1_desc, R.string.shopping_1_address, 4.3f),
        Place(22, 5, R.string.shopping_2_name, R.string.shopping_2_desc, R.string.shopping_2_address, 4.5f),
        Place(23, 5, R.string.shopping_3_name, R.string.shopping_3_desc, R.string.shopping_3_address, 4.2f),
        Place(24, 5, R.string.shopping_4_name, R.string.shopping_4_desc, R.string.shopping_4_address, 4.4f),
        Place(25, 5, R.string.shopping_5_name, R.string.shopping_5_desc, R.string.shopping_5_address, 4.1f)
    )

    fun getPlacesByCategory(categoryId: Int): List<Place> {
        return places.filter { it.categoryId == categoryId }
    }

    fun getPlaceById(placeId: Int): Place? {
        return places.find { it.id == placeId }
    }

    fun getCategoryById(categoryId: Int): Category? {
        return categories.find { it.id == categoryId }
    }

    fun getTopPlaces(count: Int = 5): List<Place> {
        return places.sortedByDescending { it.rating }.take(count)
    }
}
