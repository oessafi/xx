package com.example.myapplication.fr.unica.miage.donati.pizzapp.screens



import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.width
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import com.example.myapplication.R
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.myapplication.fr.unica.miage.donati.pizzapp.PizzaListRoute



@Composable
fun WelcomeScreen(navController: NavController, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        // Logo / illustration (prefer a drawable resource named `logo` in res/drawable).
                        // If you don't have a drawable, add your image as `app/src/main/res/drawable/logo.jpg`.
                        AsyncImage(
                                model = R.drawable.logo,
                                contentDescription = "Logo",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                        .height(140.dp)
                                        .width(140.dp)
                                        .clip(RoundedCornerShape(12.dp))
                        )

            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "Da Leo", fontSize = 28.sp)
        }

        // Buttons area
        Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            val purple = Color(0xFF6E49AA)
            val btnModifier = Modifier
                .fillMaxWidth(0.8f)
                .height(48.dp)
                .padding(vertical = 8.dp)

            Button(
                onClick = { navController.navigate(PizzaListRoute.route) },
                shape = RoundedCornerShape(50),
                modifier = btnModifier,
                colors = ButtonDefaults.buttonColors(containerColor = purple)
            ) {
                Text(text = "Voir le menu", color = Color.White)
            }

            ElevatedButton(
                onClick = { navController.navigate("cart") },
                shape = RoundedCornerShape(50),
                modifier = btnModifier,
                colors = ButtonDefaults.buttonColors(containerColor = purple)
            ) {
                Text(text = "Voir la commande", color = Color.White)
            }

            Button(
                onClick = { navController.navigate("cart") },
                shape = RoundedCornerShape(50),
                modifier = btnModifier,
                colors = ButtonDefaults.buttonColors(containerColor = purple)
            ) {
                Text(text = "Payer la commande", color = Color.White)
            }
        }
    }
}
