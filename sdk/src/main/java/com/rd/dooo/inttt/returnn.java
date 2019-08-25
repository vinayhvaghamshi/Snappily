package com.rd.dooo.inttt;

import android.util.JsonReader;
import android.util.JsonToken;

import com.rd.dooo.tryyy.intt;

import java.io.IOException;

public class returnn implements finallyy<intt> {
    public static final returnn This = new returnn();

    private returnn() {
    }

    public intt This(JsonReader var1, float var2) throws IOException {
        boolean var3 = var1.peek() == JsonToken.BEGIN_ARRAY;
        if (var3) {
            var1.beginArray();
        }

        float var4 = (float) var1.nextDouble();
        float var5 = (float) var1.nextDouble();

        while (var1.hasNext()) {
            var1.skipValue();
        }

        if (var3) {
            var1.endArray();
        }

        return new intt(var4 / 100.0F * var2, var5 / 100.0F * var2);
    }

    @Override
    public intt thing(JsonReader var1, float var2) throws IOException {
        boolean var3 = var1.peek() == JsonToken.BEGIN_ARRAY;
        if (var3) {
            var1.beginArray();
        }

        float var4 = (float) var1.nextDouble();
        float var5 = (float) var1.nextDouble();

        while (var1.hasNext()) {
            var1.skipValue();
        }

        if (var3) {
            var1.endArray();
        }

        return new intt(var4 / 100.0F * var2, var5 / 100.0F * var2);
    }
}
