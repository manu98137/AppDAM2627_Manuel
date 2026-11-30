package com.iesvirreymorcillo.appdam2627.Componentes.ControlSeleccion

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun MyRadioAvanzado0(modifier: Modifier = Modifier) {
    var selectedName: String by remember { mutableStateOf("") }

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        RadioButtonComponent(name = "opción 1", selectedName = selectedName, onItemSelected = { selectedName = it })
        RadioButtonComponent(name = "opción 2", selectedName = selectedName, onItemSelected = { selectedName = it })
        RadioButtonComponent(name = "opción 3", selectedName = selectedName, onItemSelected = { selectedName = it })
        RadioButtonComponent(name = "opción 4", selectedName = selectedName, onItemSelected = { selectedName = it })
    }
}

@Composable
fun RadioButtonComponent(
    name: String,
    selectedName: String,
    onItemSelected: (String) -> Unit
) {
    Row {
        RadioButton(
            selected = name == selectedName,
            onClick = { onItemSelected(name) }
        )
        Text(name, modifier = Modifier.clickable{onItemSelected(name)})
    }
}
