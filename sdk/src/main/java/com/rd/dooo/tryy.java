package com.rd.dooo;

import com.rd.dooo.ifff.doo;
import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.vecore.utils.dooo.elsee;
import java.util.ArrayList;
import java.util.List;

class tryy {
private String This = "LottiePreLoadHandler";
private doo thing;
private List<elsee> of;
private float darkness = 0.0F;
private boolean I = false;
private final int acknowledge = 2800;

        tryy() {
        }

        void This(List<elsee> var1, List<elsee> var2) {
        this.of = var1;
        if (null != this.thing) {
        int var3 = var2.size();
        if (var3 > 0) {
        ArrayList var4 = new ArrayList();

        int var5;
        for(var5 = 0; var5 < var3; ++var5) {
        var4.add(((elsee)var2.get(var5)).of());
        }

        this.thing.This(var4);

        for(var5 = 0; var5 < var3; ++var5) {
        this.thing.thing((String)var4.get(var5));
        }
        } else {
        this.thing.This((ArrayList)null);
        }
        }

        }

        void This(doo var1) {
        this.thing = var1;
        }

public void This() {
        this.darkness = 0.0F;
        this.This(0.0F);
        }

        void This(final float var1) {
        if (this.darkness < var1 + 2800.0F) {
        this.darkness = var1 + 5600.0F;
        if (!this.I && null != this.of) {
        this.I = true;
        ThreadPoolUtils.executeEx(new Runnable() {
public void run() {
        float var1x = var1 + 5600.0F;
        tryy.this.This(var1, var1x);
        if (tryy.this.of.size() - 1 >= 0 && var1x > ((elsee)tryy.this.of.get(tryy.this.of.size() - 1)).thing()) {
        tryy.this.This(0.0F, 2800.0F);
        }

        tryy.this.I = false;
        }
        });
        }
        }

        }

private void This(float var1, float var2) {
        List var3 = this.thing(var1, var2);
        int var4 = var3.size();
        if (var4 > 0) {
        for(int var5 = 0; var5 < var4; ++var5) {
        elsee var6 = (elsee)var3.get(var5);
        this.thing.of(var6.of());
        }

        var3.clear();
        }

        }

private List<elsee> thing(float var1, float var2) {
        ArrayList var3 = new ArrayList();
        int var4 = this.of.size();

        for(int var5 = 0; var5 < var4; ++var5) {
        elsee var6 = (elsee)this.of.get(var5);
        if (var6.This() <= var2 && var6.thing() >= var1) {
        var3.add(var6);
        }
        }

        return var3;
        }
        }
