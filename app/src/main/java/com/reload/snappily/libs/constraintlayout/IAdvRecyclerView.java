package com.reload.snappily.libs.constraintlayout;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;

import androidx.recyclerview.widget.RecyclerView;

import com.reload.snappily.configs.AppConfig;

public class IAdvRecyclerView extends RecyclerView {

    public IAdvRecyclerView(Context context) {
        super(context);
    }

    public IAdvRecyclerView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public IAdvRecyclerView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    /*@Override
    public boolean fling(int velocityX, int velocityY) {
        velocityY *= 0.7;
        velocityX *= 0.7;
        return super.fling(velocityX, velocityY);
    }*/

    @Override
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        if (AppConfig.viewPager != null) {
            AppConfig.viewPager.setPagingEnabled(false);
            return super.onInterceptTouchEvent(ev);
        } else {
            return super.onInterceptTouchEvent(ev);
        }
    }

    @SuppressLint("ClickableViewAccessibility")
    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (AppConfig.viewPager != null) {
            AppConfig.viewPager.setPagingEnabled(false);
            return super.onTouchEvent(event);
        } else {
            return super.onTouchEvent(event);
        }
    }
}
