package com.rd.dooo.inttt;

import android.util.JsonReader;

import com.rd.dooo.forr;
import com.rd.dooo.forrr.dooo.casee;
import com.rd.dooo.forrr.ifff.breakk;

import java.io.IOException;

class booleann {
    static breakk This(JsonReader var0, forr var1) throws IOException {
        String var2 = null;
        int var3 = 0;
        casee var4 = null;

        while (var0.hasNext()) {
            String var5 = var0.nextName();
            byte var6 = -1;
            switch (var5.hashCode()) {
                case 3432:
                    if (var5.equals("ks")) {
                        var6 = 2;
                    }
                    break;
                case 3519:
                    if (var5.equals("nm")) {
                        var6 = 0;
                    }
                    break;
                case 104415:
                    if (var5.equals("ind")) {
                        var6 = 1;
                    }
            }

            switch (var6) {
                case 0:
                    var2 = var0.nextString();
                    break;
                case 1:
                    var3 = var0.nextInt();
                    break;
                case 2:
                    var4 = intt.I(var0, var1);
                    break;
                default:
                    var0.skipValue();
            }
        }

        return new breakk(var2, var3, var4);
    }
}
