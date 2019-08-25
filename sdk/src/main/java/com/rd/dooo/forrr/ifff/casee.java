package com.rd.dooo.forrr.ifff;

import android.util.Log;
import com.rd.dooo.intt;
import com.rd.dooo.dooo.dooo.gotoo;

public class casee implements iff {
private final String This;
private final casee.doo thing;

public casee(String var1, casee.doo var2) {
        this.This = var1;
        this.thing = var2;
        }

public String This() {
        return this.This;
        }

public casee.doo thing() {
        return this.thing;
        }

public com.rd.dooo.dooo.dooo.iff This(intt var1, com.rd.dooo.forrr.forrr.doo var2) {
        if (!var1.thing()) {
        Log.w("LOTTIE", "Animation contains merge paths but they are disabled.");
        return null;
        } else {
        return new gotoo(this);
        }
        }

public String toString() {
        return "MergePaths{mode=" + this.thing + '}';
        }

public static enum doo {
        Merge,
        Add,
        Subtract,
        Intersect,
        ExcludeIntersections;

private doo() {
        }

public static casee.doo forId(int var0) {
        switch(var0) {
        case 1:
        return Merge;
        case 2:
        return Add;
        case 3:
        return Subtract;
        case 4:
        return Intersect;
        case 5:
        return ExcludeIntersections;
default:
        return Merge;
        }
        }
        }
        }
