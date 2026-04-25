package dadm.cealmeid.quotationshake.ui.settings

import android.os.Bundle
import androidx.preference.PreferenceFragmentCompat
import dadm.cealmeid.quotationshake.R
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SettingsFragment : PreferenceFragmentCompat() {

    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        setPreferencesFromResource(R.xml.preferences_settings, rootKey)
    }
}
