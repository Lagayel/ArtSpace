package com.example.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.artspace.ui.theme.ArtSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceTheme {
                Galerie()
            }
        }
    }
}

@Composable
fun Galerie(modifier: Modifier = Modifier) {
    var step by remember { mutableStateOf(1) }
    val imageResource = when (step) {
        1 -> R.drawable.joconde
        2 -> R.drawable.van_gogh_sunflowers
        else -> R.drawable.van_gogh_cafe_terrace_at_night
    }
    val titleResource = when (step) {
        1 -> R.string.joconde1
        2 -> R.string.flower1
        else -> R.string.terrace1
    }
    val nameResource = when (step) {
        1 -> R.string.joconde2
        2 -> R.string.flower2
        else -> R.string.terrace2
    }
    val contentDescriptionResource = when (step) {
        1 -> R.string.joconde3
        2 -> R.string.flower3
        else -> R.string.terrace3
    }
    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Image(
            painter = painterResource(imageResource),
            contentDescription = stringResource(contentDescriptionResource),
            modifier = Modifier
                .padding(30.dp)
                .fillMaxWidth()
        )
        Text(
            text = stringResource(titleResource),
            style = MaterialTheme.typography.headlineSmall
        )
        Text(
            stringResource(nameResource),
            style = MaterialTheme.typography.bodyMedium

        )
        Row {
            Button(
                onClick = {
                    step = if (step > 1) step - 1 else 3
                }
            ) {
                Text(
                    text = stringResource(R.string.previous)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Button(
                onClick = {
                    step = if (step < 3) step + 1 else 1
                }
            ) {
                Text(
                    text = stringResource(R.string.next)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArtSpaceApp() {
    ArtSpaceTheme {
        Galerie()
    }
}