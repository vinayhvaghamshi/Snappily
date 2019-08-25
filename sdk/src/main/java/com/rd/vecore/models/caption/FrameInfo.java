package com.rd.vecore.models.caption;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class FrameInfo implements Parcelable {
    public int time;
    public String path;
    public static final Creator<FrameInfo> CREATOR = new Creator<FrameInfo>() {
        public FrameInfo createFromParcel(Parcel var1) {
            return new FrameInfo(var1);
        }

        public FrameInfo[] newArray(int var1) {
            return new FrameInfo[var1];
        }
    };

    public FrameInfo(int var1, String var2) {
        this.time = var1;
        this.path = var2;
    }

    protected FrameInfo(Parcel var1) {
        this.time = var1.readInt();
        this.path = var1.readString();
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeInt(this.time);
        var1.writeString(this.path);
    }

    public int describeContents() {
        return 0;
    }
}
