package com.rd.dooo;

import android.graphics.Rect;
import android.util.JsonReader;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseArray;

import com.rd.dooo.forrr.forrr.intt;
import com.rd.dooo.inttt.floatt;
import com.rd.dooo.newww.tryy;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class forr {
    private final bytee This = new bytee();
    private final HashSet<String> thing = new HashSet();
    private Map<String, List<intt>> of;
    private Map<String, neww> darkness;
    private Map<String, com.rd.dooo.forrr.forr> I;
    private SparseArray<com.rd.dooo.forrr.intt> acknowledge;
    private LongSparseArray<intt> mine;
    private List<intt> From;
    private Rect The;
    private float Tempest;
    private float V;
    private float i;

    public forr() {
    }

    public void This(Rect var1, float var2, float var3, float var4, List<intt> var5, LongSparseArray<intt> var6, Map<String, List<intt>> var7, Map<String, neww> var8, SparseArray<com.rd.dooo.forrr.intt> var9, Map<String, com.rd.dooo.forrr.forr> var10) {
        this.The = var1;
        this.Tempest = var2;
        this.V = var3;
        this.i = var4;
        this.From = var5;
        this.mine = var6;
        this.of = var7;
        this.darkness = var8;
        this.acknowledge = var9;
        this.I = var10;
    }

    public void This(String var1) {
        Log.w("LOTTIE", var1);
        this.thing.add(var1);
    }

    public void This(boolean var1) {
        this.This.This(var1);
    }

    public bytee This() {
        return this.This;
    }

    public intt This(long var1) {
        return (intt) this.mine.get(var1);
    }

    public Rect thing() {
        return this.The;
    }

    public float of() {
        return (float) ((long) (this.The() / this.i * 1000.0F));
    }

    public float darkness() {
        return this.Tempest;
    }

    public float I() {
        return this.V;
    }

    public void This(float var1) {
        this.V = var1;
    }

    public float acknowledge() {
        return this.i;
    }

    public List<intt> mine() {
        return this.From;
    }

    public List<intt> thing(String var1) {
        return (List) this.of.get(var1);
    }

    public Map<String, neww> From() {
        return this.darkness;
    }

    public float The() {
        return this.V - this.Tempest;
    }

    public String toString() {
        StringBuilder var1 = new StringBuilder("LottieComposition:\n");
        Iterator var2 = this.From.iterator();

        while (var2.hasNext()) {
            intt var3 = (intt) var2.next();
            var1.append(var3.This("\t"));
        }

        return var1.toString();
    }

    public static class doo {
        public static forr This(InputStream var0, boolean var1) {
            forr var2;
            try {
                var2 = This(new JsonReader(new InputStreamReader(var0)));
            } catch (IOException var7) {
                throw new IllegalArgumentException("Unable to parse composition.", var7);
            } finally {
                if (var1) {
                    tryy.This(var0);
                }

            }

            return var2;
        }

        public static forr This(JsonReader var0) throws IOException {
            return floatt.This(var0);
        }
    }
}
