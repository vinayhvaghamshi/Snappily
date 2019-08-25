package com.rd.dooo.inttt;

import android.util.JsonReader;

import com.rd.dooo.forr;
import com.rd.dooo.forrr.dooo.iff;
import com.rd.dooo.forrr.ifff.intt;
import com.rd.dooo.forrr.ifff.tryy;
import com.rd.vecore.graphics.Path.FillType;

import java.io.IOException;

class thisss {
    static intt This(JsonReader var0, forr var1) throws IOException {
        String var2 = null;
        com.rd.dooo.forrr.dooo.forr var3 = null;
        com.rd.dooo.forrr.dooo.intt var4 = null;
        tryy var5 = null;
        com.rd.dooo.forrr.dooo.tryy var6 = null;
        com.rd.dooo.forrr.dooo.tryy var7 = null;
        FillType var8 = null;

        while (true) {
            while (var0.hasNext()) {
                String var9 = var0.nextName();
                byte var10 = -1;
                switch (var9.hashCode()) {
                    case 101:
                        if (var9.equals("e")) {
                            var10 = 5;
                        }
                        break;
                    case 103:
                        if (var9.equals("g")) {
                            var10 = 1;
                        }
                        break;
                    case 111:
                        if (var9.equals("o")) {
                            var10 = 2;
                        }
                        break;
                    case 114:
                        if (var9.equals("r")) {
                            var10 = 6;
                        }
                        break;
                    case 115:
                        if (var9.equals("s")) {
                            var10 = 4;
                        }
                        break;
                    case 116:
                        if (var9.equals("t")) {
                            var10 = 3;
                        }
                        break;
                    case 3519:
                        if (var9.equals("nm")) {
                            var10 = 0;
                        }
                }

                switch (var10) {
                    case 0:
                        var2 = var0.nextString();
                        break;
                    case 1:
                        int var11 = -1;
                        var0.beginObject();

                        while (var0.hasNext()) {
                            String var12 = var0.nextName();
                            byte var13 = -1;
                            switch (var12.hashCode()) {
                                case 107:
                                    if (var12.equals("k")) {
                                        var13 = 1;
                                    }
                                    break;
                                case 112:
                                    if (var12.equals("p")) {
                                        var13 = 0;
                                    }
                            }

                            switch (var13) {
                                case 0:
                                    var11 = var0.nextInt();
                                    break;
                                case 1:
                                    var3 = com.rd.dooo.inttt.intt.This(var0, var1, var11);
                                    break;
                                default:
                                    var0.skipValue();
                            }
                        }

                        var0.endObject();
                        break;
                    case 2:
                        var4 = com.rd.dooo.inttt.intt.thing(var0, var1);
                        break;
                    case 3:
                        var5 = var0.nextInt() == 1 ? tryy.Linear : tryy.Radial;
                        break;
                    case 4:
                        var6 = com.rd.dooo.inttt.intt.of(var0, var1);
                        break;
                    case 5:
                        var7 = com.rd.dooo.inttt.intt.of(var0, var1);
                        break;
                    case 6:
                        var8 = var0.nextInt() == 1 ? FillType.WINDING : FillType.EVEN_ODD;
                        break;
                    default:
                        var0.skipValue();
                }
            }

            return new intt(var2, var5, var8, var3, var4, var6, var7, (iff) null, (iff) null);
        }
    }
}
