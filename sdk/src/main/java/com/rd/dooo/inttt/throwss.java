package com.rd.dooo.inttt;

import android.util.JsonReader;

import com.rd.dooo.forr;
import com.rd.dooo.forrr.ifff.iff;
import com.rd.dooo.forrr.ifff.voidd;

import java.io.IOException;
import java.util.ArrayList;

class throwss {
    static voidd This(JsonReader var0, forr var1) throws IOException {
        String var2 = null;
        ArrayList var3 = new ArrayList();

        while (true) {
            while (var0.hasNext()) {
                String var4 = var0.nextName();
                byte var5 = -1;
                switch (var4.hashCode()) {
                    case 3371:
                        if (var4.equals("it")) {
                            var5 = 1;
                        }
                        break;
                    case 3519:
                        if (var4.equals("nm")) {
                            var5 = 0;
                        }
                }

                switch (var5) {
                    case 0:
                        var2 = var0.nextString();
                        break;
                    case 1:
                        var0.beginArray();

                        while (var0.hasNext()) {
                            iff var6 = bytee.This(var0, var1);
                            if (var6 != null) {
                                var3.add(var6);
                            }
                        }

                        var0.endArray();
                        break;
                    default:
                        var0.skipValue();
                }
            }

            return new voidd(var2, var3);
        }
    }
}
