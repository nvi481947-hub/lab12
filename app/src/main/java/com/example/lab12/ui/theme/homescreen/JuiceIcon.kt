package com.example.lab12.ui.theme.homescreen

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import com.example.lab12.R
import com.example.lab12.data.JuiceColor

@Composable
fun JuiceIcon(color: String, modifier: Modifier = Modifier) {
    val juiceIconContentDescription = stringResource(R.string.juice_color_description, color)
    Box(
        modifier.semantics {
            contentDescription = juiceIconContentDescription
        }
    ) {
        Icon(
            painter = painterResource(R.drawable.juice_color),
            contentDescription = null,
            tint = JuiceColor.valueOf(color).color,
            modifier = Modifier.align(Alignment.Center)
        )
        Icon(painter = painterResource(R.drawable.juice_clear_icon), contentDescription = null)
    }
}
