package com.rd.dooo.inttt;

import android.graphics.Color;
import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

class catchh {
    static int This(JsonReader var0) throws IOException {
        var0.beginArray();
        int var1 = (int) (var0.nextDouble() * 255.0D);
        int var2 = (int) (var0.nextDouble() * 255.0D);
        int var3 = (int) (var0.nextDouble() * 255.0D);

        while (var0.hasNext()) {
            var0.skipValue();
        }

        var0.endArray();
        return Color.argb(255, var1, var2, var3);
    }

    static List<PointF> This(JsonReader var0, float var1) throws IOException {
        ArrayList var2 = new ArrayList();
        var0.beginArray();

        while (var0.peek() == JsonToken.BEGIN_ARRAY) {
            var0.beginArray();
            var2.add(thing(var0, var1));
            var0.endArray();
        }

        var0.endArray();
        return var2;
    }

    static PointF thing(final JsonReader jsonReader, final float n) throws IOException {
        if (jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
            return darkness(jsonReader, n);
        } else if (jsonReader.peek().equals(JsonToken.NUMBER)) {
            return of(jsonReader, n);
        } else if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
            return I(jsonReader, n);
        } else {
            throw new IllegalArgumentException("Unknown point starts with " + jsonReader.peek());
        }
        /*switch (var0.peek().ordinal()) {
            case 1:
                return of(var0, var1);
            case 2:
                return darkness(var0, var1);
            case 3:
                return I(var0, var1);
            default:
                throw new IllegalArgumentException("Unknown point starts with " + var0.peek());
        }*/
    }

    private static PointF of(JsonReader var0, float var1) throws IOException {
        float var2 = (float) var0.nextDouble();
        float var3 = (float) var0.nextDouble();

        while (var0.hasNext()) {
            var0.skipValue();
        }

        return new PointF(var2 * var1, var3 * var1);
    }

    private static PointF darkness(JsonReader var0, float var1) throws IOException {
        var0.beginArray();
        float var2 = (float) var0.nextDouble();
        float var3 = (float) var0.nextDouble();

        while (var0.peek() != JsonToken.END_ARRAY) {
            var0.skipValue();
        }

        var0.endArray();
        return new PointF(var2 * var1, var3 * var1);
    }

    private static PointF I(JsonReader var0, float var1) throws IOException {
        float var2 = 0.0F;
        float var3 = 0.0F;
        var0.beginObject();

        while (var0.hasNext()) {
            String var4 = var0.nextName();
            byte var5 = -1;
            switch (var4.hashCode()) {
                case 120:
                    if (var4.equals("x")) {
                        var5 = 0;
                    }
                    break;
                case 121:
                    if (var4.equals("y")) {
                        var5 = 1;
                    }
            }

            switch (var5) {
                case 0:
                    var2 = thing(var0);
                    break;
                case 1:
                    var3 = thing(var0);
                    break;
                default:
                    var0.skipValue();
            }
        }

        var0.endObject();
        return new PointF(var2 * var1, var3 * var1);
    }

    static float thing(JsonReader jsonReader) throws IOException {
        JsonToken peek = jsonReader.peek();
        if (peek.equals(JsonToken.BEGIN_ARRAY)) {
            jsonReader.beginArray();
            final float n = (float) jsonReader.nextDouble();
            while (jsonReader.hasNext()) {
                jsonReader.skipValue();
            }
            jsonReader.endArray();
            return n;
        } else if (peek.equals(JsonToken.NUMBER)) {
            return (float) jsonReader.nextDouble();
        } else {
            throw new IllegalArgumentException("Unknown value for token of type " + peek);
        }
        /*switch (var1.ordinal()) {
            case 1:
                return (float) var0.nextDouble();
            case 2:
                var0.beginArray();
                float var2 = (float) var0.nextDouble();

                while (var0.hasNext()) {
                    var0.skipValue();
                }

                var0.endArray();
                return var2;
            default:
                throw new IllegalArgumentException("Unknown value for token of type " + var1);
        }*/
    }
}
