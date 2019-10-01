package com.rd.dooo.inttt;

import java.io.IOException;
import java.util.List;

import android.view.animation.Interpolator;

import com.rd.dooo.tryyy.doo;

import android.graphics.Color;

import com.rd.dooo.newww.tryy;
import com.rd.dooo.forrr.ifff.bytee;

import java.util.ArrayList;

import android.util.JsonReader;
import android.graphics.Rect;

import com.rd.dooo.forrr.dooo.iff;
import com.rd.dooo.forrr.dooo.gotoo;
import com.rd.dooo.forrr.dooo.elsee;
import com.rd.dooo.forrr.dooo.longg;

import java.util.Collections;

import com.rd.dooo.forrr.forrr.intt;
import com.rd.dooo.forr;

public class finall {
    public static intt This(final forr for1) {
        final Rect thing = for1.thing();
        return new intt(new ArrayList<com.rd.dooo.forrr.ifff.iff>(), for1, "__container", -1L, intt.doo.PreComp, -1L, null, new ArrayList<bytee>(), new longg(), 0, 0, 0, 0.0f, 0.0f, thing.width(), thing.height(), null, null, new ArrayList<com.rd.dooo.tryyy.doo<Float>>(), intt.iff.None, null);
    }

    public static intt This(final JsonReader jsonReader, final forr for1) throws IOException {
        String nextString = null;
        intt.doo unknown = null;
        String nextString2 = null;
        long n = 0L;
        int n2 = 0;
        int n3 = 0;
        int color = 0;
        int n4 = 0;
        int n5 = 0;
        long n6 = -1L;
        float n7 = 1.0f;
        float n8 = 0.0f;
        float n9 = 0.0f;
        float n10 = 0.0f;
        Object nextString3 = null;
        intt.iff none = intt.iff.None;
        longg this1 = null;
        elsee acknowledge = null;
        gotoo this2 = null;
        iff this3 = null;
        final ArrayList<bytee> list = new ArrayList<bytee>();
        final ArrayList<com.rd.dooo.forrr.ifff.iff> list2 = new ArrayList<com.rd.dooo.forrr.ifff.iff>();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            final String nextName = jsonReader.nextName();
            switch (nextName) {
                case "nm": {
                    nextString = jsonReader.nextString();
                    continue;
                }
                case "ind": {
                    n = jsonReader.nextInt();
                    continue;
                }
                case "refId": {
                    nextString2 = jsonReader.nextString();
                    continue;
                }
                case "ty": {
                    final int nextInt = jsonReader.nextInt();
                    if (nextInt < intt.doo.Unknown.ordinal()) {
                        unknown = intt.doo.values()[nextInt];
                        continue;
                    }
                    unknown = intt.doo.Unknown;
                    continue;
                }
                case "parent": {
                    n6 = jsonReader.nextInt();
                    continue;
                }
                case "sw": {
                    n2 = (int) (jsonReader.nextInt() * tryy.This());
                    continue;
                }
                case "sh": {
                    n3 = (int) (jsonReader.nextInt() * tryy.This());
                    continue;
                }
                case "sc": {
                    color = Color.parseColor(jsonReader.nextString());
                    continue;
                }
                case "ks": {
                    this1 = com.rd.dooo.inttt.forr.This(jsonReader, for1);
                    continue;
                }
                case "tt": {
                    none = intt.iff.values()[jsonReader.nextInt()];
                    continue;
                }
                case "masksProperties": {
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        list.add(shortt.This(jsonReader, for1));
                    }
                    jsonReader.endArray();
                    continue;
                }
                case "shapes": {
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        final com.rd.dooo.forrr.ifff.iff this4 = com.rd.dooo.inttt.bytee.This(jsonReader, for1);
                        if (this4 != null) {
                            list2.add(this4);
                        }
                    }
                    jsonReader.endArray();
                    continue;
                }
                case "t": {
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        final String nextName2 = jsonReader.nextName();
                        switch (nextName2) {
                            case "d": {
                                acknowledge = com.rd.dooo.inttt.intt.acknowledge(jsonReader, for1);
                                continue;
                            }
                            case "a": {
                                jsonReader.beginArray();
                                if (jsonReader.hasNext()) {
                                    this2 = com.rd.dooo.inttt.iff.This(jsonReader, for1);
                                }
                                while (jsonReader.hasNext()) {
                                    jsonReader.skipValue();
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
                    continue;
                }
                case "ef": {
                    jsonReader.beginArray();
                    final ArrayList<String> obj = new ArrayList<String>();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        while (jsonReader.hasNext()) {
                            final String nextName3 = jsonReader.nextName();
                            switch (nextName3) {
                                case "nm": {
                                    obj.add(jsonReader.nextString());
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
                    jsonReader.endArray();
                    for1.This("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + obj);
                    continue;
                }
                case "sr": {
                    n7 = (float) jsonReader.nextDouble();
                    continue;
                }
                case "st": {
                    n8 = (float) jsonReader.nextDouble();
                    continue;
                }
                case "w": {
                    n4 = (int) (jsonReader.nextInt() * tryy.This());
                    continue;
                }
                case "h": {
                    n5 = (int) (jsonReader.nextInt() * tryy.This());
                    continue;
                }
                case "ip": {
                    n9 = (float) jsonReader.nextDouble();
                    continue;
                }
                case "op": {
                    n10 = (float) jsonReader.nextDouble();
                    continue;
                }
                case "tm": {
                    this3 = com.rd.dooo.inttt.intt.This(jsonReader, for1, false);
                    continue;
                }
                case "cl": {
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
        final float f = n9 / n7;
        final float n14 = n10 / n7;
        final ArrayList<doo<Float>> list3 = new ArrayList<doo<Float>>();
        if (f > 0.0f) {
            list3.add(new doo<Float>(for1, 0.0f, 0.0f, null, 0.0f, f));
        }
        final float f2 = (n14 > 0.0f) ? n14 : for1.I();
        list3.add(new doo<Float>(for1, 1.0f, 1.0f, null, f, f2));
        list3.add(new doo<Float>(for1, 0.0f, 0.0f, null, f2, Float.MAX_VALUE));
        if (nextString.endsWith(".ai") || "ai".equals(nextString3)) {
            for1.This("Convert your Illustrator layers to shape layers.");
        }
        return new intt(list2, for1, nextString, n, unknown, n6, nextString2, list, this1, n2, n3, color, n7, n8, n4, n5, acknowledge, this2, list3, none, this3);
    }
}
