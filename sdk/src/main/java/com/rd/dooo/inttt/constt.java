package com.rd.dooo.inttt;


import android.util.JsonReader;
import android.util.JsonToken;

import com.rd.dooo.forr;
import com.rd.dooo.tryyy.doo;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

class constt {
    static <T> List<doo<T>> This(JsonReader var0, forr var1, float var2, finallyy<T> var3) throws IOException {
        ArrayList var4 = new ArrayList();
        if (var0.peek() == JsonToken.STRING) {
            var1.This("Lottie doesn't support expressions.");
            return var4;
        } else {
            var0.beginObject();

            while (true) {
                while (true) {
                    while (var0.hasNext()) {
                        String var5 = var0.nextName();
                        byte var6 = -1;
                        switch (var5.hashCode()) {
                            case 107:
                                if (var5.equals("k")) {
                                    var6 = 0;
                                }
                        }

                        switch (var6) {
                            case 0:
                                if (var0.peek() == JsonToken.BEGIN_ARRAY) {
                                    var0.beginArray();
                                    if (var0.peek() == JsonToken.NUMBER) {
                                        var4.add(classs.This(var0, var1, var2, var3, false));
                                    } else {
                                        while (var0.hasNext()) {
                                            var4.add(classs.This(var0, var1, var2, var3, true));
                                        }
                                    }

                                    var0.endArray();
                                    break;
                                }

                                var4.add(classs.This(var0, var1, var2, var3, false));
                                break;
                            default:
                                var0.skipValue();
                        }
                    }

                    var0.endObject();
                    This(var4);
                    return var4;
                }
            }
        }
    }

    public static void This(List<? extends doo<?>> var0) {
        int var1 = var0.size();

        for (int var2 = 0; var2 < var1 - 1; ++var2) {
            ((doo) var0.get(var2)).I = ((doo) var0.get(var2 + 1)).darkness;
        }

        doo var3 = (doo) var0.get(var1 - 1);
        if (var3.This == null) {
            var0.remove(var3);
        }

    }
}
