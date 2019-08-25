package com.rd.dooo.newww;

import android.graphics.PointF;

import com.rd.dooo.iff;
import com.rd.dooo.dooo.dooo.constt;
import com.rd.vecore.graphics.Matrix;
import com.rd.vecore.graphics.Path;
import com.rd.vecore.graphics.PathMeasure;

import java.io.Closeable;

public final class tryy {
    private static final PathMeasure This = new PathMeasure();
    private static final Path thing = new Path();
    private static final Path of = new Path();
    private static final float[] darkness = new float[4];
    private static final float I = (float) Math.sqrt(2.0D);
    private static float acknowledge = -1.0F;

    public static Path This(PointF var0, PointF var1, PointF var2, PointF var3) {
        Path var4 = new Path();
        var4.moveTo(var0.x, var0.y);
        if (var2 == null || var3 == null || var2.length() == 0.0F && var3.length() == 0.0F) {
            var4.lineTo(var1.x, var1.y);
        } else {
            var4.cubicTo(var0.x + var2.x, var0.y + var2.y, var1.x + var3.x, var1.y + var3.y, var1.x, var1.y);
        }

        return var4;
    }

    public static void This(Closeable var0) {
        if (var0 != null) {
            try {
                var0.close();
            } catch (RuntimeException var2) {
                throw var2;
            } catch (Exception var3) {
            }
        }

    }

    public static float This(Matrix var0) {
        darkness[0] = 0.0F;
        darkness[1] = 0.0F;
        darkness[2] = I;
        darkness[3] = I;
        var0.mapPoints(darkness);
        float var1 = darkness[2] - darkness[0];
        float var2 = darkness[3] - darkness[1];
        return (float) Math.hypot((double) var1, (double) var2) / 2.0F;
    }

    public static void This(Path var0, constt var1) {
        if (var1 != null) {
            This(var0, (Float) var1.of().I() / 100.0F, (Float) var1.darkness().I() / 100.0F, (Float) var1.I().I() / 360.0F);
        }
    }

    public static void This(Path var0, float var1, float var2, float var3) {
        iff.thing("applyTrimPathIfNeeded");
        This.setPath(var0, false);
        float var4 = This.getLength();
        if (var1 == 1.0F && var2 == 0.0F) {
            iff.of("applyTrimPathIfNeeded");
        } else if (var4 >= 1.0F && (double) Math.abs(var2 - var1 - 1.0F) >= 0.01D) {
            float var5 = var4 * var1;
            float var6 = var4 * var2;
            float var7 = Math.min(var5, var6);
            float var8 = Math.max(var5, var6);
            float var9 = var3 * var4;
            var7 += var9;
            var8 += var9;
            if (var7 >= var4 && var8 >= var4) {
                var7 = (float) neww.This(var7, var4);
                var8 = (float) neww.This(var8, var4);
            }

            if (var7 < 0.0F) {
                var7 = (float) neww.This(var7, var4);
            }

            if (var8 < 0.0F) {
                var8 = (float) neww.This(var8, var4);
            }

            if (var7 == var8) {
                var0.reset();
                iff.of("applyTrimPathIfNeeded");
            } else {
                if (var7 >= var8) {
                    var7 -= var4;
                }

                thing.reset();
                This.getSegment(var7, var8, thing, true);
                if (var8 > var4) {
                    of.reset();
                    This.getSegment(0.0F, var8 % var4, of, true);
                    thing.addPath(of);
                } else if (var7 < 0.0F) {
                    of.reset();
                    This.getSegment(var4 + var7, var4, of, true);
                    thing.addPath(of);
                }

                var0.set(thing);
                iff.of("applyTrimPathIfNeeded");
            }
        } else {
            iff.of("applyTrimPathIfNeeded");
        }
    }

    public static boolean This(int var0, int var1, int var2, int var3, int var4, int var5) {
        if (var0 < var3) {
            return false;
        } else if (var0 > var3) {
            return true;
        } else if (var1 < var4) {
            return false;
        } else if (var1 > var4) {
            return true;
        } else {
            return var2 >= var5;
        }
    }

    public static int This(float var0, float var1, float var2, float var3) {
        int var4 = 17;
        if (var0 != 0.0F) {
            var4 = (int) ((float) (31 * var4) * var0);
        }

        if (var1 != 0.0F) {
            var4 = (int) ((float) (31 * var4) * var1);
        }

        if (var2 != 0.0F) {
            var4 = (int) ((float) (31 * var4) * var2);
        }

        if (var3 != 0.0F) {
            var4 = (int) ((float) (31 * var4) * var3);
        }

        return var4;
    }

    public static float This() {
        if (acknowledge == -1.0F) {
            acknowledge = 1.0F;
        }

        return acknowledge;
    }
}
