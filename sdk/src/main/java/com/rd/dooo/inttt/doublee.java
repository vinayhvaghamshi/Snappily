package com.rd.dooo.inttt;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;

import java.io.IOException;

public class doublee implements finallyy<PointF> {
    public static final doublee This = new doublee();

    private doublee() {
    }

    public PointF This(JsonReader var1, float var2) throws IOException {
        JsonToken var3 = var1.peek();
        if (var3 == JsonToken.BEGIN_ARRAY) {
            return catchh.thing(var1, var2);
        } else if (var3 == JsonToken.BEGIN_OBJECT) {
            return catchh.thing(var1, var2);
        } else if (var3 != JsonToken.NUMBER) {
            throw new IllegalArgumentException("Cannot convert json to point. Next token is " + var3);
        } else {
            PointF var4 = new PointF((float) var1.nextDouble() * var2, (float) var1.nextDouble() * var2);

            while (var1.hasNext()) {
                var1.skipValue();
            }

            return var4;
        }
    }

    @Override
    public PointF thing(JsonReader var1, float var2) throws IOException {
        JsonToken var3 = var1.peek();
        if (var3 == JsonToken.BEGIN_ARRAY) {
            return catchh.thing(var1, var2);
        } else if (var3 == JsonToken.BEGIN_OBJECT) {
            return catchh.thing(var1, var2);
        } else if (var3 != JsonToken.NUMBER) {
            throw new IllegalArgumentException("Cannot convert json to point. Next token is " + var3);
        } else {
            PointF var4 = new PointF((float) var1.nextDouble() * var2, (float) var1.nextDouble() * var2);

            while (var1.hasNext()) {
                var1.skipValue();
            }

            return var4;
        }
    }
}
