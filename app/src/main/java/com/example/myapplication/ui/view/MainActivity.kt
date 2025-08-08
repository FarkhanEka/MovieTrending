package com.example.myapplication.ui.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.myapplication.ui.adapter.HomeCarousel
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.ui.viewmodel.TrendingWeekViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                // Panggil ViewModel via Hilt
                val viewModel: TrendingWeekViewModel = hiltViewModel()

                // Observe LiveData sebagai state di Compose
                val movies = viewModel.movies.observeAsState(initial = emptyList())

                // Panggil fetchTrending saat pertama kali tampil
                LaunchedEffect(Unit) {
                    viewModel.fetchTrending()
                }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    HomeCarousel(
                        movies = movies.value,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
