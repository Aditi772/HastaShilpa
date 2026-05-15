package com.hastashilpa.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun PriceSuggesterScreen(navController: NavController) {

    var materialCost by remember { mutableStateOf("170") }
    var labourHours by remember { mutableStateOf("3") }
    var hourlyRate by remember { mutableStateOf("50") }
    var showResult by remember { mutableStateOf(false) }

    val mat = materialCost.toFloatOrNull() ?: 0f
    val hrs = labourHours.toFloatOrNull() ?: 0f
    val rate = hourlyRate.toFloatOrNull() ?: 0f
    val labourCost = hrs * rate
    val markup = mat * 0.3f
    val suggestedPrice = mat + labourCost + markup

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
                    text = "Price Suggester",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = "Know exactly what to charge",
                    fontSize = 11.sp,
                    color = Color.White.copy(alpha = 0.8f)
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(12.dp)
        ) {
            Text(
                text = "Enter Your Costs",
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = Color(0xFF1C1C1C)
            )

            Spacer(modifier = Modifier.height(10.dp))

            PriceInputField(
                label = "Material Cost (₹)",
                value = materialCost,
                onValueChange = { materialCost = it }
            )

            Spacer(modifier = Modifier.height(8.dp))

            PriceInputField(
                label = "Labour Hours",
                value = labourHours,
                onValueChange = { labourHours = it }
            )

            Spacer(modifier = Modifier.height(8.dp))

            PriceInputField(
                label = "Hourly Rate (₹)",
                value = hourlyRate,
                onValueChange = { hourlyRate = it }
            )

            Spacer(modifier = Modifier.height(14.dp))

            Button(
                onClick = { showResult = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GreenDark),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.AutoAwesome,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Calculate Suggested Price",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            if (showResult) {
                Spacer(modifier = Modifier.height(14.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = GreenLight),
                    border = androidx.compose.foundation.BorderStroke(1.dp, GreenDark)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "Price Breakdown",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = GreenDark
                        )
                        Spacer(modifier = Modifier.height(10.dp))

                        PriceRow(label = "Material Cost", value = "₹%.2f".format(mat))
                        PriceRow(label = "Labour Cost (${hrs.toInt()} hrs x ₹${rate.toInt()})", value = "₹%.2f".format(labourCost))
                        PriceRow(label = "Markup (30%)", value = "₹%.2f".format(markup))

                        Divider(
                            color = GreenDark,
                            thickness = 1.5.dp,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Suggested Price",
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = GreenDark
                            )
                            Text(
                                text = "₹%.2f".format(suggestedPrice),
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = GreenDark
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedButton(
                    onClick = { navController.navigate("tracker") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    border = androidx.compose.foundation.BorderStroke(1.5.dp, GreenDark)
                ) {
                    Text(
                        text = "Use This Price for Listing",
                        color = GreenDark,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun PriceInputField(label: String, value: String, onValueChange: (String) -> Unit) {
    Column {
        Text(
            text = label,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Gray
        )
        Spacer(modifier = Modifier.height(4.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(10.dp),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = GreenDark,
                unfocusedBorderColor = Color.LightGray
            )
        )
    }
}

@Composable
fun PriceRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, fontSize = 12.sp, color = Color(0xFF1C1C1C))
        Text(text = value, fontSize = 12.sp, color = Color(0xFF1C1C1C))
    }
}
