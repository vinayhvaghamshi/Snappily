package com.rd.dooo.inttt;

import android.util.JsonReader;
import android.util.JsonToken;
import android.util.Log;

import com.rd.dooo.forrr.dooo.bytee;
import com.rd.dooo.forrr.dooo.iff;
import com.rd.dooo.forrr.dooo.intt;
import com.rd.dooo.forrr.dooo.longg;
import com.rd.dooo.forrr.dooo.neww;
import com.rd.dooo.forrr.dooo.thisss;

import java.io.IOException;

public class forr {
    public static longg This(JsonReader var0, com.rd.dooo.forr var1) throws IOException {
        neww var2 = null;
        thisss var3 = null;
        bytee var4 = null;
        iff var5 = null;
        intt var6 = null;
        iff var7 = null;
        iff var8 = null;
        boolean var9 = var0.peek() == JsonToken.BEGIN_OBJECT;
        if (var9) {
            var0.beginObject();
        }

        while (true) {
            while (var0.hasNext()) {
                String var10 = var0.nextName();
                byte var11 = -1;
                switch (var10.hashCode()) {
                    case 97:
                        if (var10.equals("a")) {
                            var11 = 0;
                        }
                        break;
                    case 111:
                        if (var10.equals("o")) {
                            var11 = 5;
                        }
                        break;
                    case 112:
                        if (var10.equals("p")) {
                            var11 = 1;
                        }
                        break;
                    case 114:
                        if (var10.equals("r")) {
                            var11 = 4;
                        }
                        break;
                    case 115:
                        if (var10.equals("s")) {
                            var11 = 2;
                        }
                        break;
                    case 3242:
                        if (var10.equals("eo")) {
                            var11 = 7;
                        }
                        break;
                    case 3656:
                        if (var10.equals("rz")) {
                            var11 = 3;
                        }
                        break;
                    case 3676:
                        if (var10.equals("so")) {
                            var11 = 6;
                        }
                }

                switch (var11) {
                    case 0:
                        var0.beginObject();

                        while (var0.hasNext()) {
                            if (var0.nextName().equals("k")) {
                                var2 = doo.This(var0, var1);
                            } else {
                                var0.skipValue();
                            }
                        }

                        var0.endObject();
                        break;
                    case 1:
                        var3 = doo.thing(var0, var1);
                        break;
                    case 2:
                        var4 = com.rd.dooo.inttt.intt.darkness(var0, var1);
                        break;
                    case 3:
                        var1.This("Lottie doesn't support 3D layers.");
                    case 4:
                        var5 = com.rd.dooo.inttt.intt.This(var0, var1, false);
                        break;
                    case 5:
                        var6 = com.rd.dooo.inttt.intt.thing(var0, var1);
                        break;
                    case 6:
                        var7 = com.rd.dooo.inttt.intt.This(var0, var1, false);
                        break;
                    case 7:
                        var8 = com.rd.dooo.inttt.intt.This(var0, var1, false);
                        break;
                    default:
                        var0.skipValue();
                }
            }

            if (var9) {
                var0.endObject();
            }

            if (var2 == null) {
                Log.w("LOTTIE", "Layer has no transform property. You may be using an unsupported layer type such as a camera.");
                var2 = new neww();
            }

            if (var4 == null) {
                var4 = new bytee(new com.rd.dooo.tryyy.intt(1.0F, 1.0F));
            }

            if (var6 == null) {
                var6 = new intt();
            }

            return new longg(var2, var3, var4, var5, var6, var7, var8);
        }
    }
}
