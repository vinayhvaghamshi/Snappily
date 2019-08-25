package com.rd.dooo;

import android.util.Pair;

import com.rd.dooo.newww.intt;

import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class bytee {
    private boolean This = false;
    private final Set<bytee.doo> thing = new HashSet();
    private final Map<String, intt> of = new HashMap();
    private final Comparator<Pair<String, Float>> darkness = new Comparator<Pair<String, Float>>() {
        @Override
        public int compare(Pair<String, Float> obj1, Pair<String, Float> obj2) {
            if (obj1 == obj2) {
                return 0;
            }
            if (obj1 == null) {
                return -1;
            }
            if (obj2 == null) {
                return 1;
            }
            return 0;
        }

        public int This(Pair<String, Float> var1, Pair<String, Float> var2) {
            float var3 = (Float) var1.second;
            float var4 = (Float) var2.second;
            if (var4 > var3) {
                return 1;
            } else {
                return var3 > var4 ? -1 : 0;
            }
        }
    };

    public bytee() {
    }

    void This(boolean var1) {
        this.This = var1;
    }

    public void This(String var1, float var2) {
        if (this.This) {
            intt var3 = (intt) this.of.get(var1);
            if (var3 == null) {
                var3 = new intt();
                this.of.put(var1, var3);
            }

            var3.This(var2);
            if (var1.equals("__container")) {
                Iterator var4 = this.thing.iterator();

                while (var4.hasNext()) {
                    bytee.doo var5 = (bytee.doo) var4.next();
                    var5.This(var2);
                }
            }

        }
    }

    public interface doo {
        void This(float var1);
    }
}
