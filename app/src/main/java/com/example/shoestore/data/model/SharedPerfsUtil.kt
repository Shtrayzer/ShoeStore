import android.content.Context
import androidx.core.content.edit

class AppPreferences(private val context: Context) {

    private val prefs = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)

    fun isFirstLaunch(): Boolean {
        return !prefs.getBoolean("has_launched_before", false)
    }

    fun markAsLaunched() {
        prefs.edit { putBoolean("has_launched_before", true) }
    }
}
