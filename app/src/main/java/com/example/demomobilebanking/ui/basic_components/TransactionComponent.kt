package com.example.demomobilebanking.ui.basic_components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TransactionComponent(
    icon : Painter,
    description : String,
    onClicked : () -> Unit,
    amount : String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = Color.White,
                shape = RoundedCornerShape(10.dp)
            )
            .clickable(
                interactionSource = remember {
                    MutableInteractionSource()
                },
                indication = ripple(),
                onClick = onClicked
            )
    ) {
        Row(
            modifier = Modifier
                .padding(start = 10.dp)
                .padding(vertical = 8.dp)
                .weight(1f),
            verticalAlignment = Alignment.Top
        ) {
            Icon(
                painter = icon,
                contentDescription = null,
                tint = Color.Unspecified,
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = description,
                fontWeight = FontWeight.W500,
                fontSize = 12.sp,
                modifier = Modifier
            )
        }
        Text(
            text = amount,
            fontWeight = FontWeight.W700,
            fontSize = 14.sp,
            color = Color(0xFF6AB941),
            modifier = Modifier
                .padding(top = 8.dp)
        )
        Text(
            text = "USD",
            fontWeight = FontWeight.W400,
            fontSize = 10.sp,
            color = Color(0xFF6AB941),
            modifier = Modifier
                .padding(end = 10.dp, top = 8.dp)
        )
    }

}