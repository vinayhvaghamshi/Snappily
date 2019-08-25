package com.rd.dooo.inttt;

import android.graphics.Rect;
import android.util.JsonReader;
import android.util.LongSparseArray;
import android.util.SparseArray;

import com.rd.dooo.forr;
import com.rd.dooo.iff;
import com.rd.dooo.neww;
import com.rd.dooo.forrr.forrr.intt;
import com.rd.dooo.forrr.forrr.intt.doo;
import com.rd.dooo.newww.tryy;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class floatt {
    public static forr This(JsonReader var0) throws IOException {
        float var1 = tryy.This();
        float var2 = 0.0F;
        float var3 = 0.0F;
        float var4 = 0.0F;
        LongSparseArray var5 = new LongSparseArray();
        ArrayList var6 = new ArrayList();
        int var7 = 0;
        int var8 = 0;
        HashMap var9 = new HashMap();
        HashMap var10 = new HashMap();
        HashMap var11 = new HashMap();
        SparseArray var12 = new SparseArray();
        forr var13 = new forr();
        var0.beginObject();

        while (var0.hasNext()) {
            String var14 = var0.nextName();
            byte var15 = -1;
            switch (var14.hashCode()) {
                case -1408207997:
                    if (var14.equals("assets")) {
                        var15 = 7;
                    }
                    break;
                case -1109732030:
                    if (var14.equals("layers")) {
                        var15 = 6;
                    }
                    break;
                case 104:
                    if (var14.equals("h")) {
                        var15 = 1;
                    }
                    break;
                case 118:
                    if (var14.equals("v")) {
                        var15 = 5;
                    }
                    break;
                case 119:
                    if (var14.equals("w")) {
                        var15 = 0;
                    }
                    break;
                case 3276:
                    if (var14.equals("fr")) {
                        var15 = 4;
                    }
                    break;
                case 3367:
                    if (var14.equals("ip")) {
                        var15 = 2;
                    }
                    break;
                case 3553:
                    if (var14.equals("op")) {
                        var15 = 3;
                    }
                    break;
                case 94623709:
                    if (var14.equals("chars")) {
                        var15 = 9;
                    }
                    break;
                case 97615364:
                    if (var14.equals("fonts")) {
                        var15 = 8;
                    }
            }

            switch (var15) {
                case 0:
                    var7 = var0.nextInt();
                    break;
                case 1:
                    var8 = var0.nextInt();
                    break;
                case 2:
                    var2 = (float) var0.nextDouble();
                    break;
                case 3:
                    var3 = (float) var0.nextDouble() - 0.01F;
                    break;
                case 4:
                    var4 = (float) var0.nextDouble();
                    break;
                case 5:
                    String var16 = var0.nextString();
                    String[] var17 = var16.split("\\.");
                    int var18 = Integer.parseInt(var17[0]);
                    int var19 = Integer.parseInt(var17[1]);
                    int var20 = Integer.parseInt(var17[2]);
                    if (!tryy.This(var18, var19, var20, 4, 4, 0)) {
                        var13.This("Lottie only supports bodymovin >= 4.4.0");
                    }
                    break;
                case 6:
                    This(var0, var13, (List) var6, (LongSparseArray) var5);
                    break;
                case 7:
                    This(var0, var13, (Map) var9, (Map) var10);
                    break;
                case 8:
                    This(var0, var11);
                    break;
                case 9:
                    This(var0, var13, var12);
                    break;
                default:
                    var0.skipValue();
            }
        }

        var0.endObject();
        int var21 = (int) ((float) var7 * var1);
        int var23 = (int) ((float) var8 * var1);
        Rect var22 = new Rect(0, 0, var21, var23);
        var13.This(var22, var2, var3, var4, var6, var5, var9, var10, var12, var11);
        return var13;
    }

    private static void This(JsonReader var0, forr var1, List<intt> var2, LongSparseArray<intt> var3) throws IOException {
        int var4 = 0;
        var0.beginArray();

        while (var0.hasNext()) {
            intt var5 = finall.This(var0, var1);
            if (var5.V() == doo.Image) {
                ++var4;
            }

            var2.add(var5);
            var3.put(var5.I(), var5);
            if (var4 > 4) {
                iff.This("You have " + var4 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }

        var0.endArray();
    }

    private static void This(JsonReader var0, forr var1, Map<String, List<intt>> var2, Map<String, neww>var3) throws IOException {
        var0.beginArray();

        while (var0.hasNext()) {
            String var4 = null;
            ArrayList var5 = new ArrayList();
            LongSparseArray var6 = new LongSparseArray();
            int var7 = 0;
            int var8 = 0;
            String var9 = null;
            String var10 = null;
            var0.beginObject();

            while (true) {
                while (var0.hasNext()) {
                    String var11 = var0.nextName();
                    byte var12 = -1;
                    switch (var11.hashCode()) {
                        case -1109732030:
                            if (var11.equals("layers")) {
                                var12 = 1;
                            }
                            break;
                        case 104:
                            if (var11.equals("h")) {
                                var12 = 3;
                            }
                            break;
                        case 112:
                            if (var11.equals("p")) {
                                var12 = 4;
                            }
                            break;
                        case 117:
                            if (var11.equals("u")) {
                                var12 = 5;
                            }
                            break;
                        case 119:
                            if (var11.equals("w")) {
                                var12 = 2;
                            }
                            break;
                        case 3355:
                            if (var11.equals("id")) {
                                var12 = 0;
                            }
                    }

                    switch (var12) {
                        case 0:
                            var4 = var0.nextString();
                            break;
                        case 1:
                            var0.beginArray();

                            while (var0.hasNext()) {
                                intt var13 = finall.This(var0, var1);
                                var6.put(var13.I(), var13);
                                var5.add(var13);
                            }

                            var0.endArray();
                            break;
                        case 2:
                            var7 = var0.nextInt();
                            break;
                        case 3:
                            var8 = var0.nextInt();
                            break;
                        case 4:
                            var9 = var0.nextString();
                            break;
                        case 5:
                            var10 = var0.nextString();
                            break;
                        default:
                            var0.skipValue();
                    }
                }

                var0.endObject();
                if (var9 != null) {
                    neww var14 = new neww(var7, var8, var4, var9, var10);
                    var3.put(var14.of(), var14);
                } else {
                    var2.put(var4, var5);
                }
                break;
            }
        }

        var0.endArray();
    }

    private static void This(JsonReader var0, Map<String, com.rd.dooo.forrr.forr> var1) throws IOException {
        var0.beginObject();

        while (true) {
            while (var0.hasNext()) {
                String var2 = var0.nextName();
                byte var3 = -1;
                switch (var2.hashCode()) {
                    case 3322014:
                        if (var2.equals("list")) {
                            var3 = 0;
                        }
                }

                switch (var3) {
                    case 0:
                        var0.beginArray();

                        while (var0.hasNext()) {
                            com.rd.dooo.forrr.forr var4 = gotoo.This(var0);
                            var1.put(var4.This(), var4);
                        }

                        var0.endArray();
                        break;
                    default:
                        var0.skipValue();
                }
            }

            var0.endObject();
            return;
        }
    }

    private static void This(JsonReader var0, forr var1, SparseArray<com.rd.dooo.forrr.intt> var2) throws IOException {
        var0.beginArray();

        while (var0.hasNext()) {
            com.rd.dooo.forrr.intt var3 = elsee.This(var0, var1);
            var2.put(var3.hashCode(), var3);
        }

        var0.endArray();
    }
}
