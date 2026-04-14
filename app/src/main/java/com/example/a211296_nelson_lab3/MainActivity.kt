package com.example.a211296_nelson_lab3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.a211296_nelson_lab3.ui.theme.A211296_Nelson_Lab3Theme
import com.example.a211296_nelson_lab3.ui.theme.NotoSansDisplay
import com.example.a211296_nelson_lab3.ui.theme.PlayFairDisplay
import com.example.a211296_nelson_lab3.ui.theme.SairaStencil

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            A211296_Nelson_Lab3Theme {

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Scaffold(
                        bottomBar = { BottomNav() }
                    ) { padding ->
                        MainScreen(padding)
                    }
                }

            }
        }
    }
}

@Composable
fun MainScreen(padding: PaddingValues) {

    var location by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("Please enter your location ") }
    var showImage by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier.fillMaxSize()
            .blur(if (showImage) 15.dp else 0.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.background_baru),
            contentDescription = "background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {

            TopSection(
                location = location,
                status = status,
                onLocationChange = { location = it },
                onStatusChange = { status = it },
                onProfileClick= { showImage = true}
            )

            StatsCard()
            FeatureRow()
            HighlightSection()
            EventSection()
            if (showImage) {
                Dialog(
                    onDismissRequest = { showImage = false },
                    properties = DialogProperties(usePlatformDefaultWidth = false)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.Black.copy(alpha = 0.5f))
                            .clickable { showImage = false },
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.irdina_icon),
                            modifier = Modifier
                                .size(320.dp)
                                .clip(CircleShape)
                                .border(4.dp, Color.White, CircleShape),
                            contentScale = ContentScale.Crop,
                            contentDescription = "Profile Big"
                        )
                    }
                }
            }
        }
    }

}


@Composable
fun TopSection(
    location: String,
    status: String,
    onLocationChange: (String) -> Unit,
    onStatusChange: (String) -> Unit,
    onProfileClick: () -> Unit
){

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.primary)
            .padding(top = 2.dp, start = 16.dp, end = 16.dp, bottom = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween

        ) {
            Image(
                painter = painterResource(id = R.drawable.irdina_icon),
                contentDescription = "profile",
                modifier = Modifier
                    .size(55.dp)
                    .clip(CircleShape)
                    .border(2.dp, Color.White, CircleShape)
                    .clickable { onProfileClick() }
            )
            Spacer(modifier = Modifier.width(5.dp))
            Text(
                text = "RecycleMate",
                color = MaterialTheme.colorScheme.secondary,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                fontFamily =SairaStencil,
                modifier = Modifier.weight(1f) )

            Column(
                horizontalAlignment = Alignment.End

            ) {
                TextField(
                    value = location,
                    onValueChange = {

                        onLocationChange(it)

                        if (it.isBlank()) {
                            onStatusChange("Please enter your location",)
                        }
                    },
                    label = { Text("Location",fontWeight = FontWeight.Bold,
                        fontFamily = NotoSansDisplay,) },
                    singleLine = true,
                    shape = RoundedCornerShape(10.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    ),
                    modifier = Modifier
                        .width(110.dp)
                        .height(50.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = {

                        val input = location.lowercase()

                        val result = if (input.isBlank()) {
                            "Please enter your location"
                        } else if (
                            input.contains("kolej pendeta za'ba") ||
                            input.contains("kolej keris mas") ||
                            input.contains("kolej ibrahim yaakub") ||
                            input.contains("kolej burhanuddin helmi") ||
                            input.contains("kolej aminuddin baki") ||
                            input.contains("kolej rahim kajai") ||
                            input.contains("kolej ungku omar") ||
                            input.contains("kolej tun hussein onn") ||
                            input.contains("kolej 13") ||
                            input.contains("kolej dato' onn") ||
                            input.contains("kolej ibu zain") ||
                            input.contains("kolej tun syed nasir") ||
                            input.contains("kolej tun dr. ismail")
                        ) {
                            "♻️ Pickup available at $location"
                        } else {
                            "⚠️ Sorry, we only cover UKM college area."
                        }

                        onStatusChange(result)
                    },
                    modifier = Modifier
                        .width(95.dp)
                        .height(33.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.tertiary,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        "Check",
                        color = MaterialTheme.colorScheme.onSecondary,
                        fontWeight = FontWeight.Bold,
                        fontFamily = NotoSansDisplay,
                    )
                }
            }
        }


        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "Hi, Dina.",
            color = MaterialTheme.colorScheme.onPrimary,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = PlayFairDisplay

        )

        Text(
            text = "Current selected location: $location",
            color = MaterialTheme.colorScheme.onTertiary,
            fontWeight = FontWeight.Bold,
            fontFamily = NotoSansDisplay,
        )

        val statusColor = when {
            status.startsWith("♻️") -> MaterialTheme.colorScheme.secondary
            status.startsWith("⚠️") -> MaterialTheme.colorScheme.error
            status.contains("Please enter") -> MaterialTheme.colorScheme.secondary
            else -> MaterialTheme.colorScheme.secondary
        }

        Text(
            text = status,
            color = statusColor,
            fontWeight = FontWeight.Normal,
            fontFamily = NotoSansDisplay,
        )

        Text(
            text = "Consume wisely, care for tomorrow ♻\uFE0F",
            color = MaterialTheme.colorScheme.onTertiary,
            fontWeight = FontWeight.Normal,
            fontFamily = NotoSansDisplay,
        )

        Spacer(modifier = Modifier.height(13.dp))

        Row {
            Button(
                onClick = { },
                modifier = Modifier
                    .weight(1f)
                    .height(36.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.onSecondary
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Request Pickup", color = MaterialTheme.colorScheme.primary,fontWeight = FontWeight.Bold,
                    fontFamily = NotoSansDisplay,)
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = { },
                modifier = Modifier
                    .weight(1f)
                    .height(36.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.onSecondary
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Recycle Now", color = MaterialTheme.colorScheme.primary,fontWeight = FontWeight.Bold,
                    fontFamily = NotoSansDisplay,)
            }
        }
    }

}
data class RecyclingData(
    val date: String,
    val kg: Double,
    val rm: Double
)
@Composable
fun StatsCard() {

    var expanded by remember { mutableStateOf(false) }

    val dataList = listOf(
        RecyclingData("12 Apr", 2.0, 5.0),
        RecyclingData("11 Apr", 1.5, 3.0),
        RecyclingData("10 Apr", 3.0, 6.0)
    )

    val totalKg = dataList.sumOf { it.kg }
    val totalRm = dataList.sumOf { it.rm }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .animateContentSize(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.6f) //
        ),
        shape = RoundedCornerShape(50.dp),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {

        Column(modifier = Modifier.padding(16.dp)) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.Top
            ) {


                Column(horizontalAlignment = Alignment.CenterHorizontally) {

                    Text("$totalKg KG",fontWeight = FontWeight.Bold,
                        fontFamily = NotoSansDisplay,)
                    Text("Waste prevented",fontWeight = FontWeight.Bold,
                        fontFamily = NotoSansDisplay,)

                    AnimatedVisibility(visible = expanded) {
                        Column {
                            Spacer(modifier = Modifier.height(8.dp))
                            dataList.forEach {
                                Text("${it.date} - ${it.kg}kg",fontWeight = FontWeight.Normal,
                                    fontFamily = NotoSansDisplay,)
                            }
                        }
                    }
                }


                Column(horizontalAlignment = Alignment.CenterHorizontally) {

                    Text("RM $totalRm",fontWeight = FontWeight.Bold,
                        fontFamily = NotoSansDisplay,)
                    Text("Value recovered",fontWeight = FontWeight.Bold,
                        fontFamily = NotoSansDisplay,)

                    AnimatedVisibility(visible = expanded) {
                        Column {
                            Spacer(modifier = Modifier.height(8.dp))
                            dataList.forEach {
                                Text(" ${it.date} - RM${it.rm}",fontWeight = FontWeight.Normal,
                                    fontFamily = NotoSansDisplay,)
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = if (expanded) "▲" else "▼",
                fontSize = 20.sp,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .clickable {
                        expanded = !expanded
                    }
            )
        }
    }
}

@Composable
fun FeatureRow() {

    var expanded by remember { mutableStateOf(false) }

    val featureList = listOf(
        Triple("Recycle Centre", Icons.Default.Place, null),
        Triple("Eco Calculator", Icons.Default.Calculate, null),
        Triple("Connect", null, R.drawable.tng),
        Triple("Feedback", Icons.Default.Email, null),
        Triple("Report", Icons.Default.Warning, null),
        Triple("Bulk Request", Icons.Default.ShoppingCart, null),
        Triple("Event", Icons.Default.DateRange, null)
    )

    // limit 3 bila tak expand
    val visibleList = if (expanded) featureList else featureList.take(3)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .animateContentSize(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.6f)
        ),
        shape = RoundedCornerShape(50.dp),
        elevation = CardDefaults.cardElevation(0.dp)
    ){

        Column(modifier = Modifier.padding(16.dp)) {

            //GRID STYLE (2 ROW AUTO)
            visibleList.chunked(3).forEach { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    rowItems.forEach {
                        FeatureItem(
                            title = it.first,
                            icon = it.second,
                            imageRes = it.third
                        )
                    }
                }
            }

            Text(
                text = if (expanded) "▲" else "▼",
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .clickable {
                        expanded = !expanded
                    }
            )
        }
    }
}

@Composable
fun FeatureItem(title: String, icon: ImageVector? = null, imageRes: Int? = null) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(8.dp)) {

        if (imageRes != null) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = title,
                modifier = Modifier
                    .size(28.dp)
            )
        } else if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = MaterialTheme.colorScheme.onSurface
            )
        }

        Text(
            text = title,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurface,
            fontFamily = NotoSansDisplay,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun HighlightSection() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = "Highlight",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.tertiary,
            fontWeight = FontWeight.Bold,
            fontFamily = NotoSansDisplay,
        )
        Spacer(modifier = Modifier.height(4.dp))


        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
        ) {
            PosterItem(R.drawable.posters2)
            PosterItem(R.drawable.posters1)

        }
    }
}

@Composable
fun PosterItem(imageRes: Int) {
    Card(
        modifier = Modifier
            .padding(end = 8.dp)
            .width(250.dp)
            .height(180.dp),
        border =BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = "Poster",
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
fun EventSection() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = "Events",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.tertiary,
            fontWeight = FontWeight.Bold,
            fontFamily = NotoSansDisplay,
        )
        Spacer(modifier = Modifier.height(4.dp))

        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState())
        ) {
            EventItem(R.drawable.event1)
            EventItem(R.drawable.event2)
            EventItem(R.drawable.event3)
        }
    }
}

@Composable
fun EventItem(imageRes: Int) {
    Card(
        modifier = Modifier
            .padding(end = 8.dp)
            .width(250.dp)
            .height(180.dp),
        border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = "Event Poster",
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
fun BottomNav() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.primary)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    Icons.Default.Home,
                    contentDescription = "Home",
                    modifier = Modifier.size(18.dp)
                )
                Text("Home", color = MaterialTheme.colorScheme.onTertiary,fontWeight = FontWeight.Normal,
                    fontFamily = NotoSansDisplay,)
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    Icons.Default.Add,
                    contentDescription = "Scan",
                    modifier = Modifier.size(18.dp)
                )
                Text("Scan", color = MaterialTheme.colorScheme.onTertiary,fontWeight = FontWeight.Normal,
                    fontFamily = NotoSansDisplay,)
            }
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(id = R.drawable.recyclemate_logo),
                contentDescription = "Logo",
                modifier = Modifier
                    .size(70.dp) //
                    .clip(CircleShape)
            )
        }
        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    Icons.Default.List,
                    contentDescription = "Transactions",
                    modifier = Modifier.size(18.dp)
                )
                Text("Transactions", color = MaterialTheme.colorScheme.onTertiary,fontWeight = FontWeight.Normal,
                    fontFamily = NotoSansDisplay,)
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    Icons.Default.Person,
                    contentDescription = "Profile",
                    modifier = Modifier.size(18.dp)
                )
                Text("Profile", color = MaterialTheme.colorScheme.onTertiary,fontWeight = FontWeight.Normal,
                    fontFamily = NotoSansDisplay,)
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    A211296_Nelson_Lab3Theme {

    }
}