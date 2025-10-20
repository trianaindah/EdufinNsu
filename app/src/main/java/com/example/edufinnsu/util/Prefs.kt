package com.example.edufinnsu.util

import android.content.Context
import android.content.SharedPreferences

object Prefs {
    private const val PREFS_NAME = "edufin_prefs"
    private const val KEY_USER_ID = "user_id"
    private const val KEY_TOKEN = "token"

    private fun getPrefs(context: Context): SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun saveUserId(context: Context, uid: String) =
        getPrefs(context).edit().putString(KEY_USER_ID, uid).apply()

    fun getUserId(context: Context): String? =
        getPrefs(context).getString(KEY_USER_ID, null)

    fun saveToken(context: Context, token: String) =
        getPrefs(context).edit().putString(KEY_TOKEN, token).apply()

    fun getToken(context: Context): String? =
        getPrefs(context).getString(KEY_TOKEN, null)
}
