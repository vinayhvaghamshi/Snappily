package com.rd.veuisdk.ae.model;

import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.models.MediaObject;

public class BackgroundMedia implements Parcelable {
    private String This;
    private float thing;
    private float of;
    private String darkness;
    private RectF I = new RectF(0.0F, 0.0F, 1.0F, 1.0F);
    private String acknowledge;
    public static final Creator<BackgroundMedia> CREATOR = new Creator<BackgroundMedia>() {
        public BackgroundMedia createFromParcel(Parcel var1) {
            return new BackgroundMedia(var1);
        }

        public BackgroundMedia[] newArray(int var1) {
            return new BackgroundMedia[var1];
        }
    };

    public BackgroundMedia(String var1) {
        this.This = var1;
    }

    protected BackgroundMedia(Parcel var1) {
        this.This = var1.readString();
        this.thing = var1.readFloat();
        this.of = var1.readFloat();
        this.darkness = var1.readString();
        this.I = (RectF)var1.readParcelable(RectF.class.getClassLoader());
        this.acknowledge = var1.readString();
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeString(this.This);
        var1.writeFloat(this.thing);
        var1.writeFloat(this.of);
        var1.writeString(this.darkness);
        var1.writeParcelable(this.I, var2);
        var1.writeString(this.acknowledge);
    }

    public int describeContents() {
        return 0;
    }

    public void This(float var1) {
        this.thing = var1;
    }

    public void thing(float var1) {
        this.of = var1;
    }

    public void This(String var1) {
        this.darkness = var1;
    }

    public void This(RectF var1) {
        this.I = var1;
    }

    public void thing(String var1) {
        this.acknowledge = var1;
    }

    public String toString() {
        return "BackgroundMedia [src=" + this.This + ", begintime=" + this.thing + ", duration=" + this.of + ", music=" + this.darkness + ",cropRect=" + this.I + "]";
    }

    public MediaObject This() {
        try {
            MediaObject var1 = new MediaObject(this.This);
            var1.setTimeRange(this.thing, this.thing + this.of);
            RectF var2 = new RectF(this.I.left * (float)var1.getWidth(), this.I.top * (float)var1.getHeight(), this.I.right * (float)var1.getWidth(), this.I.bottom * (float)var1.getHeight());
            var1.setClipRectF(var2);
            return var1;
        } catch (InvalidArgumentException var3) {
            var3.printStackTrace();
            return null;
        }
    }
}
