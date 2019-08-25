package com.rd.dooo.inttt;

import android.util.JsonReader;

import com.rd.dooo.forr;
import com.rd.dooo.forrr.dooo.iff;
import com.rd.dooo.forrr.dooo.intt;
import com.rd.dooo.forrr.ifff.neww;
import com.rd.dooo.forrr.ifff.tryy;
import com.rd.dooo.forrr.ifff.catchh.doo;

import java.io.IOException;
import java.util.ArrayList;

class voidd {
    static neww This(JsonReader var0, forr var1) throws IOException {
        String var2 = null;
        com.rd.dooo.forrr.dooo.forr var3 = null;
        intt var4 = null;
        tryy var5 = null;
        com.rd.dooo.forrr.dooo.tryy var6 = null;
        com.rd.dooo.forrr.dooo.tryy var7 = null;
        iff var8 = null;
        doo var9 = null;
        com.rd.dooo.forrr.ifff.catchh.iff var10 = null;
        iff var11 = null;
        ArrayList var12 = new ArrayList();

        while (true) {
            label120:
            while (var0.hasNext()) {
                String var13 = var0.nextName();
                byte var14 = -1;
                switch (var13.hashCode()) {
                    case 100:
                        if (var13.equals("d")) {
                            var14 = 9;
                        }
                        break;
                    case 101:
                        if (var13.equals("e")) {
                            var14 = 5;
                        }
                        break;
                    case 103:
                        if (var13.equals("g")) {
                            var14 = 1;
                        }
                        break;
                    case 111:
                        if (var13.equals("o")) {
                            var14 = 2;
                        }
                        break;
                    case 115:
                        if (var13.equals("s")) {
                            var14 = 4;
                        }
                        break;
                    case 116:
                        if (var13.equals("t")) {
                            var14 = 3;
                        }
                        break;
                    case 119:
                        if (var13.equals("w")) {
                            var14 = 6;
                        }
                        break;
                    case 3447:
                        if (var13.equals("lc")) {
                            var14 = 7;
                        }
                        break;
                    case 3454:
                        if (var13.equals("lj")) {
                            var14 = 8;
                        }
                        break;
                    case 3519:
                        if (var13.equals("nm")) {
                            var14 = 0;
                        }
                }

                String var16;
                switch (var14) {
                    case 0:
                        var2 = var0.nextString();
                        break;
                    case 1:
                        int var15 = -1;
                        var0.beginObject();

                        while (var0.hasNext()) {
                            var16 = var0.nextName();
                            byte var20 = -1;
                            switch (var16.hashCode()) {
                                case 107:
                                    if (var16.equals("k")) {
                                        var20 = 1;
                                    }
                                    break;
                                case 112:
                                    if (var16.equals("p")) {
                                        var20 = 0;
                                    }
                            }

                            switch (var20) {
                                case 0:
                                    var15 = var0.nextInt();
                                    break;
                                case 1:
                                    var3 = com.rd.dooo.inttt.intt.This(var0, var1, var15);
                                    break;
                                default:
                                    var0.skipValue();
                            }
                        }

                        var0.endObject();
                        break;
                    case 2:
                        var4 = com.rd.dooo.inttt.intt.thing(var0, var1);
                        break;
                    case 3:
                        var5 = var0.nextInt() == 1 ? tryy.Linear : tryy.Radial;
                        break;
                    case 4:
                        var6 = com.rd.dooo.inttt.intt.of(var0, var1);
                        break;
                    case 5:
                        var7 = com.rd.dooo.inttt.intt.of(var0, var1);
                        break;
                    case 6:
                        var8 = com.rd.dooo.inttt.intt.This(var0, var1);
                        break;
                    case 7:
                        var9 = doo.values()[var0.nextInt() - 1];
                        break;
                    case 8:
                        var10 = com.rd.dooo.forrr.ifff.catchh.iff.values()[var0.nextInt() - 1];
                        break;
                    case 9:
                        var0.beginArray();

                        while (true) {
                            while (var0.hasNext()) {
                                var16 = null;
                                iff var17 = null;
                                var0.beginObject();

                                while (var0.hasNext()) {
                                    String var18 = var0.nextName();
                                    byte var19 = -1;
                                    switch (var18.hashCode()) {
                                        case 110:
                                            if (var18.equals("n")) {
                                                var19 = 0;
                                            }
                                            break;
                                        case 118:
                                            if (var18.equals("v")) {
                                                var19 = 1;
                                            }
                                    }

                                    switch (var19) {
                                        case 0:
                                            var16 = var0.nextString();
                                            break;
                                        case 1:
                                            var17 = com.rd.dooo.inttt.intt.This(var0, var1);
                                            break;
                                        default:
                                            var0.skipValue();
                                    }
                                }

                                var0.endObject();
                                if (var16.equals("o")) {
                                    var11 = var17;
                                } else if (var16.equals("d") || var16.equals("g")) {
                                    var12.add(var17);
                                }
                            }

                            var0.endArray();
                            if (var12.size() == 1) {
                                var12.add(var12.get(0));
                            }
                            continue label120;
                        }
                    default:
                        var0.skipValue();
                }
            }

            return new neww(var2, var5, var3, var4, var6, var7, var8, var9, var10, var12, var11);
        }
    }
}
