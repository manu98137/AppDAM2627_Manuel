package com.iesvirreymorcillo.appdam2627.Componentes.ControlSeleccion

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.material3.TriStateCheckbox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.unit.dp


@Composable
fun MyTriStateCheckBox1(modifier: Modifier = Modifier) {
    var parentState by remember { mutableStateOf(ToggleableState.Off) }
    var child1 by remember { mutableStateOf(false) }
    var child2 by remember { mutableStateOf(false) }
    var child3 by remember { mutableStateOf(false) }
    var child4 by remember { mutableStateOf(false) }

    LaunchedEffect(child1,child2,child3,child4) {
        parentState = when {
            child1 && child2 && child3 && child4 -> ToggleableState.On
            !child1 && !child2 && !child3 && !child4-> ToggleableState.Off
            else -> ToggleableState.Indeterminate
        }
    }

    Column(modifier = modifier) {
        Row( verticalAlignment = Alignment.CenterVertically) {
            TriStateCheckbox(parentState, onClick ={
                val newState = parentState != ToggleableState.On
                child1 = newState
                child2 = newState
                child3 = newState
                child4 = newState

            })
            Text("Ejemplo Padre")
        }
        Row( verticalAlignment = Alignment.CenterVertically,
             modifier = Modifier.padding(horizontal = 16.dp)) {
            Checkbox(child1, onCheckedChange = { child1 = it })
            Text("Ejemplo Child 1")
        }
        Row( verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 16.dp)) {
            Checkbox(child2, onCheckedChange = { child2 = it })
            Text("Ejemplo Child 2")
        }
        Row( verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 16.dp)) {
            Checkbox(child3, onCheckedChange = { child3 = it })
            Text("Ejemplo Child 3")
        }
        Row( verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 16.dp)) {
            Checkbox(child4, onCheckedChange = { child4 = it })
            Text("Ejemplo Child 4")
        }
    }
    
}