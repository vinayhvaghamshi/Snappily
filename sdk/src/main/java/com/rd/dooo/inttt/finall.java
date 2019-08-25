package com.rd.dooo.inttt;

import android.graphics.Color;
import android.graphics.Rect;
import android.util.JsonReader;
import android.view.animation.Interpolator;

import com.rd.dooo.forr;
import com.rd.dooo.forrr.dooo.elsee;
import com.rd.dooo.forrr.dooo.gotoo;
import com.rd.dooo.forrr.dooo.longg;
import com.rd.dooo.forrr.forrr.intt;
import com.rd.dooo.forrr.forrr.intt.doo;
import com.rd.dooo.forrr.forrr.intt.iff;
import com.rd.dooo.newww.tryy;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

public class finall {
    public static intt This(forr var0) {
        Rect var1 = var0.thing();
        return new intt(new ArrayList<com.rd.dooo.forrr.ifff.iff>(), var0, "__container", -1L, doo.PreComp, -1L, (String) null, new ArrayList<com.rd.dooo.forrr.ifff.bytee>(), new longg(), 0, 0, 0, 0.0F, 0.0F, var1.width(), var1.height(), (elsee) null, (gotoo) null, new ArrayList<com.rd.dooo.tryyy.doo<Float>>(), iff.None, (com.rd.dooo.forrr.dooo.iff) null);
    }

    public static intt This(JsonReader var0, forr var1) throws IOException {
        String var2 = null;
        doo var3 = null;
        String var4 = null;
        long var5 = 0L;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        long var12 = -1L;
        float var14 = 1.0F;
        float var15 = 0.0F;
        float var16 = 0.0F;
        float var17 = 0.0F;
        String var18 = null;
        iff var19 = iff.None;
        longg var20 = null;
        elsee var21 = null;
        gotoo var22 = null;
        com.rd.dooo.forrr.dooo.iff var23 = null;
        ArrayList var24 = new ArrayList();
        ArrayList var25 = new ArrayList();
        var0.beginObject();

        while (var0.hasNext()) {
            String var26 = var0.nextName();
            byte var27 = -1;
            switch (var26.hashCode()) {
                case -995424086:
                    if (var26.equals("parent")) {
                        var27 = 4;
                    }
                    break;
                case -903568142:
                    if (var26.equals("shapes")) {
                        var27 = 11;
                    }
                    break;
                case 104:
                    if (var26.equals("h")) {
                        var27 = 17;
                    }
                    break;
                case 116:
                    if (var26.equals("t")) {
                        var27 = 12;
                    }
                    break;
                case 119:
                    if (var26.equals("w")) {
                        var27 = 16;
                    }
                    break;
                case 3177:
                    if (var26.equals("cl")) {
                        var27 = 21;
                    }
                    break;
                case 3233:
                    if (var26.equals("ef")) {
                        var27 = 13;
                    }
                    break;
                case 3367:
                    if (var26.equals("ip")) {
                        var27 = 18;
                    }
                    break;
                case 3432:
                    if (var26.equals("ks")) {
                        var27 = 8;
                    }
                    break;
                case 3519:
                    if (var26.equals("nm")) {
                        var27 = 0;
                    }
                    break;
                case 3553:
                    if (var26.equals("op")) {
                        var27 = 19;
                    }
                    break;
                case 3664:
                    if (var26.equals("sc")) {
                        var27 = 7;
                    }
                    break;
                case 3669:
                    if (var26.equals("sh")) {
                        var27 = 6;
                    }
                    break;
                case 3679:
                    if (var26.equals("sr")) {
                        var27 = 14;
                    }
                    break;
                case 3681:
                    if (var26.equals("st")) {
                        var27 = 15;
                    }
                    break;
                case 3684:
                    if (var26.equals("sw")) {
                        var27 = 5;
                    }
                    break;
                case 3705:
                    if (var26.equals("tm")) {
                        var27 = 20;
                    }
                    break;
                case 3712:
                    if (var26.equals("tt")) {
                        var27 = 9;
                    }
                    break;
                case 3717:
                    if (var26.equals("ty")) {
                        var27 = 3;
                    }
                    break;
                case 104415:
                    if (var26.equals("ind")) {
                        var27 = 1;
                    }
                    break;
                case 108390670:
                    if (var26.equals("refId")) {
                        var27 = 2;
                    }
                    break;
                case 1441620890:
                    if (var26.equals("masksProperties")) {
                        var27 = 10;
                    }
            }

            switch (var27) {
                case 0:
                    var2 = var0.nextString();
                    break;
                case 1:
                    var5 = (long) var0.nextInt();
                    break;
                case 2:
                    var4 = var0.nextString();
                    break;
                case 3:
                    int var28 = var0.nextInt();
                    if (var28 < doo.Unknown.ordinal()) {
                        var3 = doo.values()[var28];
                    } else {
                        var3 = doo.Unknown;
                    }
                    break;
                case 4:
                    var12 = (long) var0.nextInt();
                    break;
                case 5:
                    var7 = (int) ((float) var0.nextInt() * tryy.This());
                    break;
                case 6:
                    var8 = (int) ((float) var0.nextInt() * tryy.This());
                    break;
                case 7:
                    var9 = Color.parseColor(var0.nextString());
                    break;
                case 8:
                    var20 = com.rd.dooo.inttt.forr.This(var0, var1);
                    break;
                case 9:
                    var19 = iff.values()[var0.nextInt()];
                    break;
                case 10:
                    var0.beginArray();

                    while (var0.hasNext()) {
                        var24.add(shortt.This(var0, var1));
                    }

                    var0.endArray();
                    break;
                case 11:
                    var0.beginArray();

                    while (var0.hasNext()) {
                        com.rd.dooo.forrr.ifff.iff var35 = bytee.This(var0, var1);
                        if (var35 != null) {
                            var25.add(var35);
                        }
                    }

                    var0.endArray();
                    break;
                case 12:
                    var0.beginObject();

                    while (var0.hasNext()) {
                        String var34 = var0.nextName();
                        byte var36 = -1;
                        switch (var34.hashCode()) {
                            case 97:
                                if (var34.equals("a")) {
                                    var36 = 1;
                                }
                                break;
                            case 100:
                                if (var34.equals("d")) {
                                    var36 = 0;
                                }
                        }

                        switch (var36) {
                            case 0:
                                var21 = com.rd.dooo.inttt.intt.acknowledge(var0, var1);
                                continue;
                            case 1:
                                var0.beginArray();
                                if (var0.hasNext()) {
                                    var22 = com.rd.dooo.inttt.iff.This(var0, var1);
                                }
                                break;
                            default:
                                var0.skipValue();
                                continue;
                        }

                        while (var0.hasNext()) {
                            var0.skipValue();
                        }

                        var0.endArray();
                    }

                    var0.endObject();
                    break;
                case 13:
                    var0.beginArray();
                    ArrayList var29 = new ArrayList();

                    while (var0.hasNext()) {
                        var0.beginObject();

                        while (var0.hasNext()) {
                            String var30 = var0.nextName();
                            byte var31 = -1;
                            switch (var30.hashCode()) {
                                case 3519:
                                    if (var30.equals("nm")) {
                                        var31 = 0;
                                    }
                                default:
                                    switch (var31) {
                                        case 0:
                                            var29.add(var0.nextString());
                                            break;
                                        default:
                                            var0.skipValue();
                                    }
                            }
                        }

                        var0.endObject();
                    }

                    var0.endArray();
                    var1.This("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + var29);
                    break;
                case 14:
                    var14 = (float) var0.nextDouble();
                    break;
                case 15:
                    var15 = (float) var0.nextDouble();
                    break;
                case 16:
                    var10 = (int) ((float) var0.nextInt() * tryy.This());
                    break;
                case 17:
                    var11 = (int) ((float) var0.nextInt() * tryy.This());
                    break;
                case 18:
                    var16 = (float) var0.nextDouble();
                    break;
                case 19:
                    var17 = (float) var0.nextDouble();
                    break;
                case 20:
                    var23 = com.rd.dooo.inttt.intt.This(var0, var1, false);
                    break;
                case 21:
                    var18 = var0.nextString();
                    break;
                default:
                    var0.skipValue();
            }
        }

        var0.endObject();
        var16 /= var14;
        var17 /= var14;
        ArrayList var32 = new ArrayList();
        com.rd.dooo.tryyy.doo var37;
        if (var16 > 0.0F) {
            var37 = new com.rd.dooo.tryyy.doo(var1, 0.0F, 0.0F, (Interpolator) null, 0.0F, var16);
            var32.add(var37);
        }

        var17 = var17 > 0.0F ? var17 : var1.I();
        var37 = new com.rd.dooo.tryyy.doo(var1, 1.0F, 1.0F, (Interpolator) null, var16, var17);
        var32.add(var37);
        com.rd.dooo.tryyy.doo var33 = new com.rd.dooo.tryyy.doo(var1, 0.0F, 0.0F, (Interpolator) null, var17, 3.4028235E38F);
        var32.add(var33);
        if (var2.endsWith(".ai") || "ai".equals(var18)) {
            var1.This("Convert your Illustrator layers to shape layers.");
        }

        return new intt(var25, var1, var2, var5, var3, var12, var4, var24, var20, var7, var8, var9, var14, var15, var10, var11, var21, var22, var32, var19, var23);
    }
}
