package com.rd.vecore.models;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class Transition implements Parcelable {
    private String This;
    private TransitionType thing;
    private String of;
    private float darkness = 1.0F;
    public static final Creator<Transition> CREATOR = new Creator<Transition>() {
        public Transition createFromParcel(Parcel var1) {
            return new Transition(var1);
        }

        public Transition[] newArray(int var1) {
            return new Transition[var1];
        }
    };

    public String getTitle() {
        return this.This;
    }

    public void setTitle(String var1) {
        this.This = var1;
    }

    public Transition(TransitionType var1) {
        this.thing = var1;
    }

    public Transition(TransitionType var1, String var2) {
        this.thing = var1;
        this.of = var2;
    }

    public TransitionType getType() {
        return this.thing;
    }

    public Transition setType(TransitionType var1) {
        this.thing = var1;
        return this;
    }

    public String getGrayAlphaPath() {
        return this.of;
    }

    public Transition setGrayAlphaPath(String var1) {
        this.of = var1;
        return this;
    }

    public float getDuration() {
        return this.darkness;
    }

    public Transition setDuration(float var1) {
        this.darkness = var1;
        return this;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeString(this.This);
        var1.writeInt(this.thing == null ? -1 : this.thing.ordinal());
        var1.writeString(this.of);
        var1.writeFloat(this.darkness);
    }

    protected Transition(Parcel var1) {
        this.This = var1.readString();
        int var2 = var1.readInt();
        this.thing = var2 == -1 ? null : TransitionType.values()[var2];
        this.of = var1.readString();
        this.darkness = var1.readFloat();
    }
}
