package dadm.cealmeid.quotationshake.data.settings

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import java.io.IOException
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

class SettingsDataSourceImpl @Inject constructor(
    private val dataStore: DataStore<Preferences>
) : SettingsDataSource {

    override fun getUserName(): Flow<String> {
        return getStringPreference(USER_NAME, "")
    }

    override suspend fun getUserNameSnapshot(): String {
        return getStringPreferenceSnapshot(USER_NAME, "")
    }

    override suspend fun setUserName(userName: String) {
        setStringPreference(USER_NAME, userName)
    }

    override fun getLanguage(): Flow<String> {
        return getStringPreference(LANGUAGE, DEFAULT_LANGUAGE)
    }

    override suspend fun getLanguageSnapshot(): String {
        return getStringPreferenceSnapshot(LANGUAGE, DEFAULT_LANGUAGE)
    }

    override suspend fun setLanguage(language: String) {
        setStringPreference(LANGUAGE, language.ifEmpty { DEFAULT_LANGUAGE })
    }

    private fun getStringPreference(
        key: Preferences.Key<String>,
        defaultValue: String
    ): Flow<String> {
        return dataStore.data.catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }.map { preferences ->
            preferences[key] ?: defaultValue
        }
    }

    private suspend fun getStringPreferenceSnapshot(
        key: Preferences.Key<String>,
        defaultValue: String
    ): String {
        return dataStore.data.first()[key] ?: defaultValue
    }

    private suspend fun setStringPreference(key: Preferences.Key<String>, value: String) {
        dataStore.edit { preferences ->
            preferences[key] = value
        }
    }

    companion object {
        val USER_NAME = stringPreferencesKey("user_name")
        val LANGUAGE = stringPreferencesKey("quotation_language")
        const val DEFAULT_LANGUAGE = "en"
    }
}
