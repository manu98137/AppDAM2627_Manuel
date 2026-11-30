package com.iesvirreymorcillo.appdam2627.Componentes.ControlSeleccion

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.iesvirreymorcillo.appdam2627.Componentes.ControlSeleccion.state.CheckBoxState

@Composable
fun MyCheckBoxAvanzado0(modifier: Modifier = Modifier) {

    var state: List<CheckBoxState> by remember {
        mutableStateOf(
            listOf(
                CheckBoxState("terms", "Acepto los términos y condiciones"),
                CheckBoxState("newsleter", "Recibir la newsletter", true),
                CheckBoxState("updates", "Recibir actualizaciones"),
                CheckBoxState("condiciones", "Leidas las condiciones del contrato",true),
                CheckBoxState("condiciones2", "Leidas las condiciones del contrato 2"),
            )
        )
    }

    Column(modifier = modifier.fillMaxSize()) {
        state.forEach { myState ->
            CheckBoxWithText(checkBoxState = myState) {
                state = state.map {
                    if (it.id == myState.id) {
                        it.copy(checked = !it.checked)
                    } else {
                        it
                    }
                }

            }
        }
    }
}

@Composable
fun CheckBoxWithText(modifier: Modifier = Modifier, checkBoxState: CheckBoxState, onCheckedChange: (CheckBoxState) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.clickable{ onCheckedChange(checkBoxState) }
    )
    {
        Checkbox(
            checked = checkBoxState.checked,
            onCheckedChange = { onCheckedChange(checkBoxState) },
            enabled = true
        )

        Spacer(modifier = Modifier.width(12.dp))

        Text(checkBoxState.label)
    }
}
