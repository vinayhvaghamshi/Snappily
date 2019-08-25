package com.rd.vecore.models.caption;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class TimeArray implements Parcelable {
    private int This;
    private int thing;
    public static final Creator<TimeArray> CREATOR = new Creator<TimeArray>() {
        public TimeArray createFromParcel(Parcel var1) {
            return new TimeArray(var1);
        }

        public TimeArray[] newArray(int var1) {
            return new TimeArray[var1];
        }
    };

    public int getBegin() {
        return this.This;
    }

    public int getEnd() {
        return this.thing;
    }

    public TimeArray(int var1, int var2) {
        this.This = var1;
        this.thing = var2;
    }

    public int getDuration() {
        return this.thing - this.This;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeInt(this.This);
        var1.writeInt(this.thing);
    }

    protected TimeArray(Parcel var1) {
        this.This = var1.readInt();
        this.thing = var1.readInt();
    }
}
