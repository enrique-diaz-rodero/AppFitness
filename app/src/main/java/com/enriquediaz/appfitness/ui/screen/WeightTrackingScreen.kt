package com.enriquediaz.appfitness.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.enriquediaz.appfitness.tools.CalcularIMC
import com.enriquediaz.appfitness.ui.theme.AppFitnessTheme

@Composable
fun WeightTrackingScreen(
    pesActual : Double,
    pesObjectiu : Double,
    alçada : Int
) {
    var pesNou : Double by remember { mutableStateOf(0.0) }
    Column(Modifier.fillMaxWidth()){
        Row(Modifier.padding(top = 16.dp)){

            Card(Modifier
                .weight(1f)
                .padding(8.dp)){
                Text("Pes actual: $pesActual")
            }

            Card(Modifier
                .weight(1f)
                .padding(8.dp)){
                Text("Pes objectiu: $pesObjectiu")
            }

            Card(Modifier
                .weight(1f)
                .padding(8.dp)){
                Text("IMC")
                var imc = CalcularIMC.calcularIMC(pesActual, alçada)
                Text(imc.toString())
            }
        }

        Text("Registrar nou pes")
        OutlinedTextField(
            value = pesNou.toString(),
            onValueChange = { pesNou = it.toDoubleOrNull() ?: 0.0 },
            label = { Text("Pes en kg") },
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth()
        )
        Button(onClick = {
            // TODO: Guardar pes
        },
            modifier = Modifier.fillMaxWidth().padding(16.dp)) {
            Text("Guardar pes")
        }
        Text("Evolució del pes")
        Box(modifier = Modifier.fillMaxWidth().height(50.dp))
        Text("Últims registres")

    }


}

@Preview (showBackground = true)
@Composable
fun WeightTrackingScreenPreview() {
    AppFitnessTheme {
        WeightTrackingScreen(
            pesActual = 70.0,
            pesObjectiu = 80.0,
            alçada = 170)
    }
}
