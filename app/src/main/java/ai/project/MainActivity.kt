package ai.project

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import ai.project.ui.theme.AiagentTheme
import android.app.Activity
import android.content.Intent
import android.speech.RecognizerIntent
import androidx.activity.result.contract.ActivityResultContracts
import java.util.Locale

class MainActivity : ComponentActivity() {
    private lateinit var textSpeaker: TextSpeaker
    private lateinit var aiManager: AIManager
    private lateinit var appLauncher: AppLauncher
    private lateinit var commandRouter: CommandRouter

    private var waitingForCommand = false
    private val speechLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->

            if (result.resultCode == Activity.RESULT_OK) {

                val spokenText = result.data
                    ?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
                    ?.get(0)

                if (spokenText != null) {

                    // Wake word
                    if (!waitingForCommand) {

                        if (spokenText.equals("keepy keepy", ignoreCase = true)) {

                            waitingForCommand = true

                            textSpeaker.speak("Hajur,maalik.")

                            window.decorView.postDelayed({

                                startListening()

                            }, 1200)

                            return@registerForActivityResult
                        }
                    }

                    // Handle normal commands
                    if (!commandRouter.handleCommand(spokenText)) {

                        val response = aiManager.getResponse(spokenText)

                        textSpeaker.speak(response)

                    }

                    waitingForCommand = false
                }
            }
        }

    private fun startListening() {

        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {

            putExtra(
                RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
            )

            putExtra(
                RecognizerIntent.EXTRA_LANGUAGE,
                Locale.getDefault()
            )

            putExtra(
                RecognizerIntent.EXTRA_PROMPT,
                "Speak to PAANA AI"
            )
        }

        speechLauncher.launch(intent)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        textSpeaker = TextSpeaker(this)
        aiManager = AIManager()
        appLauncher = AppLauncher(this)
        val batteryManager = BatteryManager(this)

        commandRouter = CommandRouter(
            appLauncher,
            textSpeaker,
            batteryManager
        )

        enableEdgeToEdge()

        setContent {

            val spokenText = remember {
                mutableStateOf("Waiting for your voice...")
            }

            AiagentTheme {

                HomeScreen(

                    spokenText = spokenText.value,

                    onMicClick = {

                        textSpeaker.speak("I'm listening.")
                        startListening()
                    }

                )

            }

        }
    }
}