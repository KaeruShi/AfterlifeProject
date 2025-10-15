package com.kaerushi.afterlifeproject.preference

import android.content.Context
import android.util.AttributeSet
import androidx.preference.Preference
import androidx.preference.PreferenceViewHolder
import com.kaerushi.afterlifeproject.R

class AflPreference @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : Preference(context, attrs) {

    private var bgResId: Int = R.drawable.container_mid
    var onLongClick: (() -> Unit)? = null

    init {
        layoutResource = R.layout.preference
        context.theme.obtainStyledAttributes(attrs, R.styleable.AflPreference, 0, 0).apply {
            try {
                bgResId = getResourceId(R.styleable.AflPreference_aflBackground, bgResId)
            } finally {
                recycle()
            }
        }
    }

    override fun onBindViewHolder(holder: PreferenceViewHolder) {
        super.onBindViewHolder(holder)

        holder.isDividerAllowedBelow = false
        holder.itemView.setBackgroundResource(bgResId)
        holder.itemView.setOnLongClickListener {
            onLongClick?.invoke()
            true
        }
    }

    fun onLongClick(action: () -> Unit) {
        this.onLongClick = action
    }
}