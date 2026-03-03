package com.example.superheroesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.superheroesapp.ui.theme.SuperheroesTheme
import androidx.compose.material3.*
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.material3.ExperimentalMaterial3Api
@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            SuperheroesTheme {

                Scaffold(
                    topBar = {
                        CenterAlignedTopAppBar(
                            title = {
                                Text(
                                    text = "Superheroes",
                                    style = MaterialTheme.typography.displayLarge
                                )
                            }
                        )
                    }
                ) { paddingValues ->

                    HeroesScreen(
                        modifier = Modifier.padding(paddingValues)
                    )
                }
            }
        }
        }
    }

@Preview(showBackground = true)
@Composable
fun PreviewHeroesScreen() {
    SuperheroesTheme {
        HeroesScreen()
    }
}