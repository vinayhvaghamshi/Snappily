package com.rd.veuisdk.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.rd.vecore.models.MediaObject;

public class VideoObjectPack implements Parcelable {
    public MediaObject This;
    public boolean thing;
    public float of;
    public float darkness;
    public static final Creator<VideoObjectPack> CREATOR = new Creator<VideoObjectPack>() {
        public VideoObjectPack createFromParcel(Parcel var1) {
            return new VideoObjectPack(var1);
        }

        public VideoObjectPack[] newArray(int var1) {
            return new VideoObjectPack[var1];
        }
    };

    public void This(String var1) {
        if (null != this.This) {
            this.This = this.This.moveToDraft(var1);
        }

    }

    public String toString() {
        return "VideoObjectPack{mediaObject=" + this.This + ", isReverse=" + this.thing + ", originReverseStartTime=" + this.of + ", originReverseEndTime=" + this.darkness + '}';
    }

    public VideoObjectPack(MediaObject var1, boolean var2, float var3, float var4) {
        this.This = var1;
        this.thing = var2;
        this.of = var3;
        this.darkness = var4;
    }

    public VideoObjectPack This() {
        return new VideoObjectPack(this.This, this.thing, this.of, this.darkness);
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeParcelable(this.This, var2);
        var1.writeByte((byte)(this.thing ? 1 : 0));
        var1.writeFloat(this.of);
        var1.writeFloat(this.darkness);
    }

    protected VideoObjectPack(Parcel var1) {
        this.This = (MediaObject)var1.readParcelable(MediaObject.class.getClassLoader());
        this.thing = var1.readByte() != 0;
        this.of = var1.readFloat();
        this.darkness = var1.readFloat();
    }
}
