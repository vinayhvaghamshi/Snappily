package com.rd.vecore;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

import com.rd.vecore.models.MusicFilterType;
import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.xpk.editor.modal.AudioObject;
import com.rd.xpk.editor.modal.doo;
import com.rd.xpk.editor.modal.tryy;

public class Music implements Parcelable {
    private String This;
    private float thing = 0.0F;
    private float of = 0.0F;
    private float darkness = 0.0F;
    private float I = 0.0F;
    private int acknowledge = 100;
    private float mine = 0.0F;
    private float From = 0.0F;
    private float The = 0.0F;
    private float Tempest = 0.0F;
    private MusicFilterType V;
    private AudioObject i;
    public static final Creator<Music> CREATOR = new Creator<Music>() {
        public Music createFromParcel(Parcel var1) {
            return new Music(var1);
        }

        public Music[] newArray(int var1) {
            return new Music[var1];
        }
    };

    public String toString() {
        return "Music{musicPath='" + this.This + '\'' + ", mTrimStart=" + this.thing + ", mTrimEnd=" + this.of + ", mLineStart=" + this.darkness + ", mLineEnd=" + this.I + ", mMixFactor=" + this.acknowledge + ", mSpeed=" + this.mine + ", mFadeIn=" + this.From + ", mFadeOut=" + this.The + ", mIntrinsicDuration=" + this.Tempest + '}';
    }

    Music(String var1) {
        this.V = MusicFilterType.MUSIC_FILTER_NORMAL;
        this.Tempest = (float) EnhanceVideoEditor.getMediaInfo(var1, (tryy) null, (doo) null) / 1000.0F;
        this.This = var1;
    }

    void This(AudioObject var1) {
        this.i = var1;
    }

    float This() {
        return this.From;
    }

    float thing() {
        return this.The;
    }

    public MusicFilterType getMusicFilter() {
        return this.V;
    }

    public Music setMusicFilter(MusicFilterType var1) {
        this.V = var1 == null ? MusicFilterType.MUSIC_FILTER_NORMAL : var1;
        if (this.i != null) {
            this.i.setAudioFilterType(this.V.ordinal());
        }

        return this;
    }

    public void setTimeRange(float var1, float var2) {
        this.thing = var1;
        this.of = var2;
    }

    public float getTrimStart() {
        return this.thing;
    }

    public float getTrimEnd() {
        return this.of;
    }

    public void setMixFactor(int var1) {
        this.acknowledge = var1;
        if (this.i != null) {
            this.i.setMixFactor(var1);
        }

    }

    public int getMixFactor() {
        return this.i != null ? this.i.getMixFactor() : this.acknowledge;
    }

    public void setTimelineRange(float var1, float var2) {
        this.darkness = var1;
        this.I = var2;
    }

    public float getTimelineEnd() {
        return this.I;
    }

    public float getTimelineStart() {
        return this.darkness;
    }

    public String getMusicPath() {
        return this.This;
    }

    public void setSpeed(float var1) {
        this.mine = var1;
    }

    public float getSpeed() {
        return this.mine;
    }

    public void setFadeInOut(float var1, float var2) {
        this.From = var1;
        this.The = var2;
        if (this.i != null) {
            this.i.setFadeInOut((int) (var1 * 1000.0F), (int) (var2 * 1000.0F));
        }

    }

    public float getDuration() {
        return this.thing < this.of && this.of > 0.0F ? this.of - this.thing : this.Tempest;
    }

    public float getIntrinsicDuration() {
        return this.Tempest;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeString(this.This);
        var1.writeFloat(this.thing);
        var1.writeFloat(this.of);
        var1.writeFloat(this.darkness);
        var1.writeFloat(this.I);
        var1.writeInt(this.acknowledge);
        var1.writeFloat(this.mine);
        var1.writeFloat(this.From);
        var1.writeFloat(this.The);
        var1.writeFloat(this.Tempest);
        var1.writeInt(this.V == null ? -1 : this.V.ordinal());
    }

    protected Music(Parcel var1) {
        this.V = MusicFilterType.MUSIC_FILTER_NORMAL;
        this.This = var1.readString();
        this.thing = var1.readFloat();
        this.of = var1.readFloat();
        this.darkness = var1.readFloat();
        this.I = var1.readFloat();
        this.acknowledge = var1.readInt();
        this.mine = var1.readFloat();
        this.From = var1.readFloat();
        this.The = var1.readFloat();
        this.Tempest = var1.readFloat();
        int var2 = var1.readInt();
        this.V = var2 == -1 ? null : MusicFilterType.values()[var2];
    }
}
