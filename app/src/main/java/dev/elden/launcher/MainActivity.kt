package dev.elden.launcher

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.fragment.app.FragmentActivity
import dev.elden.launcher.ui.EldenApp
import dev.elden.launcher.ui.theme.EldenLauncherTheme

/**
 * Compose entry point for Elden Launcher.
 *
 * Extends [FragmentActivity] so that Compose dialogs and surface composition can
 * interoperate with the runtime views if needed.
 */
class MainActivity : FragmentActivity() {

    private var darkMode by mutableStateOf(true)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EldenLauncherTheme(darkTheme = darkMode) {
                Surface(color = MaterialTheme.colorScheme.background) {
                    EldenApp(
                        onToggleTheme = { darkMode = !darkMode },
                        darkMode = darkMode,
                    )
                }
            }
        }
    }
}
