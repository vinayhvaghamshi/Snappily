package com.rd.dooo.inttt;

import android.util.JsonReader;

import com.rd.dooo.forr;
import com.rd.dooo.forrr.dooo.iff;
import com.rd.dooo.forrr.ifff.classs;
import com.rd.dooo.forrr.ifff.classs.doo;

import java.io.IOException;

class extendss {
    static classs This(JsonReader var0, forr var1) throws IOException {
        String var2 = null;
        doo var3 = null;
        iff var4 = null;
        iff var5 = null;
        iff var6 = null;

        while (var0.hasNext()) {
            String var7 = var0.nextName();
            byte var8 = -1;
            switch (var7.hashCode()) {
                case 101:
                    if (var7.equals("e")) {
                        var8 = 1;
                    }
                    break;
                case 109:
                    if (var7.equals("m")) {
                        var8 = 4;
                    }
                    break;
                case 111:
                    if (var7.equals("o")) {
                        var8 = 2;
                    }
                    break;
                case 115:
                    if (var7.equals("s")) {
                        var8 = 0;
                    }
                    break;
                case 3519:
                    if (var7.equals("nm")) {
                        var8 = 3;
                    }
            }

            switch (var8) {
                case 0:
                    var4 = intt.This(var0, var1, false);
                    break;
                case 1:
                    var5 = intt.This(var0, var1, false);
                    break;
                case 2:
                    var6 = intt.This(var0, var1, false);
                    break;
                case 3:
                    var2 = var0.nextString();
                    break;
                case 4:
                    var3 = doo.forId(var0.nextInt());
                    break;
                default:
                    var0.skipValue();
            }
        }

        return new classs(var2, var3, var4, var5, var6);
    }
}
