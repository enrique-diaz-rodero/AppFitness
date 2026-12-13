package com.enriquediaz.appfitness.ui.screen

import android.content.SharedPreferences
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.enriquediaz.appfitness.ui.theme.AppFitnessTheme

/*
    SharedPreferences
    Room // La libreria de Room per a accedir a la base de dades
*/
@Composable
fun EditRoutineScreen(){
    Column() {
        // LazyColumn d' execicis

        // Dialgo per afegir exercicis

        // Boto per guardar rutina
    }
}

@Preview(showBackground = true)
@Composable
fun EditRoutineScreenPreview(){
    AppFitnessTheme {
        EditRoutineScreen()
    }
}