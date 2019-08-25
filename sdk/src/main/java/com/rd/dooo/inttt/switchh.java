package com.rd.dooo.inttt;

import android.util.JsonReader;

import com.rd.dooo.forr;
import com.rd.dooo.forrr.dooo.doo;
import com.rd.dooo.forrr.dooo.intt;
import com.rd.dooo.forrr.ifff.thisss;
import com.rd.vecore.graphics.Path.FillType;

import java.io.IOException;

class switchh {
    static thisss This(JsonReader var0, forr var1) throws IOException {
        doo var2 = null;
        boolean var3 = false;
        intt var4 = null;
        String var5 = null;
        int var6 = 1;

        while (var0.hasNext()) {
            String var7 = var0.nextName();
            byte var8 = -1;
            switch (var7.hashCode()) {
                case -396065730:
                    if (var7.equals("fillEnabled")) {
                        var8 = 3;
                    }
                    break;
                case 99:
                    if (var7.equals("c")) {
                        var8 = 1;
                    }
                    break;
                case 111:
                    if (var7.equals("o")) {
                        var8 = 2;
                    }
                    break;
                case 114:
                    if (var7.equals("r")) {
                        var8 = 4;
                    }
                    break;
                case 3519:
                    if (var7.equals("nm")) {
                        var8 = 0;
                    }
            }

            switch (var8) {
                case 0:
                    var5 = var0.nextString();
                    break;
                case 1:
                    var2 = com.rd.dooo.inttt.intt.mine(var0, var1);
                    break;
                case 2:
                    var4 = com.rd.dooo.inttt.intt.thing(var0, var1);
                    break;
                case 3:
                    var3 = var0.nextBoolean();
                    break;
                case 4:
                    var6 = var0.nextInt();
                    break;
                default:
                    var0.skipValue();
            }
        }

        FillType var9 = var6 == 1 ? FillType.WINDING : FillType.EVEN_ODD;
        return new thisss(var5, var3, var9, var2, var4);
    }
}
