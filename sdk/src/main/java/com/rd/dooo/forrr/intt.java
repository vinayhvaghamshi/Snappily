package com.rd.dooo.forrr;

import com.rd.dooo.forrr.ifff.voidd;

import java.util.List;

public class intt {
    private final List<voidd> This;
    private final char thing;
    private final double of;
    private final double darkness;
    private final String I;
    private final String acknowledge;

    public static int This(char var0, String var1, String var2) {
        byte var3 = 0;
        int var4 = 31 * var3 + var0;
        var4 = 31 * var4 + var1.hashCode();
        var4 = 31 * var4 + var2.hashCode();
        return var4;
    }

    public intt(List<voidd> var1, char var2, double var3, double var5, String var7, String var8) {
        this.This = var1;
        this.thing = var2;
        this.of = var3;
        this.darkness = var5;
        this.I = var7;
        this.acknowledge = var8;
    }

    public int hashCode() {
        return This(this.thing, this.acknowledge, this.I);
    }
}
