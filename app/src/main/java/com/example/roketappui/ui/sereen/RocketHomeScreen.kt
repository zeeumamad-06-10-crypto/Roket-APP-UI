package com.example.roketappui.ui.sereen

import com.example.roketappui.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.Dp

@Composable
fun RocketHomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()) // vertical scroll for the whole screen
            .padding(16.dp)
    ) {
        // Header
        Spacer(modifier = Modifier.height(16.dp))

        // Service section
        Service()

        Spacer(modifier = Modifier.height(16.dp))

        // 3×4 Grid with fixed height
        ThreeByFourGridWithImages(gridHeight = 400.dp) // <-- fixed height

        Spacer(modifier = Modifier.height(24.dp))

        // Update Profile button
        UpdateProfileButton()

        Spacer(modifier = Modifier.height(16.dp))

        // Horizontal banner slider
        RocketBannerSlider()
    }
}

@Composable
fun RocketHeader() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF7B1FA2))
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
                    .background(Color.White)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(
                    text = "User Name",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Student, Higher Secondary",
                    color = Color.White.copy(alpha = 0.8f)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {},
            colors = ButtonDefaults.buttonColors(Color.White),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(30.dp)
        ) {
            Text(
                "Tap for Balance",
                color = Color(0xFF7B1FA2),
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
fun Service() {
    Text("Service")
}

@Composable
fun UpdateProfileButton() {
    Button(
        onClick = {},
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 5.dp),
        colors = ButtonDefaults.buttonColors(Color.Red),
        shape = RoundedCornerShape(10.dp)
    ) {
        Text(
            "UPDATE YOUR PROFILE",
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun ThreeByFourGridWithImages(
    onButtonClick: (Int) -> Unit = {},
    gridHeight: Dp = 400.dp
) {
    val gridItems = listOf(
        "Rocket Send Money",
        "Mobile Recharge",
        "Cash Merchant Pay",
        "Add Money",
        "Bill Pay",
        "Fund Transfer",
        "Link A/C Setup",
        "Loan EMI",
        "e-Toll",
        "Donation",
        "Pension",
        "Binimoy"
    )

    val gridImages = listOf(
        R.drawable.send_money_icon,
        R.drawable.mobile_recharge_icon,
        R.drawable.cash_out_icon,
        R.drawable.merfhantpay_icon,
        R.drawable.add_money_icon,
        R.drawable.pay_bill_icon,
        R.drawable.bank_transfer_icon,
        R.drawable.linka_a_c_icon,
        R.drawable.loon,
        R.drawable.e_toll_icon,
        R.drawable.donation_icon,
        R.drawable.pension_icon
    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(4),
        modifier = Modifier
            .fillMaxWidth()
            .height(gridHeight),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(8.dp)
    ) {
        items(gridItems.size) { index ->
            GridItemCellWithImage(
                text = gridItems[index],
                image = painterResource(id = gridImages[index]),
                onClick = { onButtonClick(index) }
            )
        }
    }
}

@Composable
fun GridItemCellWithImage(
    text: String,
    image: Painter,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(80.dp)
                .clickable { onClick() }
        ) {
            Image(
                painter = image,
                contentDescription = text,
                modifier = Modifier.fillMaxSize()
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(text)
    }
}

@Composable
fun RocketBanner(text: String) {
    Card(
        modifier = Modifier
            .padding(horizontal = 8.dp)
            .width(250.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Box(
            modifier = Modifier
                .background(Color(0xFF8E24AA))
                .height(140.dp)
                .fillMaxWidth()
        ) {
            Text(
                text,
                color = Color.White,
                modifier = Modifier.align(Alignment.Center),
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
fun RocketBannerSlider() {
    val banners = listOf(
        "Rocket - বিল পে করা যায় সহজে",
        "Rocket - মোবাইল রিচার্জ করুন দ্রুত",
        "Rocket - ফান্ড ট্রান্সফার এক ক্লিকে",
        "Rocket - ডোনেশন করুন সহজে"
    )

    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(banners.size) { index ->
            RocketBanner(text = banners[index])
        }
    }
}
