package com.rd.veuisdk.manager;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class FaceuInfo implements Parcelable {
    private float This = 0.0F;
    private float thing = 0.0F;
    private float of = 0.0F;
    private float darkness = 0.0F;
    public static final Creator<FaceuInfo> CREATOR = new Creator<FaceuInfo>() {
        public FaceuInfo createFromParcel(Parcel var1) {
            return new FaceuInfo(var1);
        }

        public FaceuInfo[] newArray(int var1) {
            return new FaceuInfo[var1];
        }
    };

    public float getColor_level() {
        return this.This;
    }

    public void setColor_level(float var1) {
        this.This = var1;
    }

    public float getBlur_level() {
        return this.thing;
    }

    public void setBlur_level(float var1) {
        this.thing = var1;
    }

    public float getCheek_thinning() {
        return this.of;
    }

    public void setCheek_thinning(float var1) {
        this.of = var1;
    }

    public float getEye_enlarging() {
        return this.darkness;
    }

    public void setEye_enlarging(float var1) {
        this.darkness = var1;
    }

    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "FaceuInfo [color_level=" + this.This + ", blur_level=" + this.thing + ", cheek_thinning=" + this.of + ", eye_enlarging=" + this.darkness + "]";
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeFloat(this.This);
        var1.writeFloat(this.thing);
        var1.writeFloat(this.of);
        var1.writeFloat(this.darkness);
    }

    protected FaceuInfo(Parcel var1) {
        this.This = var1.readFloat();
        this.thing = var1.readFloat();
        this.of = var1.readFloat();
        this.darkness = var1.readFloat();
    }

    public FaceuInfo() {
    }
}
