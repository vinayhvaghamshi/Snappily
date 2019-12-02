package com.reload.snappily.libs.tablayout

import android.view.View
import androidx.viewpager.widget.ViewPager

class StackTransformer : ViewPager.PageTransformer {
    override fun transformPage(view: View, position: Float) {
        view.pivotX = if (position < 0) (view.width).toFloat() else 1f
        view.scaleX = if (position < 0) 1f else 1f
    }
}