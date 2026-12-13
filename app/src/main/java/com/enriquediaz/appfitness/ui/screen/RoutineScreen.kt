package com.enriquediaz.appfitness.ui.screen

import android.widget.Button
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.enriquediaz.appfitness.ui.theme.AppFitnessTheme
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun RoutineScreen(){
    Column(Modifier.fillMaxWidth().fillMaxHeight()) {
        Text(text = "Routine")
        LazyColumn(Modifier.fillMaxWidth()) { }
        Button(onClick = { /*TODO*/ },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp)) {
            Text(text = "Afegir rutina")
        }
    }

}

@Preview(showBackground = true)
@Composable
fun RoutineScreenPreview(){
    AppFitnessTheme {
        RoutineScreen()
    }
}