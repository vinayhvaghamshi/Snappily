package com.rd.veuisdk.ae.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class DefaultMedia implements Parcelable {
    private String This;
    private String thing;
    private int of;
    private int darkness;
    public static final Creator<DefaultMedia> CREATOR = new Creator<DefaultMedia>() {
        public DefaultMedia createFromParcel(Parcel var1) {
            return new DefaultMedia(var1);
        }

        public DefaultMedia[] newArray(int var1) {
            return new DefaultMedia[var1];
        }
    };

    public DefaultMedia(String var1, String var2) {
        this.This = var1;
        this.thing = var2;
    }

    protected DefaultMedia(Parcel var1) {
        this.This = var1.readString();
        this.thing = var1.readString();
        this.of = var1.readInt();
        this.darkness = var1.readInt();
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeString(this.This);
        var1.writeString(this.thing);
        var1.writeInt(this.of);
        var1.writeInt(this.darkness);
    }

    public int describeContents() {
        return 0;
    }

    public String This() {
        return this.This;
    }

    public String thing() {
        return this.thing;
    }

    public void This(int var1) {
        this.of = var1;
    }

    public void thing(int var1) {
        this.darkness = var1;
    }
}
