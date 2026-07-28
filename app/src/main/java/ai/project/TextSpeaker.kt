package ai.project

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

class TextSpeaker(context: Context) : TextToSpeech.OnInitListener {

    private var textToSpeech: TextToSpeech? = null

    init {
        textToSpeech = TextToSpeech(context, this)
    }

    override fun onInit(status: Int) {

        if (status == TextToSpeech.SUCCESS) {

            textToSpeech?.language = Locale.US

            val voices = textToSpeech?.voices

            voices?.forEach { voice ->
                if (voice.name == "en-us-x-iol-local") {
                    textToSpeech?.voice = voice
                }

            }
            textToSpeech?.setSpeechRate(0.85f)
            textToSpeech?.setPitch(0.95f)

        }

    }

    fun speak(text: String) {

        textToSpeech?.speak(
            text,
            TextToSpeech.QUEUE_FLUSH,
            null,
            null
        )

    }

    fun shutdown() {
        textToSpeech?.stop()
        textToSpeech?.shutdown()
    }

}