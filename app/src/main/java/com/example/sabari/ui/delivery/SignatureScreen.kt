package com.example.sabari.ui.delivery

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SignatureScreen(onSignatureCaptured: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Progress Stepper
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            StepItem(label = "Delivery", active = true, completed = true)
            Divider(modifier = Modifier.weight(1f).padding(horizontal = 8.dp), thickness = 2.dp, color = MaterialTheme.colorScheme.primary)
            StepItem(label = "POD", active = true, completed = false)
            Divider(modifier = Modifier.weight(1f).padding(horizontal = 8.dp), thickness = 2.dp, color = Color.LightGray)
            StepItem(label = "Completion", active = false, completed = false)
        }
        
        Spacer(modifier = Modifier.height(48.dp))
        
        Text(
            text = "Customer Signature",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = "Please sign within the box below",
            fontSize = 14.sp,
            color = Color.Gray
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Signature Canvas
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .background(Color.White, RoundedCornerShape(12.dp))
                .border(2.dp, Color.LightGray, RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text("Signature Canvas Area", color = Color.LightGray)
            // In a real app, we would use a MotionEvent based Canvas here
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            TextButton(onClick = { }) {
                Text("Clear Signature", color = MaterialTheme.colorScheme.error)
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        var confirmed by remember { mutableStateOf(false) }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = confirmed, onCheckedChange = { confirmed = it })
            Text("I confirm that the package has been delivered to the customer.")
        }
        
        Spacer(modifier = Modifier.weight(1f))
        
        Button(
            onClick = onSignatureCaptured,
            enabled = confirmed,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Continue", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun StepItem(label: String, active: Boolean, completed: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        val color = if (active || completed) MaterialTheme.colorScheme.primary else Color.LightGray
        Surface(
            modifier = Modifier.size(24.dp),
            shape = RoundedCornerShape(12.dp),
            color = color
        ) {
            Box(contentAlignment = Alignment.Center) {
                if (completed) {
                    Text("✓", color = Color.White, fontSize = 12.sp)
                } else {
                    Text("", color = Color.White)
                }
            }
        }
        Text(text = label, fontSize = 10.sp, color = color, fontWeight = if (active) FontWeight.Bold else FontWeight.Normal)
    }
}
