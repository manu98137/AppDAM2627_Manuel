package com.iesvirreymorcillo.appdam2627.Componentes.ControlSeleccion

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun MyCheckBox0(modifier: Modifier = Modifier) {

    var state: Boolean by remember { mutableStateOf(false) }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically
            //, modifier = Modifier.clickable {state = !state}
        ) {

            Checkbox(
                checked = state,
                onCheckedChange = { state = it },
                enabled = true,
                colors = CheckboxDefaults.colors(
                    checkedColor = Color.Green,
                    checkmarkColor = Color.Blue,
                    uncheckedColor = Color.Black,
                    disabledCheckedColor = Color.Gray,
                    disabledUncheckedColor = Color.Gray
                )
            )

            Spacer(modifier = Modifier.width(12.dp))

            Text(text = "Aceptar condiciones")
        }
    }
}
