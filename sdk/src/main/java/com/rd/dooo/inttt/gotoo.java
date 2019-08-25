package com.rd.dooo.inttt;

import android.util.JsonReader;

import com.rd.dooo.forrr.forr;

import java.io.IOException;

class gotoo {
    static forr This(JsonReader var0) throws IOException {
        String var1 = null;
        String var2 = null;
        String var3 = null;
        float var4 = 0.0F;
        var0.beginObject();

        while (var0.hasNext()) {
            String var5 = var0.nextName();
            byte var6 = -1;
            switch (var5.hashCode()) {
                case -1866931350:
                    if (var5.equals("fFamily")) {
                        var6 = 0;
                    }
                    break;
                case -1408684838:
                    if (var5.equals("ascent")) {
                        var6 = 3;
                    }
                    break;
                case -1294566165:
                    if (var5.equals("fStyle")) {
                        var6 = 2;
                    }
                    break;
                case 96619537:
                    if (var5.equals("fName")) {
                        var6 = 1;
                    }
            }

            switch (var6) {
                case 0:
                    var1 = var0.nextString();
                    break;
                case 1:
                    var2 = var0.nextString();
                    break;
                case 2:
                    var3 = var0.nextString();
                    break;
                case 3:
                    var4 = (float) var0.nextDouble();
                    break;
                default:
                    var0.skipValue();
            }
        }

        var0.endObject();
        return new forr(var1, var2, var3, var4);
    }
}
