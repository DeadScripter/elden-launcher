package dev.elden.launcher

import android.os.Bundle
import androidx.activity.ComponentActivity

/**
 * Fullscreen activity hosting the game runtime surface.
 * The Compose launcher hands off here once preparation completes.
 */
class GameActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Runtime surface is attached by GameRuntime; launch params come via intent extras.
    }
}
