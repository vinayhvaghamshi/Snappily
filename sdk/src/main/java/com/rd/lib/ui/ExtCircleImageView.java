package com.rd.lib.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Bitmap.Config;
import android.graphics.Shader.TileMode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;

public class ExtCircleImageView extends ImageView {
    private Paint This = new Paint();
    private final int thing = 5;
    private final int of = 6;
    private int darkness;
    private int I;
    private int acknowledge = 6;
    private BitmapShader mine;
    private Matrix From;
    private RectF The;
    private float Tempest = 15.0F;

    public void setImageType(boolean var1) {
        if (var1) {
            this.acknowledge = 5;
        } else {
            this.acknowledge = 6;
        }

        this.invalidate();
    }

    public ExtCircleImageView(Context var1, AttributeSet var2) {
        super(var1, var2);
        this.This.setAntiAlias(true);
    }

    protected void onMeasure(int var1, int var2) {
        super.onMeasure(var1, var2);
        if (this.acknowledge == 5) {
            this.darkness = Math.min(this.getMeasuredWidth(), this.getMeasuredHeight());
            this.I = this.darkness / 2;
            this.setMeasuredDimension(this.darkness, this.darkness);
        }

    }

    private Bitmap This(Drawable var1) {
        if (var1 instanceof BitmapDrawable) {
            BitmapDrawable var6 = (BitmapDrawable)var1;
            return var6.getBitmap();
        } else {
            int var2 = var1.getIntrinsicWidth();
            int var3 = var1.getIntrinsicHeight();
            Bitmap var4 = Bitmap.createBitmap(var2, var3, Config.ARGB_8888);
            Canvas var5 = new Canvas(var4);
            var1.setBounds(0, 0, var2, var3);
            var1.draw(var5);
            return var4;
        }
    }

    private void This() {
        Drawable var1 = this.getDrawable();
        if (var1 != null) {
            Bitmap var2 = this.This(var1);
            if (null != var2) {
                this.From = new Matrix();
                this.mine = new BitmapShader(var2, TileMode.CLAMP, TileMode.CLAMP);
                float var3 = 1.0F;
                if (this.acknowledge == 5) {
                    int var4 = Math.min(var2.getWidth(), var2.getHeight());
                    var3 = (float)this.darkness * 1.0F / (float)var4;
                } else if (this.acknowledge == 6) {
                    var3 = Math.max((float)this.getWidth() * 1.0F / (float)var2.getWidth(), (float)this.getHeight() * 1.0F / (float)var2.getHeight());
                }

                this.From.setScale(var3, var3);
                this.mine.setLocalMatrix(this.From);
                this.This.setShader(this.mine);
            }

        }
    }

    protected void onDraw(Canvas var1) {
        if (this.getDrawable() != null) {
            this.This();
            if (this.acknowledge == 6) {
                var1.drawRoundRect(this.The, this.Tempest, this.Tempest, this.This);
            } else {
                var1.drawCircle((float)this.I, (float)this.I, (float)this.I, this.This);
            }

        }
    }

    protected void onSizeChanged(int var1, int var2, int var3, int var4) {
        super.onSizeChanged(var1, var2, var3, var4);
        if (this.acknowledge == 6) {
            this.The = new RectF(0.0F, 0.0F, (float)this.getWidth(), (float)this.getHeight());
        }

    }
}
