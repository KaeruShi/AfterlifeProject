package com.kaerushi.afterlifeproject.fragment.utils

import android.view.View
import androidx.fragment.app.Fragment
import androidx.viewbinding.ViewBinding
import com.kaerushi.afterlifeproject.fragment.FragmentViewBindingDelegate

object Utils {
    fun <T : ViewBinding> Fragment.viewBinding(bind: (View) -> T) =
        FragmentViewBindingDelegate(this, bind)

}