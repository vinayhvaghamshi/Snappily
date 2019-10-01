package com.rd.dooo.inttt;


import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import com.rd.dooo.forr;
import com.rd.dooo.forrr.dooo.charr;
import com.rd.dooo.forrr.dooo.iff;
import com.rd.dooo.forrr.dooo.neww;
import com.rd.dooo.forrr.dooo.thisss;
import com.rd.dooo.newww.tryy;
import java.io.IOException;
import java.util.ArrayList;

public class doo {
    public static neww This(JsonReader var0, forr var1) throws IOException {
        ArrayList var2 = new ArrayList();
        if (var0.peek() == JsonToken.BEGIN_ARRAY) {
            var0.beginArray();

            while(var0.hasNext()) {
                var2.add(throww.This(var0, var1));
            }

            var0.endArray();
            constt.This(var2);
        } else {
            var2.add(new com.rd.dooo.tryyy.doo(catchh.thing(var0, tryy.This())));
        }

        return new neww(var2);
    }

    static thisss<PointF, PointF> thing(JsonReader var0, forr var1) throws IOException {
        neww var2 = null;
        iff var3 = null;
        iff var4 = null;
        boolean var5 = false;
        var0.beginObject();

        while(var0.peek() != JsonToken.END_OBJECT) {
            String var6 = var0.nextName();
            byte var7 = -1;
            switch(var6.hashCode()) {
                case 107:
                    if (var6.equals("k")) {
                        var7 = 0;
                    }
                    break;
                case 120:
                    if (var6.equals("x")) {
                        var7 = 1;
                    }
                    break;
                case 121:
                    if (var6.equals("y")) {
                        var7 = 2;
                    }
            }

            switch(var7) {
                case 0:
                    var2 = This(var0, var1);
                    break;
                case 1:
                    if (var0.peek() == JsonToken.STRING) {
                        var5 = true;
                        var0.skipValue();
                    } else {
                        var3 = intt.This(var0, var1);
                    }
                    break;
                case 2:
                    if (var0.peek() == JsonToken.STRING) {
                        var5 = true;
                        var0.skipValue();
                    } else {
                        var4 = intt.This(var0, var1);
                    }
                    break;
                default:
                    var0.skipValue();
            }
        }

        var0.endObject();
        if (var5) {
            var1.This("Lottie doesn't support expressions.");
        }

        if (var2 != null) {
            return var2;
        } else {
            return new charr(var3, var4);
        }
    }
}
