package com.rd.dooo.inttt;

import android.util.JsonReader;

import com.rd.dooo.forr;
import com.rd.dooo.forrr.dooo.doo;
import com.rd.dooo.forrr.dooo.gotoo;

import java.io.IOException;

public class iff {
    public static gotoo This(JsonReader var0, forr var1) throws IOException {
        gotoo var2 = null;
        var0.beginObject();

        while (var0.hasNext()) {
            String var3 = var0.nextName();
            byte var4 = -1;
            switch (var3.hashCode()) {
                case 97:
                    if (var3.equals("a")) {
                        var4 = 0;
                    }
            }

            switch (var4) {
                case 0:
                    var2 = thing(var0, var1);
                    break;
                default:
                    var0.skipValue();
            }
        }

        var0.endObject();
        if (var2 == null) {
            return new gotoo((doo) null, (doo) null, (com.rd.dooo.forrr.dooo.iff) null, (com.rd.dooo.forrr.dooo.iff) null);
        } else {
            return var2;
        }
    }

    private static gotoo thing(JsonReader var0, forr var1) throws IOException {
        doo var2 = null;
        doo var3 = null;
        com.rd.dooo.forrr.dooo.iff var4 = null;
        com.rd.dooo.forrr.dooo.iff var5 = null;
        var0.beginObject();

        while (var0.hasNext()) {
            String var6 = var0.nextName();
            byte var7 = -1;
            switch (var6.hashCode()) {
                case 116:
                    if (var6.equals("t")) {
                        var7 = 3;
                    }
                    break;
                case 3261:
                    if (var6.equals("fc")) {
                        var7 = 0;
                    }
                    break;
                case 3664:
                    if (var6.equals("sc")) {
                        var7 = 1;
                    }
                    break;
                case 3684:
                    if (var6.equals("sw")) {
                        var7 = 2;
                    }
            }

            switch (var7) {
                case 0:
                    var2 = intt.mine(var0, var1);
                    break;
                case 1:
                    var3 = intt.mine(var0, var1);
                    break;
                case 2:
                    var4 = intt.This(var0, var1);
                    break;
                case 3:
                    var5 = intt.This(var0, var1);
                    break;
                default:
                    var0.skipValue();
            }
        }

        var0.endObject();
        return new gotoo(var2, var3, var4, var5);
    }
}
