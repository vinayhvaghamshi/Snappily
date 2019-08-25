package com.rd.dooo.inttt;

import android.graphics.Color;
import android.util.JsonReader;
import android.util.JsonToken;

import java.io.IOException;

public class tryy implements finallyy<Integer> {
    public static final tryy This = new tryy();

    private tryy() {
    }

    public Integer This(JsonReader var1, float var2) throws IOException {
        boolean var3 = var1.peek() == JsonToken.BEGIN_ARRAY;
        if (var3) {
            var1.beginArray();
        }

        double var4 = var1.nextDouble();
        double var6 = var1.nextDouble();
        double var8 = var1.nextDouble();
        double var10 = var1.nextDouble();
        if (var3) {
            var1.endArray();
        }

        if (var4 <= 1.0D && var6 <= 1.0D && var8 <= 1.0D && var10 <= 1.0D) {
            var4 *= 255.0D;
            var6 *= 255.0D;
            var8 *= 255.0D;
            var10 *= 255.0D;
        }

        return Color.argb((int) var10, (int) var4, (int) var6, (int) var8);
    }

    @Override
    public Integer thing(JsonReader var1, float var2) throws IOException {
        boolean var3 = var1.peek() == JsonToken.BEGIN_ARRAY;
        if (var3) {
            var1.beginArray();
        }

        double var4 = var1.nextDouble();
        double var6 = var1.nextDouble();
        double var8 = var1.nextDouble();
        double var10 = var1.nextDouble();
        if (var3) {
            var1.endArray();
        }

        if (var4 <= 1.0D && var6 <= 1.0D && var8 <= 1.0D && var10 <= 1.0D) {
            var4 *= 255.0D;
            var6 *= 255.0D;
            var8 *= 255.0D;
            var10 *= 255.0D;
        }

        return Color.argb((int) var10, (int) var4, (int) var6, (int) var8);
    }
}
