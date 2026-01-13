package com.example.roketappui.nav

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MoreVert

sealed class Routes(val route: String) {
    object Home : Routes("home")
    object SignIn : Routes("sign_in")
    object SignUp : Routes("sign_up")
    object More : Routes("more")

    object Scan : Routes("scan")

   object Notification : Routes("notification")




    //All Service

    object SendMoney : Routes("send_money")
    object MobileRecharge : Routes("mobile_recharge")
    object CashOut : Routes("cash_out")
    object MerchantPay : Routes("merchant_pay")
    object AddMoney : Routes("add_money")
    object BillPay : Routes("bill_pay")
    object FundTransfer : Routes("fund_transfer")
    object LinkAccountSetup : Routes("link_account_setup")
    object LoanEMI : Routes("loan_emi")
    object EToll : Routes("e_toll")
    object MetroRail : Routes("metro_rail")
    object InsurancePlan : Routes("insurance_plan")
    object Binimoy : Routes("binimoy")
    object Donation : Routes("donation")
    object Pension : Routes("pension")

    object Camera : Routes("camera")
    object CameraCapture : Routes("camera_capture")

}

val items = listOf(
    NavDataClass("", "home",),
    NavDataClass("", "scan"),
    NavDataClass("", "more", ),

    )