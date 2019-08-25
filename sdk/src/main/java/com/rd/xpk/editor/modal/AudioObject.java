package com.rd.xpk.editor.modal;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public class AudioObject extends M {
    public static final int AUDIO_TYPE_MAIN = 0;
    public static final int AUDIO_TYPE_BACKGROUND = 1;
    public static final int AUDIO_TYPE_DUBBING = 2;
    public static final Creator<AudioObject> CREATOR = new Creator<AudioObject>() {
        public AudioObject createFromParcel(Parcel var1) {
            AudioObject var2 = new AudioObject();
            var2.readFromParcel(var1);
            return var2;
        }

        public AudioObject[] newArray(int var1) {
            return new AudioObject[var1];
        }
    };

    public AudioObject(String var1, int var2) {
        this.setIntrinsicDuration(var2);
        this.setMediaFilePath(var1);
        this.setMixFactor(75);
        this.setAudioType(2);
    }

    public AudioObject(AudioObject var1) {
        super(var1);
    }

    private AudioObject() {
    }

    protected int getMediaObjectType() {
        this.setId(this.hashCode());
        return 1;
    }

    protected int getDuration(boolean var1) {
        return !var1 && this.getSpeed() != 0.0F ? (int)((float)super.getDuration(var1) / this.getSpeed()) : super.getDuration(var1);
    }

    public void setMediaFilePath(String var1) {
        super.setMediaFilePath(var1);
    }

    public float getSpeed() {
        return (float)this.native_getInteger(19) / 100.0F;
    }

    public boolean setSpeed(float var1) {
        if ((double)var1 >= 0.25D && var1 <= 4.0F) {
            this.native_setData(19, (int)(var1 * 100.0F));
            return true;
        } else {
            return false;
        }
    }

    public int getMixFactor() {
        return this.native_getInteger(18);
    }

    public void setMixFactor(int var1) {
        this.native_setData(18, var1);
    }

    public void setAudioFilterType(int var1) {
        this.native_setData(4, (long)var1);
    }

    public int getAudioFilterType() {
        return this.native_getInteger(4);
    }

    public int getAudioType() {
        return (int)this.native_getLong(20);
    }

    public boolean setAudioType(int var1) {
        if (var1 >= 0 && var1 <= 2) {
            this.native_setData(20, var1);
            return true;
        } else {
            return false;
        }
    }

    public String toString() {
        return String.format("%s,factor(%d)", super.toString(), this.getMixFactor());
    }

    protected void readFromParcel(Parcel var1) {
        super.readFromParcel(var1);
    }

    public void writeToParcel(Parcel var1, int var2) {
        super.writeToParcel(var1, var2);
    }

    public M clone() {
        return new AudioObject(this);
    }
}
