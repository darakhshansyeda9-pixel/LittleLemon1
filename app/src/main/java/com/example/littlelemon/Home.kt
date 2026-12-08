package com.example.littlelemon

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Dish(val name: String, val about: String, val price: String, val category: String, val icon: String)

val menu = listOf(
    Dish("Greek Salad", "Crispy lettuce, peppers, olives and feta cheese with our house dressing.", "$12.99", "Starters", "🥗"),
    Dish("Bruschetta", "Grilled bread rubbed with garlic and topped with tomatoes and olive oil.", "$7.99", "Starters", "🍞"),
    Dish("Grilled Fish", "Fresh fish grilled with lemon and herbs, served with vegetables.", "$20.00", "Mains", "🐟"),
    Dish("Pasta", "Penne with tomato sauce, basil and parmesan.", "$18.99", "Mains", "🍝"),
    Dish("Lemon Dessert", "A light lemon cake made from a family recipe.", "$6.99", "Desserts", "🍰"),
    Dish("Lemonade", "Freshly squeezed and served cold.", "$3.99", "Drinks", "🍋")
)

@Composable
fun Home(openProfile: () -> Unit) {
    var query by rememberSaveable { mutableStateOf("") }
    var category by rememberSaveable { mutableStateOf("") }
    val shown = menu.filter {
        it.name.contains(query.trim(), ignoreCase = true) && (category.isEmpty() || it.category == category)
    }
    LazyColumn(Modifier.fillMaxSize()) {
        item {
            Box(Modifier.fillMaxWidth()) {
                Logo()
                TextButton(openProfile, Modifier.align(Alignment.CenterEnd)) { Text("👤", fontSize = 24.sp) }
            }
            Column(Modifier.fillMaxWidth().background(Green).padding(16.dp)) {
                Text("Little Lemon", color = Yellow, fontSize = 40.sp, fontFamily = FontFamily.Serif)
                Text("Chicago", color = Color.White, fontSize = 28.sp, fontFamily = FontFamily.Serif)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        "We are a family owned Mediterranean restaurant, focused on traditional recipes served with a modern twist.",
                        Modifier.weight(1f).padding(vertical = 12.dp), color = Color.White
                    )
                    Text("🍽️", fontSize = 72.sp)
                }
                TextField(
                    query, { query = it }, Modifier.fillMaxWidth(), singleLine = true,
                    leadingIcon = { Text("🔍") }, placeholder = { Text("Enter search phrase") }
                )
            }
            Text("Order for delivery!", Modifier.padding(16.dp), fontWeight = FontWeight.Bold)
            Row(Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 12.dp)) {
                listOf("Starters", "Mains", "Desserts", "Drinks").forEach { c ->
                    FilterChip(
                        category == c, { category = if (category == c) "" else c },
                        label = { Text(c) }, modifier = Modifier.padding(horizontal = 4.dp)
                    )
                }
            }
            HorizontalDivider(Modifier.padding(16.dp))
        }
        items(shown) { dish ->
            Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(dish.name, fontWeight = FontWeight.Bold)
                    Text(dish.about, maxLines = 2, overflow = TextOverflow.Ellipsis, color = Green)
                    Text(dish.price, color = Green)
                }
                Text(dish.icon, Modifier.padding(start = 12.dp), fontSize = 48.sp)
            }
            HorizontalDivider(Modifier.padding(horizontal = 16.dp))
        }
        if (shown.isEmpty()) item { Text("No dishes match your search.", Modifier.padding(16.dp)) }
    }
}
