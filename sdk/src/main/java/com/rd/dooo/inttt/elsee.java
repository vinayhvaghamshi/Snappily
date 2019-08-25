package com.rd.dooo.inttt;

import android.util.JsonReader;

import com.rd.dooo.forr;
import com.rd.dooo.forrr.intt;
import com.rd.dooo.forrr.ifff.voidd;

import java.io.IOException;
import java.util.ArrayList;

class elsee {
    static intt This(JsonReader var0, forr var1) throws IOException {
        char var2 = 0;
        double var3 = 0.0D;
        double var5 = 0.0D;
        String var7 = null;
        String var8 = null;
        ArrayList var9 = new ArrayList();
        var0.beginObject();

        while (true) {
            label53:
            while (var0.hasNext()) {
                String var10 = var0.nextName();
                byte var11 = -1;
                switch (var10.hashCode()) {
                    case -1866931350:
                        if (var10.equals("fFamily")) {
                            var11 = 4;
                        }
                        break;
                    case 119:
                        if (var10.equals("w")) {
                            var11 = 2;
                        }
                        break;
                    case 3173:
                        if (var10.equals("ch")) {
                            var11 = 0;
                        }
                        break;
                    case 3076010:
                        if (var10.equals("data")) {
                            var11 = 5;
                        }
                        break;
                    case 3530753:
                        if (var10.equals("size")) {
                            var11 = 1;
                        }
                        break;
                    case 109780401:
                        if (var10.equals("style")) {
                            var11 = 3;
                        }
                }

                switch (var11) {
                    case 0:
                        var2 = var0.nextString().charAt(0);
                        break;
                    case 1:
                        var3 = var0.nextDouble();
                        break;
                    case 2:
                        var5 = var0.nextDouble();
                        break;
                    case 3:
                        var7 = var0.nextString();
                        break;
                    case 4:
                        var8 = var0.nextString();
                        break;
                    case 5:
                        var0.beginObject();

                        while (true) {
                            while (var0.hasNext()) {
                                if ("shapes".equals(var0.nextName())) {
                                    var0.beginArray();

                                    while (var0.hasNext()) {
                                        var9.add((voidd) bytee.This(var0, var1));
                                    }

                                    var0.endArray();
                                } else {
                                    var0.skipValue();
                                }
                            }

                            var0.endObject();
                            continue label53;
                        }
                    default:
                        var0.skipValue();
                }
            }

            var0.endObject();
            return new intt(var9, var2, var3, var5, var7, var8);
        }
    }
}
