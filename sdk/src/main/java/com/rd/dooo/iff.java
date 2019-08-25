package com.rd.dooo;

import android.os.Trace;
import android.os.Build.VERSION;
import android.util.Log;

public class iff {
    private static boolean This = false;
    private static String[] thing;
    private static long[] of;
    private static int darkness = 0;
    private static int I = 0;

    public static void This(String var0) {
        Log.w("LOTTIE", var0);
    }

    public static void thing(String var0) {
        if (This) {
            if (darkness == 20) {
                ++I;
            } else {
                thing[darkness] = var0;
                of[darkness] = System.nanoTime();
                if (VERSION.SDK_INT >= 18) {
                    Trace.beginSection(var0);
                }

                ++darkness;
            }
        }
    }

    public static float of(String var0) {
        if (I > 0) {
            --I;
            return 0.0F;
        } else if (!This) {
            return 0.0F;
        } else {
            --darkness;
            if (darkness == -1) {
                throw new IllegalStateException("Can't end trace section. There are none.");
            } else if (!var0.equals(thing[darkness])) {
                throw new IllegalStateException("Unbalanced trace call " + var0 + ". Expected " + thing[darkness] + ".");
            } else {
                if (VERSION.SDK_INT >= 18) {
                    Trace.endSection();
                }

                return (float) (System.nanoTime() - of[darkness]) / 1000000.0F;
            }
        }
    }
}
