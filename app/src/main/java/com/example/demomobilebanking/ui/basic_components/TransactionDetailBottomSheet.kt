package com.example.demomobilebanking.ui.basic_components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.demomobilebanking.R
import com.example.demomobilebanking.ui.transfer.DisplayField

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionDetailBottomSheet(
    modifier: Modifier = Modifier,
    onDismissRequest : () -> Unit,
    sheetState: SheetState,
) {
    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        containerColor = Color.White,
        dragHandle = null,
        sheetState = sheetState
    ) {
        Column(
            modifier = modifier
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(6.dp))
            Box(
                modifier = Modifier
                    .width(34.dp)
                    .height(3.dp)
                    .background(
                        color = Color(0xFF999999)
                    )
            )
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_merchant),
                    contentDescription = null,
                    tint = Color.Unspecified,
                    modifier = Modifier
                        .padding(start = 16.dp)
                        .padding(vertical = 30.dp)
                )
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp)
                ) {
                    Row(
                        modifier = Modifier,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Text(
                            text = "Paid to",
                            fontWeight = FontWeight.W500,
                            fontSize = 12.sp
                        )
                        Text(
                            text = "Robert Fox And Song Vuthy ",
                            fontWeight = FontWeight.W700,
                            fontSize = 16.sp,
                            modifier = Modifier
                                .padding(start = 2.dp)
                        )
                    }
                    Row(
                        modifier = Modifier,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Text(
                            text = "-200",
                            fontWeight = FontWeight.W700,
                            fontSize = 18.sp,
                            color = Color(0xFFDF0826)
                        )
                        Text(
                            text = " USD",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.W700,
                            color = Color(0xFFDF0826)
                        )
                    }
                }
            }
            Canvas(modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
            ) {
                drawLine(
                    color = Color.Black,
                    start = Offset(x = 0f, y = 0f),
                    end = Offset(x = size.width, y = 0f),
                    pathEffect = PathEffect.dashPathEffect(intervals = floatArrayOf(4.dp.toPx(), 4.dp.toPx()), phase = 0f)
                )
            }
            DisplayField(
                type = "Trx.ID:",
                credential = "333322255524",
                modifier = Modifier
                    .padding(horizontal = 30.dp)
                    .padding(top = 16.dp, bottom = 8.dp)
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 30.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Bakong Hash #:",
                    fontWeight = FontWeight.W400,
                    fontSize = 14.sp,
                    color = Color(0xFF808080)
                )
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = "988909295305",
                    fontWeight = FontWeight.W400,
                    fontSize = 14.sp,
                    color = Color(0xFF004CCC),
                    modifier = Modifier
                )
                Icon(
                    painter = painterResource(id = R.drawable.ic_copy2),
                    contentDescription = null,
                    tint = Color.Unspecified,
                    modifier = Modifier
                        .padding(start = 4.dp)
                )
            }
            DisplayField(
                type = "Transaction Date:",
                credential = "09 Apr 2026 | 2:25 PM",
                modifier = Modifier
                    .padding(horizontal = 30.dp, vertical = 8.dp)
            )
            DisplayField(
                type = "Exchange:",
                credential = "1.00 USD = 40,731.00 KHR",
                modifier = Modifier
                    .padding(horizontal = 30.dp, vertical = 8.dp)
            )
            DisplayField(
                type = "Approx.amount:",
                credential = "200 USD",
                modifier = Modifier
                    .padding(horizontal = 30.dp, vertical = 8.dp)
            )
            DisplayField(
                type = "Debit amount:",
                credential = "198.00 USD",
                modifier = Modifier
                    .padding(horizontal = 30.dp, vertical = 8.dp)
            )
            DisplayField(
                type = "Status :",
                credential = "Success",
                modifier = Modifier
                    .padding(horizontal = 30.dp)
                    .padding(top = 8.dp, bottom = 8.dp)
            )
            DisplayField(
                type = "Receiver",
                credential = "Albert Flores \n USD | 001 001 111",
                modifier = Modifier
                    .padding(top = 8.dp, )
                    .padding(horizontal = 30.dp)
            )
            DisplayField(
                type = "Remark:",
                credential = "For monthly expense",
                modifier = Modifier
                    .padding(top = 8.dp, bottom = 30.dp)
                    .padding(horizontal = 30.dp)
            )
            Canvas(modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
            ) {
                drawLine(
                    color = Color.Black,
                    start = Offset(x = 0f, y = 0f),
                    end = Offset(x = size.width, y = 0f),
                    pathEffect = PathEffect.dashPathEffect(intervals = floatArrayOf(10f, 10f), phase = 0f)
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                Column(
                    modifier = Modifier
                        .padding(horizontal =16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_share),
                        contentDescription = null,
                        tint = Color.Unspecified
                    )
                    Text(
                        text = "Share",
                        fontWeight = FontWeight.W400,
                        fontSize = 14.sp,
                        color = Color(0xFF004CCC)
                    )
                }
                Column(
                    modifier = Modifier
                        .padding(horizontal = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_download),
                        contentDescription = null,
                        tint = Color.Unspecified
                    )
                    Text(
                        text = "Download",
                        fontWeight = FontWeight.W400,
                        fontSize = 14.sp,
                        color = Color(0xFF004CCC)
                    )
                }
                Column(
                    modifier = Modifier
                        .padding(horizontal = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_return),
                        contentDescription = null,
                        tint = Color.Unspecified
                    )
                    Text(
                        text = "Repeat",
                        fontWeight = FontWeight.W400,
                        fontSize = 14.sp,
                        color = Color(0xFF004CCC)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
private fun TransactionDetailBottomSheetPreview() {
    TransactionDetailBottomSheet(
        onDismissRequest = {},
        sheetState = rememberModalBottomSheetState(
            skipPartiallyExpanded = true
        )
    )
}