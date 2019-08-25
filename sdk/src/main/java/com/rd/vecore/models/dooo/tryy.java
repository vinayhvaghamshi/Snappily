package com.rd.vecore.models.dooo;

import android.text.TextUtils;
import com.rd.dooo.forr;
import com.rd.dooo.forrr.forrr.intt;
import com.rd.dooo.tryyy.doo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class tryy {
private String This = "LayerComposition";
private List<bytee> thing = null;
private List<bytee> of = null;
private float darkness;
private boolean I = false;

public tryy(forr var1) {
        this.thing = new ArrayList();
        this.of = new ArrayList();
        this.darkness = var1.of() / 1000.0F;
        Iterator var2 = var1.mine().iterator();

        while(var2.hasNext()) {
        intt var3 = (intt)var2.next();
        this.This(var3);
        }

        Collections.sort(this.thing, new Comparator<bytee>() {
                @Override
                public int compare(bytee obj1, bytee obj2) {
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

                public int This(bytee var1, bytee var2) {
        return Float.compare(var1.thing(), var2.thing());
        }
        });
        }

public List<bytee> This() {
        return this.thing;
        }

public List<bytee> thing() {
        return this.of;
        }

private void This(intt var1) {
        boolean var2 = false;
        Iterator var3 = var1.darkness().iterator();

        while(true) {
        while(var3.hasNext()) {
        doo var4 = (doo)var3.next();
        String var5 = var1.acknowledge();
        boolean var6;
        Iterator var7;
        bytee var8;
        if (var5.contains("background")) {
        var6 = false;
        var7 = this.of.iterator();

        while(var7.hasNext()) {
        var8 = (bytee)var7.next();
        if (var8.getName().equals(var5)) {
        var6 = true;
        break;
        }
        }

        if (!var6) {
        bytee var11 = new bytee(var5, var1.mine(), this.darkness);
        var11.This(new com.rd.vecore.models.dooo.bytee.doo(var4.thing(), var4.of(), this.darkness));
        this.of.add(var11);
        }
        } else if ((Float)var4.This != 0.0F && var4.of() <= 1.3F) {
        if (var5.contains(".")) {
        var5 = var5.substring(0, var5.indexOf("."));
        }

        if (this.I || TextUtils.isDigitsOnly(var5)) {
        var6 = false;
        var7 = this.thing.iterator();

        while(var7.hasNext()) {
        var8 = (bytee)var7.next();
        if (var8.getName().equals(var5)) {
        if (var4.of() > var8.thing()) {
        var8.This(new com.rd.vecore.models.dooo.bytee.doo(var4.thing(), var4.of(), this.darkness));
        }

        var6 = true;
        break;
        }
        }

        if (!var6) {
        String var10 = this.thing(var1);
        if (var10 != null) {
        var8 = new bytee(var5, var10, this.darkness);
        var8.This(new com.rd.vecore.models.dooo.bytee.doo(var4.thing(), var4.of(), this.darkness));
        if (this.I) {
        }

        this.thing.add(var8);
        }

        var2 = true;
        }
        }
        }
        }

        if (var2) {
        return;
        }

        if (var1.V().equals(com.rd.dooo.forrr.forrr.intt.doo.PreComp) && var1.This().thing(var1.mine()) != null) {
        var3 = var1.This().thing(var1.mine()).iterator();

        while(var3.hasNext()) {
        intt var9 = (intt)var3.next();
        this.This(var9);
        }
        }

        return;
        }
        }

private String thing(intt var1) {
        String var2 = var1.acknowledge();
        Iterator var3;
        if (var2.contains("background")) {
        var3 = this.of.iterator();

        bytee var5;
        do {
        if (!var3.hasNext()) {
        this.of.add(new bytee(var2, var1.mine(), this.darkness));
        return null;
        }

        var5 = (bytee)var3.next();
        } while(!var5.getName().equals(var2));

        return null;
        } else if (var1.V().equals(com.rd.dooo.forrr.forrr.intt.doo.Image)) {
        return var1.mine();
        } else {
        if (var1.This().thing(var1.mine()) != null) {
        var3 = var1.This().thing(var1.mine()).iterator();

        while(var3.hasNext()) {
        intt var4 = (intt)var3.next();
        if (this.thing(var4) != null) {
        return this.thing(var4);
        }
        }
        }

        return null;
        }
        }
        }
