package com.iesvirreymorcillo.appdam2627.Componentes.ControlSeleccion

import android.R
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource


@Composable
fun MySwitch0(modifier: Modifier = Modifier) {

    var switchState: Boolean by remember { mutableStateOf(false) }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        Switch(
            checked = switchState,
            onCheckedChange = { switchState = it },

            thumbContent = {
                Icon(
                    painter = painterResource(id = R.drawable.ic_lock_lock),
                    contentDescription = "Icono del switch",
                    tint = Color.White
                )
            },

            enabled = true,

            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.Red,
                uncheckedThumbColor = Color.Blue,
                disabledCheckedThumbColor = Color.Yellow,
                disabledUncheckedThumbColor = Color.Cyan
            )
        )
    }
}
