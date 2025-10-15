package com.kaerushi.afterlifeproject.preference

import android.content.Context
import android.util.AttributeSet
import androidx.preference.PreferenceCategory
import com.kaerushi.afterlifeproject.R

class AflPreferenceCategory @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : PreferenceCategory(context, attrs) {
    init {
        layoutResource = R.layout.preference_category
    }
}