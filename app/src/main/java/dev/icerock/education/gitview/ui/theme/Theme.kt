package dev.icerock.education.gitview.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val GitHubColorScheme = darkColorScheme(
    primary = GitHubBlue,
    onPrimary = Color.White,

    secondary = GitHubGreen,
    onSecondary = Color.White,

    background = GitHubBackground,
    onBackground = GitHubTextPrimary,

    surface = GitHubSurface,
    onSurface = GitHubTextPrimary,

    surfaceVariant = GitHubSurface,
    onSurfaceVariant = GitHubTextSecondary,

    error = GitHubRed,
    onError = Color.White,

    outline = GitHubBorder
)

@Composable
fun GitViewTheme(
    content: @Composable () -> Unit
) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = GitHubBackground.toArgb()
            WindowCompat.getInsetsController(window, view)
                .isAppearanceLightStatusBars = false
        }
    }

    MaterialTheme(
        colorScheme = GitHubColorScheme,
        typography = Typography,
        content = content
    )
}