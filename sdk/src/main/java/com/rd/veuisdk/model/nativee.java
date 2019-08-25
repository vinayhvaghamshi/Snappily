package com.rd.veuisdk.model;

import com.rd.lib.utils.FileUtils;

import java.io.Serializable;

public class nativee implements Serializable {
    private long This;
    private long thing;
    private String of;
    private String darkness;
    private String I;
    private String acknowledge;
    private boolean mine = true;

    public nativee() {
    }

    public long This() {
        return this.This;
    }

    public void This(long var1) {
        this.This = var1;
    }

    public String thing() {
        return this.of;
    }

    public void This(String var1) {
        this.of = var1;
    }

    public String of() {
        return this.darkness;
    }

    public void thing(String var1) {
        this.darkness = var1;
    }

    public String darkness() {
        return this.I;
    }

    public void of(String var1) {
        this.I = var1;
    }

    public String I() {
        return this.acknowledge;
    }

    public void darkness(String var1) {
        this.acknowledge = var1;
    }

    public long acknowledge() {
        return this.thing;
    }

    public void thing(long var1) {
        this.thing = var1;
    }

    public String toString() {
        return "WebMusicInfo [id=" + this.This + ", musicName=" + this.of + ", musicUrl=" + this.darkness + ", localPath=" + this.I + ", artName=" + this.acknowledge + "]";
    }

    public boolean mine() {
        return this.mine;
    }

    public void From() {
        this.mine = FileUtils.isExist(this.I);
    }
}
