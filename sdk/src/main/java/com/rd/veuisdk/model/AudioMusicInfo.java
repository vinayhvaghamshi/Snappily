package com.rd.veuisdk.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;

public class AudioMusicInfo implements Parcelable {
    private String This;
    private String thing;
    private int of;
    private int darkness;
    private int I;
    public static final Creator<AudioMusicInfo> CREATOR = new Creator<AudioMusicInfo>() {
        public AudioMusicInfo[] newArray(int var1) {
            return new AudioMusicInfo[var1];
        }

        public AudioMusicInfo createFromParcel(Parcel var1) {
            return new AudioMusicInfo(var1);
        }
    };

    public String This() {
        return this.This;
    }

    public void This(String var1) {
        this.This = var1;
    }

    public String thing() {
        return this.thing;
    }

    public void thing(String var1) {
        this.thing = var1;
    }

    public int of() {
        return this.of;
    }

    public void This(int var1) {
        this.of = var1;
    }

    public int darkness() {
        return this.darkness;
    }

    public void thing(int var1) {
        this.darkness = var1;
    }

    public int I() {
        return this.I;
    }

    public void of(int var1) {
        this.I = var1;
    }

    public AudioMusicInfo(String var1, String var2, int var3, int var4, int var5) {
        this.This(var1);
        this.thing(var2);
        this.This(var3);
        this.thing(var4);
        this.of(var5);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object var1) {
        if (null != var1 && var1 instanceof AudioMusicInfo) {
            AudioMusicInfo var2 = (AudioMusicInfo)var1;
            return TextUtils.equals(var2.This(), this.This) && var2.of() == this.of() && var2.darkness() == this.darkness() && TextUtils.equals(var2.thing(), this.thing());
        } else {
            return false;
        }
    }

    public String toString() {
        return "AudioMusicInfo [path=" + this.This + ", name=" + this.thing + ", start=" + this.of + ", end=" + this.darkness + ",duration" + this.I + "]";
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeInt(this.of);
        var1.writeInt(this.darkness);
        var1.writeInt(this.I);
        var1.writeString(this.This);
        var1.writeString(this.thing);
    }

    private AudioMusicInfo(Parcel var1) {
        this.This(var1.readInt());
        this.thing(var1.readInt());
        this.of(var1.readInt());
        this.This(var1.readString());
        this.thing(var1.readString());
    }
}
