package com.reload.snappily.libs.recyclerview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;

import androidx.recyclerview.widget.RecyclerView;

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
        velocityY *= 0.5;
        velocityX *= 0.5;
        return super.fling(velocityX, velocityY);
    }
}