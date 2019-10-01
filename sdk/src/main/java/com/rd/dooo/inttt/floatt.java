package com.rd.dooo.inttt;

import com.rd.dooo.iff;

import java.io.IOException;

import android.graphics.Rect;

import java.util.Map;

import android.util.SparseArray;

import com.rd.dooo.neww;

import java.util.List;
import java.util.HashMap;

import com.rd.dooo.forrr.forrr.intt;

import java.util.ArrayList;

import android.util.LongSparseArray;

import com.rd.dooo.newww.tryy;
import com.rd.dooo.forr;

import android.util.JsonReader;

public class floatt {
    public static forr This(final JsonReader jsonReader) throws IOException {
        final float this1 = tryy.This();
        float n = 0.0f;
        float n2 = 0.0f;
        float n3 = 0.0f;
        final LongSparseArray<intt> longSparseArray = new LongSparseArray<>();
        final ArrayList<intt> list = new ArrayList<intt>();
        int nextInt = 0;
        int nextInt2 = 0;
        final HashMap<String, List<intt>> hashMap = new HashMap<String, List<intt>>();
        final HashMap<String, neww> hashMap2 = new HashMap<String, neww>();
        final HashMap<String, com.rd.dooo.forrr.forr> hashMap3 = new HashMap<String, com.rd.dooo.forrr.forr>();
        final SparseArray<com.rd.dooo.forrr.intt> sparseArray = new SparseArray<>();
        final forr for1 = new forr();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            final String nextName = jsonReader.nextName();
            switch (nextName) {
                case "w": {
                    nextInt = jsonReader.nextInt();
                    continue;
                }
                case "h": {
                    nextInt2 = jsonReader.nextInt();
                    continue;
                }
                case "ip": {
                    n = (float) jsonReader.nextDouble();
                    continue;
                }
                case "op": {
                    n2 = (float) jsonReader.nextDouble() - 0.01f;
                    continue;
                }
                case "fr": {
                    n3 = (float) jsonReader.nextDouble();
                    continue;
                }
                case "v": {
                    final String[] split = jsonReader.nextString().split("\\.");
                    if (!tryy.This(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2]), 4, 4, 0)) {
                        for1.This("Lottie only supports bodymovin >= 4.4.0");
                        continue;
                    }
                    continue;
                }
                case "layers": {
                    This(jsonReader, for1, list, longSparseArray);
                    continue;
                }
                case "assets": {
                    This(jsonReader, for1, hashMap, hashMap2);
                    continue;
                }
                case "fonts": {
                    This(jsonReader, hashMap3);
                    continue;
                }
                case "chars": {
                    This(jsonReader, for1, sparseArray);
                    continue;
                }
                default: {
                    jsonReader.skipValue();
                    continue;
                }
            }
        }
        jsonReader.endObject();
        for1.This(new Rect(0, 0, (int) (nextInt * this1), (int) (nextInt2 * this1)), n, n2, n3, list, (LongSparseArray<intt>) longSparseArray, hashMap, hashMap2, (SparseArray<com.rd.dooo.forrr.intt>) sparseArray, hashMap3);
        return for1;
    }

    private static void This(final JsonReader jsonReader, final forr for1, final List<intt> list, final LongSparseArray<intt> longSparseArray) throws IOException {
        int i = 0;
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            final intt this1 = finall.This(jsonReader, for1);
            if (this1.V() == intt.doo.Image) {
                ++i;
            }
            list.add(this1);
            longSparseArray.put(this1.I(), this1);
            if (i > 4) {
                iff.This("You have " + i + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        jsonReader.endArray();
    }

    private static void This(final JsonReader jsonReader, final forr for1, final Map<String, List<intt>> map, final Map<String, neww> map2) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            String nextString = null;
            final ArrayList<intt> list = new ArrayList<intt>();
            final LongSparseArray<intt> longSparseArray = new LongSparseArray<>();
            int nextInt = 0;
            int nextInt2 = 0;
            String nextString2 = null;
            String nextString3 = null;
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                final String nextName = jsonReader.nextName();
                switch (nextName) {
                    case "id": {
                        nextString = jsonReader.nextString();
                        continue;
                    }
                    case "layers": {
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            final intt this1 = finall.This(jsonReader, for1);
                            longSparseArray.put(this1.I(), this1);
                            list.add(this1);
                        }
                        jsonReader.endArray();
                        continue;
                    }
                    case "w": {
                        nextInt = jsonReader.nextInt();
                        continue;
                    }
                    case "h": {
                        nextInt2 = jsonReader.nextInt();
                        continue;
                    }
                    case "p": {
                        nextString2 = jsonReader.nextString();
                        continue;
                    }
                    case "u": {
                        nextString3 = jsonReader.nextString();
                        continue;
                    }
                    default: {
                        jsonReader.skipValue();
                        continue;
                    }
                }
            }
            jsonReader.endObject();
            if (nextString2 != null) {
                final neww new1 = new neww(nextInt, nextInt2, nextString, nextString2, nextString3);
                map2.put(new1.of(), new1);
            } else {
                map.put(nextString, list);
            }
        }
        jsonReader.endArray();
    }

    private static void This(final JsonReader jsonReader, final Map<String, com.rd.dooo.forrr.forr> map) throws IOException {
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            final String nextName = jsonReader.nextName();
            switch (nextName) {
                case "list": {
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        final com.rd.dooo.forrr.forr this1 = gotoo.This(jsonReader);
                        map.put(this1.This(), this1);
                    }
                    jsonReader.endArray();
                    continue;
                }
                default: {
                    jsonReader.skipValue();
                    continue;
                }
            }
        }
        jsonReader.endObject();
    }

    private static void This(final JsonReader jsonReader, final forr for1, final SparseArray<com.rd.dooo.forrr.intt> sparseArray) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            final com.rd.dooo.forrr.intt this1 = elsee.This(jsonReader, for1);
            sparseArray.put(this1.hashCode(), this1);
        }
        jsonReader.endArray();
    }
}
