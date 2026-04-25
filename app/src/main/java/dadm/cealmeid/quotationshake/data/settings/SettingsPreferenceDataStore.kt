package dadm.cealmeid.quotationshake.data.settings

import androidx.preference.PreferenceDataStore
import javax.inject.Inject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

class SettingsPreferenceDataStore @Inject constructor(
    private val settingsRepository: SettingsRepository
) : PreferenceDataStore() {

    override fun putString(key: String, value: String?) {
        CoroutineScope(Dispatchers.IO).launch {
            when (key) {
                KEY_USER_NAME -> settingsRepository.setUserName(value.orEmpty())
                KEY_LANGUAGE -> settingsRepository.setLanguage(value.orEmpty())
            }
        }
    }

    override fun getString(key: String, defValue: String?): String {
        return runBlocking(Dispatchers.IO) {
            when (key) {
                KEY_USER_NAME -> settingsRepository.getUserNameSnapshot()
                KEY_LANGUAGE -> settingsRepository.getLanguageSnapshot()
                else -> defValue.orEmpty()
            }
        }
    }

    companion object {
        const val KEY_USER_NAME = "user_name"
        const val KEY_LANGUAGE = "quotation_language"
    }
}
