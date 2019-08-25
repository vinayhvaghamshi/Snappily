package com.rd.veuisdk.model;

import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import java.util.ArrayList;

public class MokuTemplate implements Parcelable {
    private ArrayList<RectF> This = new ArrayList();
    private int thing;
    public static final Creator<MokuTemplate> CREATOR = new Creator<MokuTemplate>() {
        public MokuTemplate createFromParcel(Parcel var1) {
            return new MokuTemplate(var1);
        }

        public MokuTemplate[] newArray(int var1) {
            return new MokuTemplate[var1];
        }
    };

    public MokuTemplate() {
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeTypedList(this.This);
        var1.writeInt(this.thing);
    }

    protected MokuTemplate(Parcel var1) {
        this.This = var1.createTypedArrayList(RectF.CREATOR);
        this.thing = var1.readInt();
    }
}
