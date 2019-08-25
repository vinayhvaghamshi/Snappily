package com.rd.veuisdk.manager;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import java.util.ArrayList;

public class FaceuConfig implements Parcelable {
    private String This;
    private boolean thing = false;
    private float of = 0.48F;
    private float darkness = 4.0F;
    private float I = 0.68F;
    private float acknowledge = 1.53F;
    private ArrayList<FaceInfo> mine = new ArrayList();
    private ArrayList<FaceInfo> From = new ArrayList();
    public static final Creator<FaceuConfig> CREATOR = new Creator<FaceuConfig>() {
        public FaceuConfig createFromParcel(Parcel var1) {
            return new FaceuConfig(var1);
        }

        public FaceuConfig[] newArray(int var1) {
            return new FaceuConfig[var1];
        }
    };

    public float getColor_level() {
        return this.of;
    }

    public void setColor_level(float var1) {
        this.of = Math.min(1.0F, Math.max(0.0F, var1));
    }

    public float getBlur_level() {
        return this.darkness;
    }

    public void setBlur_level(float var1) {
        this.darkness = Math.min(6.0F, Math.max(0.0F, var1));
    }

    public float getCheek_thinning() {
        return this.I;
    }

    public void setCheek_thinning(float var1) {
        this.I = Math.min(2.0F, Math.max(0.0F, var1));
    }

    public float getEye_enlarging() {
        return this.acknowledge;
    }

    public void setEye_enlarging(float var1) {
        this.acknowledge = Math.min(4.0F, Math.max(0.0F, var1));
    }

    public boolean isEnableNetFaceu() {
        return this.thing;
    }

    public void enableNetFaceu(boolean var1, String var2) {
        this.thing = var1;
        this.This = var2;
    }

    public String getUrl() {
        return this.This;
    }

    public ArrayList<FaceInfo> getWebInfos() {
        return this.mine;
    }

    public void setWebInfos(ArrayList<FaceInfo> var1) {
        this.mine = var1;
    }

    public ArrayList<FaceInfo> getLists() {
        return this.From;
    }

    public FaceuConfig setLists(ArrayList<FaceInfo> var1) {
        this.From = var1;
        return this;
    }

    public FaceuConfig(ArrayList<FaceInfo> var1) {
        this.From = var1;
    }

    public FaceuConfig() {
    }

    public FaceuConfig addFaceu(FaceInfo var1) {
        if (null == this.From) {
            this.From = new ArrayList();
        }

        if (null != var1) {
            this.From.add(var1);
        }

        return this;
    }

    public FaceuConfig addFaceu(String var1, String var2, String var3) {
        return this.addFaceu(new FaceInfo(var1, var2, var3));
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeString(this.This);
        var1.writeByte((byte)(this.thing ? 1 : 0));
        var1.writeFloat(this.of);
        var1.writeFloat(this.darkness);
        var1.writeFloat(this.I);
        var1.writeFloat(this.acknowledge);
        var1.writeList(this.mine);
        var1.writeList(this.From);
    }

    protected FaceuConfig(Parcel var1) {
        this.This = var1.readString();
        this.thing = var1.readByte() != 0;
        this.of = var1.readFloat();
        this.darkness = var1.readFloat();
        this.I = var1.readFloat();
        this.acknowledge = var1.readFloat();
        this.mine = new ArrayList();
        var1.readList(this.mine, FaceInfo.class.getClassLoader());
        this.From = new ArrayList();
        var1.readList(this.From, FaceInfo.class.getClassLoader());
    }
}
