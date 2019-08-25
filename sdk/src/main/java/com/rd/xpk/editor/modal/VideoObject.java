package com.rd.xpk.editor.modal;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import java.util.Locale;

public class VideoObject extends ImageObject {
    private boolean This;
    public static final Creator<VideoObject> CREATOR = new Creator<VideoObject>() {
        public VideoObject createFromParcel(Parcel var1) {
            VideoObject var2 = new VideoObject();
            var2.readFromParcel(var1);
            return var2;
        }

        public VideoObject[] newArray(int var1) {
            return new VideoObject[var1];
        }
    };

    public VideoObject(int var1, int var2, int var3) {
        this.setIntrinsicDuration(var1);
        this.setWidth(var2);
        this.setHeight(var3);
        this.setMixFactor(100);
        this.setLayoutMode(1);
        this.setAudioType(0);
    }

    public VideoObject(String var1, int var2, int var3, int var4, boolean var5) {
        this(var2, var3, var4);
        this.setMediaFilePath(var1);
        this.setHasAudio(var5);
    }

    public VideoObject(VideoObject var1) {
        super(var1);
        this.This = var1.This;
    }

    private VideoObject() {
    }

    protected int getMediaObjectType() {
        this.setId(this.hashCode());
        return 3;
    }

    public int getAudioType() {
        return (int)(this.native_getLong(20) >> 32);
    }

    public boolean setAudioType(int var1) {
        if (var1 >= 0 && var1 <= 2) {
            long var2 = this.native_getLong(20);
            var2 &= 4294967295L;
            var2 |= (long)var1 << 32;
            this.native_setData(20, var2);
            return true;
        } else {
            return false;
        }
    }

    public void setAudioFilterType(int var1) {
        long var2 = this.native_getLong(4);
        var2 &= 4294967295L;
        var2 |= (long)var1 << 32;
        this.native_setData(4, var2);
    }

    public int getAudioFilterType() {
        return (int)(this.native_getLong(4) >> 32);
    }

    public void setAngle(int var1) {
        super.setAngle(var1);
    }

    public int getMixFactor() {
        return this.native_getInteger(18);
    }

    public void setMixFactor(int var1) {
        this.native_setData(18, var1);
    }

    public float getSpeed() {
        return (float)this.native_getInteger(19) / 100.0F;
    }

    public boolean setSpeed(float var1) {
        if ((double)var1 >= 0.2D && var1 <= 5.0F) {
            this.native_setData(19, (int)(var1 * 100.0F));
            return true;
        } else {
            return false;
        }
    }

    public boolean isHasAudio() {
        return this.This;
    }

    public VideoObject setHasAudio(boolean var1) {
        this.This = var1;
        return this;
    }

    protected int getDuration(boolean var1) {
        return !var1 && this.getSpeed() != 0.0F ? (int)((float)super.getDuration(false) / this.getSpeed()) : super.getDuration(var1);
    }

    public final void setDefaultZoomAnimation(boolean var1) {
    }

    public final void setMediaSourceBytes(byte[] var1, int var2, int var3) {
    }

    public String toString() {
        return String.format(Locale.getDefault(), "%s,speed(%.3f),factor(%d)", super.toString(), this.getSpeed(), this.getMixFactor());
    }

    public void addClipTime(Rect var1, int var2) {
        this.native_setArrayData(0, -1, this.rectToLong(var1));
        this.native_setArrayData(1, -1, (long)var2);
    }

    public int getClipListSize() {
        return this.native_getArrayDataSize(0);
    }

    public VideoObject.ClipPoint getClipTime(int var1) {
        Rect var2 = this.longToRect(this.native_getArrayData(0, var1));
        VideoObject.ClipPoint var3 = new VideoObject.ClipPoint(new RectF(var2), (int)this.native_getArrayData(1, var1));
        return var3;
    }

    public boolean removeAllClipTimeList() {
        boolean var1 = this.native_removeArrayData(0) >= 0;
        boolean var2 = this.native_removeArrayData(1) >= 0;
        return var1 && var2;
    }

    protected Rect getValidClipRectangleStart() {
        Rect var1 = this.getClipRectangleStart();
        if (var1.isEmpty() && this.getClipListSize() > 0) {
            this.getClipTime(0).rectClip.round(var1);
        }

        return var1;
    }

    public M clone() {
        return new VideoObject(this);
    }

    public void setAudioMute(boolean var1) {
        if (var1) {
            this.appendFlag(4L);
        } else {
            this.removeFlag(4L);
        }

    }

    public boolean isAudioMute() {
        return this.existsFlag(4L);
    }

    public void enableRepeat(boolean var1) {
        if (var1) {
            this.appendFlag(8L);
        } else {
            this.removeFlag(8L);
        }

    }

    public boolean repeatEnabled() {
        return this.existsFlag(8L);
    }

    public void enableForceSW(boolean var1) {
        if (var1) {
            this.appendFlag(16L);
        } else {
            this.removeFlag(16L);
        }

    }

    public boolean forceSWEnabled() {
        return this.existsFlag(16L);
    }

    public void enablePreloading(boolean var1) {
        if (var1) {
            this.appendFlag(32L);
        } else {
            this.removeFlag(32L);
        }

    }

    public boolean preloadingEnabled() {
        return this.existsFlag(32L);
    }

    public void writeToParcel(Parcel var1, int var2) {
        super.writeToParcel(var1, var2);
        int var3 = this.getClipListSize();
        var1.writeByte((byte)(this.This ? 1 : 0));
        var1.writeInt(var3);

        for(int var4 = 0; var4 < var3; ++var4) {
            long var5 = this.native_getArrayData(0, var4);
            var1.writeLong(var5);
            var5 = this.native_getArrayData(1, var4);
            var1.writeLong(var5);
        }

    }

    protected void readFromParcel(Parcel var1) {
        super.readFromParcel(var1);
        this.This = var1.readByte() == 1;
        int var2 = var1.readInt();

        for(int var3 = 0; var3 < var2; ++var3) {
            long var4 = var1.readLong();
            this.native_setArrayData(0, -1, var4);
            var4 = var1.readLong();
            this.native_setArrayData(1, -1, var4);
        }

    }

    public static class ClipPoint implements Parcelable {
        public final RectF rectClip;
        public final int clipTime;
        public static final Creator<VideoObject.ClipPoint> CREATOR = new Creator<VideoObject.ClipPoint>() {
            public VideoObject.ClipPoint createFromParcel(Parcel var1) {
                return new VideoObject.ClipPoint(var1);
            }

            public VideoObject.ClipPoint[] newArray(int var1) {
                return new VideoObject.ClipPoint[var1];
            }
        };

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(Parcel var1, int var2) {
            var1.writeParcelable(this.rectClip, var2);
            var1.writeInt(this.clipTime);
        }

        public ClipPoint(RectF var1, int var2) {
            this.rectClip = var1;
            this.clipTime = var2;
        }

        protected ClipPoint(Parcel var1) {
            this.rectClip = (RectF)var1.readParcelable(Rect.class.getClassLoader());
            this.clipTime = var1.readInt();
        }
    }
}
