package com.rd.veuisdk.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.rd.vecore.models.MediaObject;
import java.util.ArrayList;

public class ClipInfo implements Parcelable {
    private MediaObject This;
    private ArrayList<MixInfo> thing = new ArrayList();
    public static final Creator<ClipInfo> CREATOR = new Creator<ClipInfo>() {
        public ClipInfo createFromParcel(Parcel var1) {
            return new ClipInfo(var1);
        }

        public ClipInfo[] newArray(int var1) {
            return new ClipInfo[var1];
        }
    };

    public ArrayList<MixInfo> This() {
        return this.thing;
    }

    public ClipInfo(MediaObject var1) {
        this.This = var1;
    }

    public void This(MediaObject var1) {
        this.This = var1;
    }

    public void This(MixInfo var1) {
        if (null == this.thing) {
            this.thing = new ArrayList();
        }

        if (null != var1) {
            this.thing.add(var1);
        }

    }

    protected ClipInfo(Parcel var1) {
        this.This = (MediaObject)var1.readParcelable(MediaObject.class.getClassLoader());
        this.thing = var1.createTypedArrayList(MixInfo.CREATOR);
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeParcelable(this.This, var2);
        var1.writeTypedList(this.thing);
    }

    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "ClipInfo{, mBase=" + this.This + ", mMixInfos=" + this.thing + '}';
    }
}
