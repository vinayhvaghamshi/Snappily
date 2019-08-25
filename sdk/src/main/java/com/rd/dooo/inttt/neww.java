package com.rd.dooo.inttt;

import android.util.JsonReader;

import com.rd.dooo.forr;
import com.rd.dooo.forrr.dooo.thisss;
import com.rd.dooo.forrr.dooo.tryy;
import com.rd.dooo.forrr.ifff.doo;

import java.io.IOException;

class neww {
    static doo This(JsonReader var0, forr var1, int var2) throws IOException {
        String var3 = null;
        thisss var4 = null;
        tryy var5 = null;
        boolean var6 = var2 == 3;

        while (var0.hasNext()) {
            String var7 = var0.nextName();
            byte var8 = -1;
            switch (var7.hashCode()) {
                case 100:
                    if (var7.equals("d")) {
                        var8 = 3;
                    }
                    break;
                case 112:
                    if (var7.equals("p")) {
                        var8 = 1;
                    }
                    break;
                case 115:
                    if (var7.equals("s")) {
                        var8 = 2;
                    }
                    break;
                case 3519:
                    if (var7.equals("nm")) {
                        var8 = 0;
                    }
            }

            switch (var8) {
                case 0:
                    var3 = var0.nextString();
                    break;
                case 1:
                    var4 = com.rd.dooo.inttt.doo.thing(var0, var1);
                    break;
                case 2:
                    var5 = intt.of(var0, var1);
                    break;
                case 3:
                    var6 = var0.nextInt() == 3;
                    break;
                default:
                    var0.skipValue();
            }
        }

        return new doo(var3, var4, var5, var6);
    }
}
