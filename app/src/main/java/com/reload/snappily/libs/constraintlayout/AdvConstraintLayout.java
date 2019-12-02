package com.reload.snappily.libs.constraintlayout;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;

import androidx.constraintlayout.widget.ConstraintLayout;

import com.reload.snappily.R;
import com.reload.snappily.configs.AppConfig;

public class AdvConstraintLayout extends ConstraintLayout {
    private boolean draggable;

    public AdvConstraintLayout(Context context) {
        super(context);
        init_1(context, null, 0, 0);
    }

    public AdvConstraintLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        init_1(context, attrs, 0, 0);
    }

    public AdvConstraintLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init_1(context, attrs, defStyleAttr, 0);
    }

    private void init_1(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        TypedArray a = context.getTheme().obtainStyledAttributes(attrs, R.styleable.DraggableTabLayout, defStyleAttr, defStyleRes);
        draggable = a.getBoolean(R.styleable.DraggableTabLayout_draggable, true);
    }

    public void setDraggable(boolean draggable) {
        this.draggable = draggable;
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        if (draggable) {
            if (AppConfig.viewPager != null) {
                return AppConfig.viewPager.setOnInterceptTouchEvent(ev);
            } else {
                return super.onInterceptTouchEvent(ev);
            }
        } else {
            return super.onInterceptTouchEvent(ev);
        }
    }

    @SuppressLint("ClickableViewAccessibility")
    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (draggable) {
            if (AppConfig.viewPager != null) {
                return AppConfig.viewPager.setOnTouchEvent(event);
            } else {
                return super.onTouchEvent(event);
            }
        } else {
            return super.onTouchEvent(event);
        }
    }
}
