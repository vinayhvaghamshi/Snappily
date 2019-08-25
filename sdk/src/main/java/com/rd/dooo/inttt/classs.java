package com.rd.dooo.inttt;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.os.Build.VERSION;
import android.util.JsonReader;
import android.util.SparseArray;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;

import com.rd.dooo.forr;
import com.rd.dooo.newww.neww;
import com.rd.dooo.newww.tryy;

import java.io.IOException;
import java.lang.ref.WeakReference;

class classs {
    private static final Interpolator This = new LinearInterpolator();
    private static SparseArray<WeakReference<Interpolator>> thing;

    classs() {
    }

    private static SparseArray<WeakReference<Interpolator>> This() {
        if (thing == null) {
            thing = new SparseArray();
        }

        return thing;
    }

    private static WeakReference<Interpolator> This(int var0) {
        Class var1 = classs.class;
        synchronized (classs.class) {
            return (WeakReference) This().get(var0);
        }
    }

    private static void This(int var0, WeakReference<Interpolator> var1) {
        Class var2 = classs.class;
        synchronized (classs.class) {
            thing.put(var0, var1);
        }
    }

    static <T> com.rd.dooo.tryyy.doo<T> This(JsonReader var0, forr var1, float var2, finallyy<T> var3, boolean var4) throws IOException {
        return var4 ? This(var1, var0, var2, var3) : This(var0, var2, var3);
    }

    private static <T> com.rd.dooo.tryyy.doo<T> This(forr var0, JsonReader var1, float var2, finallyy<T> var3) throws IOException {
        PointF var4 = null;
        PointF var5 = null;
        float var6 = 0.0F;
        Object var7 = null;
        Object var8 = null;
        boolean var9 = false;
        Object var10 = null;
        PointF var11 = null;
        PointF var12 = null;
        var1.beginObject();

        while (var1.hasNext()) {
            String var13 = var1.nextName();
            byte var14 = -1;
            switch (var13.hashCode()) {
                case 101:
                    if (var13.equals("e")) {
                        var14 = 2;
                    }
                    break;
                case 104:
                    if (var13.equals("h")) {
                        var14 = 5;
                    }
                    break;
                case 105:
                    if (var13.equals("i")) {
                        var14 = 4;
                    }
                    break;
                case 111:
                    if (var13.equals("o")) {
                        var14 = 3;
                    }
                    break;
                case 115:
                    if (var13.equals("s")) {
                        var14 = 1;
                    }
                    break;
                case 116:
                    if (var13.equals("t")) {
                        var14 = 0;
                    }
                    break;
                case 3701:
                    if (var13.equals("ti")) {
                        var14 = 7;
                    }
                    break;
                case 3707:
                    if (var13.equals("to")) {
                        var14 = 6;
                    }
            }

            switch (var14) {
                case 0:
                    var6 = (float) var1.nextDouble();
                    break;
                case 1:
                    var7 = var3.thing(var1, var2);
                    break;
                case 2:
                    var8 = var3.thing(var1, var2);
                    break;
                case 3:
                    var4 = catchh.thing(var1, var2);
                    break;
                case 4:
                    var5 = catchh.thing(var1, var2);
                    break;
                case 5:
                    var9 = var1.nextInt() == 1;
                    break;
                case 6:
                    var11 = catchh.thing(var1, var2);
                    break;
                case 7:
                    var12 = catchh.thing(var1, var2);
                    break;
                default:
                    var1.skipValue();
            }
        }

        var1.endObject();
        if (var9) {
            var8 = var7;
            var10 = This;
        } else if (var4 != null && var5 != null) {
            var4.x = neww.thing(var4.x, -var2, var2);
            var4.y = neww.thing(var4.y, -100.0F, 100.0F);
            var5.x = neww.thing(var5.x, -var2, var2);
            var5.y = neww.thing(var5.y, -100.0F, 100.0F);
            int var21 = tryy.This(var4.x, var4.y, var5.x, var5.y);
            WeakReference var23 = This(var21);
            if (var23 != null) {
                var10 = (Interpolator) var23.get();
            }

            if (var23 == null || var10 == null) {
                float var15 = var4.x / var2;
                float var16 = var4.y / var2;
                float var17 = var5.x / var2;
                float var18 = var5.y / var2;
                if (VERSION.SDK_INT >= 21) {
                    var10 = new PathInterpolator(var15, var16, var17, var18);
                } else {
                    Path var19 = new Path();
                    var19.moveTo(0.0F, 0.0F);
                    var19.cubicTo(var15, var16, var17, var18, 1.0F, 1.0F);
                    var10 = new classs.doo(var19);
                }

                try {
                    This(var21, new WeakReference(var10));
                } catch (ArrayIndexOutOfBoundsException var20) {
                }
            }
        } else {
            var10 = This;
        }

        com.rd.dooo.tryyy.doo var22 = new com.rd.dooo.tryyy.doo(var0, var7, var8, (Interpolator) var10, var6, (Float) null);
        var22.acknowledge = var11;
        var22.mine = var12;
        return var22;
    }

    private static <T> com.rd.dooo.tryyy.doo<T> This(JsonReader var0, float var1, finallyy<T> var2) throws IOException {
        Object var3 = var2.thing(var0, var1);
        return new com.rd.dooo.tryyy.doo(var3);
    }

    private static class doo implements Interpolator {
        private final float[] This;
        private final float[] thing;

        doo(Path var1) {
            PathMeasure var2 = new PathMeasure(var1, false);
            float var3 = var2.getLength();
            int var4 = (int) (var3 / 0.002F) + 1;
            this.This = new float[var4];
            this.thing = new float[var4];
            float[] var5 = new float[2];

            for (int var6 = 0; var6 < var4; ++var6) {
                float var7 = (float) var6 * var3 / (float) (var4 - 1);
                var2.getPosTan(var7, var5, (float[]) null);
                this.This[var6] = var5[0];
                this.thing[var6] = var5[1];
            }

        }

        public float getInterpolation(float var1) {
            if (var1 <= 0.0F) {
                return 0.0F;
            } else if (var1 >= 1.0F) {
                return 1.0F;
            } else {
                int var2 = 0;
                int var3 = this.This.length - 1;

                while (var3 - var2 > 1) {
                    int var4 = (var2 + var3) / 2;
                    if (var1 < this.This[var4]) {
                        var3 = var4;
                    } else {
                        var2 = var4;
                    }
                }

                float var9 = this.This[var3] - this.This[var2];
                if (var9 == 0.0F) {
                    return this.thing[var2];
                } else {
                    float var5 = var1 - this.This[var2];
                    float var6 = var5 / var9;
                    float var7 = this.thing[var2];
                    float var8 = this.thing[var3];
                    return var7 + var6 * (var8 - var7);
                }
            }
        }
    }
}
