package com.reload.snappily.libs;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.widget.AppCompatImageView;

public class AdvImageView extends AppCompatImageView {
    private float radius = 15.0f;
    private Path path;
    private RectF rect;

    public AdvImageView(Context context) {
        super(context);
        init();
    }

    public AdvImageView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public AdvImageView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    @SuppressLint("DrawAllocation")
    @Override
    protected void onDraw(Canvas canvas) {
        /*rect = new RectF(0, 0, this.getWidth(), this.getHeight());
        path.addRoundRect(rect, radius, radius, Path.Direction.CW);
        canvas.clipPath(path);*/
        super.onDraw(canvas);
    }

    private void init() {
        path = new Path();
    }
}
