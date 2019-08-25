package com.rd.dooo.forrr;

public class iff {
    public final String This;
    public final String thing;
    public final double of;
    final int darkness;
    public final int I;
    final double acknowledge;
    public final double mine;
    public final int From;
    public final int The;
    public final int Tempest;
    public final boolean V;

    public iff(String var1, String var2, double var3, int var5, int var6, double var7, double var9, int var11, int var12, int var13, boolean var14) {
        this.This = var1;
        this.thing = var2;
        this.of = var3;
        this.darkness = var5;
        this.I = var6;
        this.acknowledge = var7;
        this.mine = var9;
        this.From = var11;
        this.The = var12;
        this.Tempest = var13;
        this.V = var14;
    }

    public int hashCode() {
        int var1 = this.This.hashCode();
        var1 = 31 * var1 + this.thing.hashCode();
        var1 = (int) ((double) (31 * var1) + this.of);
        var1 = 31 * var1 + this.darkness;
        var1 = 31 * var1 + this.I;
        long var2 = Double.doubleToLongBits(this.acknowledge);
        var1 = 31 * var1 + (int) (var2 ^ var2 >>> 32);
        var1 = 31 * var1 + this.From;
        return var1;
    }
}
