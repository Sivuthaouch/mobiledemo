package com.example.demomobilebanking.ui.basic_components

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
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import kotlin.math.sin

@Composable
fun FilterAmountDialog(
    modifier: Modifier = Modifier,
    onDismissRequest: () -> Unit,
    onConfirmClicked : (String, String) -> Unit
) {
    var fromAmount by remember { mutableStateOf("") }
    var toAmount by remember { mutableStateOf("") }

    var selectedRange by remember { mutableStateOf<String?>(null) }
    val focusManager = LocalFocusManager.current

    Dialog(
        onDismissRequest = {onDismissRequest()}
    ) {
        Column(
            modifier = modifier
                .fillMaxWidth()
                .background(
                    color = Color.White,
                    shape = RoundedCornerShape(12.dp)
                ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Filter Amount",
                fontWeight = FontWeight.W500,
                fontSize = 16.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp)
            )
            OutlinedTextField(
                value = fromAmount,
                onValueChange = {fromAmount = it},
                label = {
                    Text(
                        text = "From Amount"
                    )
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Next
                ),
                keyboardActions = KeyboardActions(
                    onNext = {
                        defaultKeyboardAction(imeAction = ImeAction.Next)
                        focusManager.moveFocus(
                            focusDirection = FocusDirection.Down
                        )
                    }
                )
            )
            OutlinedTextField(
                value = toAmount,
                onValueChange = {toAmount = it},
                label = {
                    Text(
                        text = "To Amount"
                    )
                },
                keyboardActions = KeyboardActions(
                    onDone = {
                        defaultKeyboardAction(imeAction = ImeAction.Done)
                        focusManager.clearFocus()
                    }
                ),
                modifier = Modifier
                    .padding(bottom = 16.dp),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Done
                ),

                singleLine = true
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
                                onConfirmClicked(fromAmount, toAmount)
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

@Preview
@Composable
private fun FilterAmountDialogPreview() {
    FilterAmountDialog(
        onDismissRequest = {},
        onConfirmClicked = {from , to ->}
    )
}