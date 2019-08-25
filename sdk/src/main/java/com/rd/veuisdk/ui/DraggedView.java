package com.rd.veuisdk.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.graphics.Paint.FontMetrics;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.string;

public class DraggedView extends View {
    private boolean This;
    private int thing;
    private int of;
    private Drawable darkness;
    private Drawable I;
    private String acknowledge;
    private String mine;
    private Paint From = new Paint();
    private Paint The = new Paint();
    private Paint Tempest = new Paint();
    private Drawable V;
    private String i;
    private Rect Though;
    private int thiss = 0;
    private Bitmap be;
    private Rect madness;
    private boolean yet = false;
    private boolean there;
    private boolean is = false;
    private int method = 100;
    private DraggedView.iff in;
    private DraggedView.doo t;

    public DraggedView(Context var1, AttributeSet var2) {
        super(var1, var2);
        Resources var3 = DraggedView.this.getResources();
        DraggedView.this.acknowledge = var3.getString(string.release_hand_for_del);
        DraggedView.this.mine = var3.getString(string.drag_into_trash_del);
        DraggedView.this.Tempest.setAntiAlias(true);
        DraggedView.this.thing = var3.getColor(color.transparent_black80);
        DraggedView.this.of = var3.getColor(color.trash_border_color);
        DraggedView.this.Tempest.setColor(DraggedView.this.of);
        DraggedView.this.From.setAntiAlias(true);
        DraggedView.this.From.setColor(-1);
        DraggedView.this.The.setAntiAlias(true);
        DraggedView.this.The.setColor(-1);
        DraggedView.this.The.setTextSize((float) var3.getDimensionPixelSize(dimen.text_size_16));
        DraggedView.this.i = DraggedView.this.mine;
        DraggedView.this.I = var3.getDrawable(drawable.trash_p);
        DraggedView.this.darkness = var3.getDrawable(drawable.trash_n);
        DraggedView.this.V = DraggedView.this.darkness;
    }

    protected void onVisibilityChanged(View var1, int var2) {
        super.onVisibilityChanged(var1, var2);
        if (var2 != 0) {
            DraggedView.this.thing();
        }

    }

    private void thing() {
        DraggedView.this.madness = null;
        if (null != DraggedView.this.be && !DraggedView.this.be.isRecycled()) {
            DraggedView.this.be.recycle();
        }

        DraggedView.this.be = null;
    }

    protected void onDraw(Canvas var1) {
        super.onDraw(var1);
        var1.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        if (DraggedView.this.This && null != DraggedView.this.Though) {
            if (DraggedView.this.is) {
                DraggedView.this.i = DraggedView.this.acknowledge;
                DraggedView.this.Tempest.setColor(DraggedView.this.of);
                DraggedView.this.V = DraggedView.this.I;
            } else {
                DraggedView.this.i = DraggedView.this.mine;
                DraggedView.this.V = DraggedView.this.darkness;
                DraggedView.this.Tempest.setColor(DraggedView.this.thing);
            }

            int var2 = (int) DraggedView.this.The.measureText(DraggedView.this.i);
            FontMetrics var3 = DraggedView.this.The.getFontMetrics();
            int var4 = DraggedView.this.Though.left + (DraggedView.this.Though.width() - var2) / 2;
            var1.drawCircle((float) (DraggedView.this.Though.left + DraggedView.this.Though.width() / 2), (float) (DraggedView.this.Though.top + DraggedView.this.Though.height() / 2), (float) DraggedView.this.thiss, DraggedView.this.Tempest);
            var1.drawText(DraggedView.this.i, (float) var4, (float) (DraggedView.this.Though.top + DraggedView.this.Though.height() / 2 - DraggedView.this.thiss) - Math.abs(var3.ascent), DraggedView.this.The);
            DraggedView.this.V.setBounds(DraggedView.this.Though);
            DraggedView.this.V.draw(var1);
        }

        if (null != DraggedView.this.madness) {
            if (DraggedView.this.yet) {
                var1.drawRect(new Rect(DraggedView.this.madness.left - 5, DraggedView.this.madness.top - 5, DraggedView.this.madness.right + 5, DraggedView.this.madness.bottom + 5), DraggedView.this.From);
            }

            if (DraggedView.this.be != null && !DraggedView.this.be.isRecycled()) {
                var1.drawRect(DraggedView.this.madness, DraggedView.this.The);
                var1.drawBitmap(DraggedView.this.be, (Rect) null, DraggedView.this.madness, (Paint) null);
            }
        }

    }

    public void This(int var1) {
        byte var2 = 120;
        int var3 = (DraggedView.this.getWidth() - var2) / 2;
        int var5 = var1 - var2 / 3 * 2;
        DraggedView.this.Though = new Rect(var3, var5, var3 + var2, var5 + var2);
        DraggedView.this.thiss = (int) Math.sqrt((double) (DraggedView.this.Though.width() * DraggedView.this.Though.width() + DraggedView.this.Though.height() * DraggedView.this.Though.height())) / 2;
    }

    public void This(Bitmap var1, int var2, int var3, int var4, int var5) {
        DraggedView.this.be = var1;
        DraggedView.this.madness = new Rect(var2, var3, var4, var5);
        DraggedView.this.invalidate();
    }

    public void This() {
        DraggedView.this.invalidate();
        if (null != DraggedView.this.in) {
            DraggedView.this.in.thing();
        }

    }

    public boolean onTouchEvent(MotionEvent var1) {
        DraggedView.this.there = true;
        switch (var1.getAction()) {
            case 0:
                DraggedView.this.yet = true;
                DraggedView.this.there = DraggedView.this.yet;
                break;
            case 1:
            case 3:
                if (DraggedView.this.there && null != DraggedView.this.madness) {
                    DraggedView.this.of();
                    if (DraggedView.this.is) {
                        DraggedView.this.darkness();
                    } else if (null != DraggedView.this.in) {
                        DraggedView.this.in.thing();
                    }

                    DraggedView.this.is = false;
                } else if (null != DraggedView.this.in) {
                    DraggedView.this.in.thing();
                }
                break;
            case 2:
            case 8:
                if (DraggedView.this.there && null != DraggedView.this.madness) {
                    int var2 = (int) var1.getX();
                    int var3 = (int) var1.getY();
                    float var4 = (float) (var2 - (DraggedView.this.madness.width() / 2 + DraggedView.this.madness.left));
                    float var5 = (float) (var3 - (DraggedView.this.madness.height() / 2 + DraggedView.this.madness.top));
                    int var6 = (int) ((float) DraggedView.this.madness.left + var4);
                    int var7 = (int) ((float) DraggedView.this.madness.top + var5);
                    int var8 = DraggedView.this.madness.width() + var6;
                    int var9 = DraggedView.this.madness.height() + var7;
                    if (null != DraggedView.this.t) {
                        DraggedView.this.t.This(var2, var3);
                    }

                    if (var7 > 0 && var8 > 0 && var9 > 0) {
                        DraggedView.this.madness.set(var6, var7, var8, var9);
                        DraggedView.this.of();
                    }
                }
            case 4:
            case 5:
            case 6:
            case 7:
        }

        if (DraggedView.this.there) {
            DraggedView.this.invalidate();
            return true;
        } else {
            return false;
        }
    }

    private void of() {
        if (DraggedView.this.madness.top <= DraggedView.this.Though.bottom + 100 && DraggedView.this.madness.bottom > DraggedView.this.Though.top - 100 && DraggedView.this.madness.left < DraggedView.this.Though.right + 100 && DraggedView.this.madness.right > DraggedView.this.Though.left - 100) {
            DraggedView.this.is = true;
        } else {
            DraggedView.this.is = false;
        }

    }

    private void darkness() {
        int var1 = DraggedView.this.Though.left + DraggedView.this.Though.width() / 2;
        int var2 = DraggedView.this.Though.top + DraggedView.this.Though.height() / 2;
        int var3 = DraggedView.this.madness.left + DraggedView.this.madness.width() / 2;
        int var4 = DraggedView.this.madness.top + DraggedView.this.madness.height() / 2;
        int var5 = var1 - var3;
        int var6 = var2 - var4;
        int var7 = DraggedView.this.madness.left + var5;
        int var8 = DraggedView.this.madness.top + var6;
        DraggedView.this.madness.set(var7, var8, var7 + DraggedView.this.madness.width(), var8 + DraggedView.this.madness.height());
        if (null != DraggedView.this.in) {
            if (DraggedView.this.This) {
                DraggedView.this.in.This();
            } else {
                DraggedView.this.in.thing();
            }
        }

    }

    public void This(DraggedView.iff var1) {
        DraggedView.this.in = var1;
    }

    public void This(DraggedView.doo var1) {
        DraggedView.this.t = var1;
    }

    public void This(boolean var1) {
        DraggedView.this.This = var1;
    }

    public interface iff {
        void This();

        void thing();
    }

    public interface doo {
        void This(int var1, int var2);
    }
}
