package com.reload.snappily.libs.tablayout

import android.animation.ArgbEvaluator
import android.animation.FloatEvaluator
import android.content.Context
import android.util.AttributeSet
import android.util.TypedValue
import android.view.LayoutInflater
import android.view.View
import android.view.ViewTreeObserver
import android.view.animation.AnimationUtils
import android.widget.FrameLayout
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.RelativeLayout
import androidx.annotation.ColorInt
import androidx.annotation.DrawableRes
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.viewpager.widget.ViewPager
import com.fridayof1995.tabanimation.convertDpToPixel
import com.reload.snappily.MainActivity
import com.reload.snappily.R
import com.reload.snappily.libs.FullScreenViewPager
import com.reload.snappily.libs.constraintlayout.AdvConstraintLayout
import com.reload.snappily.services.Permissions
import com.videoplayer.Jzvd
import kotlinx.android.synthetic.main.tab_layout_tab_view.view.*

class SnapTabLayout
@JvmOverloads
constructor(context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0) : FrameLayout(context, attrs, defStyleAttr), ViewPager.OnPageChangeListener {
    private var ableToClick: Boolean = false
    private lateinit var uAdvConstraintLayoutCameraDraggable_1: AdvConstraintLayout
    private lateinit var mainActivity: MainActivity
    private val mArgbEvaluator: ArgbEvaluator = ArgbEvaluator()
    var mCenterColor: Int = 0
    var mSideColor: Int = 0
    var mCenterScale: Float = 0.80f
    var mCenterMovePosition: Int = 0
    var mIsCenterMovable: Boolean = true

    private var defaultOffsetFromCenter: Int = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 80f, resources.displayMetrics).toInt()

    private var expandedAt: Int = 0
    var numOfTabs: NumOfTabs = NumOfTabs.FIVE
        set(value) {
            field = value
            invalidate()
            requestLayout()
        }
    private var mEndViewsTranslationX: Int? = null
    private var mMidViewsTranslationX: Int? = null
    private var mCenterTranslationY: Int? = null
    lateinit var smallCenterButton: ImageButton
    lateinit var largeCenterButton: ConstraintLayout
    lateinit var startButton: ConstraintLayout
    lateinit var endButton: ImageButton
    lateinit var midStart: ConstraintLayout
    lateinit var midEnd: ConstraintLayout
    lateinit var vpager: FullScreenViewPager

    var mBgRight: Int = 0
    var mBgLeft: Int = 0
    var mBgCenter: Int = 0

    init {
        init()
        val a = context.theme.obtainStyledAttributes(
                attrs,
                R.styleable.VPAnimatedTabLayout,
                0, 0)
        try {
            val anumOfTabs: Int = a.getInt(R.styleable.VPAnimatedTabLayout_numOfTabs
                    , 3)
            if (anumOfTabs == 3) {
                numOfTabs = NumOfTabs.THREE
                mid_start.visibility = View.GONE
                mid_end.visibility = View.GONE
                expandedAt = 1
                mCenterMovePosition = 1
            } else {
                numOfTabs = NumOfTabs.FIVE
                start.visibility = View.VISIBLE
                mid_start.visibility = View.VISIBLE
                mid_end.visibility = View.VISIBLE
                expandedAt = 2
                mCenterMovePosition = 1
            }
        } finally {
            a.recycle()
        }
    }

    private fun init() {
        LayoutInflater.from(context).inflate(R.layout.tab_layout_tab_view, this, true)
        smallCenterButton = findViewById(R.id.bottom_center)
        largeCenterButton = findViewById(R.id.center)
        startButton = findViewById(R.id.start)
        endButton = findViewById(R.id.end)
        midStart = findViewById(R.id.mid_start)
        midEnd = findViewById(R.id.mid_end)
    }

    override fun onPageScrollStateChanged(state: Int) {

    }

    override fun onPageSelected(position: Int) {
        if (position == 2) {
            vpager.setPagingEnabled(false)
        } else {
            vpager.setPagingEnabled(true)
        }
        Jzvd.releaseAllVideos()
    }

    override fun onPageScrolled(position: Int, positionOffset: Float, positionOffsetPixels: Int) {
        if (position == 0) {
            setTabChangingColor(1 - positionOffset, position, false)
        } else if (position == 1) {
            setTabChangingColor(1 - positionOffset, position, true)
        } else if (position == 2) {
            setTabChangingColor(positionOffset, position, true)
        }

        if (numOfTabs == NumOfTabs.THREE) {
            moveIndicatorWithThreeTabs(positionOffset, position)
        } else {
            moveIndicatorWithFiveTabs(positionOffset, position)
        }
        ableToClick = true
    }

    private fun moveIndicatorWithThreeTabs(positionOffset: Float, position: Int) {
        if (position == expandedAt - 1) moveIndicatorToEnd(positionOffset) // expand
        else if (position == expandedAt) moveIndicatorToStart(positionOffset) // collapse
    }

    private fun moveIndicatorWithFiveTabs(positionOffset: Float, position: Int) {

        if (position < expandedAt) when (position) {
            0 -> {
                mIndicator.x = start.x + (start.width / 8)
            }
            1 -> {
//                mIndicator.translationX = ((positionOffset - 1) * (start.x + start.width - convertDpToPixel(8f, context)))
                mIndicator.x = mid_start.x + (mid_start.width / 8)
            }
        }
        else if (position > expandedAt) when (position) {
            3 -> {
//                mIndicator.translationX = ((positionOffset - 1) * (start.x + start.width - convertDpToPixel(8f, context)))
//                mIndicator.translationX = (positionOffset * (mid_end.x + mid_end.width - convertDpToPixel(6f, context)))
                mIndicator.x = mid_end.x + (mid_end.width / 8)
            }
            4 -> {
                mIndicator.x = end.x + (end.width / 8)
            }
        }
        else if (position == expandedAt) {
//            mIndicator.translationX = (positionOffset * (start.x +mid_end.width - convertDpToPixel(6f, context)))
            mIndicator.x = mid_end.x + (mid_end.width / 8)
        }
    }

    private fun moveIndicatorToStart(positionOffset: Float) {
        mIndicator.translationX = (positionOffset * (start.x + start.width - convertDpToPixel(6f, context)))
    }

    private fun moveIndicatorToEnd(positionOffset: Float) {
        mIndicator.translationX = ((positionOffset - 1) * (start.x + start.width - convertDpToPixel(8f, context)))
    }

    fun setupWithViewPager(mainActivity: MainActivity, uAdvConstraintLayoutCameraDraggable_1: AdvConstraintLayout, viewPager: FullScreenViewPager) {
        this.mainActivity = mainActivity
        this.uAdvConstraintLayoutCameraDraggable_1 = uAdvConstraintLayoutCameraDraggable_1
        vpager = viewPager

        expandedAt = 2

        viewPager.addOnPageChangeListener(this)
//        viewPager.setPageTransformer(true, StackTransformer())
        smallCenterButton.viewTreeObserver.addOnGlobalLayoutListener(object : ViewTreeObserver.OnGlobalLayoutListener {
            override fun onGlobalLayout() {
                defaultOffsetFromCenter = (center.width / 2)
                if (numOfTabs == NumOfTabs.FIVE) {
                    if (expandedAt < 2) {
                        mMidViewsTranslationX = (center.x - mid_start.x + defaultOffsetFromCenter - 40).toInt()
                        mEndViewsTranslationX = (center.x - start.x - mid_start.width + defaultOffsetFromCenter - 40).toInt()
                    } else {
                        mMidViewsTranslationX = (center.x - mid_start.x + defaultOffsetFromCenter - 40 * 6).toInt()
                        mEndViewsTranslationX = (center.x - start.x - mid_start.width + defaultOffsetFromCenter - 40 * 6).toInt()
                    }
                } else {
                    mMidViewsTranslationX = (center.x - mid_start.x - defaultOffsetFromCenter + 40).toInt()
                    mEndViewsTranslationX = (center.x - start.x - mid_start.width - defaultOffsetFromCenter + 40).toInt()
                }
                mCenterTranslationY = height - smallCenterButton.bottom

                smallCenterButton.viewTreeObserver.removeOnGlobalLayoutListener(this)
                viewPager.currentItem = expandedAt
            }
        })

        uRelateTabDownload.setOnClickListener {
            if (viewPager.currentItem != 0) {
                mIsCenterMovable = true
                viewPager.currentItem = 0
            }
        }

        uRelateTabHome.setOnClickListener {
            if (viewPager.currentItem != expandedAt - 1) {
                mIsCenterMovable = true
                viewPager.currentItem = expandedAt - 1
            }
        }

        uRelateTabCamera.setOnClickListener {
            if (viewPager.currentItem != expandedAt) {
                mIsCenterMovable = true
                viewPager.currentItem = expandedAt
            } else if (viewPager.currentItem == expandedAt) {
                if (Permissions().checkCameraAllPermission(MainActivity.ourContext)) {
                    uRelateTabCamera.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click))
                    mainActivity.startShooting()
                }
            }
        }

        uRelateTabTileGrid.setOnClickListener {
            if (ableToClick) {
                if (viewPager.currentItem != expandedAt + 1) {
                    mIsCenterMovable = true
                    viewPager.currentItem = expandedAt + 1
                }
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
        vpager.setPagingEnabled(true)
        uAdvConstraintLayoutCameraDraggable_1.setDraggable(true)

        uImgTabCamera_1.visibility = ImageView.GONE
        uImgTabDownload.visibility = RelativeLayout.VISIBLE
        uImgTabHome.visibility = RelativeLayout.VISIBLE
        uRelateTabTileGrid.visibility = RelativeLayout.VISIBLE
    }

    private fun moveViews(fractionFromCenter: Float) {
        val endTranslation: Float = mEndViewsTranslationX?.times(fractionFromCenter)
                ?: defaultOffsetFromCenter.toFloat()

        val midTranslation: Float = mMidViewsTranslationX?.times(fractionFromCenter)
                ?: defaultOffsetFromCenter.toFloat()

        start.translationX = endTranslation
        end.translationX = -endTranslation
        mid_start.translationX = midTranslation
        mid_end.translationX = -midTranslation
    }


    private fun moveAndScaleCenter(fractionFromCenter: Float) {
        val centerTranslationY: Float? = mCenterTranslationY?.times(fractionFromCenter)

        if (centerTranslationY != null) {
            center.translationY = centerTranslationY * 4f
            smallCenterButton.translationY = centerTranslationY * 4f
        }

        val centerScale: Float = 1 - fractionFromCenter
        val mScaleEvaluator = FloatEvaluator()
        val scale = mScaleEvaluator.evaluate(fractionFromCenter, 1, mCenterScale)
        center.scaleX = scale
        center.scaleY = scale

        smallCenterButton.alpha = centerScale
        smallCenterButton.scaleY = centerScale
        smallCenterButton.scaleX = centerScale
    }

    private fun setTabChangingColor(fractionFromCenter: Float, position: Int, onChange: Boolean) {
        if (onChange) {
            val color = mArgbEvaluator.evaluate(fractionFromCenter, mCenterColor, mSideColor) as Int
            uImgTabCamera.setColorFilter(color)
            uImgTabDownload.setColorFilter(color)
            uImgTabHome.setColorFilter(color)
            uImgTabTileGrid.setColorFilter(color)
//            bottom_center.setColorFilter(color)
//            start.setColorFilter(color)
//            end.setColorFilter(color)
//            mid_end.setColorFilter(color)
//            mid_start.setColorFilter(color)

            if (position < expandedAt) {
                if (java.lang.Float.compare(fractionFromCenter, 0.0f) == 0) {
                    val colorToLeft = mArgbEvaluator.evaluate(fractionFromCenter, mBgCenter, mBgLeft) as Int
                    //MainCameraFragment.uConstraintLayoutMain.setBackgroundColor(context.resources.getColor(android.R.color.transparent))
                    vpager.setBackgroundColor(colorToLeft)
                } else {
                    val colorToLeft = mArgbEvaluator.evaluate(fractionFromCenter, mBgCenter, mBgLeft) as Int
                    //MainCameraFragment.uConstraintLayoutMain.setBackgroundColor(colorToLeft)
                    vpager.setBackgroundColor(colorToLeft)
                }
            } else if (position == expandedAt) {
                if (java.lang.Float.compare(fractionFromCenter, 0.0f) == 0) {
                    val colorToRight = mArgbEvaluator.evaluate(fractionFromCenter, mBgCenter, mBgRight) as Int
                    //MainCameraFragment.uConstraintLayoutMain.setBackgroundColor(context.resources.getColor(android.R.color.transparent))
                    vpager.setBackgroundColor(colorToRight)
                } else {
                    val colorToRight = mArgbEvaluator.evaluate(fractionFromCenter, mBgCenter, mBgRight) as Int
                    //MainCameraFragment.uConstraintLayoutMain.setBackgroundColor(colorToRight)
                    vpager.setBackgroundColor(colorToRight)
                }
            }

            mIndicator.alpha = fractionFromCenter
            mIndicator.scaleX = fractionFromCenter

            transitionBackground.alpha = fractionFromCenter
            transitionBackground2.alpha = 1 - fractionFromCenter

            moveViews(fractionFromCenter)
            if (mIsCenterMovable) {
                moveAndScaleCenter(fractionFromCenter)
            }
        } else {
            if (java.lang.Float.compare(fractionFromCenter, 0.0f) == 0) {
                val colorToLeft = mArgbEvaluator.evaluate(fractionFromCenter, mBgLeft, mBgRight) as Int
                //MainCameraFragment.uConstraintLayoutMain.setBackgroundColor(context.resources.getColor(android.R.color.transparent))
                vpager.setBackgroundColor(colorToLeft)
            } else {
                val colorToLeft = mArgbEvaluator.evaluate(fractionFromCenter, mBgLeft, mBgRight) as Int
                //MainCameraFragment.uConstraintLayoutMain.setBackgroundColor(colorToLeft)
                vpager.setBackgroundColor(colorToLeft)
            }
        }

        if (java.lang.Float.compare(fractionFromCenter, 0.0f) == 0) {
            //MainCameraFragment.uConstraintLayoutMain.setBackgroundColor(context.resources.getColor(android.R.color.transparent))
        }
    }

    private fun setSelectedBackground(@DrawableRes backgroundColor: Int) {
        start.setBackgroundResource(backgroundColor)
        mid_start.setBackgroundResource(backgroundColor)
        mid_end.setBackgroundResource(backgroundColor)
        end.setBackgroundResource(backgroundColor)
    }

    fun setBackgroundCollapsed(background: Int) {
        transitionBackground.setBackgroundResource(background)
    }

    fun setBackgroundExpanded(background: Int) {
        transitionBackground2.setBackgroundResource(background)
    }

    fun setVpTransitionBgColors(@ColorInt leftSideColor: Int, @ColorInt centerColor: Int, @ColorInt rightSideColor: Int) {
        mBgLeft = leftSideColor
        mBgCenter = centerColor
        mBgRight = rightSideColor
    }

    fun setTransitionIconColors(@ColorInt centerColor: Int, @ColorInt sideColor: Int) {
        mCenterColor = centerColor
        mSideColor = sideColor
    }

    fun setIndicatorColor(@ColorInt colorInt: Int) {
        mIndicator.setColorFilter(colorInt)
    }

    fun setCenterScale(scaleDownCenterIcon: Float) {
        mCenterScale = scaleDownCenterIcon
    }


    private fun changeSelectedBackground(position: Int, fractionFromCenter: Float) {
        val alphaValue = mArgbEvaluator.evaluate(fractionFromCenter, 0, 255) as Int
        when (position) {
            0 -> {
                start.background.alpha = alphaValue
                mid_start.background.alpha = 0
                mid_end.background.alpha = 0
                end.background.alpha = 0
            }
            1 -> {
                start.background.alpha = alphaValue
                mid_start.background.alpha = alphaValue
                mid_end.background.alpha = 0
                end.background.alpha = 0
            }
            2 -> {
                start.background.alpha = 0
                mid_start.background.alpha = 0
                mid_end.background.alpha = 0
                end.background.alpha = 0
            }
            3 -> {
                start.background.alpha = 0
                mid_start.background.alpha = 0
                mid_end.background.alpha = alphaValue
                end.background.alpha = 0
            }
            4 -> {
                start.background.alpha = 0
                mid_start.background.alpha = 0
                mid_end.background.alpha = 0
                end.background.alpha = alphaValue
            }
        }
    }

    enum class NumOfTabs(val value: Int) {
        THREE(3),
        FIVE(4)
    }
}
