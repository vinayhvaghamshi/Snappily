package com.rd.dooo.inttt;

import android.util.JsonReader;

import com.rd.dooo.forrr.iff;

import java.io.IOException;

public class casee implements finallyy<iff> {
    public static final casee This = new casee();

    private casee() {
    }

    public iff This(JsonReader var1, float var2) throws IOException {
        String var3 = null;
        String var4 = null;
        double var5 = 0.0D;
        int var7 = 0;
        int var8 = 0;
        double var9 = 0.0D;
        double var11 = 0.0D;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        boolean var16 = true;
        var1.beginObject();

        while (var1.hasNext()) {
            String var17 = var1.nextName();
            byte var18 = -1;
            switch (var17.hashCode()) {
                case 102:
                    if (var17.equals("f")) {
                        var18 = 1;
                    }
                    break;
                case 106:
                    if (var17.equals("j")) {
                        var18 = 3;
                    }
                    break;
                case 115:
                    if (var17.equals("s")) {
                        var18 = 2;
                    }
                    break;
                case 116:
                    if (var17.equals("t")) {
                        var18 = 0;
                    }
                    break;
                case 3261:
                    if (var17.equals("fc")) {
                        var18 = 7;
                    }
                    break;
                case 3452:
                    if (var17.equals("lh")) {
                        var18 = 5;
                    }
                    break;
                case 3463:
                    if (var17.equals("ls")) {
                        var18 = 6;
                    }
                    break;
                case 3543:
                    if (var17.equals("of")) {
                        var18 = 10;
                    }
                    break;
                case 3664:
                    if (var17.equals("sc")) {
                        var18 = 8;
                    }
                    break;
                case 3684:
                    if (var17.equals("sw")) {
                        var18 = 9;
                    }
                    break;
                case 3710:
                    if (var17.equals("tr")) {
                        var18 = 4;
                    }
            }

            switch (var18) {
                case 0:
                    var3 = var1.nextString();
                    break;
                case 1:
                    var4 = var1.nextString();
                    break;
                case 2:
                    var5 = var1.nextDouble();
                    break;
                case 3:
                    var7 = var1.nextInt();
                    break;
                case 4:
                    var8 = var1.nextInt();
                    break;
                case 5:
                    var9 = var1.nextDouble();
                    break;
                case 6:
                    var11 = var1.nextDouble();
                    break;
                case 7:
                    var13 = catchh.This(var1);
                    break;
                case 8:
                    var14 = catchh.This(var1);
                    break;
                case 9:
                    var15 = var1.nextInt();
                    break;
                case 10:
                    var16 = var1.nextBoolean();
                    break;
                default:
                    var1.skipValue();
            }
        }

        var1.endObject();
        return new iff(var3, var4, var5, var7, var8, var9, var11, var13, var14, var15, var16);
    }

    @Override
    public iff thing(JsonReader var1, float var2) throws IOException {
        String var3 = null;
        String var4 = null;
        double var5 = 0.0D;
        int var7 = 0;
        int var8 = 0;
        double var9 = 0.0D;
        double var11 = 0.0D;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        boolean var16 = true;
        var1.beginObject();

        while (var1.hasNext()) {
            String var17 = var1.nextName();
            byte var18 = -1;
            switch (var17.hashCode()) {
                case 102:
                    if (var17.equals("f")) {
                        var18 = 1;
                    }
                    break;
                case 106:
                    if (var17.equals("j")) {
                        var18 = 3;
                    }
                    break;
                case 115:
                    if (var17.equals("s")) {
                        var18 = 2;
                    }
                    break;
                case 116:
                    if (var17.equals("t")) {
                        var18 = 0;
                    }
                    break;
                case 3261:
                    if (var17.equals("fc")) {
                        var18 = 7;
                    }
                    break;
                case 3452:
                    if (var17.equals("lh")) {
                        var18 = 5;
                    }
                    break;
                case 3463:
                    if (var17.equals("ls")) {
                        var18 = 6;
                    }
                    break;
                case 3543:
                    if (var17.equals("of")) {
                        var18 = 10;
                    }
                    break;
                case 3664:
                    if (var17.equals("sc")) {
                        var18 = 8;
                    }
                    break;
                case 3684:
                    if (var17.equals("sw")) {
                        var18 = 9;
                    }
                    break;
                case 3710:
                    if (var17.equals("tr")) {
                        var18 = 4;
                    }
            }

            switch (var18) {
                case 0:
                    var3 = var1.nextString();
                    break;
                case 1:
                    var4 = var1.nextString();
                    break;
                case 2:
                    var5 = var1.nextDouble();
                    break;
                case 3:
                    var7 = var1.nextInt();
                    break;
                case 4:
                    var8 = var1.nextInt();
                    break;
                case 5:
                    var9 = var1.nextDouble();
                    break;
                case 6:
                    var11 = var1.nextDouble();
                    break;
                case 7:
                    var13 = catchh.This(var1);
                    break;
                case 8:
                    var14 = catchh.This(var1);
                    break;
                case 9:
                    var15 = var1.nextInt();
                    break;
                case 10:
                    var16 = var1.nextBoolean();
                    break;
                default:
                    var1.skipValue();
            }
        }

        var1.endObject();
        return new iff(var3, var4, var5, var7, var8, var9, var11, var13, var14, var15, var16);
    }
}
