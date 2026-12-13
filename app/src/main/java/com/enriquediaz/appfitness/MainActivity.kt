package com.enriquediaz.appfitness

import android.app.Activity
import android.content.ContentValues.TAG
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import com.google.firebase.auth.EmailAuthProvider
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.auth
import com.google.firebase.Firebase
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EditCalendar
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.MonitorWeight
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import com.enriquediaz.appfitness.ui.screen.WeightTrackingScreen
import com.enriquediaz.appfitness.ui.theme.AppFitnessTheme
import com.enriquediaz.appfitness.ui.screen.EditProfileScreen
import com.enriquediaz.appfitness.ui.screen.ExerciseScreen
import com.enriquediaz.appfitness.ui.screen.ExerciseScreenPreview
import com.enriquediaz.appfitness.ui.screen.ProfileScreen
import com.enriquediaz.appfitness.ui.screen.RoutineScreen
//import com.enriquediaz.appfitness.ui.screen.RutineScreen
import com.enriquediaz.appfitness.ui.screen.WeightTrackingScreen
import com.enriquediaz.appfitness.ui.theme.AppFitnessTheme

class MainActivity : ComponentActivity() {
    private lateinit var auth: FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        auth = Firebase.auth

        auth.signInAnonymously()
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    // Sign in success, update UI with the signed-in user's information
                    Log.d(TAG, "signInAnonymously:success")
                    val user = auth.currentUser
                    auth.currentUser?.uid
                } else {
                    // If sign in fails, display a message to the user.
                    Log.w(TAG, "signInAnonymously:failure", task.exception)
                    Toast.makeText(
                        baseContext,
                        "Authentication failed.",
                        Toast.LENGTH_SHORT,
                    ).show()
                }
            }

        setContent {
            AppFitnessTheme {
                FitnessApp()
            }
        }
    }
}

enum class Screen(val label: String, val icon: ImageVector) {
    PROFILE("Perfil", Icons.Default.Person),
    WEIGHT_TRACKING("Pes", Icons.Default.MonitorWeight),

    EXERCISE("Exercicis", Icons.Default.FitnessCenter),

    ROUTINE("Rutina", Icons.Default.EditCalendar)
}

@Composable
fun FitnessApp() {
    var currentScreen by remember { mutableStateOf(Screen.PROFILE) }

    var nom: String by remember { mutableStateOf("Laia Soler") }
    var email: String by remember { mutableStateOf("laia.soler@exemple.com") }
    var dataNaixement: Long by remember { mutableStateOf(915148800000L) }
    var genere: String by remember { mutableStateOf("Dona") }
    var alçada: Int by remember { mutableStateOf(170) }
    var pes: Double by remember { mutableStateOf(60.0) }
    var pesObjectiu: Double by remember { mutableStateOf(60.0) }
    var objectiu: String by remember { mutableStateOf("Guanyar massa muscular") }
    var nivellActivitat: String by remember { mutableStateOf("Moderat") }
    var editant: Boolean by remember { mutableStateOf(false) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {
                Screen.entries.forEach { screen ->
                    NavigationBarItem(
                        selected = currentScreen == screen,
                        onClick = { currentScreen = screen },
                        icon = { Icon(screen.icon, contentDescription = screen.label) },
                        label = { Text(screen.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (currentScreen) {
                Screen.PROFILE -> {
                    if (editant) {
                        EditProfileScreen(
                            nom,
                            email,
                            dataNaixement,
                            genere,
                            alçada,
                            pes,
                            pesObjectiu,
                            objectiu,
                            nivellActivitat,
                            { nomN, emailN, dataNaixementN, genereN, alçadaN, pesN, pesObjectiuN, objectiuN, nivellActivitatN ->
                                nom = nomN
                                email = emailN
                                dataNaixement = dataNaixementN
                                genere = genereN
                                alçada = alçadaN
                                pes = pesN
                                pesObjectiu = pesObjectiuN
                                objectiu = objectiuN
                                nivellActivitat = nivellActivitatN
                                editant = false
                            }
                        )
                    } else {
                        ProfileScreen(
                            nom, email, dataNaixement, genere, alçada,
                            pes, objectiu, nivellActivitat,
                            { editant = true }
                        )
                    }
                }
                Screen.WEIGHT_TRACKING -> {
                    WeightTrackingScreen(
                        pesActual = pes,
                        pesObjectiu = pesObjectiu,
                        alçada = alçada
                    )
                }
                Screen.EXERCISE -> {
                    ExerciseScreen()
                }
                Screen.ROUTINE -> {
                    RoutineScreen()
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AppFitnessTheme() {
        FitnessApp()
    }
}
