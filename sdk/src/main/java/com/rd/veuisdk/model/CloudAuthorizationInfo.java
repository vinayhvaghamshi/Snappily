package com.rd.veuisdk.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class CloudAuthorizationInfo implements Parcelable {
    private String This;
    private String thing;
    private String of;
    private String darkness;
    private String I;
    public static final Creator<CloudAuthorizationInfo> CREATOR = new Creator<CloudAuthorizationInfo>() {
        public CloudAuthorizationInfo createFromParcel(Parcel var1) {
            return new CloudAuthorizationInfo(var1);
        }

        public CloudAuthorizationInfo[] newArray(int var1) {
            return new CloudAuthorizationInfo[var1];
        }
    };

    public CloudAuthorizationInfo(String var1, String var2, String var3, String var4, String var5) {
        this.This = var1;
        this.thing = var2;
        this.of = var3;
        this.darkness = var4;
        this.I = var5;
    }

    public String This() {
        return this.This;
    }

    public String thing() {
        return this.thing;
    }

    public String of() {
        return this.of;
    }

    public String darkness() {
        return this.darkness;
    }

    public String I() {
        return this.I;
    }

    protected CloudAuthorizationInfo(Parcel var1) {
        this.This = var1.readString();
        this.thing = var1.readString();
        this.of = var1.readString();
        this.darkness = var1.readString();
        this.I = var1.readString();
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeString(this.This);
        var1.writeString(this.thing);
        var1.writeString(this.of);
        var1.writeString(this.darkness);
        var1.writeString(this.I);
    }

    public int describeContents() {
        return 0;
    }
}
