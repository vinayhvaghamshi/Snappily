package com.rd.veuisdk.model;

import com.rd.lib.utils.FileUtils;
import com.rd.veuisdk.utils.voidd;

public class neww {
    private String This;
    private String thing;
    private String of;
    private long darkness;
    private String I;

    public void This(String var1) {
        this.This = var1;
    }

    public void thing(String var1) {
        this.of = var1;
    }

    public String of() {
        return this.thing;
    }

    public void This(long var1) {
        this.darkness = var1;
    }

    public neww(String var1, String var2, String var3, long var4) {
        this.This = var1;
        this.thing = var2;
        this.of = var3;
        this.darkness = var4;
    }

    public neww(String var1, String var2, String var3, String var4, long var5) {
        this.This = var1;
        this.thing = var2;
        this.of = var3;
        this.I = var4;
        this.darkness = var5;
    }

    public String darkness() {
        return this.This;
    }

    public String I() {
        return this.thing;
    }

    public String acknowledge() {
        return this.of;
    }

    public long mine() {
        return this.darkness;
    }

    public String From() {
        return this.I;
    }

    public void of(String var1) {
        this.I = var1;
    }

    public String toString() {
        return "IApiInfo{name='" + this.This + '\'' + ", file='" + this.thing + '\'' + ", cover='" + this.of + '\'' + ", updatetime=" + this.darkness + ", localPath='" + this.I + '\'' + '}';
    }

    public boolean The() {
        return voidd.isExist(this.I);
    }

    public boolean Tempest() {
        return FileUtils.isExist(this.I);
    }
}
