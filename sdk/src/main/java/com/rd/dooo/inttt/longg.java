package com.rd.dooo.inttt;

import android.graphics.Color;
import android.util.JsonReader;
import android.util.JsonToken;

import com.rd.dooo.forrr.ifff.forr;
import com.rd.dooo.newww.neww;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class longg implements finallyy<forr> {
    private int This;

    public longg(int var1) {
        this.This = var1;
    }

    public forr This(JsonReader var1, float var2) throws IOException {
        ArrayList var3 = new ArrayList();
        boolean var4 = var1.peek() == JsonToken.BEGIN_ARRAY;
        if (var4) {
            var1.beginArray();
        }

        while (var1.hasNext()) {
            var3.add((float) var1.nextDouble());
        }

        if (var4) {
            var1.endArray();
        }

        if (this.This == -1) {
            this.This = var3.size() / 4;
        }

        float[] var5 = new float[this.This];
        int[] var6 = new int[this.This];
        int var7 = 0;
        int var8 = 0;

        for (int var9 = 0; var9 < this.This * 4; ++var9) {
            int var10 = var9 / 4;
            double var11 = (double) (Float) var3.get(var9);
            switch (var9 % 4) {
                case 0:
                    var5[var10] = (float) var11;
                    break;
                case 1:
                    var7 = (int) (var11 * 255.0D);
                    break;
                case 2:
                    var8 = (int) (var11 * 255.0D);
                    break;
                case 3:
                    int var13 = (int) (var11 * 255.0D);
                    var6[var10] = Color.argb(255, var7, var8, var13);
            }
        }

        forr var14 = new forr(var5, var6);
        this.This(var14, var3);
        return var14;
    }

    private void This(forr var1, List<Float> var2) {
        int var3 = this.This * 4;
        if (var2.size() > var3) {
            int var4 = (var2.size() - var3) / 2;
            double[] var5 = new double[var4];
            double[] var6 = new double[var4];
            int var7 = var3;

            int var8;
            for (var8 = 0; var7 < var2.size(); ++var7) {
                if (var7 % 2 == 0) {
                    var5[var8] = (double) (Float) var2.get(var7);
                } else {
                    var6[var8] = (double) (Float) var2.get(var7);
                    ++var8;
                }
            }

            for (var7 = 0; var7 < var1.of(); ++var7) {
                var8 = var1.thing()[var7];
                var8 = Color.argb(this.This((double) var1.This()[var7], var5, var6), Color.red(var8), Color.green(var8), Color.blue(var8));
                var1.thing()[var7] = var8;
            }

        }
    }

    private int This(double var1, double[] var3, double[] var4) {
        for (int var5 = 1; var5 < var3.length; ++var5) {
            double var6 = var3[var5 - 1];
            double var8 = var3[var5];
            if (var3[var5] >= var1) {
                double var10 = (var1 - var6) / (var8 - var6);
                return (int) (255.0D * neww.This(var4[var5 - 1], var4[var5], var10));
            }
        }

        return (int) (255.0D * var4[var4.length - 1]);
    }

    @Override
    public forr thing(JsonReader var1, float var2) throws IOException {
        ArrayList var3 = new ArrayList();
        boolean var4 = var1.peek() == JsonToken.BEGIN_ARRAY;
        if (var4) {
            var1.beginArray();
        }

        while (var1.hasNext()) {
            var3.add((float) var1.nextDouble());
        }

        if (var4) {
            var1.endArray();
        }

        if (this.This == -1) {
            this.This = var3.size() / 4;
        }

        float[] var5 = new float[this.This];
        int[] var6 = new int[this.This];
        int var7 = 0;
        int var8 = 0;

        for (int var9 = 0; var9 < this.This * 4; ++var9) {
            int var10 = var9 / 4;
            double var11 = (double) (Float) var3.get(var9);
            switch (var9 % 4) {
                case 0:
                    var5[var10] = (float) var11;
                    break;
                case 1:
                    var7 = (int) (var11 * 255.0D);
                    break;
                case 2:
                    var8 = (int) (var11 * 255.0D);
                    break;
                case 3:
                    int var13 = (int) (var11 * 255.0D);
                    var6[var10] = Color.argb(255, var7, var8, var13);
            }
        }

        forr var14 = new forr(var5, var6);
        this.This(var14, var3);
        return var14;
    }
}
