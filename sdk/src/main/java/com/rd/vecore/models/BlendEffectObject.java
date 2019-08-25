package com.rd.vecore.models;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;

public class BlendEffectObject implements Parcelable {
    private String This;
    private String thing;
    private BlendEffectObject.EffectObjectType of;
    private float darkness;
    private float I;
    private boolean acknowledge;
    private String mine;
    private int From;
    private float The;
    private float Tempest;
    public Object mTag;
    public static final Creator<BlendEffectObject> CREATOR = new Creator<BlendEffectObject>() {
        public BlendEffectObject createFromParcel(Parcel var1) {
            return new BlendEffectObject(var1);
        }

        public BlendEffectObject[] newArray(int var1) {
            return new BlendEffectObject[var1];
        }
    };

    public BlendEffectObject setMediaPath(String var1) {
        this.This = var1;
        return this;
    }

    public String getMediaPath() {
        return this.This;
    }

    public String getMaskMediaPath() {
        return this.thing;
    }

    public BlendEffectObject setMaskMediaPath(String var1) {
        this.thing = var1;
        return this;
    }

    public boolean isSameMediaPath() {
        return TextUtils.isEmpty(this.thing) ? true : TextUtils.equals(this.thing, this.This);
    }

    public float getStartTime() {
        return this.darkness;
    }

    public void setStartTime(float var1) {
        this.darkness = var1;
    }

    public float getEndTime() {
        return this.I;
    }

    public void setEndTime(float var1) {
        this.I = var1;
    }

    public float getDuration() {
        return this.I - this.darkness;
    }

    public boolean isRepeat() {
        return this.acknowledge;
    }

    public void setRepeat(boolean var1) {
        this.acknowledge = var1;
    }

    public String getFilterType() {
        return this.mine;
    }

    public void setFilterType(String var1) {
        this.mine = var1;
    }

    public BlendEffectObject.EffectObjectType getEffectObjectType() {
        return this.of;
    }

    public int getFPS() {
        return this.From;
    }

    public void setFPS(int var1) {
        this.From = var1;
    }

    public float getWidth() {
        return this.The;
    }

    public void setWidth(float var1) {
        this.The = var1;
    }

    public float getHeight() {
        return this.Tempest;
    }

    public void setHeight(float var1) {
        this.Tempest = var1;
    }

    public BlendEffectObject(String var1, BlendEffectObject.EffectObjectType var2) {
        this.This = var1;
        this.of = var2;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeString(this.This);
        var1.writeString(this.thing);
        var1.writeInt(this.of == null ? -1 : this.of.ordinal());
        var1.writeFloat(this.darkness);
        var1.writeFloat(this.I);
        var1.writeByte((byte)(this.acknowledge ? 1 : 0));
        var1.writeString(this.mine);
        var1.writeInt(this.From);
        var1.writeFloat(this.The);
        var1.writeFloat(this.Tempest);
    }

    protected BlendEffectObject(Parcel var1) {
        this.This = var1.readString();
        this.thing = var1.readString();
        int var2 = var1.readInt();
        this.of = var2 == -1 ? null : BlendEffectObject.EffectObjectType.values()[var2];
        this.darkness = var1.readFloat();
        this.I = var1.readFloat();
        this.acknowledge = var1.readByte() != 0;
        this.mine = var1.readString();
        this.From = var1.readInt();
        this.The = var1.readFloat();
        this.Tempest = var1.readFloat();
    }

    public static enum EffectObjectType {
        SCREEN,
        MASK;

        private EffectObjectType() {
        }
    }
}
