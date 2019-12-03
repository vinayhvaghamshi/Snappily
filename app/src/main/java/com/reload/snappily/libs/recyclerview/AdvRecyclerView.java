package com.reload.snappily.libs.recyclerview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;

import androidx.recyclerview.widget.RecyclerView;

import com.reload.snappily.configs.AppConfig;

public class AdvRecyclerView extends RecyclerView {
    Context context;

    public AdvRecyclerView(Context context) {
        super(context);
        this.context = context;
    }

    public AdvRecyclerView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public AdvRecyclerView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    @Override
    public boolean fling(int velocityX, int velocityY) {
        velocityY *= 0.7;
        velocityX *= 0.7;
        return super.fling(velocityX, velocityY);
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        if (AppConfig.viewPager != null) {
            AppConfig.viewPager.setPagingEnabled(true);
            return super.onInterceptTouchEvent(ev);
        } else {
            return super.onInterceptTouchEvent(ev);
        }
    }

    @SuppressLint("ClickableViewAccessibility")
    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (AppConfig.viewPager != null) {
            AppConfig.viewPager.setPagingEnabled(true);
            return super.onTouchEvent(event);
        } else {
            return super.onTouchEvent(event);
        }
    }
}