package ai.project

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun HomeScreen(
    spokenText: String,
    onMicClick: () -> Unit
) {

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "🤖 RAJ AI",
            style = MaterialTheme.typography.headlineLarge
        )

        Text(
            text = "How can I help you today?"
        )

        Text(
            text = spokenText
        )

        Button(
            onClick = onMicClick
        ) {
            Text("🎤 Start Listening")
        }
    }
}