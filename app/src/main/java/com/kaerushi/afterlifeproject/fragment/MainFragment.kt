package com.kaerushi.afterlifeproject.fragment

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.kaerushi.afterlifeproject.R
import com.kaerushi.afterlifeproject.databinding.FragmentMainBinding
import com.kaerushi.afterlifeproject.fragment.utils.Utils.viewBinding
import com.kaerushi.afterlifeproject.preference.PreferenceMain

class MainFragment : Fragment(R.layout.fragment_main) {
    private val binding by viewBinding(FragmentMainBinding::bind)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        requireActivity().supportFragmentManager.beginTransaction().
                replace(R.id.afterlife_list, PreferenceMain()).commit()

    }
}