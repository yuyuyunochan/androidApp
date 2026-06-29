package dev.icerock.education.gitview

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import dev.icerock.education.gitview.data.storage.KeyValueStorage
import dev.icerock.education.gitview.navigation.AppNavGraph
import dev.icerock.education.gitview.navigation.Routes
import dev.icerock.education.gitview.ui.theme.GitViewTheme
import org.koin.android.ext.android.inject

class MainActivity : ComponentActivity() {
    private val storage: KeyValueStorage by inject()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val startDestination = if (storage.authToken != null) {
            Routes.REPOSITORIES
        } else {
            Routes.AUTH
        }

        setContent {
            GitViewTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavGraph(startDestination = startDestination)
                }
            }
        }
    }
}