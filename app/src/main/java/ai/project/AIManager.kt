package ai.project

class AIManager {

    fun getResponse(input: String): String {

        val message = input.lowercase()

        return when {

            message.contains("hello") ||
                    message.contains("hi") ->
                "Hajur Maalik,Tapai ko ke saywaa garnu sawkchhu?"

            message.contains("who are you") ->
                "Ma Paana, tapai ko nokkar."

            message.contains("your name") ->
                "mero naam paana goru ho."

            message.contains("thank") ->
                "You're welcome boss."

            else ->
                "Sorry maalik galtea bhawyo, Maaf Paau."

        }
    }
}