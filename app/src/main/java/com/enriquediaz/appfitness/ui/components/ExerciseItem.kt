package com.enriquediaz.appfitness.ui.components

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.enriquediaz.appfitness.R
import com.enriquediaz.appfitness.model.Exercise
import androidx.compose.ui.platform.LocalLocale
import java.util.Locale
import java.util.Locale.getDefault

@Composable
fun ExerciseItem(exercise: Exercise) {
    val locale = LocalLocale.current.platformLocale
    Card(Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 4.dp)) {
        Row() {

            AsyncImage(
                model = exercise.gifUrl,
                placeholder = painterResource(R.drawable.ic_launcher_foreground),
                contentDescription = exercise.name,
                error = painterResource(R.drawable.ic_launcher_foreground),
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .padding(4.dp)
            )



            //Imatge
            Column(modifier = Modifier.padding(horizontal = 8.dp)) {
                Text(
                    text = exercise.name.replaceFirstChar {
                        if (it.isLowerCase()) {
                            it.titlecase(locale)
                        } else {
                            it.toString()
                        }
                    },
                    fontSize = 16.sp,
                    fontStyle = FontStyle.Italic,
                    fontWeight = FontWeight.Bold
                )
                Text(exercise.bodyParts.joinToString(), fontSize = 12.sp)
            }
        }
    }
}


@Preview
@Composable
fun ExerciseItemPreview() {
    val exercise = Exercise(
        exerciseId = "1",
        name = "pull-ups",
        gifUrl = "",
        bodyParts = listOf("Back"),
        equipments = listOf("Pull-up bar"),
        targetMuscles = listOf("Lats"),
        instructions = listOf("Pull your body upwards")
    )
    ExerciseItem(exercise)
}

// Comentario para poder ahccer un push en master