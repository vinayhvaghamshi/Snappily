package com.rd.dooo.inttt;

import android.util.JsonReader;

import com.rd.dooo.forr;
import com.rd.dooo.forrr.dooo.iff;
import com.rd.dooo.forrr.dooo.thisss;
import com.rd.dooo.forrr.dooo.tryy;
import com.rd.dooo.forrr.ifff.elsee;

import java.io.IOException;

class nativee {
    static elsee This(JsonReader var0, forr var1) throws IOException {
        String var2 = null;
        thisss var3 = null;
        tryy var4 = null;
        iff var5 = null;

        while (var0.hasNext()) {
            String var6 = var0.nextName();
            byte var7 = -1;
            switch (var6.hashCode()) {
                case 112:
                    if (var6.equals("p")) {
                        var7 = 1;
                    }
                    break;
                case 114:
                    if (var6.equals("r")) {
                        var7 = 3;
                    }
                    break;
                case 115:
                    if (var6.equals("s")) {
                        var7 = 2;
                    }
                    break;
                case 3519:
                    if (var6.equals("nm")) {
                        var7 = 0;
                    }
            }

            switch (var7) {
                case 0:
                    var2 = var0.nextString();
                    break;
                case 1:
                    var3 = doo.thing(var0, var1);
                    break;
                case 2:
                    var4 = intt.of(var0, var1);
                    break;
                case 3:
                    var5 = intt.This(var0, var1);
                    break;
                default:
                    var0.skipValue();
            }
        }

        return new elsee(var2, var3, var4, var5);
    }
}
