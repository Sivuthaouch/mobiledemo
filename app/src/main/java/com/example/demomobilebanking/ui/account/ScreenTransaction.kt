package com.example.demomobilebanking.ui.account

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavKey
import com.example.demomobilebanking.R
import com.example.demomobilebanking.ui.basic_components.FilterAmountDialog
import com.example.demomobilebanking.ui.basic_components.PeriodDialog
import com.example.demomobilebanking.ui.basic_components.QuickTransferBottomSheet
import com.example.demomobilebanking.ui.basic_components.TransactionComponent
import com.example.demomobilebanking.ui.basic_components.TransactionDetailBottomSheet
import com.example.demomobilebanking.ui.basic_components.convertMillisToDate
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScreenTransaction(
    modifier: Modifier = Modifier,
    onBack : () -> Unit
) {
    var showSheet by remember { mutableStateOf(value = false) }
    var showFilterDialog by remember { mutableStateOf(value = false) }
    var selectedRange by remember { mutableStateOf<String?>(value = null) }

    var showTransactionSheet by remember { mutableStateOf(value = false) }
    val scope = rememberCoroutineScope()

    var showPeriodDialog by remember { mutableStateOf(value = false) }
    var startDate by remember { mutableStateOf<Long?>(value = null) }
    var endDate by remember { mutableStateOf<Long?>(value = null) }
    val chipText = if (startDate != null && endDate != null) {
        "${convertMillisToDate(millis = startDate!!)} - ${convertMillisToDate(millis = endDate!!)}"
    } else {
        "Period"
    }
    val transactionState = rememberModalBottomSheetState (
        skipPartiallyExpanded = true
    )
    if (showTransactionSheet){
        TransactionDetailBottomSheet(
            onDismissRequest = {
                showTransactionSheet = false
            },
            sheetState = transactionState

        )
    }
    if (showSheet) {
        QuickTransferBottomSheet(
            onDismissRequest = {
                showSheet = false
            }
        )
    }
    if (showFilterDialog){
        FilterAmountDialog(
            onDismissRequest = {
                showFilterDialog = false
            },
            onConfirmClicked = { from, to ->
                selectedRange = "$$from - $$to"
                showFilterDialog = false
            }
        )
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
    ){
        Image(
            painter = painterResource(id = R.drawable.img_background),
            contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier
                .fillMaxSize()
        )
        Column(
            modifier = modifier
                .fillMaxSize()
        ) {
            Row(
                modifier = Modifier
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
                            onClick = onBack

                        )
                )
                Text(
                    text = "Transaction",
                    color = Color.White,
                    fontWeight = FontWeight.W500,
                    fontSize = 16.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 48.dp)
                )
            }
            Row(
                modifier = Modifier
                    .padding(horizontal = 16.dp, vertical = 10.dp)
                    .fillMaxWidth()
                    .background(
                        color = Color.White,
                        shape = RoundedCornerShape(size = 18.dp)
                    )
            ) {
                Text(
                    text = "Search",
                    fontWeight = FontWeight.W500,
                    fontSize = 14.sp,
                    color = Color(0xFF999999),
                    modifier = Modifier
                        .padding(vertical = 8.dp, horizontal = 16.dp)
                )
            }
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        color = Color(0xFFEFEEF4)
                    )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FilterChip(
                        onClick = {showFilterDialog = true},
                        label = {
                            Text(
                                selectedRange ?:"Amount"
                                )
                        },
                        selected = selectedRange!= null,
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Color(0xFF004CCC),
                            selectedLabelColor = Color.White,
                            containerColor = Color(0xFFE5E5E5)

                        ),
                        shape = RoundedCornerShape(16.dp),
                        border = null,
                        trailingIcon = {
                            if (selectedRange != null){
                                Icon(
                                    painter = painterResource(R.drawable.ic_cancel),
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier
                                        .clickable{
                                            startDate = null
                                            endDate = null
                                        }
                                )
                            }
                        }
                    )
                    FilterChip(
                        onClick = {showPeriodDialog = true},
                        label = {
                            Text(
                                   text =  chipText,

                            )
                        },
                        selected = startDate != null && endDate != null,
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Color(0xFF004CCC),
                            selectedLabelColor = Color.White,
                            containerColor = Color(0xFFE5E5E5)

                        ),
                        shape = RoundedCornerShape(16.dp),
                        border = null,
                        trailingIcon = {
                            if (startDate != null || endDate != null){
                                Icon(
                                    painter = painterResource(R.drawable.ic_cancel),
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier
                                        .clickable{
                                            startDate = null
                                            endDate = null
                                        }
                                )
                            }
                        }
                    )

                }
                if (showPeriodDialog){
                    PeriodDialog(
                        onDismissRequest = {
                            showPeriodDialog = false
                        },
                        onConfirmClicked = {
                            start, end ->
                            startDate = start
                            endDate = end
                        }
                    )

                }
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            color = Color(0xFFEFEEF4)
                        )
                ) {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 16.dp)
                    ) {
                        stickyHeader {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        color = Color(0xFFEFEEF4)
                                    )
                            ) {

                                Text(
                                    text = "Today",
                                    fontWeight = FontWeight.W500,
                                    fontSize = 12.sp,
                                    color = Color(0xFF999999),
                                    modifier = Modifier
                                        .padding(vertical = 12.dp)
                                )
                            }
                        }

                        item {
                            TransactionComponent(
                                icon = painterResource(R.drawable.ic_merchant),
                                description = "KHQR Payment from\n" +
                                        "Chan thona",
                                onClicked = {
                                    scope.launch {
                                        transactionState.hide()
                                    }.invokeOnCompletion {
                                        if (!transactionState.isVisible){
                                            showTransactionSheet = true
                                        }
                                    }
                                            },
                                amount = "200.00 "
                            )
                            TransactionComponent(
                                icon = painterResource(R.drawable.ic_bakaong_icon),
                                description = "KHQR Payment from\n" +
                                        "Chan thona",
                                onClicked = {showTransactionSheet = true},
                                amount = "200.00 ",
                                modifier = Modifier
                                    .padding(top = 12.dp)
                            )
                            TransactionComponent(
                                icon = painterResource(R.drawable.ic_bakaong_icon),
                                description = "KHQR Payment from\n" +
                                        "Chan thona",
                                onClicked = {showTransactionSheet = true},
                                amount = "200.00 ",
                                modifier = Modifier
                                    .padding(top = 12.dp)
                            )
                            TransactionComponent(
                                icon = painterResource(R.drawable.ic_bakaong_icon),
                                description = "KHQR Payment from\n" +
                                        "Chan thona",
                                onClicked = {showTransactionSheet = true},
                                amount = "200.00 ",
                                modifier = Modifier
                                    .padding(top = 12.dp)
                            )
                            TransactionComponent(
                                icon = painterResource(R.drawable.ic_bakaong_icon),
                                description = "KHQR Payment from\n" +
                                        "Chan thona",
                                onClicked = {},
                                amount = "200.00 ",
                                modifier = Modifier
                                    .padding(top = 12.dp)
                            )

                        }
                        stickyHeader {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        color = Color(0xFFEFEEF4)
                                    )
                            ) {

                                Text(
                                    text = "Yesterday",
                                    fontWeight = FontWeight.W500,
                                    fontSize = 12.sp,
                                    color = Color(0xFF999999),
                                    modifier = Modifier
                                        .padding(vertical = 12.dp)
                                )
                            }
                        }
                    item {
                        TransactionComponent(
                            icon = painterResource(R.drawable.ic_bakaong_icon),
                            description = "KHQR Payment from\n" +
                                    "Chan thona",
                            onClicked = {},
                            amount = "200.00 "
                        )
                        TransactionComponent(
                            icon = painterResource(R.drawable.ic_bakaong_icon),
                            description = "KHQR Payment from\n" +
                                    "Chan thona",
                            onClicked = {},
                            amount = "200.00 ",
                            modifier = Modifier
                                .padding(top = 12.dp)
                        )
                        TransactionComponent(
                            icon = painterResource(R.drawable.ic_bakaong_icon),
                            description = "KHQR Payment from\n" +
                                    "Chan thona",
                            onClicked = {},
                            amount = "200.00 ",
                            modifier = Modifier
                                .padding(top = 12.dp)
                        )
                        TransactionComponent(
                            icon = painterResource(R.drawable.ic_bakaong_icon),
                            description = "KHQR Payment from\n" +
                                    "Chan thona",
                            onClicked = {},
                            amount = "200.00 ",
                            modifier = Modifier
                                .padding(top = 12.dp)
                        )
                        TransactionComponent(
                            icon = painterResource(R.drawable.ic_bakaong_icon),
                            description = "KHQR Payment from\n" +
                                    "Chan thona",
                            onClicked = {},
                            amount = "200.00 ",
                            modifier = Modifier
                                .padding(top = 12.dp)
                        )


                        TransactionComponent(
                            icon = painterResource(R.drawable.ic_bakaong_icon),
                            description = "KHQR Payment from\n" +
                                    "Chan thona",
                            onClicked = {},
                            amount = "200.00 "
                        )
                        TransactionComponent(
                            icon = painterResource(R.drawable.ic_bakaong_icon),
                            description = "KHQR Payment from\n" +
                                    "Chan thona",
                            onClicked = {},
                            amount = "200.00 ",
                            modifier = Modifier
                                .padding(top = 12.dp)
                        )
                        TransactionComponent(
                            icon = painterResource(R.drawable.ic_bakaong_icon),
                            description = "KHQR Payment from\n" +
                                    "Chan thona",
                            onClicked = {},
                            amount = "200.00 ",
                            modifier = Modifier
                                .padding(top = 12.dp)
                        )
                        TransactionComponent(
                            icon = painterResource(R.drawable.ic_bakaong_icon),
                            description = "KHQR Payment from\n" +
                                    "Chan thona",
                            onClicked = {},
                            amount = "200.00 ",
                            modifier = Modifier
                                .padding(top = 12.dp)
                        )
                        TransactionComponent(
                            icon = painterResource(R.drawable.ic_bakaong_icon),
                            description = "KHQR Payment from\n" +
                                    "Chan thona",
                            onClicked = {},
                            amount = "200.00 ",
                            modifier = Modifier
                                .padding(top = 12.dp)
                        )
                    }

                        stickyHeader {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        color = Color(0xFFEFEEF4)
                                    )
                            ) {

                                Text(
                                    text = "Today",
                                    fontWeight = FontWeight.W500,
                                    fontSize = 12.sp,
                                    color = Color(0xFF999999),
                                    modifier = Modifier
                                        .padding(vertical = 12.dp)
                                )
                            }
                        }
                        item {
                            TransactionComponent(
                                icon = painterResource(R.drawable.ic_merchant),
                                description = "KHQR Payment from\n" +
                                        "Chan thona",
                                onClicked = {},
                                amount = "200.00 "
                            )
                            TransactionComponent(
                                icon = painterResource(R.drawable.ic_bakaong_icon),
                                description = "KHQR Payment from\n" +
                                        "Chan thona",
                                onClicked = {},
                                amount = "200.00 ",
                                modifier = Modifier
                                    .padding(top = 12.dp)
                            )
                            TransactionComponent(
                                icon = painterResource(R.drawable.ic_bakaong_icon),
                                description = "KHQR Payment from\n" +
                                        "Chan thona",
                                onClicked = {},
                                amount = "200.00 "
                            )
                            TransactionComponent(
                                icon = painterResource(R.drawable.ic_bakaong_icon),
                                description = "KHQR Payment from\n" +
                                        "Chan thona",
                                onClicked = {},
                                amount = "200.00 ",
                                modifier = Modifier
                                    .padding(top = 12.dp)
                            )
                            TransactionComponent(
                                icon = painterResource(R.drawable.ic_bakaong_icon),
                                description = "KHQR Payment from\n" +
                                        "Chan thona",
                                onClicked = {},
                                amount = "200.00 ",
                                modifier = Modifier
                                    .padding(top = 12.dp)
                            )


                            TransactionComponent(
                                icon = painterResource(R.drawable.ic_bakaong_icon),
                                description = "KHQR Payment from\n" +
                                        "Chan thona",
                                onClicked = {},
                                amount = "200.00 "
                            )
                            TransactionComponent(
                                icon = painterResource(R.drawable.ic_bakaong_icon),
                                description = "KHQR Payment from\n" +
                                        "Chan thona",
                                onClicked = {},
                                amount = "200.00 ",
                                modifier = Modifier
                                    .padding(top = 12.dp)
                            )
                            TransactionComponent(
                                icon = painterResource(R.drawable.ic_bakaong_icon),
                                description = "KHQR Payment from\n" +
                                        "Chan thona",
                                onClicked = {},
                                amount = "200.00 ",
                                modifier = Modifier
                                    .padding(top = 12.dp)
                            )
                            TransactionComponent(
                                icon = painterResource(R.drawable.ic_bakaong_icon),
                                description = "KHQR Payment from\n" +
                                        "Chan thona",
                                onClicked = {},
                                amount = "200.00 ",
                                modifier = Modifier
                                    .padding(top = 12.dp)
                            )
                            TransactionComponent(
                                icon = painterResource(R.drawable.ic_bakaong_icon),
                                description = "KHQR Payment from\n" +
                                        "Chan thona",
                                onClicked = {},
                                amount = "200.00 ",
                                modifier = Modifier
                                    .padding(top = 12.dp)
                            )
                        }
                    }
                }
            }
        }
        Box(
            modifier = Modifier
                .navigationBarsPadding()
                .fillMaxSize(),
            contentAlignment = Alignment.BottomCenter
        ){

            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .clickable(
                        interactionSource = remember {
                            MutableInteractionSource()
                        },
                        indication = ripple(),
                        onClick = { showSheet = true }
                    )
                    .fillMaxWidth()
                    .height(height = 60.dp)
                    .background(
                        shape = RoundedCornerShape(size = 16.dp),
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                Color(
                                    color = 0xFF1A6FFF
                                ),
                                Color(
                                    color = 0xFF002F80
                                ),
                            )
                        )
                    )
            ){
                Text(
                    text = "QUICK TRANSACTIONS",
                    fontWeight = FontWeight.W700,
                    fontSize = 18.sp,
                    textAlign = TextAlign.Center,
                    color = Color.White
                )
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
private fun ScreenTransactionPreview() {
    ScreenTransaction(
        onBack = {}
    )
}