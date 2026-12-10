package com.example.artspace

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.artspace.ui.theme.ArtSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceTheme {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .safeDrawingPadding(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ArtSpaceScreen()
                }
            }
        }
    }
}

@Composable
fun ArtSpaceScreen(modifier: Modifier = Modifier) {
    val collection = artworks
    val lastIndex = collection.lastIndex
    var currentIndex by rememberSaveable { mutableIntStateOf(0) }
    val index = currentIndex.coerceIn(0, lastIndex)
    val artwork = collection[index]

    val canGoPrevious = index > 0
    val canGoNext = index < lastIndex

    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        if (isLandscape) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ArtworkImage(
                    artwork = artwork,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                )
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    ArtworkDetails(
                        artwork = artwork,
                        currentIndex = index,
                        collectionSize = collection.size
                    )
                    NavigationButtons(
                        canGoPrevious = canGoPrevious,
                        canGoNext = canGoNext,
                        onPrevious = { if (canGoPrevious) currentIndex = index - 1 },
                        onNext = { if (canGoNext) currentIndex = index + 1 }
                    )
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(R.string.artspace_title),
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.fillMaxWidth()
                )
                ArtworkImage(
                    artwork = artwork,
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 480.dp)
                )
                ArtworkDetails(
                    artwork = artwork,
                    currentIndex = index,
                    collectionSize = collection.size,
                    modifier = Modifier.fillMaxWidth()
                )
                NavigationButtons(
                    canGoPrevious = canGoPrevious,
                    canGoNext = canGoNext,
                    onPrevious = { if (canGoPrevious) currentIndex = index - 1 },
                    onNext = { if (canGoNext) currentIndex = index + 1 },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun ArtworkImage(artwork: Artwork, modifier: Modifier = Modifier) {
    val title = stringResource(artwork.titleRes)
    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Image(
            painter = painterResource(artwork.imageRes),
            contentDescription = title,
            modifier = Modifier
                .fillMaxWidth()
                .height(240.dp),
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
private fun ArtworkDetails(
    artwork: Artwork,
    currentIndex: Int,
    collectionSize: Int,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE) {
            Text(
                text = stringResource(R.string.artspace_title),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
        }
        Text(
            text = stringResource(R.string.counter_format, currentIndex + 1, collectionSize),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary
        )
        ArtworkMeta(labelRes = R.string.label_title, valueRes = artwork.titleRes)
        ArtworkMeta(labelRes = R.string.label_artist, valueRes = artwork.artistRes)
        ArtworkMeta(labelRes = R.string.label_year, valueRes = artwork.yearRes)
        Text(
            text = stringResource(artwork.descriptionRes),
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Composable
private fun NavigationButtons(
    canGoPrevious: Boolean,
    canGoNext: Boolean,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val previousA11y = stringResource(R.string.btn_previous_a11y)
    val nextA11y = stringResource(R.string.btn_next_a11y)

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Button(
            onClick = onPrevious,
            enabled = canGoPrevious,
            modifier = Modifier
                .weight(1f)
                .semantics { contentDescription = previousA11y }
        ) {
            Text(stringResource(R.string.btn_previous))
        }
        Button(
            onClick = onNext,
            enabled = canGoNext,
            modifier = Modifier
                .weight(1f)
                .semantics { contentDescription = nextA11y }
        ) {
            Text(stringResource(R.string.btn_next))
        }
    }
    Spacer(modifier = Modifier.height(4.dp))
}

@Composable
private fun ArtworkMeta(@StringRes labelRes: Int, @StringRes valueRes: Int) {
    Column {
        Text(
            text = stringResource(labelRes),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = stringResource(valueRes),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )
    }
}