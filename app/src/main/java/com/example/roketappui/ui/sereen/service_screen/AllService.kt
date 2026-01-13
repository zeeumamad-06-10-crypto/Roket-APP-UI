package com.example.roketappui.ui.sereen.service_screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Card
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.roketappui.R
import com.example.roketappui.nav.Routes

@Composable
fun GridItemCellWithImage(
    text: String,
    image: Painter,
    onClick: () -> Unit
) {
    Card {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .clickable { onClick() },
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(80.dp)
            ) {
                Image(
                    painter = image,
                    contentDescription = text,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text,
                color = Color.Black,
                fontSize = 10.sp
            )
        }
    }
}

@Composable
fun AllService(
    navController: NavController,
    gridHeight: Dp = 400.dp
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(gridHeight)
    ) {
        val gridItems = listOf(
            "Rocket Send Money",
            "Mobile Recharge",
            "Cash Out",
            "Merchant Pay",
            "Add Money",
            "Bill Pay",
            "Fund Transfer",
            "Link A/C Setup",
            "Loan EMI",
            "e-Toll",
            "Metro Rail",
            "Insurance Plan",
            "Binimoy",
            "Donation",
            "Pension"
        )

        val gridImages = listOf(
            R.drawable.send_money_icon,
            R.drawable.mobile_recharge_icon,
            R.drawable.cash_out_icon,
            R.drawable.merchant_pay_icon,
            R.drawable.add_money_icon,
            R.drawable.pay_bill_icon,
            R.drawable.fund_transfer_icon,
            R.drawable.linka_a_c_icon,
            R.drawable.loan_icon,
            R.drawable.e_toll_icon,
            R.drawable.metro_rail_icon,
            R.drawable.insurance_plan_icon,
            R.drawable.metro_rail_icon,
            R.drawable.donation_icon,
            R.drawable.pension_icon
        )

        val gridRoutes = listOf(
            Routes.SendMoney,
            Routes.MobileRecharge,
            Routes.CashOut,
            Routes.MerchantPay,
            Routes.AddMoney,
            Routes.BillPay,
            Routes.FundTransfer,
            Routes.LinkAccountSetup,
            Routes.LoanEMI,
            Routes.EToll,
            Routes.MetroRail,
            Routes.InsurancePlan,
            Routes.Binimoy,
            Routes.Donation,
            Routes.Pension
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
                    onClick = { navController.navigate(gridRoutes[index].route) }
                )
            }
        }
    }
    Divider()
}
