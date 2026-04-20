package com.example.demomobilebanking.ui.basic_components

import android.R.attr.contentDescription
import android.R.attr.shape
import android.R.attr.start
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DatePicker
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.demomobilebanking.R

@Composable
fun PeriodDialog(
    modifier: Modifier = Modifier,
    onDismissRequest: () -> Unit,
    onConfirmClicked : (Long?, Long?) -> Unit
) {
    var showDialog by remember { mutableStateOf(false) }

    var startDate by remember { mutableStateOf<Long?>(null) }
    var endDate by remember { mutableStateOf<Long?>(null) }

    val startDateText = startDate?.let { convertMillisToDate(it) } ?: ""
    val endDateText = endDate?.let { convertMillisToDate(it) } ?: ""


    if (showDialog){
        DatePickerComponent(
            onDateRangeSelected = {
                (start, end) ->
                startDate = start
                endDate = end
            },
            onDismiss = {
                showDialog = false
            }
        )
    }

    Dialog(
        onDismissRequest = {onDismissRequest()}
    ){
        Column(
            modifier = modifier
                .fillMaxWidth()
                .background(
                    color = Color.White,
                    shape = RoundedCornerShape(12.dp)
                )
        ) {
            Text(
                text = "Filter Period",
                fontWeight = FontWeight.W500,
                fontSize = 16.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp)
            )
            OutlinedTextField(
                value = startDateText,
                onValueChange = {},
                label = {
                    Text(
                        text = "From Date"
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .clickable(
                        interactionSource = remember {
                            MutableInteractionSource()
                        },
                        indication = ripple(),
                        onClick = {
                            showDialog = true
                        }
                    ),
                enabled = false,
                colors = OutlinedTextFieldDefaults.colors(
                    disabledTextColor = Color.Black
                )
            )
            OutlinedTextField(
                value = endDateText,
                onValueChange = {},
                label = {
                    Text(
                        text = "To Date"
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 16.dp)
                    .clickable(
                        interactionSource = remember {
                            MutableInteractionSource()
                        },
                        indication = ripple(),
                        onClick = {
                            showDialog = true
                        }
                    ),
                enabled = false,
                colors = OutlinedTextFieldDefaults.colors(
                    disabledTextColor = Color.Black
                )
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(
                            border = BorderStroke(
                                width = 1.dp,
                                color = Color.LightGray
                            ),
                            shape = RoundedCornerShape(bottomStart = 12.dp)
                        )
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ){
                    Text(
                        modifier = Modifier
                            .padding(vertical = 13.dp),
                        text = "Cancel"
                    )
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(
                            border = BorderStroke(
                                width = 1.dp,
                                color = Color.LightGray,
                            ),
                            shape = RoundedCornerShape(
                                bottomEnd = 12.dp
                            )
                        )
                        .clickable(
                            interactionSource = remember {
                                MutableInteractionSource()
                            },
                            indication = ripple(),
                            onClick = {
                                onConfirmClicked(startDate, endDate)
                                onDismissRequest()
                            }
                        )
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ){
                    Text(
                        modifier = Modifier
                            .padding(vertical = 13.dp),
                        text = "OK"
                    )
                }
            }
        }
    }

}



@Preview(showBackground = true)
@Composable
private fun PeriodDialogPreview() {
    PeriodDialog(
        onDismissRequest = {},
        onConfirmClicked = { start, end ->

        }
    )
}


