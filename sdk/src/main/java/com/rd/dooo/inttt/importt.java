package com.rd.dooo.inttt;

import android.util.JsonReader;

import com.rd.dooo.forr;
import com.rd.dooo.forrr.dooo.iff;
import com.rd.dooo.forrr.dooo.thisss;
import com.rd.dooo.forrr.ifff.charr;
import com.rd.dooo.forrr.ifff.charr.doo;

import java.io.IOException;

class importt {
    static charr This(JsonReader var0, forr var1) throws IOException {
        String var2 = null;
        doo var3 = null;
        iff var4 = null;
        thisss var5 = null;
        iff var6 = null;
        iff var7 = null;
        iff var8 = null;
        iff var9 = null;
        iff var10 = null;

        while (var0.hasNext()) {
            String var11 = var0.nextName();
            byte var12 = -1;
            switch (var11.hashCode()) {
                case 112:
                    if (var11.equals("p")) {
                        var12 = 3;
                    }
                    break;
                case 114:
                    if (var11.equals("r")) {
                        var12 = 4;
                    }
                    break;
                case 3369:
                    if (var11.equals("ir")) {
                        var12 = 7;
                    }
                    break;
                case 3370:
                    if (var11.equals("is")) {
                        var12 = 8;
                    }
                    break;
                case 3519:
                    if (var11.equals("nm")) {
                        var12 = 0;
                    }
                    break;
                case 3555:
                    if (var11.equals("or")) {
                        var12 = 5;
                    }
                    break;
                case 3556:
                    if (var11.equals("os")) {
                        var12 = 6;
                    }
                    break;
                case 3588:
                    if (var11.equals("pt")) {
                        var12 = 2;
                    }
                    break;
                case 3686:
                    if (var11.equals("sy")) {
                        var12 = 1;
                    }
            }

            switch (var12) {
                case 0:
                    var2 = var0.nextString();
                    break;
                case 1:
                    var3 = doo.forValue(var0.nextInt());
                    break;
                case 2:
                    var4 = intt.This(var0, var1, false);
                    break;
                case 3:
                    var5 = com.rd.dooo.inttt.doo.thing(var0, var1);
                    break;
                case 4:
                    var6 = intt.This(var0, var1, false);
                    break;
                case 5:
                    var7 = intt.This(var0, var1);
                    break;
                case 6:
                    var8 = intt.This(var0, var1, false);
                    break;
                case 7:
                    var9 = intt.This(var0, var1);
                    break;
                case 8:
                    var10 = intt.This(var0, var1, false);
                    break;
                default:
                    var0.skipValue();
            }
        }

        return new charr(var2, var3, var4, var5, var6, var9, var7, var10, var8);
    }
}
