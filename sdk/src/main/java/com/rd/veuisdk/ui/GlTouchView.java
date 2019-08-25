package com.rd.veuisdk.ui;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Message;
import androidx.core.view.MotionEventCompat;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;

import com.rd.lib.utils.CoreUtils;
import com.rd.recorder.ICameraZoomHandler;
import com.rd.recorder.api.RecorderCore;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.dimen;

public class GlTouchView extends FrameLayout {
    private FocuView thing;
    private Paint of = new Paint();
    private Rect darkness = new Rect();
    private boolean I = false;
    private double acknowledge = 0.01D;
    private ValueAnimator mine;
    private final int From = 564;
    private final int The = 565;
    private boolean Tempest = false;
    private float V = 0.0F;
    private int i = 0;
    private int Though = 0;
    private boolean thiss = false;
    private int be;
    private boolean madness = false;
    private boolean yet = false;
    private boolean there = false;
    private int is = 0;
    private Handler method;
    private GestureDetector in;
    protected GlTouchView.doo This;
    private ICameraZoomHandler t;

    @SuppressLint("HandlerLeak")
    public GlTouchView(Context var1, AttributeSet var2) {
        super(var1, var2);
        GlTouchView.this.method = new Handler() {
            public void handleMessage(Message var1) {
                super.handleMessage(var1);
                int var2;
                int var3;
                int var4;
                double var5;
                double var7;
                switch (var1.what) {
                    case 564:
                        var2 = var1.arg2;
                        var3 = var1.arg1;
                        if (var3 < var2) {
                            if (var2 >= GlTouchView.this.getRight()) {
                                GlTouchView.this.Tempest = false;
                                if (null != GlTouchView.this.This) {
                                    GlTouchView.this.This.thing(true, 1.0D);
                                    GlTouchView.this.This.of();
                                }
                            } else {
                                var4 = GlTouchView.this.getLeft();
                                var5 = (double) (((float) (var2 - var4) + 0.0F) / (float) GlTouchView.this.getWidth());
                                if (GlTouchView.this.acknowledge != var5) {
                                    GlTouchView.this.acknowledge = var5;
                                    GlTouchView.this.darkness.set(var4, GlTouchView.this.getTop(), var2, GlTouchView.this.getBottom());
                                    if (null != GlTouchView.this.This) {
                                        GlTouchView.this.This.thing(true, GlTouchView.this.acknowledge);
                                    }
                                }
                            }

                            GlTouchView.this.invalidate();
                        } else if (var3 != var2) {
                            if (var2 <= GlTouchView.this.getLeft()) {
                                GlTouchView.this.Tempest = false;
                                if (null != GlTouchView.this.This) {
                                    GlTouchView.this.This.thing(false, 0.0D);
                                    GlTouchView.this.This.of();
                                }
                            } else {
                                var7 = (double) (((float) var2 + 0.0F) / (float) GlTouchView.this.getWidth());
                                if (GlTouchView.this.acknowledge != var7) {
                                    GlTouchView.this.acknowledge = var7;
                                    GlTouchView.this.darkness.set(var2, GlTouchView.this.getTop(), GlTouchView.this.getRight(), GlTouchView.this.getBottom());
                                    if (null != GlTouchView.this.This) {
                                        GlTouchView.this.This.thing(false, GlTouchView.this.acknowledge);
                                    }
                                }
                            }

                            GlTouchView.this.invalidate();
                        }
                        break;
                    case 565:
                        var2 = var1.arg2;
                        var3 = var1.arg1;
                        if (var3 < var2) {
                            if (var2 >= GlTouchView.this.getRight()) {
                                GlTouchView.this.Tempest = false;
                                if (null != GlTouchView.this.This) {
                                    GlTouchView.this.This.of(true, 1.0D);
                                    GlTouchView.this.This.darkness();
                                }
                            } else {
                                GlTouchView.this.darkness.set(var2, GlTouchView.this.getTop(), GlTouchView.this.getRight(), GlTouchView.this.getBottom());
                                var4 = GlTouchView.this.getLeft();
                                var5 = (double) (((float) (var2 - var4) + 0.0F) / (float) GlTouchView.this.getWidth());
                                if (GlTouchView.this.acknowledge != var5) {
                                    GlTouchView.this.acknowledge = var5;
                                    if (null != GlTouchView.this.This) {
                                        GlTouchView.this.This.of(true, GlTouchView.this.acknowledge);
                                    }
                                }
                            }

                            GlTouchView.this.invalidate();
                        } else {
                            if (var2 <= GlTouchView.this.getLeft()) {
                                GlTouchView.this.Tempest = false;
                                if (null != GlTouchView.this.This) {
                                    GlTouchView.this.This.of(false, 0.0D);
                                    GlTouchView.this.This.darkness();
                                }
                            } else {
                                GlTouchView.this.darkness.set(GlTouchView.this.getLeft(), GlTouchView.this.getTop(), var2, GlTouchView.this.getBottom());
                                var7 = (double) (((float) var2 + 0.0F) / (float) GlTouchView.this.getWidth());
                                if (GlTouchView.this.acknowledge != var7) {
                                    GlTouchView.this.acknowledge = var7;
                                    if (null != GlTouchView.this.This) {
                                        GlTouchView.this.This.of(false, GlTouchView.this.acknowledge);
                                    }
                                }
                            }

                            GlTouchView.this.invalidate();
                        }
                }

            }
        };
        GlTouchView.this.of.setAntiAlias(true);
        GlTouchView.this.of.setColor(GlTouchView.this.getResources().getColor(color.transparent_black));
        GlTouchView.this.thing = new FocuView(var1, (AttributeSet) null);
        GlTouchView.this.in = new GestureDetector(var1, new GlTouchView.iff());
    }

    public boolean onTouchEvent(MotionEvent var1) {
        if (null != GlTouchView.this.in) {
            GlTouchView.this.in.onTouchEvent(var1);
        }

        int var2 = var1.getAction();
        if (var2 == 0) {
            GlTouchView.this.is = 0;
            if (GlTouchView.this.madness) {
                GlTouchView.this.I = false;
                GlTouchView.this.V = var1.getX();
                GlTouchView.this.Tempest = false;
                if (null != GlTouchView.this.mine) {
                    GlTouchView.this.mine.end();
                    GlTouchView.this.mine = null;
                }

                GlTouchView.this.method.removeMessages(564);
            }
        }

        ++GlTouchView.this.is;
        if (GlTouchView.this.is == 9) {
            int var3 = MotionEventCompat.getPointerCount(var1);
            GlTouchView.this.there = var3 > 1;
        }

        if (GlTouchView.this.is < 9) {
            return true;
        } else {
            if (GlTouchView.this.there) {
                if (null != GlTouchView.this.t) {
                    GlTouchView.this.t.onTouch(var1);
                }
            } else if (GlTouchView.this.madness) {
                float var7;
                if (var2 == 2) {
                    var7 = var1.getX();
                    if (var7 - GlTouchView.this.V > 10.0F) {
                        if (!GlTouchView.this.thiss) {
                            GlTouchView.this.Tempest = false;
                            GlTouchView.this.thiss = true;
                        }

                        int var4 = GlTouchView.this.getLeft();
                        GlTouchView.this.be = (int) (var7 - GlTouchView.this.V);
                        double var5 = (double) (((float) GlTouchView.this.be + 0.0F) / (float) GlTouchView.this.getWidth());
                        if (GlTouchView.this.acknowledge != var5) {
                            GlTouchView.this.acknowledge = var5;
                            GlTouchView.this.Though = GlTouchView.this.be;
                            GlTouchView.this.darkness.set(var4, GlTouchView.this.getTop(), var4 + GlTouchView.this.be, GlTouchView.this.getBottom());
                            GlTouchView.this.i = GlTouchView.this.getRight();
                            if (!GlTouchView.this.Tempest) {
                                GlTouchView.this.Tempest = true;
                                if (null != GlTouchView.this.This) {
                                    GlTouchView.this.This.This(GlTouchView.this.thiss, GlTouchView.this.acknowledge);
                                }
                            } else if (null != GlTouchView.this.This) {
                                GlTouchView.this.This.thing(GlTouchView.this.thiss, GlTouchView.this.acknowledge);
                            }

                            GlTouchView.this.invalidate();
                        }
                    } else if (GlTouchView.this.V - var7 > 10.0F) {
                        if (GlTouchView.this.thiss) {
                            GlTouchView.this.Tempest = false;
                            GlTouchView.this.thiss = false;
                        }

                        GlTouchView.this.i = GlTouchView.this.getLeft();
                        GlTouchView.this.be = (int) (GlTouchView.this.V - var7);
                        double var8 = 1.0D - ((double) GlTouchView.this.be + 0.0D) / (double) GlTouchView.this.getWidth();
                        if (GlTouchView.this.acknowledge != var8) {
                            GlTouchView.this.acknowledge = var8;
                            GlTouchView.this.Though = GlTouchView.this.getWidth() - GlTouchView.this.be;
                            GlTouchView.this.darkness.set(GlTouchView.this.Though, GlTouchView.this.getTop(), GlTouchView.this.getRight(), GlTouchView.this.getBottom());
                            if (!GlTouchView.this.Tempest) {
                                GlTouchView.this.Tempest = true;
                                if (null != GlTouchView.this.This) {
                                    GlTouchView.this.This.This(GlTouchView.this.thiss, GlTouchView.this.acknowledge);
                                }
                            } else if (null != GlTouchView.this.This) {
                                GlTouchView.this.This.thing(GlTouchView.this.thiss, GlTouchView.this.acknowledge);
                            }

                            GlTouchView.this.invalidate();
                        }
                    }
                } else if (var2 == 3 || var2 == 1) {
                    var7 = Math.abs(var1.getX() - GlTouchView.this.V);
                    if (GlTouchView.this.I && var7 >= (float) (GlTouchView.this.getWidth() / 5) || !GlTouchView.this.I && var7 > (float) (GlTouchView.this.getWidth() / 2)) {
                        if (GlTouchView.this.Tempest) {
                            GlTouchView.this.This(GlTouchView.this.Though, GlTouchView.this.i, true);
                        }
                    } else if (GlTouchView.this.Tempest) {
                        if (GlTouchView.this.thiss) {
                            GlTouchView.this.i = 0;
                        } else {
                            GlTouchView.this.i = GlTouchView.this.getRight();
                        }

                        GlTouchView.this.This(GlTouchView.this.Though, GlTouchView.this.i, false);
                    }

                    GlTouchView.this.thing.This();
                }
            }

            if (var2 == 1 || var2 == 3) {
                GlTouchView.this.there = false;
            }

            return true;
        }
    }

    private void This(final int var1, final int var2, final boolean var3) {
        GlTouchView.this.mine = ValueAnimator.ofInt(new int[]{var1, var2});
        GlTouchView.this.mine.addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator var1x) {
                int var2x = (Integer) var1x.getAnimatedValue();
                if (var3) {
                    GlTouchView.this.method.removeMessages(564);
                    GlTouchView.this.method.obtainMessage(564, var1, var2x).sendToTarget();
                } else {
                    GlTouchView.this.method.removeMessages(565);
                    if (var1 < var2) {
                        GlTouchView.this.method.obtainMessage(565, var1, var2x + 1).sendToTarget();
                    } else {
                        GlTouchView.this.method.obtainMessage(565, var1, var2x - 1).sendToTarget();
                    }
                }

            }
        });
        GlTouchView.this.mine.setInterpolator(new LinearInterpolator());
        GlTouchView.this.mine.setDuration(200L);
        GlTouchView.this.mine.start();
    }

    public void This(GlTouchView.doo var1) {
        GlTouchView.this.This = var1;
    }

    public void This(ICameraZoomHandler var1) {
        GlTouchView.this.t = var1;
    }

    public interface doo {
        void thing();

        void This();

        void This(MotionEvent var1);

        void thing(MotionEvent var1);

        void This(boolean var1, double var2);

        void thing(boolean var1, double var2);

        void of();

        void of(boolean var1, double var2);

        void darkness();
    }

    private class iff extends SimpleOnGestureListener {
        private iff() {
        }

        public void onLongPress(MotionEvent var1) {
            super.onLongPress(var1);
        }

        public boolean onFling(MotionEvent var1, MotionEvent var2, float var3, float var4) {
            GlTouchView.this.I = true;
            if (GlTouchView.this.is < 9) {
                if (GlTouchView.this.madness) {
                    if (var1.getX() < var2.getX()) {
                        GlTouchView.this.This(0, GlTouchView.this.getRight(), true);
                    } else {
                        GlTouchView.this.This(GlTouchView.this.getRight(), 0, true);
                    }
                } else if (var1.getX() < var2.getX()) {
                    GlTouchView.this.This.This();
                } else {
                    GlTouchView.this.This.thing();
                }
            }

            return super.onFling(var1, var2, var3, var4);
        }

        public boolean onSingleTapUp(MotionEvent var1) {
            if (GlTouchView.this.This != null) {
                GlTouchView.this.This.This(var1);
            }

            if (!RecorderCore.isFaceFront()) {
                int var2 = (int) var1.getX();
                int var3 = (int) var1.getY();
                int var4 = GlTouchView.this.getHeight();
                int var5 = GlTouchView.this.getResources().getDimensionPixelSize(dimen.text_size_20);
                int var6 = GlTouchView.this.getWidth();
                int var7 = CoreUtils.dpToPixel(70.0F);
                if (var2 < var6 - var7 && var3 > CoreUtils.dpToPixel(55.0F) && var3 < var4 - var5) {
                    GlTouchView.this.thing.This(var2, var3);
                }
            }

            return super.onSingleTapUp(var1);
        }

        public boolean onDoubleTap(MotionEvent var1) {
            GlTouchView.this.thing.This();
            return true;
        }

        public boolean onDoubleTapEvent(MotionEvent var1) {
            GlTouchView.this.thing.This();
            if (GlTouchView.this.This != null) {
                GlTouchView.this.This.thing(var1);
            }

            return super.onDoubleTapEvent(var1);
        }
    }
}
