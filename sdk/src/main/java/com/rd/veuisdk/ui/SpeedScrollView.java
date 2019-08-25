package com.rd.veuisdk.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Paint.FontMetrics;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.dimen;

public class SpeedScrollView extends View {
    private Rect This;
    private Rect[] thing;
    private int of;
    private String[] darkness;
    private boolean I;
    private float acknowledge;
    private boolean mine;
    private Paint From;
    private Paint The;
    private Paint Tempest;
    private Rect V;
    private Rect i;
    private int Though;
    private SpeedScrollView.doo thiss;

    public SpeedScrollView(Context var1, AttributeSet var2, int var3) {
        super(var1, var2, var3);
        SpeedScrollView.this.This = new Rect(0, 0, 0, 0);
        SpeedScrollView.this.I = false;
        SpeedScrollView.this.acknowledge = -1.0F;
        SpeedScrollView.this.mine = true;
        SpeedScrollView.this.From = new Paint();
        SpeedScrollView.this.The = new Paint();
        SpeedScrollView.this.Tempest = new Paint();
        SpeedScrollView.this.From.setAntiAlias(true);
        SpeedScrollView.this.From.setColor(SpeedScrollView.this.getResources().getColor(color.black));
        SpeedScrollView.this.The.setColor(SpeedScrollView.this.getResources().getColor(color.white));
        SpeedScrollView.this.Tempest.setAntiAlias(true);
        SpeedScrollView.this.Tempest.setColor(SpeedScrollView.this.getResources().getColor(color.white));
        SpeedScrollView.this.Tempest.setTextSize((float)SpeedScrollView.this.getResources().getDimensionPixelSize(dimen.text_size_30));
    }

    public SpeedScrollView(Context var1, AttributeSet var2) {
        this(var1, var2, 0);
    }

    protected void onDraw(Canvas var1) {
        super.onDraw(var1);
        if (!SpeedScrollView.this.This.isEmpty()) {
            if (SpeedScrollView.this.I) {
                var1.drawRect(SpeedScrollView.this.i, SpeedScrollView.this.From);
            }

            var1.drawRect(SpeedScrollView.this.V, SpeedScrollView.this.The);
            int var2 = (int)SpeedScrollView.this.Tempest.measureText(SpeedScrollView.this.darkness[SpeedScrollView.this.Though]);
            FontMetrics var3 = SpeedScrollView.this.Tempest.getFontMetrics();
            int var4 = SpeedScrollView.this.V.left + (SpeedScrollView.this.V.width() - var2) / 2;
            int var5 = (int)((float)(SpeedScrollView.this.V.top + SpeedScrollView.this.V.height() / 2) + Math.abs(var3.ascent) / 2.0F) - (int)Math.abs(var3.descent);
            var1.drawText(SpeedScrollView.this.darkness[SpeedScrollView.this.Though], (float)var4, (float)var5, SpeedScrollView.this.Tempest);
        }
    }

    protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
        super.onLayout(var1, var2, var3, var4, var5);
        SpeedScrollView.this.i = new Rect(0, 0, var4 - var2, var5 - var3);
        SpeedScrollView.this.V = new Rect(5, 5, var4 - var2 - 5, var5 - var3 - 5);
    }

    public boolean onTouchEvent(MotionEvent var1) {
        switch(var1.getAction() & var1.getActionMasked()) {
            case 0:
                SpeedScrollView.this.acknowledge = var1.getX();
                SpeedScrollView.this.I = true;
                SpeedScrollView.this.invalidate();
                break;
            case 1:
            case 3:
                SpeedScrollView.this.I = false;
                SpeedScrollView.this.invalidate();
                SpeedScrollView.this.This(SpeedScrollView.this.getLeft(), SpeedScrollView.this.getTop(), SpeedScrollView.this.getRight(), SpeedScrollView.this.getBottom(), true, true);
                break;
            case 2:
                if (SpeedScrollView.this.acknowledge != -1.0F) {
                    float var2 = var1.getX() - SpeedScrollView.this.acknowledge;
                    int var3 = (int)((float)SpeedScrollView.this.getLeft() + var2);
                    int var4 = var3 + SpeedScrollView.this.getWidth();
                    var3 = Math.max(Math.max(var3, 0), SpeedScrollView.this.This.left - 40);
                    var4 = Math.min(Math.max(SpeedScrollView.this.getWidth(), var4), SpeedScrollView.this.This.right + 40);
                    var3 = var4 - SpeedScrollView.this.getWidth();
                    SpeedScrollView.this.mine = false;
                    SpeedScrollView.this.layout(var3, SpeedScrollView.this.getTop(), var4, SpeedScrollView.this.getBottom());
                    SpeedScrollView.this.mine = true;
                    SpeedScrollView.this.This(SpeedScrollView.this.getLeft(), SpeedScrollView.this.getTop(), SpeedScrollView.this.getRight(), SpeedScrollView.this.getBottom(), false, true);
                    SpeedScrollView.this.invalidate();
                }
        }

        return true;
    }

    private void This(int var1, int var2, int var3, int var4, boolean var5, boolean var6) {
        for(int var7 = 0; var7 < SpeedScrollView.this.thing.length; ++var7) {
            Rect var8 = SpeedScrollView.this.thing[var7];
            if (var1 >= var8.left - SpeedScrollView.this.of && var3 < var8.right + SpeedScrollView.this.of) {
                SpeedScrollView.this.Though = var7;
                break;
            }
        }

        if (var5) {
            SpeedScrollView.this.This(var6);
        }

    }

    public void layout(int var1, int var2, int var3, int var4) {
        if (SpeedScrollView.this.mine && !SpeedScrollView.this.isInEditMode()) {
            Rect var5 = new Rect(var1, var2, var3, var4);
            Rect var6 = SpeedScrollView.this.thing[SpeedScrollView.this.Though];
            if (var6.equals(var5)) {
                super.layout(var1, var2, var3, var4);
            }
        } else {
            super.layout(var1, var2, var3, var4);
        }

    }

    private void This(boolean var1) {
        Rect var2 = SpeedScrollView.this.thing[SpeedScrollView.this.Though];
        SpeedScrollView.this.mine = false;
        SpeedScrollView.this.layout(var2.left, var2.top, var2.right, var2.bottom);
        SpeedScrollView.this.mine = true;
        if (null != SpeedScrollView.this.thiss) {
            SpeedScrollView.this.thiss.This(var1, SpeedScrollView.this.This());
        }

    }

    public float This() {
        float var1 = 1.0F;
        switch(SpeedScrollView.this.Though) {
            case 0:
                var1 = 0.25F;
                break;
            case 1:
                var1 = 0.5F;
                break;
            case 2:
            default:
                var1 = 1.0F;
                break;
            case 3:
                var1 = 2.0F;
                break;
            case 4:
                var1 = 4.0F;
        }

        return var1;
    }

    public interface doo {
        void This(boolean var1, float var2);
    }
}
