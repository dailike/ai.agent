package ai.project

import android.content.Context
import android.content.Intent
import android.util.Log
import android.widget.Toast

class AppLauncher(private val context: Context) {

    fun openApp(packageName: String): Boolean {

        val intent = context.packageManager.getLaunchIntentForPackage(packageName)

        Log.d("PAANA", "Package: $packageName")
        Log.d("PAANA", "Intent: $intent")

        if (intent == null) {
            Toast.makeText(context, "Package not found", Toast.LENGTH_SHORT).show()
            return false
        }

        context.startActivity(intent)
        return true
    }


    fun openAppByName(appName: String): Boolean {

        val packageManager = context.packageManager

        val installedApps = packageManager.getInstalledApplications(0)

        for (app in installedApps) {

            val label = packageManager
                .getApplicationLabel(app)
                .toString()

            if (label.contains(appName, ignoreCase = true)) {

                val intent =
                    packageManager.getLaunchIntentForPackage(app.packageName)

                if (intent != null) {

                    context.startActivity(intent)
                    return true

                }
            }
        }

        return false
    }


    fun openSettings(): Boolean {

        val intent = Intent(
            android.provider.Settings.ACTION_SETTINGS
        )

        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)

        context.startActivity(intent)

        return true
    }
}