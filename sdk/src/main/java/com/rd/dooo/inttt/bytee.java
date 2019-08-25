package com.rd.dooo.inttt;


import android.util.JsonReader;
import android.util.Log;

import com.rd.dooo.forr;
import com.rd.dooo.forrr.ifff.iff;

import java.io.IOException;

class bytee {
    static iff This(JsonReader var0, forr var1) throws IOException {
        String var2 = null;
        var0.beginObject();
        int var3 = 2;

        label99:
        while (var0.hasNext()) {
            String var4 = var0.nextName();
            byte var5 = -1;
            switch (var4.hashCode()) {
                case 100:
                    if (var4.equals("d")) {
                        var5 = 1;
                    }
                    break;
                case 3717:
                    if (var4.equals("ty")) {
                        var5 = 0;
                    }
            }

            switch (var5) {
                case 0:
                    var2 = var0.nextString();
                    break label99;
                case 1:
                    var3 = var0.nextInt();
                    break;
                default:
                    var0.skipValue();
            }
        }

        if (var2 == null) {
            return null;
        } else {
            Object var7 = null;
            byte var6 = -1;
            switch (var2.hashCode()) {
                case 3239:
                    if (var2.equals("el")) {
                        var6 = 7;
                    }
                    break;
                case 3270:
                    if (var2.equals("fl")) {
                        var6 = 3;
                    }
                    break;
                case 3295:
                    if (var2.equals("gf")) {
                        var6 = 4;
                    }
                    break;
                case 3307:
                    if (var2.equals("gr")) {
                        var6 = 0;
                    }
                    break;
                case 3308:
                    if (var2.equals("gs")) {
                        var6 = 2;
                    }
                    break;
                case 3488:
                    if (var2.equals("mm")) {
                        var6 = 11;
                    }
                    break;
                case 3633:
                    if (var2.equals("rc")) {
                        var6 = 8;
                    }
                    break;
                case 3646:
                    if (var2.equals("rp")) {
                        var6 = 12;
                    }
                    break;
                case 3669:
                    if (var2.equals("sh")) {
                        var6 = 6;
                    }
                    break;
                case 3679:
                    if (var2.equals("sr")) {
                        var6 = 10;
                    }
                    break;
                case 3681:
                    if (var2.equals("st")) {
                        var6 = 1;
                    }
                    break;
                case 3705:
                    if (var2.equals("tm")) {
                        var6 = 9;
                    }
                    break;
                case 3710:
                    if (var2.equals("tr")) {
                        var6 = 5;
                    }
            }

            switch (var6) {
                case 0:
                    var7 = throwss.This(var0, var1);
                    break;
                case 1:
                    var7 = defaultt.This(var0, var1);
                    break;
                case 2:
                    var7 = voidd.This(var0, var1);
                    break;
                case 3:
                    var7 = switchh.This(var0, var1);
                    break;
                case 4:
                    var7 = thisss.This(var0, var1);
                    break;
                case 5:
                    var7 = com.rd.dooo.inttt.forr.This(var0, var1);
                    break;
                case 6:
                    var7 = booleann.This(var0, var1);
                    break;
                case 7:
                    var7 = neww.This(var0, var1, var3);
                    break;
                case 8:
                    var7 = nativee.This(var0, var1);
                    break;
                case 9:
                    var7 = extendss.This(var0, var1);
                    break;
                case 10:
                    var7 = importt.This(var0, var1);
                    break;
                case 11:
                    var7 = superr.This(var0);
                    var1.This("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                    break;
                case 12:
                    var7 = publicc.This(var0, var1);
                    break;
                default:
                    Log.w("LOTTIE", "Unknown shape type " + var2);
            }

            while (var0.hasNext()) {
                var0.skipValue();
            }

            var0.endObject();
            return (iff) var7;
        }
    }
}
