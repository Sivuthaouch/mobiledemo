package com.example.demomobilebanking.ui.basic_components

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Done
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.example.demomobilebanking.R

@Composable
fun PeriodFilter(
    modifier: Modifier = Modifier
) {
    var selected by remember { mutableStateOf(false) }

    FilterChip(
        onClick = {selected = !selected},
        label = {
            Text(
                text = "Period"
            )
        },
        selected = selected,
        leadingIcon = if (selected){
            {
                Icon(
                    imageVector = Icons.Filled.Done,
                    contentDescription = "Done icon",
                    modifier = Modifier.size(FilterChipDefaults.IconSize)
                )
            }
        }else{
            null
        },
    )
}