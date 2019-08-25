package com.rd.veuisdk.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.rd.vecore.models.MediaObject;
import com.rd.veuisdk.ui.SubInfo;

public class MixInfo implements Parcelable {
    private float This = 1.0F;
    private MediaObject thing;
    private String of;
    private SubInfo darkness;
    public static final Creator<MixInfo> CREATOR = new Creator<MixInfo>() {
        public MixInfo createFromParcel(Parcel var1) {
            return new MixInfo(var1);
        }

        public MixInfo[] newArray(int var1) {
            return new MixInfo[var1];
        }
    };

    protected MixInfo(Parcel var1) {
        this.thing = (MediaObject)var1.readParcelable(MediaObject.class.getClassLoader());
        this.of = var1.readString();
        this.darkness = (SubInfo)var1.readParcelable(SubInfo.class.getClassLoader());
        this.This = var1.readFloat();
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeParcelable(this.thing, var2);
        var1.writeString(this.of);
        var1.writeParcelable(this.darkness, var2);
        var1.writeFloat(this.This);
    }

    public int describeContents() {
        return 0;
    }

    public MediaObject This() {
        return this.thing;
    }

    public String toString() {
        return "MixInfo{mMediaObject=" + this.thing + ", thumbPath='" + this.of + '\'' + ", mSubInfo=" + this.darkness + ", mDisf=" + this.This + '}';
    }
}
