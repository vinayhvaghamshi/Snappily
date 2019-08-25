package com.rd.dooo.inttt;


import android.util.JsonReader;

import com.rd.dooo.forrr.ifff.casee;
import com.rd.dooo.forrr.ifff.casee.doo;

import java.io.IOException;

class superr {
    static casee This(JsonReader var0) throws IOException {
        String var1 = null;
        doo var2 = null;

        while (var0.hasNext()) {
            String var3 = var0.nextName();
            byte var4 = -1;
            switch (var3.hashCode()) {
                case 3488:
                    if (var3.equals("mm")) {
                        var4 = 1;
                    }
                    break;
                case 3519:
                    if (var3.equals("nm")) {
                        var4 = 0;
                    }
            }

            switch (var4) {
                case 0:
                    var1 = var0.nextString();
                    break;
                case 1:
                    var2 = doo.forId(var0.nextInt());
                    break;
                default:
                    var0.skipValue();
            }
        }

        return new casee(var1, var2);
    }
}
