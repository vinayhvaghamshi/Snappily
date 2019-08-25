package com.rd.veuisdk.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class ExtPicInfo implements Parcelable {
    private int This;
    private int thing;
    private int of;
    private int darkness;
    private int I;
    private int acknowledge;
    private String mine;
    private String From;
    public static final Creator<ExtPicInfo> CREATOR = new Creator<ExtPicInfo>() {
        public ExtPicInfo createFromParcel(Parcel var1) {
            return new ExtPicInfo(var1.readInt(), var1.readInt(), var1.readString(), var1.readString(), var1.readInt(), var1.readInt(), var1.readInt(), var1.readInt());
        }

        public ExtPicInfo[] newArray(int var1) {
            return new ExtPicInfo[var1];
        }
    };

    public int This() {
        return this.This;
    }

    public int thing() {
        return this.thing;
    }

    public int of() {
        return this.of;
    }

    public String darkness() {
        return this.mine;
    }

    public int I() {
        return this.darkness;
    }

    public void This(int var1) {
        this.darkness = var1;
    }

    public int acknowledge() {
        return this.I;
    }

    public void thing(int var1) {
        this.I = var1;
    }

    public int mine() {
        return this.acknowledge;
    }

    public void of(int var1) {
        this.acknowledge = var1;
    }

    public void darkness(int var1) {
        this.This = var1;
    }

    public void I(int var1) {
        this.thing = var1;
    }

    public void acknowledge(int var1) {
        this.of = var1;
    }

    public void This(String var1) {
        this.mine = var1;
    }

    public String From() {
        return this.From;
    }

    public void thing(String var1) {
        this.From = var1;
    }

    public ExtPicInfo(int var1, int var2, String var3, String var4, int var5, int var6, int var7, int var8) {
        this.I(var1);
        this.darkness(var2);
        this.This(var3);
        this.thing(var4);
        this.acknowledge(var5);
        this.This(var6);
        this.thing(var7);
        this.of(var8);
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeInt(this.thing);
        var1.writeInt(this.This);
        var1.writeString(this.mine);
        var1.writeString(this.From);
        var1.writeInt(this.of);
        var1.writeInt(this.darkness);
        var1.writeInt(this.I);
        var1.writeInt(this.acknowledge);
    }
}
