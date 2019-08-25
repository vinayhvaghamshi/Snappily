package com.reload.snappily.libs;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;

public class BounceScrollView extends NestedScrollView {
    public BounceScrollView(@NonNull Context context) {
        super(context);
        this.Init(context);
    }

    public BounceScrollView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.Init(context);
    }

    public BounceScrollView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.Init(context);
    }

    @Override
    protected boolean overScrollBy(int deltaX, int deltaY, int scrollX, int scrollY, int scrollRangeX, int scrollRangeY, int maxOverScrollX, int maxOverScrollY, boolean isTouchEvent) {
        return super.overScrollBy(deltaX, deltaY, scrollX, scrollY, scrollRangeX, scrollRangeY, maxOverScrollX, Math.abs(maxOverScrollY) + 20 / ((Math.abs(maxOverScrollY) + 20) / 20), isTouchEvent);
    }

    @Override
    protected void onOverScrolled(int scrollX, int scrollY, boolean clampedX, boolean clampedY) {
        super.onOverScrolled(scrollX, scrollY, clampedX, clampedY);
    }

    @Override
    public void requestChildFocus(View child, View focused) {
        super.requestChildFocus(child, focused);
    }

    @Override
    public boolean requestChildRectangleOnScreen(View child, Rect rectangle, boolean immediate) {
        rectangle.offset(child.getLeft() - child.getScrollX(), child.getTop() - child.getScrollY());
        return super.requestChildRectangleOnScreen(child, rectangle, immediate);
    }

    private void Init(Context context) {
        this.setFadingEdgeLength(0);
        this.setOverScrollMode(0);
    }
}
