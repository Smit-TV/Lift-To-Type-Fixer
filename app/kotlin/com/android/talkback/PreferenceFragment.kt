package com.android.talkback
import android.os.Bundle
import androidx.preference.PreferenceFragmentCompat
import androidx.preference.Preference

class PreferenceFragment(val fragmentResource: Int) : PreferenceFragmentCompat() {
    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        setPreferencesFromResource(fragmentResource, rootKey)
    }
}