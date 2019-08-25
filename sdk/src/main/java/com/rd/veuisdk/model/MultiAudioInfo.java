package com.rd.veuisdk.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class MultiAudioInfo implements Parcelable {
    private int This;
    private int thing;
    private int of;
    private AudioMusicInfo darkness;
    public static final Creator<MultiAudioInfo> CREATOR = new Creator<MultiAudioInfo>() {
        public MultiAudioInfo createFromParcel(Parcel var1) {
            return new MultiAudioInfo(var1);
        }

        public MultiAudioInfo[] newArray(int var1) {
            return new MultiAudioInfo[var1];
        }
    };

    public String toString() {
        return "AudioInfo [  Start=" + this.This + ", End=" + this.thing + ", audioMusic=" + (this.darkness == null ? "null" : this.darkness.toString()) + "]";
    }

    public int This() {
        return this.This;
    }

    public void This(int var1) {
        this.This = var1;
    }

    public int thing() {
        return this.thing;
    }

    public void thing(int var1) {
        this.thing = var1;
    }

    public AudioMusicInfo of() {
        return this.darkness;
    }

    public void This(AudioMusicInfo var1) {
        this.darkness = var1;
    }

    public int darkness() {
        return this.of;
    }

    public void of(int var1) {
        this.of = var1;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeInt(this.This);
        var1.writeInt(this.thing);
        var1.writeParcelable(this.darkness, 0);
        var1.writeInt(this.of);
    }

    public MultiAudioInfo(Parcel var1) {
        this.This(var1.readInt());
        this.thing(var1.readInt());
        this.This((AudioMusicInfo)var1.readParcelable(AudioMusicInfo.class.getClassLoader()));
        this.of(var1.readInt());
    }

    public boolean equals(Object var1) {
        if (null != var1 && var1 instanceof MultiAudioInfo) {
            MultiAudioInfo var2 = (MultiAudioInfo)var1;
            return this.This() == var2.This() && this.thing() == var2.thing() && this.darkness.equals(var2.of()) && this.darkness() == var2.darkness();
        } else {
            return false;
        }
    }
}
