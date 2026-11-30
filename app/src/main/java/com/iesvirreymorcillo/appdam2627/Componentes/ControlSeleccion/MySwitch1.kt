package com.iesvirreymorcillo.appdam2627.Componentes.ControlSeleccion

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun MySwitch1(modifier: Modifier = Modifier) {

    var switchState1: Boolean by remember { mutableStateOf(false) }
    var switchState2: Boolean by remember { mutableStateOf(false) }
    Column( modifier = modifier.fillMaxSize().background(Color.Black).padding(horizontal = 0.dp)){
        Spacer(Modifier.height(10.dp))
        Row(modifier = Modifier.fillMaxWidth().background(Color.DarkGray)) {
            Switch(
                checked = switchState1,
                onCheckedChange = { switchState1 = it },
                modifier = Modifier.padding(horizontal = 16.dp),
                thumbContent = {
                    Icon(
                        imageVector = if (switchState1)
                            Icons.Default.Check
                        else
                            Icons.Default.Close,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = Color.Black
                    )
                },

                enabled = true,

                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color.White,
                    uncheckedThumbColor = Color.White,
                    disabledCheckedThumbColor = Color.Gray,
                    disabledUncheckedThumbColor = Color.DarkGray,
                    checkedTrackColor = Color(0xFF2ECC71),      // Verde
                    uncheckedTrackColor = Color.LightGray
                )
            )
        }

        Spacer(Modifier.height(10.dp))

        Row(modifier = Modifier.fillMaxWidth().background(Color.DarkGray)) {
            Switch(
                checked = switchState2,
                onCheckedChange = { switchState2 = it },
                modifier = Modifier.padding(horizontal = 16.dp),
                thumbContent = {
                    Icon(
                        imageVector = if (switchState2)
                            Icons.Default.Check
                        else
                            Icons.Default.Close,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = Color.Black
                    )
                },

                enabled = true,

                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color.White,
                    uncheckedThumbColor = Color.White,
                    disabledCheckedThumbColor = Color.Gray,
                    disabledUncheckedThumbColor = Color.DarkGray,
                    checkedTrackColor = Color(0xFF2ECC71),      // Verde
                    uncheckedTrackColor = Color.LightGray
                )
            )
        }


    }
}
