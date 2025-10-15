package com.kaerushi.afterlifeproject.fragment.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.google.android.material.appbar.AppBarLayout
import com.kaerushi.afterlifeproject.R
import com.kaerushi.afterlifeproject.databinding.FragmentSettingsHomepageBinding
import com.kaerushi.afterlifeproject.fragment.utils.Utils.viewBinding
import kotlin.math.abs

class SettingsHomepage : Fragment(R.layout.fragment_settings_homepage) {
    private val binding by viewBinding(FragmentSettingsHomepageBinding::bind)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

    }
}