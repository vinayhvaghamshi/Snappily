package com.rd.recorder;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Bitmap.Config;
import android.graphics.PorterDuff.Mode;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.FrameLayout.LayoutParams;

import com.rd.lib.ui.RotateRelativeLayout;

public abstract class OSDBuilder {
    private final String This = "OSDBuilder";
    private Context thing;
    private int of = 83;
    private Bitmap darkness;
    private Handler I;
    private float acknowledge = 0.1F;
    private float mine = 0.9F;
    private float From = 1.0F;
    private float The = 1.0F;
    private boolean Tempest = false;
    private RectF V = new RectF(0.25F, 0.4F, 0.75F, 0.6F);
    private RectF i = new RectF(0.4F, 0.25F, 0.6F, 0.75F);
    private int Though = 1;
    private int thiss = 1;
    private int be = 1;
    private int madness = 1;
    private int yet = 1;
    private int there = 1;
    private RotateRelativeLayout is;
    private boolean method = true;
    private Runnable in;
    private charr t;
    private float Hamlet;
    private float II;
    private int ii;
    private int What;

    Context This() {
        return OSDBuilder.this.thing;
    }

    public OSDBuilder(Context var1) {
        OSDBuilder.this.in = new Runnable() {
            @SuppressLint("WrongConstant")
            public void run() {
                if (null != OSDBuilder.this.is) {
                    OSDBuilder.this.is.setVisibility(0);
                }

            }
        };
        OSDBuilder.this.Hamlet = 0.0F;
        OSDBuilder.this.II = 0.0F;
        OSDBuilder.this.ii = 0;
        OSDBuilder.this.What = 480;
        OSDBuilder.this.thing = var1;
        OSDBuilder.this.I = new Handler(Looper.getMainLooper());
    }

    /**
     * @deprecated
     */
    @Deprecated
    public void setOSDGravity(int var1) {
        OSDBuilder.this.of = var1;
        OSDBuilder.this.Tempest = false;
    }

    public void setOSDRect(RectF var1, RectF var2) {
        OSDBuilder.this.V = var1;
        OSDBuilder.this.i = var2;
        OSDBuilder.this.thing(true);
        OSDBuilder.this.Tempest = true;
        if (null != OSDBuilder.this.t) {
            OSDBuilder.this.This(OSDBuilder.this.t.acknowledge, OSDBuilder.this.t.II());
        }

    }

    private void thing(boolean var1) {
        RectF var2 = null;
        if (var1) {
            var2 = OSDBuilder.this.V;
        } else {
            var2 = OSDBuilder.this.i;
        }

        if (null != var2) {
            OSDBuilder.this.acknowledge = Math.max(0.0F, Math.min(1.0F, var2.left));
            OSDBuilder.this.mine = Math.max(0.0F, Math.min(1.0F, var2.top));
            OSDBuilder.this.From = Math.max(0.0F, Math.min(1.0F, var2.right));
            OSDBuilder.this.The = Math.max(0.0F, Math.min(1.0F, var2.bottom));
        } else {
            OSDBuilder.this.acknowledge = 0.5F;
            OSDBuilder.this.mine = 0.5F;
            OSDBuilder.this.From = 1.0F;
            OSDBuilder.this.The = 1.0F;
        }

    }

    protected abstract View getOSDView(Context var1);

    protected abstract void onRefreshOSDView(View var1);

    protected abstract void cleanUp();

    void This(Runnable var1) {
        OSDBuilder.this.thing(var1);
        OSDBuilder.this.I.post(var1);
    }

    private void thing(Runnable var1) {
        OSDBuilder.this.I.removeCallbacks(var1);
        if (null != OSDBuilder.this.is) {
            OSDBuilder.this.is.removeCallbacks(OSDBuilder.this.in);
        }

    }

    boolean This(View var1, Runnable var2, long var3) {
        if (var1 != null) {
            OSDBuilder.this.I.removeCallbacks(var2);
            return OSDBuilder.this.I.postDelayed(var2, var3);
        } else {
            return false;
        }
    }

    void This(View var1, FrameLayout var2, Runnable var3) {
        OSDBuilder.this.I.removeCallbacks(var3);
        if (null != OSDBuilder.this.is) {
            OSDBuilder.this.is.removeCallbacks(OSDBuilder.this.in);
        }

        OSDBuilder.this.This(var1, var2);
        if (null != OSDBuilder.this.darkness) {
            if (!OSDBuilder.this.darkness.isRecycled()) {
                OSDBuilder.this.darkness.recycle();
            }

            OSDBuilder.this.darkness = null;
        }

    }

    void This(boolean var1) {
        OSDBuilder.this.method = var1;
    }

    @SuppressLint("WrongConstant")
    void This(int var1, View var2) {
        if (null != OSDBuilder.this.is) {
            OSDBuilder.this.is.removeCallbacks(OSDBuilder.this.in);
            OSDBuilder.this.is.setVisibility(8);
            OSDBuilder.this.is.setOrientation(var1);
            if (null != OSDBuilder.this.is) {
                if (0 != var1 && var1 != 180) {
                    OSDBuilder.this.thing(false);
                } else {
                    OSDBuilder.this.thing(true);
                }

                FrameLayout var3;
                boolean var6;
                boolean var7;
                int var11;
                int var12;
                int var13;
                int var14;
                if (0 != var1 && var1 != 180) {
                    var3 = (FrameLayout) var2.getParent().getParent();
                    var11 = var3.getWidth();
                    var12 = var3.getHeight();
                    OSDBuilder.this.there = var11;
                    OSDBuilder.this.yet = var12;
                    OSDBuilder.this.Though = Math.abs(var3.getLeft());
                    OSDBuilder.this.thiss = Math.abs(var3.getTop());
                    var6 = true;
                    var7 = true;
                    boolean var15 = true;
                    boolean var9 = true;
                    int var16;
                    int var17;
                    if (OSDBuilder.this.method) {
                        OSDBuilder.this.madness = OSDBuilder.this.there;
                        OSDBuilder.this.be = OSDBuilder.this.yet;
                        if (var1 == 90) {
                            var13 = (int) ((float) OSDBuilder.this.madness * OSDBuilder.this.mine);
                            var14 = (int) ((float) OSDBuilder.this.be * (1.0F - OSDBuilder.this.From));
                            var16 = (int) ((float) OSDBuilder.this.madness * OSDBuilder.this.The);
                            var17 = (int) ((float) OSDBuilder.this.be * (1.0F - OSDBuilder.this.acknowledge));
                        } else {
                            var13 = (int) ((float) OSDBuilder.this.madness * (1.0F - OSDBuilder.this.The));
                            var14 = (int) ((float) OSDBuilder.this.be * OSDBuilder.this.acknowledge);
                            var16 = (int) ((float) OSDBuilder.this.madness * (1.0F - OSDBuilder.this.mine));
                            var17 = (int) ((float) OSDBuilder.this.be * OSDBuilder.this.From);
                        }
                    } else {
                        OSDBuilder.this.madness = OSDBuilder.this.there;
                        OSDBuilder.this.be = OSDBuilder.this.yet;
                        if (var1 == 90) {
                            var13 = (int) ((float) OSDBuilder.this.madness * OSDBuilder.this.mine);
                            var14 = (int) ((float) OSDBuilder.this.be * (1.0F - OSDBuilder.this.From));
                            var16 = (int) ((float) OSDBuilder.this.madness * OSDBuilder.this.The);
                            var17 = (int) ((float) OSDBuilder.this.be * (1.0F - OSDBuilder.this.acknowledge));
                        } else {
                            var13 = (int) ((float) OSDBuilder.this.madness * (1.0F - OSDBuilder.this.The));
                            var14 = (int) ((float) OSDBuilder.this.be * OSDBuilder.this.acknowledge);
                            var16 = (int) ((float) OSDBuilder.this.madness * (1.0F - OSDBuilder.this.mine));
                            var17 = (int) ((float) OSDBuilder.this.be * OSDBuilder.this.From);
                        }
                    }

                    LayoutParams var10;
                    if (!OSDBuilder.this.Tempest) {
                        var10 = new LayoutParams(-2, -2);
                        var10.gravity = OSDBuilder.this.of;
                    } else {
                        var10 = new LayoutParams(var16 - var13, var17 - var14);
                    }

                    var10.leftMargin = OSDBuilder.this.Tempest ? var13 : OSDBuilder.this.Though;
                    var10.rightMargin = OSDBuilder.this.Though;
                    var10.topMargin = OSDBuilder.this.Tempest ? var14 : OSDBuilder.this.thiss;
                    var10.bottomMargin = OSDBuilder.this.thiss;
                    if (OSDBuilder.this.Tempest) {
                        OSDBuilder.this.Hamlet = OSDBuilder.this.acknowledge;
                        OSDBuilder.this.II = OSDBuilder.this.mine;
                    }

                    OSDBuilder.this.is.setLayoutParams(var10);
                    if (OSDBuilder.this.is.getVisibility() != 0) {
                        OSDBuilder.this.is.setVisibility(0);
                    }
                } else {
                    var3 = (FrameLayout) var2.getParent().getParent();
                    OSDBuilder.this.Though = Math.abs(var3.getLeft());
                    OSDBuilder.this.thiss = Math.abs(var3.getTop());
                    OSDBuilder.this.yet = var3.getWidth();
                    OSDBuilder.this.there = var3.getHeight();
                    OSDBuilder.this.be = OSDBuilder.this.yet;
                    OSDBuilder.this.madness = OSDBuilder.this.there;
                    boolean var4 = true;
                    boolean var5 = true;
                    var6 = true;
                    var7 = true;
                    if (var1 == 180) {
                        var11 = (int) ((float) OSDBuilder.this.be * (1.0F - OSDBuilder.this.From));
                        var12 = (int) ((float) OSDBuilder.this.madness * (1.0F - OSDBuilder.this.The));
                        var13 = (int) ((float) OSDBuilder.this.be * (1.0F - OSDBuilder.this.acknowledge));
                        var14 = (int) ((float) OSDBuilder.this.madness * (1.0F - OSDBuilder.this.mine));
                    } else {
                        var11 = (int) ((float) OSDBuilder.this.be * OSDBuilder.this.acknowledge);
                        var12 = (int) ((float) OSDBuilder.this.madness * OSDBuilder.this.mine);
                        var13 = (int) ((float) OSDBuilder.this.be * OSDBuilder.this.From);
                        var14 = (int) ((float) OSDBuilder.this.madness * OSDBuilder.this.The);
                    }

                    LayoutParams var8;
                    if (!OSDBuilder.this.Tempest) {
                        var8 = new LayoutParams(-2, -2);
                        var8.gravity = OSDBuilder.this.of;
                        OSDBuilder.this.thing(var2);
                    } else {
                        var8 = new LayoutParams(var13 - var11, var14 - var12);
                    }

                    var8.leftMargin = OSDBuilder.this.Tempest ? var11 : OSDBuilder.this.Though;
                    var8.rightMargin = OSDBuilder.this.Though;
                    var8.topMargin = OSDBuilder.this.Tempest ? var12 : OSDBuilder.this.thiss;
                    var8.bottomMargin = OSDBuilder.this.thiss;
                    if (OSDBuilder.this.Tempest) {
                        OSDBuilder.this.Hamlet = (float) var8.leftMargin / ((float) OSDBuilder.this.yet + 0.0F);
                        OSDBuilder.this.II = (float) var8.topMargin / ((float) OSDBuilder.this.there + 0.0F);
                    }

                    OSDBuilder.this.is.setLayoutParams(var8);
                    if (OSDBuilder.this.is.getVisibility() != 0) {
                        OSDBuilder.this.is.setVisibility(0);
                    }
                }

                OSDBuilder.this.of(var2);
            }

            OSDBuilder.this.is.postDelayed(OSDBuilder.this.in, 150L);
        }

    }

    @SuppressLint("WrongConstant")
    View This(charr var1, boolean var2, int var3) {
        OSDBuilder.this.t = var1;
        charr var4 = OSDBuilder.this.t;
        if (null != OSDBuilder.this.is) {
            OSDBuilder.this.is.removeCallbacks(OSDBuilder.this.in);
        }

        View var5 = OSDBuilder.this.getOSDView(OSDBuilder.this.This());
        if (null == var5) {
            return null;
        } else {
            OSDBuilder.this.thing(var2);
            OSDBuilder.this.is = new RotateRelativeLayout(var4.getContext());
            OSDBuilder.this.Though = Math.abs(var4.getLeft());
            OSDBuilder.this.thiss = Math.abs(var4.getTop());
            OSDBuilder.this.yet = var4.getWidth();
            OSDBuilder.this.there = var4.getHeight();
            OSDBuilder.this.be = OSDBuilder.this.yet;
            OSDBuilder.this.madness = OSDBuilder.this.there;
            if (OSDBuilder.this.Tempest) {
                OSDBuilder.this.is.addView(var5, new android.widget.RelativeLayout.LayoutParams(-1, -1));
            } else {
                OSDBuilder.this.is.addView(var5, new android.widget.RelativeLayout.LayoutParams(-2, -2));
            }

            if (var3 != 0 && var3 != 180) {
                OSDBuilder.this.is.setVisibility(4);
                var4.addView(OSDBuilder.this.is);
                OSDBuilder.this.This(var3, var5);
            } else {
                int var6 = (int) ((float) OSDBuilder.this.be * OSDBuilder.this.acknowledge);
                int var7 = (int) ((float) OSDBuilder.this.madness * OSDBuilder.this.mine);
                int var8 = (int) ((float) OSDBuilder.this.be * OSDBuilder.this.From);
                int var9 = (int) ((float) OSDBuilder.this.madness * OSDBuilder.this.The);
                LayoutParams var10 = null;
                if (!OSDBuilder.this.Tempest) {
                    var10 = new LayoutParams(-2, -2);
                    var10.gravity = OSDBuilder.this.of;
                    OSDBuilder.this.thing(var5);
                } else {
                    var10 = new LayoutParams(var8 - var6, var9 - var7);
                }

                if (var2) {
                    var10.leftMargin = OSDBuilder.this.Tempest ? var6 : OSDBuilder.this.Though;
                    var10.rightMargin = OSDBuilder.this.Though;
                    var10.topMargin = OSDBuilder.this.Tempest ? var7 : OSDBuilder.this.thiss;
                    var10.bottomMargin = OSDBuilder.this.thiss;
                } else {
                    var10.leftMargin = OSDBuilder.this.Tempest ? var6 : OSDBuilder.this.Though;
                    var10.rightMargin = OSDBuilder.this.Though;
                    var10.topMargin = OSDBuilder.this.Tempest ? var7 : OSDBuilder.this.thiss;
                    var10.bottomMargin = OSDBuilder.this.thiss;
                }

                if (OSDBuilder.this.Tempest) {
                    OSDBuilder.this.Hamlet = (float) var10.leftMargin / ((float) OSDBuilder.this.yet + 0.0F);
                    OSDBuilder.this.II = (float) var10.topMargin / ((float) OSDBuilder.this.there + 0.0F);
                    OSDBuilder.this.Hamlet = OSDBuilder.this.acknowledge;
                    OSDBuilder.this.II = OSDBuilder.this.mine;
                }

                var4.addView(OSDBuilder.this.is, var10);
            }

            return var5;
        }
    }

    @SuppressLint("WrongConstant")
    public void onOriChange(View var1) {
        if (null != var1) {
            var1.setVisibility(4);
        }

    }

    private void thing(final View var1) {
        var1.postDelayed(new Runnable() {
            public void run() {
                OSDBuilder.this.acknowledge = (float) (((double) (var1.getLeft() - OSDBuilder.this.Though) + 0.0D) / (double) OSDBuilder.this.be);
                OSDBuilder.this.mine = (float) (((double) (var1.getTop() - OSDBuilder.this.thiss) + 0.0D) / (double) OSDBuilder.this.madness);
                OSDBuilder.this.From = (float) (((double) (var1.getRight() - OSDBuilder.this.Though) + 0.0D) / (double) OSDBuilder.this.be);
                OSDBuilder.this.The = (float) (((double) (var1.getBottom() - OSDBuilder.this.thiss) + 0.0D) / (double) OSDBuilder.this.madness);
            }
        }, 500L);
    }

    void This(View var1, boolean var2) {
        if (null != OSDBuilder.this.is) {
            OSDBuilder.this.is.removeCallbacks(OSDBuilder.this.in);
        }

        if (null != var1 && null != OSDBuilder.this.t) {
            OSDBuilder.this.This(OSDBuilder.this.t.From, var1);
        }

    }

    private void of(View var1) {
        if (null != var1 && var1.getVisibility() != OSDBuilder.this.ii) {
            var1.setVisibility(OSDBuilder.this.ii);
        }

    }

    public void setOSDVisible(int var1) {
        OSDBuilder.this.ii = var1;
        if (null != OSDBuilder.this.t && null != OSDBuilder.this.t.acknowledge && OSDBuilder.this.t.acknowledge.getVisibility() != OSDBuilder.this.ii) {
            OSDBuilder.this.t.acknowledge.setVisibility(OSDBuilder.this.ii);
        }

    }

    @SuppressLint("WrongConstant")
    void This(View var1, FrameLayout var2) {
        if (null != var1) {
            try {
                if (var2.getVisibility() == 0 && null != OSDBuilder.this.is && OSDBuilder.this.is.getVisibility() == 0) {
                    var2.removeView(OSDBuilder.this.is);
                }
            } catch (Exception var4) {
                var4.printStackTrace();
            }
        }

    }

    void This(View var1) {
        OSDBuilder.this.onRefreshOSDView(var1);
    }

    Bitmap This(View var1, int var2, int var3, int var4, int var5, boolean var6, int var7, int var8, RectF var9) {
        int var10 = var1.getWidth();
        int var11 = var1.getHeight();
        if (var10 > 0 && var11 > 0) {
            boolean var12 = false;
            boolean var13 = false;
            int var14 = 320;
            int var28;
            int var29;
            if (OSDBuilder.this.method) {
                if (OSDBuilder.this.Tempest) {
                    if (var6) {
                        var28 = var8 * var10 / OSDBuilder.this.yet;
                        var29 = var7 * var11 / OSDBuilder.this.there;
                    } else {
                        var28 = var7 * var10 / OSDBuilder.this.yet;
                        var29 = var8 * var11 / OSDBuilder.this.there;
                    }
                } else {
                    var14 = OSDBuilder.this.This(var2, var3);
                    var28 = OSDBuilder.this.thing(var10, var14);
                    var29 = OSDBuilder.this.thing(var11, var14);
                }
            } else if (var6) {
                var28 = var5 * var10 / OSDBuilder.this.yet;
                var29 = var4 * var11 / OSDBuilder.this.there;
            } else {
                var28 = var4 * var10 / OSDBuilder.this.yet;
                var29 = var5 * var11 / OSDBuilder.this.there;
            }

            int var15 = var28;
            int var16 = var29;
            if (var28 > 480 || var29 > 480) {
                float var17 = (float) var28 / ((float) var29 + 0.0F);
                if (var28 > var29) {
                    var15 = 480;
                    var16 = (int) (480.0F / var17);
                } else {
                    var15 = (int) (480.0F * var17);
                    var16 = 480;
                }
            }

            if (null == OSDBuilder.this.darkness) {
                OSDBuilder.this.darkness = Bitmap.createBitmap(var15, var16, Config.ARGB_8888);
            } else if (var15 != OSDBuilder.this.darkness.getWidth() || var16 != OSDBuilder.this.darkness.getHeight()) {
                OSDBuilder.this.darkness.recycle();
                OSDBuilder.this.darkness = Bitmap.createBitmap(var15, var16, Config.ARGB_8888);
            }

            Canvas var30 = new Canvas(OSDBuilder.this.darkness);
            var30.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
            float var18 = var6 ? (float) var8 + 0.0F : (float) var7 + 0.0F;
            float var19 = var6 ? (float) var7 + 0.0F : (float) var8 + 0.0F;
            int var20;
            int var21;
            float var22;
            float var23;
            float var24;
            float var34;
            if (OSDBuilder.this.method) {
                if (OSDBuilder.this.Tempest) {
                    if (var6) {
                        var20 = (int) ((float) var8 * OSDBuilder.this.Hamlet);
                        var21 = (int) ((float) var7 * OSDBuilder.this.II);
                    } else {
                        var20 = (int) ((float) var7 * OSDBuilder.this.Hamlet);
                        var21 = (int) ((float) var8 * OSDBuilder.this.II);
                    }

                    var22 = (float) var15 / ((float) var10 + 0.0F);
                    var23 = (float) var16 / ((float) var11 + 0.0F);
                    var24 = (float) var2 / ((float) var3 + 0.0F);
                    int var25 = 0;
                    if (var7 == var8) {
                        var19 = (float) var7 * var24;
                        var25 = (int) ((var19 - (float) var7) / 2.0F);
                    }

                    float var26;
                    float var27;
                    if (var6) {
                        var26 = (float) var20 / (var18 + 0.0F);
                        var27 = (float) (var21 + var25) / (var19 + 0.0F);
                        var9.set(var26, var27, var26 + (float) var28 / (var18 + 0.0F), var27 + (float) var29 / (var19 + 0.0F));
                    } else {
                        var26 = (float) var20 / (var18 + 0.0F);
                        var27 = (float) (var21 + var25) / (var19 + 0.0F);
                        var9.set(var26, var27, var26 + (float) var28 / (var18 + 0.0F), var27 + (float) var29 / (var19 + 0.0F));
                    }

                    var30.scale(var22, var23);
                } else {
                    Rect var33 = new Rect(0, 0, var2, var3);
                    OSDBuilder.this.This(var33, var15, var16, var1);
                    var23 = (float) var14 / (float) OSDBuilder.this.darkness.getDensity();
                    var30.scale(var23, var23);
                    var24 = (float) var33.left / (var18 + 0.0F);
                    var34 = (float) var33.top / (var19 + 0.0F);
                    var9.set(var24, var34, var24 + (float) var28 / (var18 + 0.0F), var34 + (float) var29 / (var19 + 0.0F));
                }
            } else {
                boolean var31 = true;
                boolean var32 = true;
                if (var6) {
                    var20 = (int) ((float) var5 * OSDBuilder.this.Hamlet);
                    var21 = (int) ((float) var4 * OSDBuilder.this.II);
                } else {
                    var20 = (int) ((float) var4 * OSDBuilder.this.Hamlet);
                    var21 = (int) ((float) var5 * OSDBuilder.this.II);
                }

                var22 = (float) var20 / (var18 + 0.0F);
                var23 = (float) var21 / (var19 + 0.0F);
                var9.set(var22, var23, var22 + (float) var28 / (var18 + 0.0F), var23 + (float) var29 / (var19 + 0.0F));
                var24 = (float) ((double) var15 / ((double) var10 + 0.0D));
                var34 = (float) ((double) var16 / ((double) var11 + 0.0D));
                var30.scale(var24, var34);
            }

            var30.drawColor(-16777216, Mode.CLEAR);
            var1.draw(var30);
            var30.save();
            return OSDBuilder.this.darkness;
        } else {
            return null;
        }
    }

    private void This(Rect var1, int var2, int var3, View var4) {
        int var5 = var1.height();
        int var6 = var1.width();
        int var7;
        int var8;
        if (!OSDBuilder.this.Tempest) {
            var7 = 0;
            var8 = 0;
            if ((OSDBuilder.this.of & 1) == 1) {
                var7 = (var5 - var2) / 2;
                var7 += 2 - var7 % 2;
            }

            if ((OSDBuilder.this.of & 3) == 3) {
                var7 = 0;
            }

            if ((OSDBuilder.this.of & 5) == 5) {
                var7 = var5 - var2 - 4;
                var7 -= 2 - var7 % 2;
            }

            if ((OSDBuilder.this.of & 16) == 16) {
                var8 = (var6 - var3) / 2;
                var8 += 2 - var8 % 2;
            }

            if ((OSDBuilder.this.of & 48) == 48) {
                var8 = 0;
            }

            if ((OSDBuilder.this.of & 80) == 80) {
                var8 = var6 - var3 - 4;
                var8 -= 2 - var8 % 2;
            }

            var1.offsetTo(var7, var8);
        } else {
            var7 = (int) ((float) var5 * OSDBuilder.this.acknowledge);
            var8 = (int) ((float) var6 * OSDBuilder.this.mine);
            var1.set(var7, var8, var7 + var2, var8 + var3);
        }

    }

    private int This(int var1, int var2) {
        if ((var1 != 1920 || var2 != 1080) && (var1 != 1080 || var2 != 1920)) {
            if ((var1 != 1280 || var2 != 720) && (var1 != 720 || var2 != 1280)) {
                return var1 == 640 && var2 == 480 || var1 == 480 && var2 == 640 ? 240 : OSDBuilder.this.thing.getResources().getDisplayMetrics().densityDpi;
            } else {
                return 320;
            }
        } else {
            return 480;
        }
    }

    private int thing(int var1, int var2) {
        int var3 = OSDBuilder.this.thing.getResources().getDisplayMetrics().densityDpi;
        if (var3 != 0 && var2 != 0 && var3 != var2) {
            int var4 = (var1 * var2 + (var3 >> 1)) / var3;
            var4 += 4 - var4 % 4;
            return var4;
        } else {
            return var1;
        }
    }
}
