package com.rd.dooo.inttt;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;

import com.rd.dooo.forrr.doo;
import com.rd.dooo.forrr.ifff.longg;
import com.rd.dooo.newww.neww;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class staticc implements finallyy<longg> {
    public static final staticc This = new staticc();

    private staticc() {
    }

    public longg This(JsonReader var1, float var2) throws IOException {
        if (var1.peek() == JsonToken.BEGIN_ARRAY) {
            var1.beginArray();
        }

        boolean var3 = false;
        List var4 = null;
        List var5 = null;
        List var6 = null;
        var1.beginObject();

        while (var1.hasNext()) {
            String var7 = var1.nextName();
            byte var8 = -1;
            switch (var7.hashCode()) {
                case 99:
                    if (var7.equals("c")) {
                        var8 = 0;
                    }
                    break;
                case 105:
                    if (var7.equals("i")) {
                        var8 = 2;
                    }
                    break;
                case 111:
                    if (var7.equals("o")) {
                        var8 = 3;
                    }
                    break;
                case 118:
                    if (var7.equals("v")) {
                        var8 = 1;
                    }
            }

            switch (var8) {
                case 0:
                    var3 = var1.nextBoolean();
                    break;
                case 1:
                    var4 = catchh.This(var1, var2);
                    break;
                case 2:
                    var5 = catchh.This(var1, var2);
                    break;
                case 3:
                    var6 = catchh.This(var1, var2);
            }
        }

        var1.endObject();
        if (var1.peek() == JsonToken.END_ARRAY) {
            var1.endArray();
        }

        if (var4 != null && var5 != null && var6 != null) {
            if (var4.isEmpty()) {
                return new longg(new PointF(), false, new ArrayList<doo>());
            } else {
                int var17 = var4.size();
                PointF var18 = (PointF) var4.get(0);
                ArrayList var10 = new ArrayList(var17);

                PointF var12;
                PointF var13;
                PointF var14;
                PointF var15;
                for (int var11 = 1; var11 < var17; ++var11) {
                    var18 = (PointF) var4.get(var11);
                    var12 = (PointF) var4.get(var11 - 1);
                    var13 = (PointF) var6.get(var11 - 1);
                    var14 = (PointF) var5.get(var11);
                    var15 = neww.This(var12, var13);
                    PointF var16 = neww.This(var18, var14);
                    var10.add(new doo(var15, var16, var18));
                }

                if (var3) {
                    var18 = (PointF) var4.get(0);
                    PointF var19 = (PointF) var4.get(var17 - 1);
                    var12 = (PointF) var6.get(var17 - 1);
                    var13 = (PointF) var5.get(0);
                    var14 = neww.This(var19, var12);
                    var15 = neww.This(var18, var13);
                    var10.add(new doo(var14, var15, var18));
                }

                return new longg(var18, var3, var10);
            }
        } else {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
    }

    @Override
    public longg thing(JsonReader var1, float var2) throws IOException {
        if (var1.peek() == JsonToken.BEGIN_ARRAY) {
            var1.beginArray();
        }

        boolean var3 = false;
        List var4 = null;
        List var5 = null;
        List var6 = null;
        var1.beginObject();

        while (var1.hasNext()) {
            String var7 = var1.nextName();
            byte var8 = -1;
            switch (var7.hashCode()) {
                case 99:
                    if (var7.equals("c")) {
                        var8 = 0;
                    }
                    break;
                case 105:
                    if (var7.equals("i")) {
                        var8 = 2;
                    }
                    break;
                case 111:
                    if (var7.equals("o")) {
                        var8 = 3;
                    }
                    break;
                case 118:
                    if (var7.equals("v")) {
                        var8 = 1;
                    }
            }

            switch (var8) {
                case 0:
                    var3 = var1.nextBoolean();
                    break;
                case 1:
                    var4 = catchh.This(var1, var2);
                    break;
                case 2:
                    var5 = catchh.This(var1, var2);
                    break;
                case 3:
                    var6 = catchh.This(var1, var2);
            }
        }

        var1.endObject();
        if (var1.peek() == JsonToken.END_ARRAY) {
            var1.endArray();
        }

        if (var4 != null && var5 != null && var6 != null) {
            if (var4.isEmpty()) {
                return new longg(new PointF(), false, new ArrayList<doo>());
            } else {
                int var17 = var4.size();
                PointF var18 = (PointF) var4.get(0);
                ArrayList var10 = new ArrayList(var17);

                PointF var12;
                PointF var13;
                PointF var14;
                PointF var15;
                for (int var11 = 1; var11 < var17; ++var11) {
                    var18 = (PointF) var4.get(var11);
                    var12 = (PointF) var4.get(var11 - 1);
                    var13 = (PointF) var6.get(var11 - 1);
                    var14 = (PointF) var5.get(var11);
                    var15 = neww.This(var12, var13);
                    PointF var16 = neww.This(var18, var14);
                    var10.add(new doo(var15, var16, var18));
                }

                if (var3) {
                    var18 = (PointF) var4.get(0);
                    PointF var19 = (PointF) var4.get(var17 - 1);
                    var12 = (PointF) var6.get(var17 - 1);
                    var13 = (PointF) var5.get(0);
                    var14 = neww.This(var19, var12);
                    var15 = neww.This(var18, var13);
                    var10.add(new doo(var14, var15, var18));
                }

                return new longg(var18, var3, var10);
            }
        } else {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
    }
}
