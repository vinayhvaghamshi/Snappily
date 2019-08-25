package com.rd.veuisdk.manager;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class EditObject implements Parcelable {
    private String This = null;
    private RectF thing;
    private float of;
    private float darkness;
    public static final Creator<EditObject> CREATOR = new Creator<EditObject>() {
        public EditObject createFromParcel(Parcel var1) {
            return new EditObject(var1);
        }

        public EditObject[] newArray(int var1) {
            return new EditObject[var1];
        }
    };

    public EditObject(String var1) {
        this.This = var1;
    }

    public String getObjectPath() {
        return this.This;
    }

    public void setObjectPath(String var1) {
        this.This = var1;
    }

    public float getStartTime() {
        return this.of;
    }

    public void setStartTime(float var1) {
        this.of = var1;
    }

    public float getEndTime() {
        return this.darkness;
    }

    public void setEndTime(float var1) {
        this.darkness = var1;
    }

    public RectF getCropRect() {
        return this.thing;
    }

    public void setCropRect(RectF var1) {
        this.thing = var1;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeString(this.This);
        var1.writeParcelable(this.thing, var2);
        var1.writeFloat(this.of);
        var1.writeFloat(this.darkness);
    }

    protected EditObject(Parcel var1) {
        this.This = var1.readString();
        this.thing = (RectF)var1.readParcelable(Rect.class.getClassLoader());
        this.of = var1.readFloat();
        this.darkness = var1.readFloat();
    }
}
