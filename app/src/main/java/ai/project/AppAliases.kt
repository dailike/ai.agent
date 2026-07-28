package ai.project

object AppAliases {

    private val aliases = mapOf(

        "browser" to "Chrome",
        "internet" to "Chrome",
        "chrome" to "Chrome",

        "youtube" to "YouTube",

        "camera" to "Camera",

        "calculator" to "Calculator",

        "playstore" to "Play Store",
        "play store" to "Play Store",
        "store" to "Play Store",

        "whatsapp" to "WhatsApp",

        "gmail" to "Gmail"
    )

    fun getRealAppName(name: String): String {

        return aliases[name.lowercase().trim()] ?: name
    }
}