package com.rd.veuisdk.utils;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

import com.rd.vecore.models.VisualFilterConfig;

public class IMediaParamImp implements Parcelable, constt {
    public static final Creator<IMediaParamImp> CREATOR = new Creator<IMediaParamImp>() {
        public IMediaParamImp createFromParcel(Parcel var1) {
            return new IMediaParamImp(var1);
        }

        public IMediaParamImp[] newArray(int var1) {
            return new IMediaParamImp[var1];
        }
    };
    private float This = 0.0F / 0.0F;
    private float thing = 0.0F / 0.0F;
    private float of = 0.0F / 0.0F;
    private float darkness = 0.0F / 0.0F;
    private float I = 0.0F / 0.0F;
    private float acknowledge = 0.0F / 0.0F;
    private int mine = -1;
    private int From = 0;
    private int The = 0;
    private VisualFilterConfig Tempest;

    public IMediaParamImp() {
    }

    protected IMediaParamImp(Parcel var1) {
        this.This = var1.readFloat();
        this.thing = var1.readFloat();
        this.of = var1.readFloat();
        this.darkness = var1.readFloat();
        this.I = var1.readFloat();
        this.acknowledge = var1.readFloat();
        this.mine = var1.readInt();
        this.From = var1.readInt();
        this.The = var1.readInt();
        this.Tempest = (VisualFilterConfig) var1.readParcelable(VisualFilterConfig.class.getClassLoader());
    }

    public String toString() {
        return "IMediaParamImp{mBrightness=" + this.This + ", mContrast=" + this.thing + ", mSaturation=" + this.of + ", mSharpen=" + this.darkness + ", mWhite=" + this.I + ", mVignette=" + this.acknowledge + ", mVignetteId=" + this.mine + ", nFilterMenuIndex=" + this.From + ", mCurrentFilterType=" + this.The + ", lookupConfig=" + this.Tempest + '}';
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeFloat(this.This);
        var1.writeFloat(this.thing);
        var1.writeFloat(this.of);
        var1.writeFloat(this.darkness);
        var1.writeFloat(this.I);
        var1.writeFloat(this.acknowledge);
        var1.writeInt(this.mine);
        var1.writeInt(this.From);
        var1.writeInt(this.The);
        var1.writeParcelable(this.Tempest, var2);
    }

    public int describeContents() {
        return 0;
    }

    public float darkness() {
        return this.This;
    }

    public void This(float var1) {
        this.This = var1;
    }

    public float I() {
        return this.thing;
    }

    public void thing(float var1) {
        this.thing = var1;
    }

    public float acknowledge() {
        return this.of;
    }

    public void of(float var1) {
        this.of = var1;
    }

    public float mine() {
        return this.darkness;
    }

    public void darkness(float var1) {
        this.darkness = var1;
    }

    public float From() {
        return this.I;
    }

    public void I(float var1) {
        this.I = var1;
    }

    public float The() {
        return this.acknowledge;
    }

    public void acknowledge(float var1) {
        this.acknowledge = var1;
    }

    public int Tempest() {
        return this.mine;
    }

    public void of(int var1) {
        this.mine = var1;
    }

    public boolean V() {
        return !Float.isNaN(this.This) || !Float.isNaN(this.thing) || !Float.isNaN(this.of) || !Float.isNaN(this.I) || !Float.isNaN(this.darkness);
    }

    public IMediaParamImp(int var1, int var2, VisualFilterConfig var3) {
        this.From = var1;
        this.The = var2;
        this.Tempest = var3;
    }

    public IMediaParamImp i() {
        IMediaParamImp var1 = new IMediaParamImp(this.From, this.The, this.Tempest);
        var1.This = this.This;
        var1.thing = this.thing;
        var1.of = this.of;
        var1.darkness = this.darkness;
        var1.I = this.I;
        var1.acknowledge = this.acknowledge;
        var1.mine = this.mine;
        return var1;
    }

    public void This(int var1) {
        this.From = var1;
    }

    public int This() {
        return this.From;
    }

    public VisualFilterConfig of() {
        return this.Tempest;
    }

    public void This(VisualFilterConfig var1) {
        this.Tempest = var1;
    }

    public int thing() {
        return this.The;
    }

    public void thing(int var1) {
        this.The = var1;
    }
}
