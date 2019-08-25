package com.rd.veuisdk.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Paint.Style;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import com.rd.lib.utils.CoreUtils;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.styleable;

import java.util.ArrayList;

public class ColorPicker extends View {
    private final int of = 20;
    private Paint darkness = new Paint();
    private Paint I = new Paint();
    protected int[] This;
    protected boolean thing = false;
    private boolean acknowledge = false;
    private int mine = 0;
    private Bitmap From;
    private Bitmap The;
    private float Tempest;
    private ArrayList<ColorPicker.iff> V = new ArrayList();
    private int i;
    private int Though;
    private boolean thiss = true;
    private boolean be = false;
    private boolean madness = false;
    private int yet = 0;
    private final int there = 8;
    private ColorPicker.doo is;

    public ColorPicker(Context var1, AttributeSet var2) {
        super(var1, var2);
        ColorPicker.this.darkness.setAntiAlias(true);
        ColorPicker.this.I.setAntiAlias(true);
        ColorPicker.this.I.setColor(-16777216);
        ColorPicker.this.I.setStyle(Style.STROKE);
        ColorPicker.this.I.setStrokeWidth(4.0F);
        ColorPicker.this.Tempest = CoreUtils.getPixelDensity();
        ColorPicker.this.From = BitmapFactory.decodeResource(var1.getResources(), drawable.subtitle_effect_no_color_n);
        ColorPicker.this.The = BitmapFactory.decodeResource(var1.getResources(), drawable.subtitle_effect_no_color_p);
        TypedArray var3 = var1.obtainStyledAttributes(var2, styleable.extColorPicker);
        ColorPicker.this.madness = var3.getBoolean(styleable.extColorPicker_isTextEdit, false);
        if (ColorPicker.this.madness) {
            ColorPicker.this.This = new int[]{Color.parseColor("#484848"), Color.parseColor("#FFFFFF"), Color.parseColor("#e8ce6b"), Color.parseColor("#f9b73c"), Color.parseColor("#e3573b"), Color.parseColor("#be213b"), Color.parseColor("#00ffff"), Color.parseColor("#5da9cf"), Color.parseColor("#0695b5"), Color.parseColor("#2791db"), Color.parseColor("#3564b7"), Color.parseColor("#e9c930"), Color.parseColor("#a6b45c"), Color.parseColor("#87a522"), Color.parseColor("#32b16c"), Color.parseColor("#017e54"), Color.parseColor("#fdbacc"), Color.parseColor("#ff5a85"), Color.parseColor("#ca4f9b"), Color.parseColor("#71369a"), Color.parseColor("#6720d4"), Color.parseColor("#164c6e"), Color.parseColor("#9f9f9f"), Color.parseColor("#000000")};
        } else {
            ColorPicker.this.This = new int[]{Color.parseColor("#00000000"), Color.parseColor("#FFFFFF"), Color.parseColor("#e8ce6b"), Color.parseColor("#f9b73c"), Color.parseColor("#e3573b"), Color.parseColor("#be213b"), Color.parseColor("#00ffff"), Color.parseColor("#5da9cf"), Color.parseColor("#0695b5"), Color.parseColor("#2791db"), Color.parseColor("#3564b7"), Color.parseColor("#e9c930"), Color.parseColor("#a6b45c"), Color.parseColor("#87a522"), Color.parseColor("#32b16c"), Color.parseColor("#017e54"), Color.parseColor("#fdbacc"), Color.parseColor("#ff5a85"), Color.parseColor("#ca4f9b"), Color.parseColor("#71369a"), Color.parseColor("#6720d4"), Color.parseColor("#164c6e"), Color.parseColor("#9f9f9f"), Color.parseColor("#484848")};
        }

        ColorPicker.this.thiss = var3.getBoolean(styleable.extColorPicker_isDrawCircle, true);
        ColorPicker.this.be = var3.getBoolean(styleable.extColorPicker_isDrawStrokeOnly, false);
        var3.recycle();
    }

    private void thing() {
        ColorPicker.this.V.clear();
        ColorPicker.this.i = ColorPicker.this.getWidth();
        ColorPicker.this.Though = ColorPicker.this.getHeight();
        int var1 = ColorPicker.this.i - 40;
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        if (ColorPicker.this.acknowledge) {
            var2 = var1 / 12;
            var3 = (ColorPicker.this.Though - 40) / 2;

            for (var4 = 0; var4 < 2; ++var4) {
                for (var5 = 0; var5 < 12; ++var5) {
                    if (var4 % 2 == 1) {
                        var6 = (int) ((double) var2 * ((double) var5 + 0.75D)) + 20;
                    } else {
                        var6 = (int) ((double) var2 * ((double) var5 + 0.25D)) + 20;
                    }

                    var7 = (int) ((double) var3 * ((double) var4 + 0.5D)) + 20;
                    ColorPicker.this.V.add(new ColorPicker.iff(var6, var7));
                }
            }
        } else {
            var2 = var1 / 8;
            var3 = (ColorPicker.this.Though - 40) / 3;

            for (var4 = 0; var4 < 3; ++var4) {
                for (var5 = 0; var5 < 8; ++var5) {
                    var6 = (int) ((double) var2 * ((double) var5 + 0.5D)) + 20;
                    var7 = (int) ((double) var3 * ((double) var4 + 0.5D)) + 20;
                    ColorPicker.this.V.add(new ColorPicker.iff(var6, var7));
                }
            }
        }

        ColorPicker.this.mine = Math.min(var2, var3);
        ColorPicker.this.mine /= 2;
    }

    protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
        super.onLayout(var1, var2, var3, var4, var5);
        ColorPicker.this.thing();
    }

    protected void onDraw(Canvas var1) {
        super.onDraw(var1);
        var1.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        int var2 = ColorPicker.this.getWidth() - ColorPicker.this.getPaddingLeft() - ColorPicker.this.getPaddingRight();
        int var3 = var2 / 6 / 2;
        int var4 = var3 / 2;
        boolean var5 = false;
        if (ColorPicker.this.be) {
            ColorPicker.this.I.setStyle(Style.STROKE);
            ColorPicker.this.darkness.setStyle(Style.STROKE);
            ColorPicker.this.darkness.setStrokeWidth((float) CoreUtils.dpToPixel(2.0F));
        }

        ColorPicker.iff var6;
        int var7;
        int var8;
        int var9;
        int var10;
        RectF var11;
        int var12;
        RectF var13;
        int var14;
        if (ColorPicker.this.acknowledge) {
            var4 = var3 / 4;
            if (ColorPicker.this.thiss) {
                for (var7 = 0; var7 < 2; ++var7) {
                    for (var8 = 0; var8 < 12; ++var8) {
                        var12 = var8 + var7 * 12;
                        var6 = (ColorPicker.iff) ColorPicker.this.V.get(var12);
                        ColorPicker.this.darkness.setColor(ColorPicker.this.This[var12]);
                        if (ColorPicker.this.yet == var12) {
                            var1.drawCircle((float) var6.This, (float) var6.thing, (float) (var4 + 8), ColorPicker.this.darkness);
                            ColorPicker.this.of();
                            var1.drawCircle((float) var6.This, (float) var6.thing, (float) var4, ColorPicker.this.I);
                        } else {
                            var1.drawCircle((float) var6.This, (float) var6.thing, (float) var4, ColorPicker.this.darkness);
                        }
                    }
                }
            } else {
                for (var8 = 0; var8 < 2; ++var8) {
                    for (var9 = 0; var9 < 12; ++var9) {
                        var12 = var9 + var8 * 12;
                        var6 = (ColorPicker.iff) ColorPicker.this.V.get(var12);
                        ColorPicker.this.darkness.setColor(ColorPicker.this.This[var12]);
                        var13 = new RectF();
                        if (ColorPicker.this.yet == var12) {
                            var10 = var4 + 8;
                            var13.set((float) (var6.This - var10), (float) (var6.thing - var10), (float) (var6.This + var10), (float) (var6.thing + var10));
                            var1.drawRoundRect(var13, 4.0F, 4.0F, ColorPicker.this.darkness);
                            var11 = new RectF();
                            var11.set((float) (var6.This - var4), (float) (var6.thing - var4), (float) (var6.This + var4), (float) (var6.thing + var4));
                            ColorPicker.this.of();
                            var1.drawRoundRect(var11, 4.0F, 4.0F, ColorPicker.this.I);
                        } else {
                            var10 = var6.This - var4;
                            var14 = var6.thing - var4;
                            var13.set((float) var10, (float) var14, (float) (var10 + 2 * var4), (float) (var14 + 2 * var4));
                            var1.drawRoundRect(var13, 4.0F, 4.0F, ColorPicker.this.darkness);
                        }
                    }
                }
            }
        } else if (ColorPicker.this.thiss) {
            for (var7 = 0; var7 < 3; ++var7) {
                for (var8 = 0; var8 < 8; ++var8) {
                    var12 = var8 + var7 * 8;
                    var6 = (ColorPicker.iff) ColorPicker.this.V.get(var12);
                    ColorPicker.this.darkness.setColor(ColorPicker.this.This[var12]);
                    var9 = var6.thing;
                    if ((double) ColorPicker.this.Tempest < 2.01D) {
                        if (var7 == 0) {
                            var9 -= 8;
                        }

                        if (var7 == 2) {
                            var9 += 8;
                        }
                    }

                    if (var7 == 0 && var8 == 0 && !ColorPicker.this.madness) {
                        if (ColorPicker.this.yet == var12) {
                            var1.drawBitmap(ColorPicker.this.The, (Rect) null, new Rect(var6.This - var4 - 8, var9 - var4 - 8, var6.This + var4 + 8, var9 + var4 + 8), new Paint(1));
                        } else {
                            var1.drawBitmap(ColorPicker.this.From, (Rect) null, new Rect(var6.This - var4, var9 - var4, var6.This + var4, var9 + var4), new Paint(1));
                        }
                    } else if (ColorPicker.this.yet == var12) {
                        var1.drawCircle((float) var6.This, (float) var9, (float) (var4 + 8), ColorPicker.this.darkness);
                        ColorPicker.this.of();
                        var1.drawCircle((float) var6.This, (float) var9, (float) var4, ColorPicker.this.I);
                    } else {
                        var1.drawCircle((float) var6.This, (float) var9, (float) var4, ColorPicker.this.darkness);
                    }
                }
            }
        } else {
            for (var8 = 0; var8 < 3; ++var8) {
                for (var9 = 0; var9 < 8; ++var9) {
                    var12 = var9 + var8 * 8;
                    var6 = (ColorPicker.iff) ColorPicker.this.V.get(var12);
                    ColorPicker.this.darkness.setColor(ColorPicker.this.This[var12]);
                    var13 = new RectF();
                    if (ColorPicker.this.yet == var12) {
                        var10 = var4 + 8;
                        var13.set((float) (var6.This - var10), (float) (var6.thing - var10), (float) (var6.This + var10), (float) (var6.thing + var10));
                        var1.drawRoundRect(var13, 4.0F, 4.0F, ColorPicker.this.darkness);
                        var11 = new RectF();
                        var11.set((float) (var6.This - var4), (float) (var6.thing - var4), (float) (var6.This + var4), (float) (var6.thing + var4));
                        ColorPicker.this.of();
                        var1.drawRoundRect(var11, 4.0F, 4.0F, ColorPicker.this.I);
                    } else {
                        var10 = var6.This - var4;
                        var14 = var6.thing - var4;
                        var13.set((float) var10, (float) var14, (float) (var10 + 2 * var4), (float) (var14 + 2 * var4));
                        var1.drawRoundRect(var13, 4.0F, 4.0F, ColorPicker.this.darkness);
                    }
                }
            }
        }

    }

    private void of() {
        if (ColorPicker.this.thing && ColorPicker.this.yet == ColorPicker.this.This.length - 1) {
            ColorPicker.this.I.setColor(-1);
        } else {
            ColorPicker.this.I.setColor(-16777216);
        }

    }

    public void This() {
        ColorPicker.this.This(0);
    }

    public boolean onTouchEvent(MotionEvent var1) {
        switch (var1.getAction()) {
            case 0:
            case 1:
            case 3:
                ColorPicker.this.This((int) var1.getX(), (int) var1.getY());
            case 2:
            default:
                return false;
        }
    }

    private void This(int var1, int var2) {
        int var3 = ColorPicker.this.V.size();

        for (int var5 = 0; var5 < var3; ++var5) {
            ColorPicker.iff var4 = (ColorPicker.iff) ColorPicker.this.V.get(var5);
            if (var1 > var4.This - ColorPicker.this.mine - 8 && var1 < var4.This + ColorPicker.this.mine + 8 && var2 > var4.thing - ColorPicker.this.mine - 8 && var2 < var4.thing + ColorPicker.this.mine + 8) {
                if (var5 != ColorPicker.this.yet) {
                    ColorPicker.this.yet = var5;
                    ColorPicker.this.invalidate();
                    if (null != ColorPicker.this.is && ColorPicker.this.yet < var3) {
                        ColorPicker.this.is.This(ColorPicker.this.This[ColorPicker.this.yet], ColorPicker.this.yet);
                    }
                }
                break;
            }
        }

    }

    public void This(int var1) {
        ColorPicker.this.yet = var1;
        ColorPicker.this.invalidate();
    }

    public void thing(int var1) {
        for (int var2 = 0; var2 < ColorPicker.this.This.length; ++var2) {
            if (ColorPicker.this.This[var2] == var1) {
                ColorPicker.this.This(var2);
                break;
            }
        }

    }

    public void This(ColorPicker.doo var1) {
        ColorPicker.this.is = var1;
    }

    public interface doo {
        void This(int var1, int var2);
    }

    private class iff {
        int This;
        int thing;

        iff(int var2, int var3) {
            this.This = var2;
            this.thing = var3;
        }
    }
}
