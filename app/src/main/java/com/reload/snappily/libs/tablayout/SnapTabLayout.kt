package com.reload.snappily.libs.tablayout

import android.animation.ArgbEvaluator
import android.content.Context
import android.util.AttributeSet
import android.util.Log
import android.view.LayoutInflater
import android.view.animation.AnimationUtils
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.RelativeLayout
import androidx.annotation.ColorInt
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.viewpager.widget.ViewPager
import com.reload.snappily.MainActivity
import com.reload.snappily.R
import com.reload.snappily.configs.AppRegister
import com.reload.snappily.libs.FullScreenViewPager
import com.reload.snappily.libs.constraintlayout.AdvConstraintLayout
import com.reload.snappily.services.Permissions
import com.videoplayer.Jzvd
import kotlinx.android.synthetic.main.tab_layout_tab_view.view.*

class SnapTabLayout
@JvmOverloads
constructor(context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0) : FrameLayout(context, attrs, defStyleAttr), ViewPager.OnPageChangeListener {
    private lateinit var uAdvConstraintLayoutCameraDraggable_1: AdvConstraintLayout
    private lateinit var mainActivity: MainActivity
    private val mArgbEvaluator: ArgbEvaluator = ArgbEvaluator()
    lateinit var vpager: FullScreenViewPager

    var mBgRight: Int = 0
    var mBgLeft: Int = 0
    var mBgCenter: Int = 0

    init {
        init()
    }

    private fun init() {
        LayoutInflater.from(context).inflate(R.layout.tab_layout_tab_view, this, true)
    }

    override fun onPageScrollStateChanged(state: Int) {

    }

    override fun onPageSelected(position: Int) {
        if (position == 0) {
            vpager.setPagingEnabled(true)

        } else if (position == 1) {
            vpager.setPagingEnabled(true)

        } else if (position == 2) {
            vpager.setPagingEnabled(false)

        } else if (position == 3) {
            vpager.setPagingEnabled(true)
        }
        Jzvd.releaseAllVideos()
    }

    override fun onPageScrolled(position: Int, positionOffset: Float, positionOffsetPixels: Int) {
        if (position == 0 && positionOffset <= 0.5) {
            setMovingLayout_1(position)
        } else if (position == 1) {
            setMovingLayout(position, 1 - positionOffset)
        } else if (position == 2) {
            setMovingLayout(position, positionOffset)
        } else if (position == 3) {
            setMovingLayout_1(position)
        }
    }

    fun setupWithViewPager(mainActivity: MainActivity, uAdvConstraintLayoutCameraDraggable_1: AdvConstraintLayout, viewPager: FullScreenViewPager) {
        this.mainActivity = mainActivity
        this.uAdvConstraintLayoutCameraDraggable_1 = uAdvConstraintLayoutCameraDraggable_1
        vpager = viewPager
        viewPager.currentItem = 2

        viewPager.addOnPageChangeListener(this)

        uRelateTabDownload.setOnClickListener {
            if (viewPager.currentItem != 0) {
                viewPager.currentItem = 0
            }
        }

        uRelateTabHome.setOnClickListener {
            if (viewPager.currentItem != 1) {
                viewPager.currentItem = 1
            }
        }

        uRelateTabCamera.setOnClickListener {
            if (viewPager.currentItem != 2) {
                viewPager.currentItem = 2
            } else if (viewPager.currentItem == 2) {
                if (Permissions().checkCameraAllPermission(MainActivity.ourContext)) {
                    if (!AppRegister.isARMV8()) {
                        uRelateTabCamera.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click))
                        mainActivity.startShooting()
                    }
                }
            }
        }

        uRelateTabTileGrid.setOnClickListener {
            if (viewPager.currentItem != 3) {
                viewPager.currentItem = 3
            }
        }
    }

    fun startShooting() {
        vpager.setPagingEnabled(false)
        uAdvConstraintLayoutCameraDraggable_1.setDraggable(false)

        uImgTabCamera_1.visibility = ImageView.VISIBLE
        uImgTabDownload.visibility = RelativeLayout.GONE
        uImgTabHome.visibility = RelativeLayout.GONE
        uRelateTabTileGrid.visibility = RelativeLayout.GONE
    }

    fun endShooting() {
        vpager.setPagingEnabled(false)
        uAdvConstraintLayoutCameraDraggable_1.setDraggable(true)

        uImgTabCamera_1.visibility = ImageView.GONE
        uImgTabDownload.visibility = RelativeLayout.VISIBLE
        uImgTabHome.visibility = RelativeLayout.VISIBLE
        uRelateTabTileGrid.visibility = RelativeLayout.VISIBLE
    }

    fun setVpTransitionBgColors(@ColorInt leftSideColor: Int, @ColorInt centerColor: Int, @ColorInt rightSideColor: Int) {
        mBgLeft = leftSideColor
        mBgCenter = centerColor
        mBgRight = rightSideColor
    }

    fun setIndicatorColor(@ColorInt colorInt: Int) {
        mIndicator.setColorFilter(colorInt)
    }

    private fun setMovingLayout_1(position: Int) {
        val center_translationX = center.getLayoutParams() as ConstraintLayout.LayoutParams
        center.setPadding((1f * 5).toInt(), (1f * 5).toInt(), (1f * 5).toInt(), (1f * 5).toInt())
        center_translationX.topMargin = (1f * 45).toInt()
        center.setLayoutParams(center_translationX)

        val start_translationX = start.getLayoutParams() as ConstraintLayout.LayoutParams
        start_translationX.leftMargin = (1f * 20).toInt()
        start.setLayoutParams(start_translationX)

        val mid_start_translationX = mid_start.getLayoutParams() as ConstraintLayout.LayoutParams
        mid_start_translationX.rightMargin = (1f * 100).toInt()
        mid_start.setLayoutParams(mid_start_translationX)

        val mid_end_translationX = mid_end.getLayoutParams() as ConstraintLayout.LayoutParams
        mid_end_translationX.leftMargin = (1f * 80).toInt()
        mid_end.setLayoutParams(mid_end_translationX)

        if (position == 0) {
            mIndicator.x = start.x + (start.width / 8)
            start.postDelayed(Runnable {
                mIndicator.x = start.x + (start.width / 8)
            }, 10)
        } else if (position == 3) {
            val colorToRight = mArgbEvaluator.evaluate(1f, mBgCenter, mBgRight) as Int
            vpager.setBackgroundColor(colorToRight)
            mIndicator.x = mid_end.x + (mid_end.width / 8)
            mid_end.postDelayed(Runnable {
                mIndicator.x = mid_end.x + (mid_end.width / 8)
            }, 10)
        }

        mIndicator.alpha = 1f
        mIndicator.scaleX = 1f
    }

    private fun setMovingLayout(position: Int, positionOffset: Float) {
        val center_translationX = center.getLayoutParams() as ConstraintLayout.LayoutParams
        center.setPadding((positionOffset * 5).toInt(), (positionOffset * 5).toInt(), (positionOffset * 5).toInt(), (positionOffset * 5).toInt())
        center_translationX.topMargin = (positionOffset * 45).toInt()
        center.setLayoutParams(center_translationX)

        val start_translationX = start.getLayoutParams() as ConstraintLayout.LayoutParams
        start_translationX.leftMargin = (positionOffset * 20).toInt()
        start.setLayoutParams(start_translationX)

        val mid_start_translationX = mid_start.getLayoutParams() as ConstraintLayout.LayoutParams
        mid_start_translationX.rightMargin = (positionOffset * 100).toInt()
        mid_start.setLayoutParams(mid_start_translationX)

        val mid_end_translationX = mid_end.getLayoutParams() as ConstraintLayout.LayoutParams
        mid_end_translationX.leftMargin = (positionOffset * 80).toInt()
        mid_end.setLayoutParams(mid_end_translationX)

        mIndicator.alpha = positionOffset
        mIndicator.scaleX = positionOffset

        /*if (position == 0 && positionOffset <= 0.5) {
            mIndicator.x = start.x + (start.width / 8)
            mIndicator.alpha = 1f
            mIndicator.scaleX = 1f
        } else */

        if (position == 1) {
            val colorToLeft = mArgbEvaluator.evaluate(positionOffset, mBgCenter, mBgLeft) as Int
            vpager.setBackgroundColor(colorToLeft)
//            setMovingLayout(1 - positionOffset)
//            mIndicator.translationX = ((positionOffset - 1) * (mid_start.x + mid_start.width - convertDpToPixel(20f, context)))
            mIndicator.x = mid_start.x + (mid_start.width / 8)
//            mIndicator.translationX = (positionOffset - 1) * mid_start.x
        } else if (position == 2) {
            val colorToRight = mArgbEvaluator.evaluate(positionOffset, mBgCenter, mBgRight) as Int
            vpager.setBackgroundColor(colorToRight)
//            mIndicator.translationX = (positionOffset * (mid_start.x + mid_start.width - convertDpToPixel(20f, context)))
            mIndicator.x = mid_end.x + (mid_end.width / 8)
//            mIndicator.translationX = (positionOffset) * mid_start.x
        }
        /*else if (position == 3) {
            val colorToRight = mArgbEvaluator.evaluate(1f, mBgCenter, mBgRight) as Int
            vpager.setBackgroundColor(colorToRight)
            mIndicator.x = mid_end.x + (mid_end.width / 8)
            mIndicator.alpha = 1f
            mIndicator.scaleX = 1f
        }*/
    }
}
