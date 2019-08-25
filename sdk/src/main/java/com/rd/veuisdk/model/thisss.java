package com.rd.veuisdk.model;

import android.text.TextUtils;

public class thisss {
    private int This;
    private String thing;
    private String of;
    private String darkness;
    private String I;
    private String acknowledge;
    private boolean mine;
    private long From;
    private static final String[] The = new String[]{"aac", "mp3", "mp2", "amr", "ac3", "wmv", "wma", "wav", "m4a"};

    public thisss() {
    }

    public String This() {
        return this.acknowledge;
    }

    public void This(String var1) {
        this.acknowledge = var1;
    }

    public static boolean thing(String var0) {
        if (TextUtils.isEmpty(var0)) {
            return false;
        } else {
            boolean var1 = false;
            int var2 = The.length;

            for (int var3 = 0; var3 < var2; ++var3) {
                if (var0.toLowerCase().endsWith(The[var3].toLowerCase())) {
                    var1 = true;
                    break;
                }
            }

            return var1;
        }
    }

    public void This(boolean var1) {
        this.mine = var1;
    }

    public long thing() {
        return this.From;
    }

    public void This(long var1) {
        this.From = var1;
    }

    public String of() {
        return this.I;
    }

    public void of(String var1) {
        this.I = var1;
    }

    public int darkness() {
        return this.This;
    }

    public void This(int var1) {
        this.This = var1;
    }

    public String I() {
        String var1;
        if (!TextUtils.isEmpty(this.thing)) {
            var1 = this.thing;
        } else {
            var1 = "";
        }

        return var1;
    }

    public void darkness(String var1) {
        this.thing = var1;
    }

    public String acknowledge() {
        return this.of;
    }

    public void I(String var1) {
        this.of = var1;
    }

    public String mine() {
        return this.darkness;
    }

    public void acknowledge(String var1) {
        this.darkness = var1;
    }

    public char From() {
        if (TextUtils.isEmpty(this.of)) {
            return '*';
        } else {
            char var1 = Character.toUpperCase(this.acknowledge().charAt(0));
            char var2 = Character.toLowerCase(this.acknowledge().charAt(0));
            if (var1 >= 'A' && (var1 <= 'Z' || var2 >= 'a')) {
                return var1 > 'Z' ? '#' : var1;
            } else {
                return '*';
            }
        }
    }

    public String toString() {
        return String.format("Title:%s,title key:%s,path:%s", this.thing, this.of, this.darkness);
    }
}
