package com.rd.dooo.forrr.dooo;

import com.rd.dooo.tryyy.doo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

abstract class voidd<V, O> implements thisss<V, O> {
    List<doo<V>> This;

    voidd(V var1) {
        this(afasf(var1));
    }

    private static <V> List<doo<V>> afasf(V var1) {
        doo<V> d = new doo<V>(var1);
        ArrayList<doo<V>> afasf = new ArrayList<doo<V>>();
        afasf.add(d);
        return afasf;
    }

    voidd(List<doo<V>> var1) {
        this.This = var1;
    }

    public String toString() {
        StringBuilder var1 = new StringBuilder();
        if (!this.This.isEmpty()) {
            var1.append("values=").append(Arrays.toString(this.This.toArray()));
        }

        return var1.toString();
    }

    public List<doo<V>> thing() {
        return this.This;
    }
}