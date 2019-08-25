package com.rd.veuisdk.ui;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.rd.veuisdk.model.ISubStickerInfo;

public class SubInfo implements Parcelable {
    private int This;
    private String thing = "";
    private int of = 0;
    private int darkness = 0;
    private Rect I = new Rect();
    public static final Creator<SubInfo> CREATOR = new Creator<SubInfo>() {
        public SubInfo createFromParcel(Parcel var1) {
            return new SubInfo(var1);
        }

        public SubInfo[] newArray(int var1) {
            return new SubInfo[var1];
        }
    };

    public SubInfo This() {
        SubInfo var1 = new SubInfo(this.of, this.darkness, this.This);
        if (null != this.I) {
            var1.I.set(this.I);
        }

        return var1;
    }

    protected SubInfo(Parcel var1) {
        this.This = var1.readInt();
        this.thing = var1.readString();
        this.of = var1.readInt();
        this.darkness = var1.readInt();
        this.I = (Rect)var1.readParcelable(Rect.class.getClassLoader());
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeInt(this.This);
        var1.writeString(this.thing);
        var1.writeInt(this.of);
        var1.writeInt(this.darkness);
        var1.writeParcelable(this.I, var2);
    }

    public int describeContents() {
        return 0;
    }

    private void This(int var1, int var2, int var3, String var4, int var5) {
        this.thing = var4;
        this.This = var5;
        this.I.set(var1, 0, var2, var3);
    }

    public SubInfo(int var1, int var2, int var3) {
        this.This(var1, var2);
        this.This = var3;
    }

    public SubInfo(ISubStickerInfo var1) {
        this.This((int)var1.From(), (int)var1.The());
        this.This = var1.V();
    }

    public SubInfo(int var1, int var2, int var3, String var4, int var5) {
        this.This(var1, var2, var3, var4, var5);
    }

    public SubInfo(SubInfo var1, int var2) {
        this.This(var1.of(), var1.thing(), var2, var1.thing, var1.This);
    }

    public int thing() {
        return this.I.right;
    }

    public int of() {
        return this.I.left;
    }

    public void This(int var1) {
        this.I.left = var1;
    }

    public void thing(int var1) {
        this.I.right = var1;
    }

    public void This(String var1) {
        this.thing = var1;
    }

    public String toString() {
        return "SubInfo [str=" + this.thing + ", id=" + this.This + ", rect=" + this.I.toShortString() + ", timelinefrom=" + this.of + ", timelineTo=" + this.darkness + "]";
    }

    public String darkness() {
        return null == this.thing ? "" : this.thing;
    }

    public int I() {
        return this.This;
    }

    public Rect acknowledge() {
        return this.I;
    }

    public void This(int var1, int var2) {
        this.of = var1;
        this.darkness = var2;
    }

    public int mine() {
        return this.of;
    }

    public int From() {
        return this.darkness;
    }
}
