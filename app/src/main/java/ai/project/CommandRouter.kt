package ai.project

class CommandRouter(
    private val appLauncher: AppLauncher,
    private val textSpeaker: TextSpeaker,
    private val batteryManager: BatteryManager
) {

    fun handleCommand(command: String): Boolean {

        val message = command.lowercase().trim()
        if (
            message.contains("battery") ||
            message.contains("battery level")
        ) {

            val level = batteryManager.getBatteryLevel()

            textSpeaker.speak("Your battery level is $level percent.")

            return true
        }

        if (message.contains("open settings")) {

            appLauncher.openSettings()

            textSpeaker.speak("Opening settings.")

            return true
        }

        if (message.startsWith("open ")) {

            val appName = AppAliases.getRealAppName(
                command.substringAfter("open ").trim()
            )

            if (appLauncher.openAppByName(appName)) {

                textSpeaker.speak("Opening $appName.")
            } else {

                textSpeaker.speak("I couldn't find $appName.")
            }

            return true
        }

        return false
    }
}