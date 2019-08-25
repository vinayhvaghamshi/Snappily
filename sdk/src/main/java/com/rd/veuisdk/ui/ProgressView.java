package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.GestureDetector.SimpleOnGestureListener;

import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.utils.charr;

import java.lang.ref.WeakReference;

public class ProgressView extends View {
    private Drawable This;
    private Rect thing = new Rect();
    private boolean of;
    private TextPaint darkness;
    private String I;
    private String acknowledge;
    private int mine;
    private int From;
    private int The;
    private GestureDetector Tempest;
    private float V;
    private int i;
    private int Though;
    private Paint thiss;
    private boolean be;
    private boolean madness;
    private boolean yet;
    private WeakReference<ProgressView.iff> there;
    private WeakReference<ProgressView.doo> is;

    public ProgressView(Context var1, AttributeSet var2) {
        super(var1, var2);
        ProgressView.this.I = ProgressView.this.getResources().getString(string.click_dash_line_to_edit);
        ProgressView.this.acknowledge = ProgressView.class.getName();
        ProgressView.this.From = 0;
        ProgressView.this.The = 0;
        ProgressView.this.i = 0;
        ProgressView.this.Though = 0;
        ProgressView.this.thiss = new Paint();
        ProgressView.this.be = true;
        ProgressView.this.madness = false;
        ProgressView.this.yet = false;
        ProgressView.this.thiss.setAntiAlias(true);
        ProgressView.this.thiss.setTextSize((float) ProgressView.this.getResources().getDimensionPixelSize(dimen.text_size_19));
        ProgressView.this.thiss.setColor(ProgressView.this.getResources().getColor(color.main_color));
        ProgressView.this.Tempest = new GestureDetector(var1, new ProgressView.forr());
        ProgressView.this.This = ProgressView.this.getResources().getDrawable(drawable.theme_title_preview_back);
        ProgressView.this.darkness = new TextPaint(1);
        ProgressView.this.darkness.setColor(-1);
        ProgressView.this.darkness.setTextSize((float) ProgressView.this.getResources().getDimensionPixelSize(dimen.text_size_10));
        ProgressView.this.mine = Math.round(ProgressView.this.darkness.measureText(ProgressView.this.I));
    }

    protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
        super.onLayout(var1, var2, var3, var4, var5);
        ProgressView.this.From = ProgressView.this.getWidth() / 2;
        ProgressView.this.The = ProgressView.this.getHeight() / 2;
    }

    private void This() {
        if (ProgressView.this.there != null && ProgressView.this.there.get() != null) {
            ((ProgressView.iff) ProgressView.this.there.get()).thing();
        }

        ProgressView.this.yet = false;
        ProgressView.this.invalidate();
    }

    private void of(int var1) {
        float var2 = (float) ProgressView.this.i + (float) var1 * ProgressView.this.V / (0.0F + (float) ProgressView.this.getWidth());
        if (var2 != (float) ProgressView.this.i) {
            if (var2 < 0.0F) {
                var2 = 0.0F;
            } else if (var2 > ProgressView.this.V) {
                var2 = ProgressView.this.V;
            }

            ProgressView.this.i = (int) var2;
            if (ProgressView.this.there != null && ProgressView.this.there.get() != null) {
                ((ProgressView.iff) ProgressView.this.there.get()).This(ProgressView.this.i);
            }
        }

        int var3 = ProgressView.this.Though + var1 * 10000 / ProgressView.this.getWidth();
        if (var3 != 0) {
            if (var3 > 10000) {
                var3 = 10000;
            } else if (var3 < -10000) {
                var3 = -10000;
            }

            ProgressView.this.Though = var3;
            if (ProgressView.this.there != null && ProgressView.this.there.get() != null) {
                ((ProgressView.iff) ProgressView.this.there.get()).thing(ProgressView.this.Though);
            }
        }

        ProgressView.this.yet = true;
        ProgressView.this.invalidate();
    }

    public void This(int var1) {
        ProgressView.this.V = (float) var1;
        ProgressView.this.invalidate();
    }

    public void thing(int var1) {
        ProgressView.this.i = var1;
        ProgressView.this.invalidate();
    }

    @SuppressLint("WrongConstant")
    public void This(boolean var1) {
        ProgressView.this.madness = var1;
        if (var1) {
            ProgressView.this.setVisibility(0);
        } else {
            ProgressView.this.setVisibility(8);
        }

    }

    protected void onDraw(Canvas var1) {
        super.onDraw(var1);
        if (ProgressView.this.of && !ProgressView.this.thing.isEmpty()) {
            ProgressView.this.This.setBounds(ProgressView.this.thing);
            ProgressView.this.This.draw(var1);
            var1.drawText(ProgressView.this.I, (float) ((ProgressView.this.getWidth() - ProgressView.this.mine) / 2), (float) ProgressView.this.getHeight() - ProgressView.this.darkness.descent(), ProgressView.this.darkness);
        }

        if (ProgressView.this.be) {
            var1.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
            if (ProgressView.this.yet) {
                String var2 = charr.This((long) ProgressView.this.i, true, true);
                int var3 = (int) ProgressView.this.thiss.measureText(var2);
                int var4 = ProgressView.this.The - 100;
                if (var4 < 100) {
                    var4 = 100;
                } else if (ProgressView.this.The > ProgressView.this.getHeight()) {
                    var4 = ProgressView.this.getHeight() - 100;
                }

                if (ProgressView.this.From < 100) {
                    ProgressView.this.From = 100;
                } else if (ProgressView.this.From > ProgressView.this.getWidth()) {
                    ProgressView.this.From = ProgressView.this.getWidth() - 100;
                }

                var1.drawText(var2, (float) (ProgressView.this.From - var3 / 2), (float) var4, ProgressView.this.thiss);
            }
        }

    }

    public void thing(boolean var1) {
        ProgressView.this.be = var1;
    }

    public boolean onTouchEvent(MotionEvent var1) {
        ProgressView.this.Tempest.onTouchEvent(var1);
        if (var1.getAction() == 1) {
            if (ProgressView.this.yet) {
                ProgressView.this.This();
            }

            ProgressView.this.Though = 0;
        }

        return true;
    }

    public void This(ProgressView.iff var1) {
        ProgressView.this.there = new WeakReference(var1);
    }

    public void This(ProgressView.doo var1) {
        ProgressView.this.is = new WeakReference(var1);
    }

    public interface doo {
        void This(View var1, Rect var2);
    }

    public interface iff {
        void This();

        void This(int var1);

        void thing();

        void of();

        void thing(int var1);
    }

    private class forr extends SimpleOnGestureListener {
        private forr() {
        }

        public boolean onScroll(MotionEvent var1, MotionEvent var2, float var3, float var4) {
            if (ProgressView.this.madness) {
                if (!ProgressView.this.yet) {
                    if (ProgressView.this.there != null && ProgressView.this.there.get() != null) {
                        ((ProgressView.iff) ProgressView.this.there.get()).This();
                    }

                    ProgressView.this.yet = true;
                } else {
                    ProgressView.this.From = (int) var2.getX();
                    ProgressView.this.The = (int) var2.getY();
                    ProgressView.this.of((int) (-var3));
                }

                ProgressView.this.invalidate();
                return true;
            } else {
                return true;
            }
        }

        public boolean onDown(MotionEvent var1) {
            return true;
        }

        public boolean onFling(MotionEvent var1, MotionEvent var2, float var3, float var4) {
            ProgressView.this.This();
            return true;
        }

        public boolean onSingleTapUp(MotionEvent var1) {
            if (ProgressView.this.of && ProgressView.this.thing.contains(Math.round(var1.getX()), Math.round(var1.getY())) && ProgressView.this.is != null && ProgressView.this.is.get() != null) {
                Rect var2 = Rect.unflattenFromString(ProgressView.this.thing.flattenToString());
                ((ProgressView.doo) ProgressView.this.is.get()).This(ProgressView.this, var2);
            } else if (ProgressView.this.there != null && ProgressView.this.there.get() != null) {
                ((ProgressView.iff) ProgressView.this.there.get()).of();
            }

            return false;
        }
    }
}
