package com.example.yulianuritnasari_2457051008_utptam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.material3.Divider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.Alignment
import com.example.yulianuritnasari_2457051008_utptam.model.TripSource
import com.example.yulianuritnasari_2457051008_utptam.ui.theme.YuliaNuritnasari_2457051008_UTPTAMTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            YuliaNuritnasari_2457051008_UTPTAMTheme {
                HomeScreen()
            }
        }
    }
}

@Composable
fun HomeScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {

            Text("Booking Tiket Pesawat", fontWeight = FontWeight.Bold)

            Spacer(modifier = Modifier.height(12.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .clickable { },
                shape = RoundedCornerShape(16.dp)
            ) {
                Image(
                    painter = painterResource(id = TripSource.dummyTrip[0].imageRes),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Card(
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {

                    Text("From")
                    Spacer(modifier = Modifier.height(2.dp))
                    Text("Jakarta (JKT)", fontWeight = FontWeight.Bold)

                    Spacer(modifier = Modifier.height(12.dp))
                    Divider(thickness = 0.5.dp)
                    Spacer(modifier = Modifier.height(12.dp))

                    Text("To")
                    Spacer(modifier = Modifier.height(2.dp))
                    Text("Arrival City", fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Card(
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {

                    Text("Departure Date")
                    Spacer(modifier = Modifier.height(2.dp))
                    Text("Thu, 16 Apr 2026", fontWeight = FontWeight.Bold)

                    Spacer(modifier = Modifier.height(12.dp))
                    Divider()
                    Spacer(modifier = Modifier.height(12.dp))

                    Text("Return Date")
                    Spacer(modifier = Modifier.height(2.dp))
                    Text("Sat, 18 Apr 2026", fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Card(
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Passenger(s) and Cabin Class")
                    Spacer(modifier = Modifier.height(2.dp))
                    Text("1 Adult in Economy Class", fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text("Do You have a promo code?")

            Spacer(modifier = Modifier.height(20.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "Search Flight",
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
            }
        }
    }
}