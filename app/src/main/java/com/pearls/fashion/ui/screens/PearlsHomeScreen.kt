package com.pearls.fashion.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Checkroom
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material.icons.outlined.Straighten
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pearls.fashion.model.AtelierService
import com.pearls.fashion.model.FashionDesignItem
import com.pearls.fashion.model.PearlsSampleData
import com.pearls.fashion.ui.theme.CardSurface
import com.pearls.fashion.ui.theme.ChampagneGold
import com.pearls.fashion.ui.theme.CharcoalMuted
import com.pearls.fashion.ui.theme.DeepBronze
import com.pearls.fashion.ui.theme.HairlineBorder
import com.pearls.fashion.ui.theme.Obsidian
import com.pearls.fashion.ui.theme.PearlIvory
import com.pearls.fashion.ui.theme.PearlsTheme
import com.pearls.fashion.ui.theme.RosePearl
import com.pearls.fashion.ui.theme.WarmSilk

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PearlsHomeScreen() {
    var selectedCategory by remember { mutableStateOf("All") }
    var favoriteIds by remember { mutableStateOf(setOf("nacre-gown")) }
    var selectedNavIndex by remember { mutableIntStateOf(0) }

    val filteredDesigns = remember(selectedCategory) {
        if (selectedCategory == "All") {
            PearlsSampleData.designs
        } else {
            PearlsSampleData.designs.filter { it.category == selectedCategory }
        }
    }

    Scaffold(
        containerColor = PearlIvory,
        topBar = {
            CenterAlignedTopAppBar(
                 colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = PearlIvory
                ),
                navigationIcon = {
                    IconButton(onClick = { /* Open search */ }) {
                        Icon(
                            imageVector = Icons.Outlined.Search,
                            contentDescription = "Search designs",
                            tint = Obsidian
                        )
                    }
                },
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "PEARLS",
                            style = MaterialTheme.typography.headlineMedium,
                            letterSpacing = 4.sp,
                            color = Obsidian
                        )
                        Text(
                            text = "FASHION ATELIER",
                            style = MaterialTheme.typography.labelMedium,
                            fontSize = 9.sp,
                            letterSpacing = 2.4.sp,
                            color = DeepBronze
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { /* Open atelier bag */ }) {
                        Icon(
                            imageVector = Icons.Outlined.ShoppingBag,
                            contentDescription = "Atelier bag",
                            tint = Obsidian
                        )
                    }
                }
            )
        },
        bottomBar = {
            PearlsBottomBar(
                selectedIndex = selectedNavIndex,
                onSelect = { selectedNavIndex = it }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            item {
                HeroEditorialBanner(
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)
                )
            }

            item {
                CategoryFilterStrip(
                    categories = PearlsSampleData.categories,
                    selectedCategory = selectedCategory,
                    onSelectCategory = { selectedCategory = it }
                )
            }

            item {
                SectionHeader(
                    title = "Signature Designs",
                    actionText = "Lookbook",
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }

            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(filteredDesigns, key = { it.id }) { item ->
                        DesignLookCard(
                            item = item,
                            isFavorite = item.id in favoriteIds,
                            onToggleFavorite = {
                                favoriteIds = if (item.id in favoriteIds) {
                                    favoriteIds - item.id
                                } else {
                                    favoriteIds + item.id
                                }
                            }
                        )
                    }
                }
            }

            item {
                SectionHeader(
                    title = "Bespoke Atelier",
                    actionText = "Book",
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }

            items(PearlsSampleData.services) { service ->
                AtelierServiceRow(
                    service = service,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }
        }
    }
}

@Composable
private fun HeroEditorialBanner(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Obsidian)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            Obsidian,
                            Color(0xFF2D2724),
                            Color(0xFF3E332C)
                        )
                    )
                )
                .padding(22.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = ChampagneGold.copy(alpha = 0.2f),
                    border = BorderStroke(1.dp, ChampagneGold.copy(alpha = 0.45f))
                ) {
                    Text(
                        text = "SPRING / SUMMER ATELIER",
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelMedium,
                        fontSize = 10.sp,
                        color = ChampagneGold
                    )
                }

                Text(
                    text = "Sculpted in Silk.\nFinished with Pearls.",
                    style = MaterialTheme.typography.displaySmall,
                    color = PearlIvory
                )

                Text(
                    text = "Explore made-to-measure silhouettes, hand-draped couture, and custom fabric pairings.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = PearlIvory.copy(alpha = 0.78f)
                )

                Spacer(modifier = Modifier.height(4.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = { /* Explore collection */ },
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = PearlIvory,
                            contentColor = Obsidian
                        )
                    ) {
                        Text(
                            text = "Explore Collection",
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CategoryFilterStrip(
    categories: List<String>,
    selectedCategory: String,
    onSelectCategory: (String) -> Unit
) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(categories) { category ->
            val isSelected = category == selectedCategory
            Surface(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .clickable { onSelectCategory(category) },
                shape = RoundedCornerShape(50),
                color = if (isSelected) Obsidian else CardSurface,
                border = BorderStroke(1.dp, if (isSelected) Obsidian else HairlineBorder)
            ) {
                Text(
                    text = category,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 9.dp),
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                    color = if (isSelected) PearlIvory else Obsidian
                )
            }
        }
    }
}

@Composable
private fun SectionHeader(
    title: String,
    actionText: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            color = Obsidian
        )
        Text(
            text = actionText,
            style = MaterialTheme.typography.labelMedium,
            color = DeepBronze
        )
    }
}

@Composable
private fun DesignLookCard(
    item: FashionDesignItem,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit
) {
    Card(
        modifier = Modifier.width(210.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = CardSurface),
        border = BorderStroke(1.dp, HairlineBorder)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(175.dp)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(item.swatchColor, WarmSilk)
                        )
                    )
                    .padding(12.dp)
            ) {
                if (item.isBespoke) {
                    Surface(
                        modifier = Modifier.align(Alignment.TopStart),
                        shape = RoundedCornerShape(50),
                        color = Obsidian.copy(alpha = 0.85f)
                    ) {
                        Text(
                            text = "BESPOKE",
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                            style = MaterialTheme.typography.labelMedium,
                            fontSize = 9.sp,
                            color = PearlIvory
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .align(Alignment.Center)
                        .clip(CircleShape)
                        .background(item.accentColor.copy(alpha = 0.18f))
                        .border(1.dp, item.accentColor.copy(alpha = 0.45f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Checkroom,
                        contentDescription = null,
                        tint = Obsidian,
                        modifier = Modifier.size(30.dp)
                    )
                }

                IconButton(
                    onClick = onToggleFavorite,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(CardSurface.copy(alpha = 0.9f))
                ) {
                    Icon(
                        imageVector = if (isFavorite) {
                            Icons.Outlined.Favorite
                        } else {
                            Icons.Outlined.FavoriteBorder
                        },
                        contentDescription = "Save design",
                        tint = if (isFavorite) RosePearl else Obsidian,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = item.category.uppercase(),
                    style = MaterialTheme.typography.labelMedium,
                    fontSize = 10.sp,
                    color = DeepBronze
                )
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = Obsidian,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = item.fabricNote,
                    style = MaterialTheme.typography.bodyMedium,
                    fontSize = 12.sp,
                    color = CharcoalMuted,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = item.priceTag,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = Obsidian
                )
            }
        }
    }
}

@Composable
private fun AtelierServiceRow(
    service: AtelierService,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = CardSurface,
        border = BorderStroke(1.dp, HairlineBorder)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(WarmSilk),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.Straighten,
                    contentDescription = null,
                    tint = DeepBronze,
                    modifier = Modifier.size(20.dp)
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = service.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = Obsidian
                )
                Text(
                    text = service.subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    fontSize = 13.sp,
                    color = CharcoalMuted
                )
            }

            Text(
                text = "→",
                style = MaterialTheme.typography.titleMedium,
                color = DeepBronze
            )
        }
    }
}

@Composable
private fun PearlsBottomBar(
    selectedIndex: Int,
    onSelect: (Int) -> Unit
) {
    val navItems = listOf(
        "Atelier" to Icons.Outlined.Home,
        "Looks" to Icons.Outlined.Checkroom,
        "Custom" to Icons.Outlined.AutoAwesome,
        "Saved" to Icons.Outlined.FavoriteBorder,
        "Profile" to Icons.Outlined.PersonOutline
    )

    NavigationBar(
        containerColor = CardSurface,
        tonalElevation = 0.dp
    ) {
        navItems.forEachIndexed { index, (label, icon) ->
            NavigationBarItem(
                selected = selectedIndex == index,
                onClick = { onSelect(index) },
                icon = {
                    Icon(
                        imageVector = icon,
                        contentDescription = label
                    )
                },
                label = {
                    Text(
                        text = label,
                        fontSize = 11.sp
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Obsidian,
                    selectedTextColor = Obsidian,
                    indicatorColor = WarmSilk,
                    unselectedIconColor = CharcoalMuted,
                    unselectedTextColor = CharcoalMuted
                )
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PearlsHomeScreenPreview() {
    PearlsTheme {
        PearlsHomeScreen()
    }
}
