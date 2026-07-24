package com.android.whatsapp.core.ui

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import com.android.whatsapp.core.ui.databinding.ViewAppHeaderBinding

/**
 * App header custom view class.
 */
class AppHeader @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : ConstraintLayout(context, attrs, defStyleAttr) {

    private val binding: ViewAppHeaderBinding =
        ViewAppHeaderBinding.inflate(LayoutInflater.from(context), this, true)

    var titleString: String? = null
        set(value) {
            field = value
            binding.tvTitle.text = value
        }

    var showBackButton: Boolean = false
        set(value) {
            field = value
            binding.btnBack.visibility = if (value) VISIBLE else GONE
        }

    var onBackClickListener: (() -> Unit)? = null

    init {
        context.obtainStyledAttributes(attrs, R.styleable.AppHeader, defStyleAttr, 0).apply {
            titleString = getString(R.styleable.AppHeader_titleText)
            showBackButton = getBoolean(R.styleable.AppHeader_showBackButton, false)
            val titleColor = getColor(R.styleable.AppHeader_titleColor, -1)
            if (titleColor != -1) {
                binding.tvTitle.setTextColor(titleColor)
            }
            recycle()
        }
        elevation = 4f

        binding.btnBack.setOnClickListener {
            onBackClickListener?.invoke()
        }

        ViewCompat.setOnApplyWindowInsetsListener(this) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.updatePadding(top = systemBars.top)
            insets
        }
    }
}