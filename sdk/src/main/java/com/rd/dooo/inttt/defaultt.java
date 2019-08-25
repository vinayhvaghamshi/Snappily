package com.rd.dooo.inttt;

import android.util.JsonReader;

import com.rd.dooo.forr;
import com.rd.dooo.forrr.dooo.doo;
import com.rd.dooo.forrr.dooo.iff;
import com.rd.dooo.forrr.dooo.intt;
import com.rd.dooo.forrr.ifff.catchh;

import java.io.IOException;
import java.util.ArrayList;

class defaultt {
    static catchh This(JsonReader var0, forr var1) throws IOException {
        String var2 = null;
        doo var3 = null;
        iff var4 = null;
        intt var5 = null;
        com.rd.dooo.forrr.ifff.catchh.doo var6 = null;
        com.rd.dooo.forrr.ifff.catchh.iff var7 = null;
        iff var8 = null;
        ArrayList var9 = new ArrayList();

        while (true) {
            while (var0.hasNext()) {
                String var10 = var0.nextName();
                byte var11 = -1;
                switch (var10.hashCode()) {
                    case 99:
                        if (var10.equals("c")) {
                            var11 = 1;
                        }
                        break;
                    case 100:
                        if (var10.equals("d")) {
                            var11 = 6;
                        }
                        break;
                    case 111:
                        if (var10.equals("o")) {
                            var11 = 3;
                        }
                        break;
                    case 119:
                        if (var10.equals("w")) {
                            var11 = 2;
                        }
                        break;
                    case 3447:
                        if (var10.equals("lc")) {
                            var11 = 4;
                        }
                        break;
                    case 3454:
                        if (var10.equals("lj")) {
                            var11 = 5;
                        }
                        break;
                    case 3519:
                        if (var10.equals("nm")) {
                            var11 = 0;
                        }
                }

                switch (var11) {
                    case 0:
                        var2 = var0.nextString();
                        break;
                    case 1:
                        var3 = com.rd.dooo.inttt.intt.mine(var0, var1);
                        break;
                    case 2:
                        var4 = com.rd.dooo.inttt.intt.This(var0, var1);
                        break;
                    case 3:
                        var5 = com.rd.dooo.inttt.intt.thing(var0, var1);
                        break;
                    case 4:
                        var6 = com.rd.dooo.forrr.ifff.catchh.doo.values()[var0.nextInt() - 1];
                        break;
                    case 5:
                        var7 = com.rd.dooo.forrr.ifff.catchh.iff.values()[var0.nextInt() - 1];
                        break;
                    case 6:
                        var0.beginArray();

                        while (var0.hasNext()) {
                            String var12 = null;
                            iff var13 = null;
                            var0.beginObject();

                            byte var15;
                            while (var0.hasNext()) {
                                String var14 = var0.nextName();
                                var15 = -1;
                                switch (var14.hashCode()) {
                                    case 110:
                                        if (var14.equals("n")) {
                                            var15 = 0;
                                        }
                                        break;
                                    case 118:
                                        if (var14.equals("v")) {
                                            var15 = 1;
                                        }
                                }

                                switch (var15) {
                                    case 0:
                                        var12 = var0.nextString();
                                        break;
                                    case 1:
                                        var13 = com.rd.dooo.inttt.intt.This(var0, var1);
                                        break;
                                    default:
                                        var0.skipValue();
                                }
                            }

                            var0.endObject();
                            var15 = -1;
                            switch (var12.hashCode()) {
                                case 100:
                                    if (var12.equals("d")) {
                                        var15 = 1;
                                    }
                                    break;
                                case 103:
                                    if (var12.equals("g")) {
                                        var15 = 2;
                                    }
                                    break;
                                case 111:
                                    if (var12.equals("o")) {
                                        var15 = 0;
                                    }
                            }

                            switch (var15) {
                                case 0:
                                    var8 = var13;
                                    break;
                                case 1:
                                case 2:
                                    var9.add(var13);
                            }
                        }

                        var0.endArray();
                        if (var9.size() == 1) {
                            var9.add(var9.get(0));
                        }
                        break;
                    default:
                        var0.skipValue();
                }
            }

            return new catchh(var2, var8, var9, var3, var5, var4, var6, var7);
        }
    }
}
