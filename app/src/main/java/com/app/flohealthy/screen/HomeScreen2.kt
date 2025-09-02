@file:OptIn(ExperimentalMaterial3Api::class)
package com.app.flohealthy.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.app.flohealthy.ui.theme.FloHealthyTheme

// Data classes for the UI
data class FilterChip(val text: String, val isSelected: Boolean = false)
data class FoodItem(val name: String, val tagline: String, val gradient: List<Color>)
data class CategoryItem(val name: String, val icon: ImageVector)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen2(navHostController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        // Top Bar
//        TopAppBarSection()

        // Main Content
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)

        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Filter Chips
            FilterChipsSection()

            Spacer(modifier = Modifier.height(24.dp))

            // Android's picks section
            SectionHeader(title = "Android's picks", onSeeAllClick = {})

            Spacer(modifier = Modifier.height(16.dp))

            AndroidPicksSection()

            Spacer(modifier = Modifier.height(24.dp))

            // Popular on Jetsnack section
            SectionHeader(title = "Popular on Jetsnack", onSeeAllClick = {})

            Spacer(modifier = Modifier.height(16.dp))

            PopularSection()

            Spacer(modifier = Modifier.height(24.dp))

            // WFH favourites section
            SectionHeader(title = "WFH favourites", onSeeAllClick = {})

            Spacer(modifier = Modifier.height(16.dp))

            WFHFavouritesSection()

            Spacer(modifier = Modifier.height(100.dp)) // Bottom padding for navigation bar
        }

        // Bottom Navigation
//        BottomNavigationBar(navHostController = navHostController)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBarSection() {
    TopAppBar(
        title = {
            Column {
                Text(
                    text = "Delivery to 1600 Amphitheater Way",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black
                )
            }
        },
        navigationIcon = {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(Color.Gray.copy(alpha = 0.1f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.KeyboardArrowDown,
                    contentDescription = "Location",
                    tint = Color.Black
                )
            }
        },
        actions = {
            Row {
                IconButton(onClick = {}) {
                    Icon(
                        imageVector = Icons.Default.Wifi,
                        contentDescription = "Signal",
                        tint = Color.Black
                    )
                }
                IconButton(onClick = {}) {
                    Icon(
                        imageVector = Icons.Default.Battery3Bar,
                        contentDescription = "Battery",
                        tint = Color.Black
                    )
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.White
        )
    )
}

@Composable
fun FilterChipsSection() {
    val filters = listOf(
        FilterChip("Organic", true),
        FilterChip("Gluten-free"),
        FilterChip("Dairy-free")
    )

    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(filters) { filter ->
            FilterChip(
                onClick = {},
                label = { Text(filter.text) },
                selected = filter.isSelected,
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Color(0xFF6200EE).copy(alpha = 0.2f),
                    selectedLabelColor = Color(0xFF6200EE)
                )
            )
        }
    }
}

@Composable
fun SectionHeader(
    title: String,
    onSeeAllClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF6200EE)
        )

        IconButton(onClick = onSeeAllClick) {
            Icon(
                imageVector = Icons.Default.ArrowForward,
                contentDescription = "See all",
                tint = Color(0xFF6200EE)
            )
        }
    }
}

@Composable
fun AndroidPicksSection() {
    val androidPicks = listOf(
        FoodItem(
            "Cupcake",
            "A tag line",
            listOf(Color(0xFF9C27B0), Color(0xFF3F51B5))
        ),
        FoodItem(
            "Donut",
            "A tag line",
            listOf(Color(0xFF00BCD4), Color(0xFF4CAF50))
        )
    )

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        androidPicks.forEach { item ->
            FoodCard(
                modifier = Modifier.weight(1f),
                item = item
            )
        }
    }
}

@Composable
fun PopularSection() {
    val popularItems = listOf(
        CategoryItem("Chips", Icons.Default.LocalDining),
        CategoryItem("Pretzels", Icons.Default.Cookie),
        CategoryItem("Smoothies", Icons.Default.LocalBar)
    )

    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(popularItems) { item ->
            CategoryCard(
                item = item,
                modifier = Modifier.width(100.dp)
            )
        }
    }
}

@Composable
fun WFHFavouritesSection() {
    val wfhItems = listOf(
        FoodItem(
            "Snacks",
            "Work fuel",
            listOf(Color(0xFFE91E63), Color(0xFF9C27B0))
        ),
        FoodItem(
            "Coffee",
            "Energy boost",
            listOf(Color(0xFF9C27B0), Color(0xFF3F51B5))
        )
    )

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        wfhItems.forEach { item ->
            FoodCard(
                modifier = Modifier.weight(1f),
                item = item
            )
        }
    }
}

@Composable
fun FoodCard(
    modifier: Modifier = Modifier,
    item: FoodItem
) {
    Card(
        modifier = modifier.height(140.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.linearGradient(item.gradient)
                )
        ) {
            // Circle decoration
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .align(Alignment.TopEnd)
                    .offset(x = 20.dp, y = (-20).dp)
                    .background(
                        Color.White.copy(alpha = 0.3f),
                        CircleShape
                    )
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Bottom
            ) {
                Text(
                    text = item.name,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = item.tagline,
                    fontSize = 12.sp,
                    color = Color.White.copy(alpha = 0.8f)
                )
            }
        }
    }
}

@Composable
fun CategoryCard(
    modifier: Modifier = Modifier,
    item: CategoryItem
) {
    Card(
        modifier = modifier.height(120.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Gray.copy(alpha = 0.1f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(Color.White, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = item.icon,
                    contentDescription = item.name,
                    tint = Color.Gray,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = item.name,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center,
                color = Color.Black
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    val navHostController = rememberNavController()
    FloHealthyTheme {
        HomeScreen2(navHostController)
    }
}
