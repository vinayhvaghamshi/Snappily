package com.rd.dooo;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.os.Build.VERSION;
import android.util.Log;

import com.rd.dooo.forrr.forrr.iff;
import com.rd.dooo.inttt.finall;
import com.rd.dooo.newww.neww;
import com.rd.vecore.graphics.Canvas;
import com.rd.vecore.graphics.Matrix;
import com.rd.vecore.utils.dooo.elsee;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class intt {
    private static String This = int.class.getSimpleName();
    private final Matrix thing = new Matrix();
    private forr of;
    private final com.rd.dooo.newww.forr darkness = new com.rd.dooo.newww.forr();
    private float I = 1.0F;
    private final Set<Object> acknowledge = new HashSet<>();
    private final ArrayList<intt.doo> mine = new ArrayList<>();
    private com.rd.dooo.ifff.doo From;
    private String The;
    private com.rd.dooo.doo Tempest;
    private boolean V;
    private iff i;
    private int Though = 255;
    private boolean thiss;
    private Context be;
    private tryy madness;

    public void This() {
        if (null != intt.this.madness) {
            intt.this.madness.This();
        }

    }

    public intt(Context var1) {
        intt.this.be = var1;
        This = "LottieDrawable";
        intt.this.madness = new tryy();
        intt.this.darkness.addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator var1) {
                if (intt.this.i != null) {
                    float var2 = intt.this.darkness.darkness();
                    float var3 = var2 * (float) var1.getDuration();
                    intt.this.This(var3);
                    intt.this.i.This(var2);
                }

            }
        });
        intt.this.This(true);
    }

    public void This(float var1) {
        iff.I();
        intt.this.madness.This(var1);
    }

    public void This(List<elsee> var1, List<elsee> var2) {
        intt.this.madness.This(var1, var2);
    }

    public boolean thing() {
        return intt.this.V;
    }

    public void This(boolean var1) {
        if (VERSION.SDK_INT < 19) {
            Log.w(This, "Merge paths are not supported pre-Kit Kat.");
        } else {
            intt.this.V = var1;
            if (intt.this.of != null) {
                intt.this.mine();
            }

        }
    }

    public void of() {
        if (intt.this.From != null) {
            intt.this.From.This();
        }

    }

    public boolean This(forr var1) {
        if (intt.this.of == var1) {
            return false;
        } else {
            intt.this.darkness();
            intt.this.of = var1;
            intt.this.mine();
            intt.this.darkness.This(var1);
            intt.this.thing(intt.this.darkness.getAnimatedFraction());
            intt.this.of(intt.this.I);
            intt.this.From();
            Iterator var2 = (new ArrayList(intt.this.mine)).iterator();

            while (var2.hasNext()) {
                intt.doo var3 = (intt.doo) var2.next();
                var3.This(var1);
                var2.remove();
            }

            intt.this.mine.clear();
            var1.This(intt.this.thiss);
            return true;
        }
    }

    private void mine() {
        intt.this.i = new iff(intt.this, finall.This(intt.this.of), intt.this.of.mine(), intt.this.of);
        intt.this.madness.This(intt.this.The());
    }

    public void darkness() {
        intt.this.of();
        if (intt.this.darkness.isRunning()) {
            intt.this.darkness.cancel();
        }

        intt.this.of = null;
        intt.this.i = null;
        intt.this.From = null;
        intt.this.darkness.I();
    }

    public void This(Canvas var1) {
        if (intt.this.i != null) {
            float var2 = intt.this.I;
            var2 *= intt.this.thing(var1);
            intt.this.thing.reset();
            intt.this.thing.preScale(var2, var2);
            intt.this.i.This(var1, intt.this.thing, intt.this.Though);
        }
    }

    public void This(final int var1) {
        if (intt.this.of == null) {
            intt.this.mine.add(new intt.doo() {
                public void This(forr var1x) {
                    intt.this.This(var1);
                }
            });
        } else {
            intt.this.darkness.This(var1);
        }
    }

    public void thing(final float var1) {
        if (intt.this.of == null) {
            intt.this.mine.add(new intt.doo() {
                public void This(forr var1x) {
                    intt.this.thing(var1);
                }
            });
        } else {
            intt.this.This((int) neww.This(intt.this.of.darkness(), intt.this.of.I(), var1));
        }
    }

    public void of(float var1) {
        intt.this.I = var1;
        intt.this.From();
    }

    public void This(com.rd.dooo.doo var1) {
        intt.this.Tempest = var1;
        if (intt.this.From != null) {
            intt.this.From.This(var1);
        }

    }

    public float I() {
        return intt.this.I;
    }

    public forr acknowledge() {
        return intt.this.of;
    }

    private void From() {
        if (intt.this.of != null) {
            float var1 = intt.this.I();
        }
    }

    public com.rd.dooo.doo.dooo This(String var1) {
        com.rd.dooo.ifff.doo var2 = intt.this.The();
        if (var2 != null) {
            return var2.darkness(var1);
        } else {
            Log.e(This, "getImageAsset: is null " + var1);
            return null;
        }
    }

    private com.rd.dooo.ifff.doo The() {
        if (intt.this.From != null && !intt.this.From.This(intt.this.Tempest())) {
            intt.this.From.This();
            intt.this.From = null;
        }

        if (intt.this.From == null) {
            intt.this.From = new com.rd.dooo.ifff.doo(intt.this.be, intt.this.Tempest, intt.this.of.From());
        }

        intt.this.From.This(intt.this.The);
        return intt.this.From;
    }

    private Context Tempest() {
        return intt.this.be;
    }

    private float thing(Canvas var1) {
        float var2 = (float) var1.getWidth() / (float) intt.this.of.thing().width();
        float var3 = (float) var1.getHeight() / (float) intt.this.of.thing().height();
        return Math.min(var2, var3);
    }

    private interface doo {
        void This(forr var1);
    }
}
