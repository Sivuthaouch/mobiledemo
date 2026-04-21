package com.example.demomobilebanking.ui.account

import android.app.Dialog
import android.graphics.drawable.Icon
import android.graphics.drawable.shapes.Shape
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalRippleConfiguration
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabIndicatorScope
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.zIndex
import androidx.navigation3.runtime.NavKey
import com.example.demomobilebanking.Account
import com.example.demomobilebanking.R
import com.example.demomobilebanking.ui.home.SimpleDonutChart
import kotlinx.serialization.Serializable




@Composable
fun ScreenAccount(
    modifier: Modifier = Modifier,
    onTransactionClicked : () -> Unit,
    onBackClicked : () -> Unit
) {
    var showDialog by remember { mutableStateOf(value = false) }
    val accountList = listOf(
        Account(id = "001", name = "Jack", accountNumber = "001 001 111", accountBalance = "82.00 USD", accountType = "Mobile Savings Account", labelColor = Color(0xFF004CCC)),
        Account(id = "001", name = "HEAN CHANTREA", accountNumber = "001 001 111", accountBalance = "200.00 USD", accountType = "Mobile Fixed Deposit",labelColor = Color(0xFFFFBD14)),
        Account(id = "001", name = "HEAN CHANTREA", accountNumber = "001 001 111", accountBalance = "200.00 USD", accountType = "Indiviual Internet Banking",labelColor = Color(0xFFFF1477)),
        Account(id = "001", name = "HEAN CHANTREA", accountNumber = "001 001 111", accountBalance = "200.00 USD", accountType = "Mobile Fixed Deposit",labelColor = Color(0xFFFFBD14)),
        Account(id = "001", name = "HEAN CHANTREA", accountNumber = "001 001 111", accountBalance = "200.00 USD", accountType = "Mobile Fixed Deposit",labelColor = Color(0xFFFFBD14)),
        Account(id = "001", name = "HEAN CHANTREA", accountNumber = "001 001 111", accountBalance = "200.00 USD", accountType = "Mobile Fixed Deposit",labelColor = Color(0xFFFFBD14)),
        Account(id = "001", name = "HEAN CHANTREA", accountNumber = "001 001 111", accountBalance = "200.00 USD", accountType = "Mobile Fixed Deposit",labelColor = Color(0xFFFFBD14)),
        Account(id = "001", name = "HEAN CHANTREA", accountNumber = "001 001 111", accountBalance = "200.00 USD", accountType = "Mobile Fixed Deposit",labelColor = Color(0xFFFFBD14)),
        Account(id = "001", name = "HEAN CHANTREA", accountNumber = "001 001 111", accountBalance = "200.00 USD", accountType = "Mobile Fixed Deposit",labelColor = Color(0xFFFFBD14)),
        Account(id = "001", name = "HEAN CHANTREA", accountNumber = "001 001 111", accountBalance = "200.00 USD", accountType = "Mobile Fixed Deposit",labelColor = Color(0xFFFFBD14)),
        Account(id = "001", name = "HEAN CHANTREA", accountNumber = "001 001 111", accountBalance = "200.00 USD", accountType = "Mobile Fixed Deposit",labelColor = Color(0xFFFFBD14)),
    )
    Box(
        modifier= modifier
            .fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_background),
            contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier
                .fillMaxSize()
        )
        Column(
            modifier = modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TopAppBar(
                onBack = onBackClicked
            )
            SegmentedExample()
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                DonutChart(
                    values = listOf(3000f, 3000f),
                    colors = listOf(Color(0xFFFF1477), Color(0xFFFFBD14)),
                    modifier = Modifier
                        .padding(vertical = 30.dp, horizontal = 25.dp)

                )
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp)
                ) {
                    Text(
                        text = "Total available balance",
                        fontWeight = FontWeight.W500,
                        fontSize = 12.sp,
                        color = Color.White,
                        modifier = Modifier
                            .padding( bottom = 10.dp)
                    )
                    HorizontalDivider(modifier = Modifier.padding(end = 16.dp))
                    Row(
                        modifier = Modifier
                            .padding(top = 10.dp)
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Text(
                            text = "USD",
                            fontWeight = FontWeight.W500,
                            color = Color.White,
                            fontSize = 12.sp
                        )
                        Text(
                            text = "250.00",
                            fontWeight = FontWeight.W500,
                            color = Color.White,
                            fontSize = 14.sp
                        )
                    }
                    Spacer(modifier = Modifier.height(5.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Text(
                            text = "KHR",
                            fontWeight = FontWeight.W500,
                            color = Color.White,
                            fontSize = 12.sp
                        )
                        Text(
                            text = "200.00",
                            fontWeight = FontWeight.W500,
                            color = Color.White,
                            fontSize = 14.sp
                        )
                    }

                }
            }
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        color = Color(0xFFF5F9FF)
                    )
            ) {
                LazyColumn(
                    modifier = Modifier
                        .padding(all = 16.dp)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(count = accountList.size) { index ->
                        val account = accountList[index]

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(
                                    interactionSource = remember {
                                        MutableInteractionSource()
                                    },
                                    indication = ripple(),
                                    onClick = {onTransactionClicked()}
                                )
                                .background(
                                    color = Color.White,
                                    shape = RoundedCornerShape(size = 8.dp)
                                )
                                .height(
                                    intrinsicSize = IntrinsicSize.Max
                                )
                        ) {
                            Column(
                                modifier = Modifier
                                    .width(8.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .weight(weight = 1f)
                                        .background(
                                            color = Color(0xFFE5E5E5),
                                            shape = RoundedCornerShape(topStart = 8.dp)
                                        )
                                        .fillMaxWidth()
                                )
                                Box(
                                    modifier = Modifier
                                        .weight(0.5f)
                                        .background(
                                            color = account.labelColor,
                                            shape = RoundedCornerShape(bottomStart = 8.dp)
                                        )
                                        .fillMaxWidth()
                                )
                            }
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(
                                        vertical = 8.dp
                                    )
                                    .padding(start = 12.dp)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = account.name,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.W400,
                                        color = Color.Blue,
                                        modifier = Modifier
                                    )
                                    Spacer(modifier = Modifier.weight(1f))
                                    Icon(
                                        painter = painterResource(R.drawable.ic_option),
                                        contentDescription = null,
                                        tint = Color.Gray,
                                        modifier = Modifier
                                            .padding(end = 12.dp)
                                            .clickable(
                                                interactionSource = remember {
                                                    MutableInteractionSource()
                                                },
                                                indication = ripple(),
                                                onClick = {
                                                    showDialog = true
                                                }
                                            )
                                    )
                                }
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                ) {
                                    Text(
                                        text = account.accountNumber,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.W400,
                                        modifier = Modifier
                                            .padding(vertical = 4.dp)
                                    )

                                }
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                ) {
                                    Text(
                                        text = account.accountType,
                                        modifier = Modifier
                                            .background(
                                                color = account.labelColor,
                                                shape = RoundedCornerShape(size = 4.dp)
                                            )
                                            .padding(vertical = 4.dp)
                                            .padding(horizontal = 6.dp),
                                        color = Color.White
                                    )

                                    Text(
                                        text = account.accountBalance,
                                        fontSize = 16.sp,
                                        textAlign = TextAlign.End,
                                        fontWeight = FontWeight.W700,
                                        color = Color.Black,
                                        modifier = Modifier
                                            .padding(vertical = 4.dp)
                                            .weight(1f)
                                            .padding(end = 12.dp)
                                    )
                                }

                            }
                        }
                    }
                }
            }
            when {
                showDialog -> {
                    AccountInformationDialog(
                        onDismissRequest = {
                            showDialog = false
                        }
                    )
                }
            }
        }
        Box(
            modifier = Modifier
                .fillMaxSize(),
            contentAlignment = Alignment.BottomCenter
        ){
            Row(
                modifier = Modifier

                    .fillMaxWidth()
                    .background(
                        color = Color(0xFF002F80)
                    )
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(vertical = 7.5.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_addwallet),
                        contentDescription = null,
                        tint = Color(0xFFF5F9FF)
                    )
                    Text(
                        text = "New Account",
                        color = Color(0xFFF5F9FF),
                        fontWeight = FontWeight.W400,
                        fontSize = 10.sp
                    )
                }
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(vertical = 7.5.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_addwallet),
                        contentDescription = null,
                        tint = Color(0xFFF5F9FF)
                    )
                    Text(
                        text = "New Account",
                        color = Color(0xFFF5F9FF),
                        fontWeight = FontWeight.W400,
                        fontSize = 10.sp
                    )
                }
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(vertical = 7.5.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_addwallet),
                        contentDescription = null,
                        tint = Color(0xFFF5F9FF)
                    )
                    Text(
                        text = "New Account",
                        color = Color(0xFFF5F9FF),
                        fontWeight = FontWeight.W400,
                        fontSize = 10.sp,
                        modifier = Modifier
                            .padding(bottom = 2.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun AccountInformationDialog(
    modifier: Modifier = Modifier,
    onDismissRequest: () -> Unit
) {
    Dialog(onDismissRequest = {onDismissRequest()}){
        Column(
            modifier = modifier
                .background(
                    color = Color.White,
                    shape = RoundedCornerShape(size = 16.dp)
                )
        ) {
            Row(
                modifier = Modifier
                    .background(
                        color = Color(0xFF004CCC),
                        shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
                    )
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_x),
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier
                        .padding(top = 12.dp, bottom = 8.dp, start = 16.dp)
                        .clickable(
                            interactionSource = remember {
                                MutableInteractionSource()
                            },
                            indication = ripple(),
                            onClick = {
                                onDismissRequest()
                            }
                        )
                )
                Text(
                    text = "Select Option",
                    fontWeight = FontWeight.W500,
                    fontSize = 16.sp,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 24.dp)
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_share__1_),
                    contentDescription = null,
                    tint = Color.Unspecified,
                    modifier = Modifier
                        .padding(vertical = 16.dp)
                        .padding(start = 16.dp)
                )
                Text(
                    text = "Share account detail",
                    fontWeight = FontWeight.W500,
                    fontSize = 14.sp,
                    color = Color(0xFF004CCC),
                    modifier = Modifier
                        .padding(start = 10.dp)
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_summary),
                    contentDescription = null,
                    tint = Color.Unspecified,
                    modifier = Modifier
                        .padding(vertical = 16.dp)
                        .padding(start = 16.dp)
                )
                Text(
                    text = "Account summary",
                    fontWeight = FontWeight.W500,
                    fontSize = 14.sp,
                    color = Color(0xFF004CCC),
                    modifier = Modifier
                        .padding(start = 10.dp)
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_file_arrow_down),
                    contentDescription = null,
                    tint = Color.Unspecified,
                    modifier = Modifier
                        .padding(vertical = 16.dp)
                        .padding(start = 16.dp)
                )
                Text(
                    text = "Download statement",
                    fontWeight = FontWeight.W500,
                    fontSize = 14.sp,
                    color = Color(0xFF004CCC),
                    modifier = Modifier
                        .padding(start = 10.dp)
                )
            }

        }
    }
}
@Composable
fun TopAppBar(
    modifier: Modifier = Modifier,
    onBack : () -> Unit
) {

    Row(
        modifier = modifier
            .statusBarsPadding()
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_angle_back),
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier
                .padding(all = 16.dp)
                .clickable(
                    interactionSource = remember {
                        MutableInteractionSource()
                    },
                    indication = ripple(),
                    onClick = {onBack()}
                )
        )
        Spacer(modifier = Modifier.weight(1f))
        Row(
            modifier = Modifier
            ,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_normal_demo),
                contentDescription = null,
                tint = Color.Unspecified
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Account",
                fontWeight = FontWeight.W700,
                fontSize = 16.sp,
                color = Color.White
            )
        }
        Spacer(modifier = Modifier.weight(1f))
        Icon(
            painter = painterResource(R.drawable.ic_total__sales),
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier
                .padding(16.dp)
        )
    }
}
@Composable
fun DonutChart(
    values: List<Float>,
    colors: List<Color>,
    modifier: Modifier = Modifier
) {
    val total = values.sum()

    Canvas(
        modifier = modifier.size(100.dp)
    ) {
        var startAngle = -90f

        values.forEachIndexed { index, value ->
            val sweepAngle = (value / total) * 360f

            drawArc(
                color = colors[index],
                startAngle = startAngle,
                sweepAngle = sweepAngle,
                useCenter = false,
                style = Stroke(
                    width = 50f, // thickness
                    cap = StrokeCap.Square// smooth edges
                )
            )

            startAngle += sweepAngle
        }
    }
}
@Composable
fun SegmentedControl(
    options: List<String>,
    selectedIndex: Int,
    onOptionSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor = Color(0xFF1E5BB8)
    val selectedColor = Color.White
    val unselectedColor = Color.Transparent
    val textSelectedColor = Color(0xFF1E5BB8)
    val textUnselectedColor = Color.White

    Row(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(backgroundColor)
            .padding(4.dp)
    ) {
        options.forEachIndexed { index, text ->
            val isSelected = index == selectedIndex

            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(50))
                    .background(if (isSelected) selectedColor else unselectedColor)
                    .clickable { onOptionSelected(index) }
                    .padding(vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = text,
                    color = if (isSelected) textSelectedColor else textUnselectedColor,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}
@Composable
fun SegmentedExample(
    modifier: Modifier = Modifier
) {
    var selectedIndex by remember { mutableStateOf(0) }

    val options = listOf("Savings", "Deposits", "Loans")

    SegmentedControl(
        options = options,
        selectedIndex = selectedIndex,
        onOptionSelected = { selectedIndex = it },
        modifier = modifier.padding(horizontal = 16.dp)
    )
}

@Preview
@Composable
private fun AccountInformationDialogPreview() {
    AccountInformationDialog(
        onDismissRequest = {}
    )
}
@Preview(showBackground = true)
@Composable
private fun ScreenAccountPreview() {
    ScreenAccount(
        onTransactionClicked = {},
        onBackClicked = {}
    )
}