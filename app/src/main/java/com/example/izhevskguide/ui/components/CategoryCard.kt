package com.example.izhevskguide.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.Museum
import androidx.compose.material.icons.filled.Park
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.izhevskguide.data.Category
import com.example.izhevskguide.ui.theme.CoffeeColor
import com.example.izhevskguide.ui.theme.MuseumColor
import com.example.izhevskguide.ui.theme.ParkColor
import com.example.izhevskguide.ui.theme.RestaurantColor
import com.example.izhevskguide.ui.theme.ShoppingColor

@Composable
fun CategoryCard(
    category: Category,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val (icon, color) = getCategoryIconAndColor(category.id)

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = color,
                modifier = Modifier.size(40.dp)
            )

            Column(
                modifier = Modifier.padding(start = 16.dp)
            ) {
                Text(
                    text = stringResource(category.nameRes),
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}

fun getCategoryIconAndColor(categoryId: Int): Pair<ImageVector, androidx.compose.ui.graphics.Color> {
    return when (categoryId) {
        1 -> Icons.Default.LocalCafe to CoffeeColor
        2 -> Icons.Default.Restaurant to RestaurantColor
        3 -> Icons.Default.Park to ParkColor
        4 -> Icons.Default.Museum to MuseumColor
        5 -> Icons.Default.ShoppingCart to ShoppingColor
        else -> Icons.Default.LocalCafe to CoffeeColor
    }
}
