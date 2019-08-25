package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.graphics.Paint.FontMetrics;
import android.graphics.Paint.Style;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.RadioButton;

import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.R.styleable;

@SuppressLint("AppCompatCustomView")
public class SquareView extends RadioButton {
    private Paint This;
    private Paint thing;
    private String of;
    private int darkness;
    private Rect I;

    public SquareView(Context var1, AttributeSet var2) {
        this(var1, var2, 0);
    }

    public SquareView(Context var1, AttributeSet var2, int var3) {
        super(var1, var2, var3);
        this.This = new Paint();
        this.thing = new Paint();
        this.of = "";
        this.I = new Rect();
        TypedArray var4 = var1.obtainStyledAttributes(var2, styleable.squareview);
        this.of = var4.getString(styleable.squareview_square_text);
        this.darkness = var4.getColor(styleable.squareview_square_bg, getResources().getColor(color.white));
        var4.recycle();
        this.This.setAntiAlias(true);
        this.This.setColor(-16777216);
        this.This.setTextSize(this.getResources().getDimension(dimen.text_size_16));
        this.thing.setAntiAlias(true);
        this.thing.setColor(this.getResources().getColor(color.special_checked));
        this.thing.setStrokeWidth(4.0F);
        this.thing.setStyle(Style.STROKE);
    }

    protected void onDraw(Canvas var1) {
        super.onDraw(var1);
        var1.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        var1.drawColor(this.darkness);
        if (this.isChecked()) {
            var1.drawRect(this.I, this.thing);
        }

        if (!TextUtils.isEmpty(this.of)) {
            var1.drawColor(this.getResources().getColor(color.transparent_white));
            int var2 = (int) this.This.measureText(this.of);
            FontMetrics var3 = this.This.getFontMetrics();
            int var4 = (this.getWidth() - var2) / 2;
            int var5 = (int) ((float) ((int) ((float) (this.getHeight() / 2) + Math.abs(var3.ascent) / 2.0F)) - Math.abs(var3.descent)) + 2;
            var1.drawText(this.of, (float) var4, (float) (this.I.top + var5), this.This);
        }

    }

    protected void onSizeChanged(int var1, int var2, int var3, int var4) {
        super.onSizeChanged(var1, var2, var3, var4);
        this.I.set(2, 2, this.getWidth() - 2, this.getHeight() - 2);
    }
}
