package dev.icerock.education.gitview.data.storage

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

class KeyValueStorage(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("github_prefs", Context.MODE_PRIVATE)

    var authToken: String?
        get() = prefs.getString("auth_token", null)
        set(value) {
            if (value == null) {
                prefs.edit { remove("auth_token") }
            } else {
                prefs.edit { putString("auth_token", value) }
            }
        }
}