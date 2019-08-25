package com.rd.veuisdk.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.AEFragmentInfo.LayerInfo;
import com.rd.veuisdk.ae.model.AETextLayerInfo;

public class AETextMediaInfo implements Parcelable {
    public static final Creator<AETextMediaInfo> CREATOR = new Creator<AETextMediaInfo>() {
        public AETextMediaInfo createFromParcel(Parcel var1) {
            return new AETextMediaInfo(var1);
        }

        public AETextMediaInfo[] newArray(int var1) {
            return new AETextMediaInfo[var1];
        }
    };
    private String This;
    private AETextLayerInfo thing;
    private LayerInfo of;
    private String darkness;
    private int I;
    private MediaObject acknowledge;

    public AETextMediaInfo() {
    }

    protected AETextMediaInfo(Parcel var1) {
        this.This = var1.readString();
        this.thing = (AETextLayerInfo)var1.readParcelable(AETextLayerInfo.class.getClassLoader());
        this.darkness = var1.readString();
        this.I = var1.readInt();
        this.acknowledge = (MediaObject)var1.readParcelable(MediaObject.class.getClassLoader());
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeString(this.This);
        var1.writeParcelable(this.thing, var2);
        var1.writeString(this.darkness);
        var1.writeInt(this.I);
        var1.writeParcelable(this.acknowledge, var2);
    }

    public int describeContents() {
        return 0;
    }

    public String This() {
        return this.This;
    }

    public void This(String var1) {
        this.This = var1;
    }

    public AETextLayerInfo thing() {
        return this.thing;
    }

    public LayerInfo of() {
        return this.of;
    }

    public void This(AETextLayerInfo var1, LayerInfo var2) {
        this.thing = var1;
        this.of = var2;
    }

    public String darkness() {
        return this.darkness;
    }

    public void This(String var1, int var2) {
        this.darkness = var1;
        this.I = var2;
    }

    public int I() {
        return this.I;
    }

    public MediaObject acknowledge() {
        return this.acknowledge;
    }

    public void This(MediaObject var1) {
        this.acknowledge = var1;
    }
}
