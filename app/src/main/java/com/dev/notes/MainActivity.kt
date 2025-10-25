package com.dev.notes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.dev.notes.feature_notes.presentation.add_edit_note.componants.AddEditNoteNoteScreen
import com.dev.notes.feature_notes.presentation.notes.componants.NotesScreen
import com.dev.notes.feature_notes.presentation.notes.util.Screen
import com.dev.notes.ui.theme.NotesTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NotesTheme {
                // A surface container using the 'background' color from the theme
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
//                    Greeting("Android")
                    val naveController= rememberNavController()
                    NavHost(navController = naveController,
                        startDestination = Screen.NoteScreen.rout
                    ){
                        composable(
                            route = Screen.AddEditeNoteScreen.rout +
                                    "?noteId={noteId}&noteColor={noteColor}",
                            arguments = listOf(
                                navArgument(name = "noteId") {
                                    type = NavType.IntType
                                    defaultValue = -1
                                },
                                navArgument(name = "noteColor") {
                                    type = NavType.IntType
                                    defaultValue = -1
                                }
                            )
                        ) { backStackEntry ->
                            val noteId = backStackEntry.arguments?.getInt("noteId") ?: -1
                            val noteColor = backStackEntry.arguments?.getInt("noteColor") ?: -1

                            AddEditNoteNoteScreen(
                                navController = naveController,

                                notColor = noteColor
                            )
                        }


//                      composable(route = Screen.NoteScreen.rout){
//                          NotesScreen(naveController =naveController )
//                      }
//                        composable(route = Screen.AddEditeNoteScreen.rout+
//                                "?noteId={noteId}&noteColour={noteColour}",
//                            arguments = listOf(
//                                navArgument(name ="noteId"){
//                                    type= NavType.IntType
//                                    defaultValue=-1
//                                },
//                                navArgument(name ="noteColor"){
//                                    type= NavType.IntType
//                                    defaultValue=-1
//                                }
//                            )
//                        ){
//                          //  Screen.AddEditeNoteScreen(naveController,)
//                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    NotesTheme {
        Greeting("Android")
    }
}