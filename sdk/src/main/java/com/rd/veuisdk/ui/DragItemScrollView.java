package com.rd.veuisdk.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.graphics.Paint.FontMetrics;
import android.graphics.Paint.Style;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.GestureDetector.SimpleOnGestureListener;

import com.rd.lib.utils.CoreUtils;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.R.styleable;
import com.rd.veuisdk.utils.returnn;

public class DragItemScrollView extends View {
    private float This;
    private int thing;
    private int of;
    private Paint darkness;
    private Paint I;
    private Paint acknowledge;
    private Rect mine;
    private Rect From;
    private int The;
    private Paint Tempest;
    private Paint V;
    private CharSequence[] i;
    private Rect[] Though;
    private int thiss;
    private int be;
    private int madness;
    private int yet;
    private int there;
    private int is;
    private int method;
    private int in;
    private float t;
    private boolean Hamlet;
    private GestureDetector II;
    private int ii;
    private int What;
    private boolean s;
    private float a;
    private Rect name;
    private DragItemScrollView.doo That;

    public DragItemScrollView(Context var1, AttributeSet var2, int var3) {
        super(var1, var2, var3);
        DragItemScrollView.this.This = 0.0F;
        DragItemScrollView.this.thing = 30;
        DragItemScrollView.this.of = 4;
        DragItemScrollView.this.darkness = new Paint();
        DragItemScrollView.this.I = new Paint();
        DragItemScrollView.this.acknowledge = new Paint();
        DragItemScrollView.this.mine = new Rect();
        DragItemScrollView.this.From = new Rect();
        DragItemScrollView.this.The = 3;
        DragItemScrollView.this.Tempest = new Paint();
        DragItemScrollView.this.V = new Paint();
        DragItemScrollView.this.i = null;
        DragItemScrollView.this.Though = null;
        DragItemScrollView.this.madness = 0;
        DragItemScrollView.this.there = 60;
        DragItemScrollView.this.is = 0;
        DragItemScrollView.this.method = 0;
        DragItemScrollView.this.in = 0;
        DragItemScrollView.this.s = false;
        DragItemScrollView.this.a = -1.0F;
        TypedArray var4 = var1.obtainStyledAttributes(var2, styleable.extdragarray);
        DragItemScrollView.this.i = var4.getTextArray(styleable.extdragarray_sArrays);
        var4.recycle();
        DragItemScrollView.this.The = (int) Math.ceil((double) DragItemScrollView.this.i.length / 2.0D - 1.0D);
        DragItemScrollView.this.Though = new Rect[DragItemScrollView.this.i.length];
        DragItemScrollView.this.darkness.setAntiAlias(true);
        DragItemScrollView.this.darkness.setColor(DragItemScrollView.this.getResources().getColor(color.black));
        DragItemScrollView.this.darkness.setStyle(Style.STROKE);
        DragItemScrollView.this.darkness.setStrokeWidth(4.0F);
        DragItemScrollView.this.Tempest.setAntiAlias(true);
        DragItemScrollView.this.Tempest.setColor(DragItemScrollView.this.getResources().getColor(color.speed_line_button_back_color));
        DragItemScrollView.this.V.setAntiAlias(true);
        DragItemScrollView.this.V.setColor(DragItemScrollView.this.getResources().getColor(color.speed_line_button_text_color));
        DragItemScrollView.this.V.setTextSize(DragItemScrollView.this.getResources().getDimension(dimen.text_size_16));
        FontMetrics var5 = DragItemScrollView.this.V.getFontMetrics();
        DragItemScrollView.this.madness = (int) ((Math.abs(var5.ascent) + Math.abs(var5.leading) + Math.abs(var5.descent)) / 2.0F - Math.abs(var5.descent));
        DragItemScrollView.this.acknowledge.setAntiAlias(true);
        DragItemScrollView.this.acknowledge.setColor(DragItemScrollView.this.getResources().getColor(color.public_menu_back_color));
        DragItemScrollView.this.acknowledge.setTextSize((float) DragItemScrollView.this.getResources().getDimensionPixelSize(dimen.text_size_30));
        var5 = DragItemScrollView.this.acknowledge.getFontMetrics();
        DragItemScrollView.this.yet = (int) ((Math.abs(var5.ascent) + Math.abs(var5.leading) + Math.abs(var5.descent)) / 2.0F - Math.abs(var5.descent));
        DragItemScrollView.this.there = CoreUtils.dpToPixel(30.0F);
        DragItemScrollView.this.II = new GestureDetector(var1, new DragItemScrollView.iff());
        DragItemScrollView.this.is = DragItemScrollView.this.getResources().getDimensionPixelSize(dimen.speed_item_size_n);
        DragItemScrollView.this.method = DragItemScrollView.this.getResources().getDimensionPixelSize(dimen.speed_item_size_p);
        DragItemScrollView.this.in = (DragItemScrollView.this.method - DragItemScrollView.this.is) / 2;
    }

    public void This(float var1) {
        DragItemScrollView.this.This = var1;
    }

    public DragItemScrollView(Context var1, AttributeSet var2) {
        this(var1, var2, 0);
    }

    public DragItemScrollView(Context var1) {
        this(var1, (AttributeSet) null, 0);
    }

    protected void onDraw(Canvas var1) {
        var1.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        Rect var2 = null;
        String var3 = null;
        boolean var4 = false;
        int var5 = DragItemScrollView.this.Though.length;

        int var6;
        int var7;
        for (var6 = 0; var6 < var5; ++var6) {
            var2 = DragItemScrollView.this.Though[var6];
            var1.drawRect(var2, DragItemScrollView.this.Tempest);
            var3 = (String) DragItemScrollView.this.i[var6];
            int var8 = (int) DragItemScrollView.this.V.measureText(var3);
            var7 = (var2.right + var2.right - DragItemScrollView.this.be) / 2 - var8 / 2;
            var1.drawText(var3, (float) var7, (float) DragItemScrollView.this.ii, DragItemScrollView.this.V);
        }

        DragItemScrollView.this.mine.set(DragItemScrollView.this.name.left - DragItemScrollView.this.in, DragItemScrollView.this.name.top - DragItemScrollView.this.in, DragItemScrollView.this.name.right + DragItemScrollView.this.in, DragItemScrollView.this.name.bottom + DragItemScrollView.this.in);
        if (DragItemScrollView.this.s) {
            DragItemScrollView.this.From.set(DragItemScrollView.this.mine.left - 4, DragItemScrollView.this.mine.top - 4, DragItemScrollView.this.mine.right + 4, DragItemScrollView.this.mine.bottom + 4);
            var1.drawRect(DragItemScrollView.this.From, DragItemScrollView.this.darkness);
        }

        var1.drawRect(DragItemScrollView.this.mine, DragItemScrollView.this.I);
        var3 = (String) DragItemScrollView.this.i[DragItemScrollView.this.The];
        var6 = (int) DragItemScrollView.this.acknowledge.measureText(var3);
        var7 = DragItemScrollView.this.mine.left + (DragItemScrollView.this.mine.width() - var6) / 2;
        var1.drawText(var3, (float) var7, (float) DragItemScrollView.this.What, DragItemScrollView.this.acknowledge);
    }

    public void thing(float var1) {
        DragItemScrollView.this.t = var1;
    }

    protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
        super.onLayout(var1, var2, var3, var4, var5);
        int var6 = DragItemScrollView.this.i.length;
        Rect var7 = null;
        DragItemScrollView.this.be = DragItemScrollView.this.is;
        DragItemScrollView.this.there = (DragItemScrollView.this.getWidth() - 4 * (var6 - 1) - DragItemScrollView.this.is * var6) / 2;
        DragItemScrollView.this.thiss = DragItemScrollView.this.be / 2;
        int var8 = DragItemScrollView.this.there;

        for (int var9 = 0; var9 < var6; ++var9) {
            int var10 = (DragItemScrollView.this.getHeight() - DragItemScrollView.this.be) / 2;
            var7 = new Rect(var8, var10, var8 + DragItemScrollView.this.be, var10 + DragItemScrollView.this.be);
            DragItemScrollView.this.Though[var9] = var7;
            var8 += DragItemScrollView.this.be + 4;
        }

        DragItemScrollView.this.ii = 0 + DragItemScrollView.this.Though[DragItemScrollView.this.The].height() / 2 + DragItemScrollView.this.madness + DragItemScrollView.this.Though[DragItemScrollView.this.The].top;
        DragItemScrollView.this.name = new Rect(DragItemScrollView.this.Though[DragItemScrollView.this.The]);
        DragItemScrollView.this.What = 0 + DragItemScrollView.this.name.height() / 2 + DragItemScrollView.this.yet + DragItemScrollView.this.name.top;
        DragItemScrollView.this.I.setColor(DragItemScrollView.this.getResources().getColor(color.white));
    }

    public boolean onTouchEvent(MotionEvent var1) {
        DragItemScrollView.this.II.onTouchEvent(var1);
        if (var1.getAction() == 1 && DragItemScrollView.this.s) {
            DragItemScrollView.this.a = var1.getX();
            DragItemScrollView.this.This();
        }

        DragItemScrollView.this.invalidate();
        return true;
    }

    private void This() {
        DragItemScrollView.this.name.offsetTo((int) DragItemScrollView.this.a - DragItemScrollView.this.be / 2, DragItemScrollView.this.name.top);
        DragItemScrollView.this.s = false;
        DragItemScrollView.this.This(true, true);
    }

    private void This(boolean var1, boolean var2) {
        for (int var3 = 0; var3 < DragItemScrollView.this.Though.length; ++var3) {
            Rect var4 = DragItemScrollView.this.Though[var3];
            if (DragItemScrollView.this.name.left >= var4.left - DragItemScrollView.this.thiss && DragItemScrollView.this.name.right < var4.right + DragItemScrollView.this.thiss) {
                if (DragItemScrollView.this.This != 0.0F) {
                    int var5 = var3 - DragItemScrollView.this.The;
                    float var6 = 1.0F;
                    int var7;
                    if (var5 > 0) {
                        for (var7 = 0; var7 < var5; ++var7) {
                            var6 *= 2.0F;
                        }
                    } else {
                        for (var7 = 0; var7 < Math.abs(var5); ++var7) {
                            var6 /= 2.0F;
                        }
                    }

                    if (DragItemScrollView.this.t / var6 < DragItemScrollView.this.This) {
                        DragItemScrollView.this.Hamlet = true;
                        break;
                    }

                    DragItemScrollView.this.Hamlet = false;
                    DragItemScrollView.this.t /= var6;
                }

                DragItemScrollView.this.The = var3;
                break;
            }
        }

        if (var1) {
            if (DragItemScrollView.this.Hamlet) {
                returnn.This(DragItemScrollView.this.getContext(), 0, string.video_speed_duration_too_short_to_change, 2000);
            }

            DragItemScrollView.this.This(var2);
        }

    }

    public void This(int var1) {
        DragItemScrollView.this.The = var1;
        if (DragItemScrollView.this.The > DragItemScrollView.this.i.length || DragItemScrollView.this.The < 0) {
            DragItemScrollView.this.The = (int) (Math.ceil((double) DragItemScrollView.this.i.length / 2.0D) - 1.0D);
        }

        DragItemScrollView.this.name = new Rect(DragItemScrollView.this.Though[DragItemScrollView.this.The]);
        DragItemScrollView.this.invalidate();
    }

    private void This(boolean var1) {
        Rect var2 = DragItemScrollView.this.Though[DragItemScrollView.this.The];
        DragItemScrollView.this.name = new Rect(var2);
        if (null != DragItemScrollView.this.That) {
            DragItemScrollView.this.That.This(var1, DragItemScrollView.this.The);
        }

    }

    public void This(DragItemScrollView.doo var1) {
        DragItemScrollView.this.That = var1;
    }

    public interface doo {
        void This(boolean var1, int var2);
    }

    private class iff extends SimpleOnGestureListener {
        private iff() {
        }

        public boolean onScroll(MotionEvent var1, MotionEvent var2, float var3, float var4) {
            if (var2.getX() > (float) (DragItemScrollView.this.be / 2) && var2.getX() < (float) (DragItemScrollView.this.getWidth() - DragItemScrollView.this.be / 2)) {
                DragItemScrollView.this.name.offset(-((int) var3), 0);
                DragItemScrollView.this.This(false, true);
            }

            DragItemScrollView.this.a = var2.getX();
            return true;
        }

        public boolean onDown(MotionEvent var1) {
            DragItemScrollView.this.s = true;
            DragItemScrollView.this.invalidate();
            return true;
        }

        public boolean onFling(MotionEvent var1, MotionEvent var2, float var3, float var4) {
            DragItemScrollView.this.This();
            return true;
        }

        public boolean onSingleTapUp(MotionEvent var1) {
            DragItemScrollView.this.a = var1.getX();
            DragItemScrollView.this.This();
            return false;
        }
    }
}
