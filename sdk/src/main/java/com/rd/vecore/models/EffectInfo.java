package com.rd.vecore.models;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import java.io.Serializable;

public class EffectInfo implements Parcelable, EffectResourceStore {
    public static final int Unknown = -1;
    private EffectType This;
    private int thing;
    private float of;
    private float darkness;
    private Object I;
    public static final Creator<EffectInfo> CREATOR = new Creator<EffectInfo>() {
        public EffectInfo createFromParcel(Parcel var1) {
            return new EffectInfo(var1);
        }

        public EffectInfo[] newArray(int var1) {
            return new EffectInfo[var1];
        }
    };
    private Object acknowledge;

    public int getFilterId() {
        return this.thing;
    }

    public void setFilterId(int var1) {
        this.thing = var1;
    }

    public EffectInfo(int var1) {
        this.This = EffectType.NONE;
        this.thing = -1;
        this.setFilterId(var1);
    }

    public EffectInfo(EffectType var1) {
        this.This = EffectType.NONE;
        this.thing = -1;
        this.This = var1;
    }

    public void setTag(Object var1) {
        this.I = var1;
    }

    public Object getTag() {
        return this.I;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeString("181229EffectInfo");
        var1.writeInt(1);
        var1.writeInt(this.thing);
        if (this.I instanceof Parcelable) {
            var1.writeInt(-200);
            var1.writeParcelable((Parcelable)this.I, var2);
        } else if (this.I instanceof Serializable) {
            var1.writeInt(-201);
            var1.writeSerializable((Serializable)this.I);
        } else {
            var1.writeInt(-202);
        }

        var1.writeInt(this.This.ordinal());
        var1.writeFloat(this.of);
        var1.writeFloat(this.darkness);
    }

    public EffectInfo() {
        this.This = EffectType.NONE;
        this.thing = -1;
    }

    public String toString() {
        return "EffectInfo{mEffectType=" + this.This + ", nFilterId=" + this.thing + ", mStartTime=" + this.of + ", mEndTime=" + this.darkness + ", mTag=" + this.I + ", mObject=" + this.acknowledge + '}';
    }

    protected EffectInfo(Parcel var1) {
        this.This = EffectType.NONE;
        this.thing = -1;
        int var2 = var1.dataPosition();
        String var3 = var1.readString();
        if ("181229EffectInfo".equals(var3)) {
            int var4 = var1.readInt();
            this.thing = var1.readInt();
            int var5 = var1.readInt();
            if (var5 == -200) {
                this.I = var1.readParcelable(this.getClass().getClassLoader());
            } else if (var5 == -201) {
                this.I = var1.readSerializable();
            } else {
                this.I = null;
            }
        } else {
            var1.setDataPosition(var2);
        }

        this.This = EffectType.values()[var1.readInt()];
        this.of = var1.readFloat();
        this.darkness = var1.readFloat();
    }

    public EffectType getEffectType() {
        return this.This;
    }

    public void setEffectType(EffectType var1) {
        this.This = var1;
    }

    public float getStartTime() {
        return this.of;
    }

    public float getEndTime() {
        return this.darkness;
    }

    public void setTimeRange(float var1, float var2) {
        this.of = var1;
        this.darkness = var2;
    }

    public void setData(Object var1) {
        this.acknowledge = var1;
    }

    public Object getData() {
        return this.acknowledge;
    }

    public EffectInfo clone() {
        EffectInfo var1 = new EffectInfo();
        var1.setFilterId(this.getFilterId());
        var1.setTimeRange(this.getStartTime(), this.getEndTime());
        var1.setEffectType(this.getEffectType());
        var1.setData(this.getData());
        var1.setTag(this.getTag());
        return var1;
    }
}
