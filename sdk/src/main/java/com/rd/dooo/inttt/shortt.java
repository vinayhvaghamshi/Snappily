package com.rd.dooo.inttt;

import android.util.JsonReader;
import android.util.Log;

import com.rd.dooo.forr;
import com.rd.dooo.forrr.dooo.casee;
import com.rd.dooo.forrr.dooo.intt;
import com.rd.dooo.forrr.ifff.bytee;
import com.rd.dooo.forrr.ifff.bytee.doo;

import java.io.IOException;

class shortt {
    static bytee This(JsonReader var0, forr var1) throws IOException {
        doo var2 = null;
        casee var3 = null;
        intt var4 = null;
        var0.beginObject();

        while (var0.hasNext()) {
            String var5 = var0.nextName();
            byte var7 = -1;
            switch (var5.hashCode()) {
                case 111:
                    if (var5.equals("o")) {
                        var7 = 2;
                    }
                    break;
                case 3588:
                    if (var5.equals("pt")) {
                        var7 = 1;
                    }
                    break;
                case 3357091:
                    if (var5.equals("mode")) {
                        var7 = 0;
                    }
            }

            switch (var7) {
                case 0:
                    String var8 = var0.nextString();
                    byte var9 = -1;
                    switch (var8.hashCode()) {
                        case 97:
                            if (var8.equals("a")) {
                                var9 = 0;
                            }
                            break;
                        case 105:
                            if (var8.equals("i")) {
                                var9 = 2;
                            }
                            break;
                        case 115:
                            if (var8.equals("s")) {
                                var9 = 1;
                            }
                    }

                    switch (var9) {
                        case 0:
                            var2 = doo.MaskModeAdd;
                            continue;
                        case 1:
                            var2 = doo.MaskModeSubtract;
                            continue;
                        case 2:
                            var2 = doo.MaskModeIntersect;
                            continue;
                        default:
                            Log.w("LOTTIE", "Unknown mask mode " + var5 + ". Defaulting to Add.");
                            var2 = doo.MaskModeAdd;
                            continue;
                    }
                case 1:
                    var3 = com.rd.dooo.inttt.intt.I(var0, var1);
                    break;
                case 2:
                    var4 = com.rd.dooo.inttt.intt.thing(var0, var1);
                    break;
                default:
                    var0.skipValue();
            }
        }

        var0.endObject();
        return new bytee(var2, var3, var4);
    }
}
