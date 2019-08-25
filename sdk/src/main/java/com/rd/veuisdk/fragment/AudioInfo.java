package com.rd.veuisdk.fragment;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.rd.lib.utils.FileUtils;
import com.rd.lib.utils.FileUtils.IExport2;
import com.rd.vecore.Music;
import com.rd.vecore.VirtualVideo;
import com.rd.veuisdk.utils.switchh;
import java.io.File;

public class AudioInfo implements Parcelable {
    private int This = 0;
    private int thing;
    private int of;
    private int darkness = 50;
    private String I;
    private Music acknowledge;
    public static final Creator<AudioInfo> CREATOR = new Creator<AudioInfo>() {
        public AudioInfo createFromParcel(Parcel var1) {
            return new AudioInfo(var1);
        }

        public AudioInfo[] newArray(int var1) {
            return new AudioInfo[var1];
        }
    };

    public AudioInfo(int var1, String var2) {
        this.This = var1;
        this.I = var2;
    }

    protected AudioInfo(Parcel var1) {
        this.This = var1.readInt();
        this.thing = var1.readInt();
        this.of = var1.readInt();
        this.darkness = var1.readInt();
        this.I = var1.readString();
        this.acknowledge = (Music)var1.readParcelable(Music.class.getClassLoader());
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeInt(this.This);
        var1.writeInt(this.thing);
        var1.writeInt(this.of);
        var1.writeInt(this.darkness);
        var1.writeString(this.I);
        var1.writeParcelable(this.acknowledge, var2);
    }

    public int describeContents() {
        return 0;
    }

    public String This() {
        return this.I;
    }

    public int thing() {
        return this.thing;
    }

    public void This(int var1) {
        this.thing = var1;
    }

    public int of() {
        return this.of;
    }

    public void thing(int var1) {
        this.of = var1;
    }

    public int darkness() {
        return this.This;
    }

    public int I() {
        return this.darkness;
    }

    public void of(int var1) {
        this.darkness = var1;
        if (null != this.acknowledge) {
            this.acknowledge.setMixFactor(var1);
        }

    }

    public String toString() {
        return "AudioInfo [audioInfoId=" + this.This + ", startRecordTime=" + this.thing + ", endRecordTime=" + this.of + "]";
    }

    public Music acknowledge() {
        if (null == this.acknowledge) {
            this.From();
        }

        return this.acknowledge;
    }

    private void From() {
        this.acknowledge = VirtualVideo.createMusic(this.I);
        int var1 = this.of() - this.thing();
        if (switchh.This(this.acknowledge.getIntrinsicDuration()) < var1) {
            var1 = switchh.This(this.acknowledge.getIntrinsicDuration());
        }

        this.acknowledge.setTimeRange(0.0F, switchh.This(var1));
        this.acknowledge.setTimelineRange(switchh.This(this.thing()), switchh.This(this.of()));
        this.acknowledge.setMixFactor(this.I());
    }

    public void mine() {
        if (null != this.acknowledge) {
            this.acknowledge = null;
        }

    }

    public AudioInfo(AudioInfo var1) {
        this.This = var1.This;
        this.thing = var1.thing;
        this.of = var1.of;
        this.darkness = var1.darkness;
        this.I = var1.I;
    }

    public boolean equals(Object var1) {
        if (null != var1 && var1 instanceof AudioInfo) {
            AudioInfo var2 = (AudioInfo)var1;
            if (var2.This().equals(this.This()) && var2.thing() == this.thing() && var2.of() == this.of() && this.I() == var2.I()) {
                return true;
            }
        }

        return false;
    }

    public void This(float var1) {
        this.thing = (int)((float)this.thing + var1);
        this.of = (int)((float)this.of + var1);
        this.acknowledge = null;
    }

    public void This(String var1) {
        if (FileUtils.isExist(var1) && !this.I.contains(var1)) {
            File var2 = new File(this.I);
            File var3 = new File(var1, var2.getName());
            FileUtils.syncCopyFile(var2, var3, (IExport2)null);
            this.acknowledge = null;
            this.I = var3.getAbsolutePath();
        }

    }
}
