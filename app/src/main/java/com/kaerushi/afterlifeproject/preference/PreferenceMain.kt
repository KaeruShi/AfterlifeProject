package com.kaerushi.afterlifeproject.preference

import android.os.Bundle
import androidx.navigation.fragment.findNavController
import androidx.preference.PreferenceFragmentCompat
import com.kaerushi.afterlifeproject.R

class PreferenceMain : PreferenceFragmentCompat() {
    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        setPreferencesFromResource(R.xml.preference_main, rootKey)

        val homepage = findPreference<AflPreference>("settings_homepage")

        homepage?.setOnPreferenceClickListener {
            findNavController().navigate(R.id.action_mainFragment_to_settingsHomepage)
            true
        }
    }
}