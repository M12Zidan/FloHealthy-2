package com.app.flohealthy.util

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import com.app.flohealthy.model.UserProfile
import com.app.flohealthy.model.response.UserData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Inisialisasi DataStore
private val Context.dataStore by preferencesDataStore(name = "user_preferences")

class UserPreferenceManager(private val context: Context) {

    companion object {
        val UUID_KEY = stringPreferencesKey("uuid")
        val USERNAME_KEY = stringPreferencesKey("username")
        val FULLNAME_KEY = stringPreferencesKey("full_name")
        val EMAIL_KEY = stringPreferencesKey("email")
        val DOB_KEY = stringPreferencesKey("date_of_birth")
        val GENDER_KEY = stringPreferencesKey("gender")
        val TOKEN_KEY = stringPreferencesKey("auth_token")
    }

    suspend fun saveUserLoginData(user: UserData, token: String) {
        context.dataStore.edit { preferences ->
            preferences[UUID_KEY] = user.uuid
            preferences[USERNAME_KEY] = user.username
            preferences[FULLNAME_KEY] = user.fullName
            preferences[EMAIL_KEY] = user.email
            preferences[DOB_KEY] = user.dateOfBirth
            preferences[GENDER_KEY] = user.gender
            preferences[TOKEN_KEY] = token
        }
    }

    val userProfileFlow: Flow<UserProfile> = context.dataStore.data.map { preferences ->
        UserProfile(
            uuid = preferences[UUID_KEY] ?: "",
            username = preferences[USERNAME_KEY] ?: "",
            fullName = preferences[FULLNAME_KEY] ?: "",
            email = preferences[EMAIL_KEY] ?: "",
            dateOfBirth = preferences[DOB_KEY] ?: "",
            gender = preferences[GENDER_KEY] ?: ""
        )
    }

    val tokenFlow: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[TOKEN_KEY] ?: ""
    }

    suspend fun clearUserProfile() {
        context.dataStore.edit { it.clear() }
    }
}

