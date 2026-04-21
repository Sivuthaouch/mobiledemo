package com.example.demomobilebanking.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.example.demomobilebanking.ui.account.ScreenAccount
import com.example.demomobilebanking.ui.account.ScreenTransaction
import com.example.demomobilebanking.ui.home.DashBoard
import com.example.demomobilebanking.ui.home.ScreenHomeDashBoard
import com.example.demomobilebanking.ui.transfer.ConfirmTransfer
import com.example.demomobilebanking.ui.transfer.MenuTransfer
import com.example.demomobilebanking.ui.transfer.ScreenConfirmTransfer
import com.example.demomobilebanking.ui.transfer.ScreenMenuTransfer
import com.example.demomobilebanking.ui.transfer.ScreenSuccessfulTransfer
import com.example.demomobilebanking.ui.transfer.ScreenTransferToOwnAccount
import com.example.demomobilebanking.ui.transfer.SuccessfulTransfer
import com.example.demomobilebanking.ui.transfer.TransferToOwnAccount

data object Account

data object Transaction

@Composable
fun AppNavigation(){
    val backStack = remember { mutableStateListOf<Any>(DashBoard) }

    fun onBack() {
        backStack.removeLastOrNull()
    }
    NavDisplay(
        backStack = backStack,
        onBack = { onBack()},
        entryProvider = { key ->
            when (key){
                is DashBoard -> NavEntry(key){
                    ScreenHomeDashBoard(
                        onAccountClicked = {
                            backStack.add(element = Account)
                        },
                        onTransferClicked = {
                            backStack.add(element = MenuTransfer)
                        }
                    )
                }
                is Account -> NavEntry(key){
                    ScreenAccount(
                        onTransactionClicked ={
                            backStack.add(element = Transaction)
                        },
                        onBackClicked = {
                            onBack()
                        }
                    )
                }
                is Transaction -> NavEntry(key){
                    ScreenTransaction(
                        onBack = {onBack()}
                    )
                }
                is MenuTransfer -> NavEntry(key){
                    ScreenMenuTransfer(
                        onTransferToOwnAccountClicked = {
                            backStack.add(element = TransferToOwnAccount)
                        }
                    )
                }
                is TransferToOwnAccount -> NavEntry(key){
                    ScreenTransferToOwnAccount(
                        onTransferSuccess = {
                            backStack.add(element = ConfirmTransfer)
                        }
                    )
                }
                is ConfirmTransfer -> NavEntry(key){
                    ScreenConfirmTransfer(
                        onConfirmSuccess =  {
                            backStack.add(SuccessfulTransfer)
                        }
                    )
                }
                is SuccessfulTransfer -> NavEntry(key){
                    ScreenSuccessfulTransfer(

                    )
                }
                else -> NavEntry(Unit){}
            }
        }
    )
}