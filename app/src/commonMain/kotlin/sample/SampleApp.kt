package sample

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import io.github.kdroidfilter.composemediaplayer.VideoPlayerSurface
import io.github.kdroidfilter.composemediaplayer.rememberVideoPlayerState
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun SampleApp() {
    var page by remember { mutableIntStateOf(0) }
    var autoAdvance by remember { mutableStateOf(false) }

    LaunchedEffect(autoAdvance, page) {
        if (autoAdvance) {
            delay(1200.milliseconds)
            page += 1
        }
    }

    Box(Modifier.fillMaxSize().background(Color(0xff111111)), contentAlignment = Alignment.Center) {
        key(page) {
            if (page % 2 == 0) {
                Page("http://localhost:8000/SampleVideo.mp4?index=$page", Modifier.alpha(.1f))
            } else {
                Text("GAP SCREEN $page")
            }
        }

        Row(
            Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Button("Auto-advance: $autoAdvance") { autoAdvance = !autoAdvance }
            Button("$page +") { page += 1 }
        }
    }
}

@Composable
private fun Page(url: String, modifier: Modifier = Modifier) {
    val playerState = rememberVideoPlayerState()

    LaunchedEffect(url) {
        playerState.openUri(url)
        playerState.loop = true
        playerState.volume = 0f
    }

    VideoPlayerSurface(playerState, modifier)
}

@Composable
private fun Button(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(
        modifier
            .clip(CircleShape)
            .background(Color(0xFF1F0857))
            .clickable(onClick = onClick)
            .padding(16.dp, 8.dp)
    ) {
        Text(text)
    }
}

@Composable
private fun Text(text: String) {
    BasicText(text, color = { Color.White })
}
