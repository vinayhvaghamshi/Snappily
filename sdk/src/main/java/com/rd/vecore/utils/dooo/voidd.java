package com.rd.vecore.utils.dooo;

import com.rd.vecore.models.EffectResourceStore;
import com.rd.vecore.utils.dooo.casee.doo;
import com.rd.xpk.editor.modal.AnimationEffects;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class voidd implements doo {
private int This = 100;
private int thing = 200;
private static Random of;

public voidd() {
        of = new Random();
        }

public List<AnimationEffects> This(float var1, float var2, EffectResourceStore var3) {
        ArrayList var4 = new ArrayList();
        int var5 = (int)(var2 * 1000.0F);
        int var6 = (int)(var1 * 1000.0F);
        int var7 = var5 - var6;
        short[] var8 = null;
        if (null != var3) {
        try {
        var8 = (short[])((short[])var3.getData());
        } catch (Exception var11) {
        }
        }

        int var9;
        if (null == var8) {
        var9 = var7 / (this.This + this.thing);
        if (var9 <= 0) {
        return var4;
        }

        var8 = new short[var9];

        for(int var10 = 0; var10 < var9; ++var10) {
        var8[var10] = this.This();
        }

        if (null != var3) {
        var3.setData(var8);
        }
        }

        for(var9 = 0; var9 < var8.length && var6 < var5; ++var9) {
        AnimationEffects var13 = new AnimationEffects(65552, 0, var6, Math.min(var6 + this.This, var5));
        var4.add(var13);
        var6 += this.This;
        if (var6 < var5) {
        var13 = new AnimationEffects(65552, var8[var9], var6, Math.min(var6 + this.thing, var5));
        var13.setFadeInOut(this.thing / 2, this.thing / 2);
        var4.add(var13);
        var6 += this.thing;
        }
        }

        if (var8.length > 0 && var6 < var5) {
        AnimationEffects var12 = new AnimationEffects(65552, 0, var6, Math.min(var6 + this.This, var5));
        var4.add(var12);
        }

        return var4;
        }

private short This() {
        boolean var1 = false;

        short var2;
        do {
        var2 = (short)of.nextInt(32);
        } while(var2 == 0);

        return var2;
        }
        }
