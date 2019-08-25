package com.rd.vecore.models;

import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class MaskObject implements Parcelable {
    private MediaType This;
    private String thing;
    private float of;
    private float darkness;
    private RectF I = new RectF();
    private int acknowledge;
    private int mine;
    private float From = 0.0F;
    public static final Creator<MaskObject> CREATOR = new Creator<MaskObject>() {
        public MaskObject createFromParcel(Parcel var1) {
            return new MaskObject(var1);
        }

        public MaskObject[] newArray(int var1) {
            return new MaskObject[var1];
        }
    };

    public void setMediaPath(String var1) {
        this.thing = var1;
    }

    public String getMediaPath() {
        return this.thing;
    }

    public MaskObject clone() {
        MaskObject var1 = new MaskObject();
        var1.setMediaPath(this.getMediaPath());
        var1.This = this.This;
        var1.of = this.of;
        var1.darkness = this.darkness;
        var1.I = null != this.I ? new RectF(this.I) : null;
        var1.acknowledge = this.acknowledge;
        var1.mine = this.mine;
        var1.From = this.From;
        return var1;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeInt(this.This == null ? -1 : this.This.ordinal());
        var1.writeString(this.thing);
        var1.writeFloat(this.of);
        var1.writeFloat(this.darkness);
        var1.writeParcelable(this.I, var2);
        var1.writeInt(this.acknowledge);
        var1.writeInt(this.mine);
        var1.writeFloat(this.From);
    }

    public MaskObject() {
    }

    protected MaskObject(Parcel var1) {
        int var2 = var1.readInt();
        this.This = var2 == -1 ? null : MediaType.values()[var2];
        this.thing = var1.readString();
        this.of = var1.readFloat();
        this.darkness = var1.readFloat();
        this.I = (RectF)var1.readParcelable(RectF.class.getClassLoader());
        this.acknowledge = var1.readInt();
        this.mine = var1.readInt();
        this.From = var1.readFloat();
    }
}
