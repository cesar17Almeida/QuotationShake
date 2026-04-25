package dadm.cealmeid.quotationshake.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.preferencesDataStoreFile
import androidx.preference.PreferenceDataStore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import dadm.cealmeid.quotationshake.data.settings.SettingsPreferenceDataStore
import dadm.cealmeid.quotationshake.data.settings.SettingsRepository
import javax.inject.Singleton
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import androidx.datastore.preferences.core.PreferenceDataStoreFactory

@Module
@InstallIn(SingletonComponent::class)
object SettingsProviderModule {

    @Provides
    @Singleton
    fun provideSettingsPreferenceDataStore(
        settingsRepository: SettingsRepository
    ): PreferenceDataStore {
        return SettingsPreferenceDataStore(settingsRepository)
    }

    @Provides
    @Singleton
    fun provideSettingsDataStore(
        @ApplicationContext context: Context
    ): DataStore<Preferences> {
        return PreferenceDataStoreFactory.create(
            corruptionHandler = ReplaceFileCorruptionHandler { emptyPreferences() },
            migrations = listOf(),
            scope = CoroutineScope(Dispatchers.IO + SupervisorJob()),
            produceFile = { context.preferencesDataStoreFile(SETTINGS_FILE_NAME) }
        )
    }

    private const val SETTINGS_FILE_NAME = "settings"
}
