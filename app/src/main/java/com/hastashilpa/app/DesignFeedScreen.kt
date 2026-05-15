package com.hastashilpa.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

data class DesignItem(
    val name: String,
    val description: String,
    val material: String
)

@Composable
fun DesignFeedScreen(navController: NavController) {

    val designs = listOf(
        DesignItem("Bamboo Laptop Stand", "Ergonomic desk accessory — high urban demand", "Bamboo"),
        DesignItem("Cane Pendant Lamp Shade", "Modern home decor — premium market segment", "Cane"),
        DesignItem("Modular Bamboo Shelf", "Sustainable furniture — eco-conscious buyers", "Bamboo"),
        DesignItem("Cane Magazine Holder", "Office accessory — trending in urban homes", "Cane"),
        DesignItem("Bamboo Phone Stand", "Minimal desk organiser — fast to make, high demand", "Bamboo"),
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF0F4F2))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(GreenDark)
                .padding(horizontal = 16.dp, vertical = 14.dp)
        ) {
            Column {
                Text(
                    text = "Design Feed",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = "Trending bamboo & cane products",
                    fontSize = 11.sp,
                    color = Color.White.copy(alpha = 0.8f)
                )
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE9A825))
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.AutoAwesome,
                            contentDescription = null,
                            tint = Color(0xFFE9A825),
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "GenAI (Gemini) — Personalised for Bamboo craft type",
                            fontSize = 11.sp,
                            color = Color(0xFF1C1C1C)
                        )
                    }
                }
            }

            items(designs) { design ->
                DesignCard(design = design, onClick = { navController.navigate("blueprint") })
            }
        }
    }
}

@Composable
fun DesignCard(design: DesignItem, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .background(GreenLight),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.Eco,
                    contentDescription = null,
                    tint = GreenDark,
                    modifier = Modifier.size(48.dp)
                )
            }
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = design.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = Color(0xFF1C1C1C)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = design.description,
                    fontSize = 11.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(6.dp))
                Box(
                    modifier = Modifier
                        .background(GreenLight, shape = RoundedCornerShape(20.dp))
                        .padding(horizontal = 10.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = design.material,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = GreenDark
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = onClick,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = GreenDark),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(text = "View Blueprint", color = Color.White, fontSize = 12.sp)
                }
            }
        }
    }
}