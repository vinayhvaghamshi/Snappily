package com.rd.dooo.inttt;


import android.util.JsonReader;

import com.rd.dooo.forr;
import com.rd.dooo.forrr.dooo.iff;
import com.rd.dooo.forrr.dooo.longg;
import com.rd.dooo.forrr.ifff.gotoo;

import java.io.IOException;

class publicc {
    static gotoo This(JsonReader var0, forr var1) throws IOException {
        String var2 = null;
        iff var3 = null;
        iff var4 = null;
        longg var5 = null;

        while (var0.hasNext()) {
            String var6 = var0.nextName();
            byte var7 = -1;
            switch (var6.hashCode()) {
                case 99:
                    if (var6.equals("c")) {
                        var7 = 1;
                    }
                    break;
                case 111:
                    if (var6.equals("o")) {
                        var7 = 2;
                    }
                    break;
                case 3519:
                    if (var6.equals("nm")) {
                        var7 = 0;
                    }
                    break;
                case 3710:
                    if (var6.equals("tr")) {
                        var7 = 3;
                    }
            }

            switch (var7) {
                case 0:
                    var2 = var0.nextString();
                    break;
                case 1:
                    var3 = intt.This(var0, var1, false);
                    break;
                case 2:
                    var4 = intt.This(var0, var1, false);
                    break;
                case 3:
                    var5 = com.rd.dooo.inttt.forr.This(var0, var1);
                    break;
                default:
                    var0.skipValue();
            }
        }

        return new gotoo(var2, var3, var4, var5);
    }
}
