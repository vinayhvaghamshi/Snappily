package com.rd.xpk.editor.modal;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Locale;

public abstract class M implements Parcelable {
    public static final String TAG = "MediaObject";
    protected static Matrix matrix = new Matrix();
    protected static final int RESULT_OK = 0;
    protected static final int MO_TYPE_TRANSITION = 0;
    protected static final int MO_TYPE_AUDIO = 1;
    protected static final int MO_TYPE_IMAGE = 2;
    protected static final int MO_TYPE_VIDEO = 3;
    protected static final int MO_TYPE_GROUP = 4;
    protected static final int MO_TYPE_SUBTITLES_EFFECTS = 5;
    protected static final int MO_TYPE_BLEND_VIDEO_OBJECT = 6;
    protected static final int MO_TYPE_ANIMATION_EFFECTS = 7;
    protected static final int MO_TYPE_CUSTOM_DRAW = 8;
    protected static final int MO_TYPE_PARTICLE_EFFECT = 9;
    protected static final int MO_INDEX_TYPE = 0;
    protected static final int MO_INDEX_ID = 1;
    protected static final int MO_INDEX_WIDTH_HEIGHT = 2;
    protected static final int MO_INDEX_INTRINSIC_DURATION = 3;
    protected static final int MO_INDEX_FILTER_TYPE = 4;
    protected static final int MO_INDEX_TIME_START = 5;
    protected static final int MO_INDEX_TIME_END = 6;
    protected static final int MO_INDEX_TIMELINE_FROM = 7;
    protected static final int MO_INDEX_TIMELINE_TO = 8;
    protected static final int MO_INDEX_FADE_IN = 9;
    protected static final int MO_INDEX_FADE_OUT = 10;
    protected static final int MO_INDEX_TRANSITION_IN = 11;
    protected static final int MO_INDEX_TRANSITION_OUT = 12;
    protected static final int MO_INDEX_MOVE_CLASS = 13;
    protected static final int MO_INDEX_RC_START = 14;
    protected static final int MO_INDEX_RC_END = 15;
    protected static final int MO_INDEX_RC_CLIP_START = 16;
    protected static final int MO_INDEX_RC_CLIP_END = 17;
    protected static final int MO_INDEX_MIX_FACTOR = 18;
    protected static final int MO_INDEX_SPEED = 19;
    protected static final int MO_INDEX_ANGLE_OR_AUDIO_TYPE = 20;
    protected static final int MO_INDEX_FLIP = 21;
    protected static final int MO_INDEX_SHOW_ANGLE_PARAMS = 22;
    protected static final int MO_ARRAY_INDEX_CLIP_LIST = 0;
    protected static final int MO_ARRAY_INDEX_CLIP_TIME_LIST = 1;
    protected static final int MO_ARRAY_INDEX_BIND_DATA = 2;
    protected static final int MO_ARRAY_INDEX_MEDIA_SOURCE_TIME = 3;
    protected static final int MO_ARRAY_INDEX_TYPE_EXTERNAL_PROPERTY = 4;
    protected static final int MO_ARRAY_INDEX_MULTI_QUAD2_LIST = 5;
    protected static final int MO_ARRAY_INDEX_MULTI_QUAD2_TIME_PARAMS_LIST = 6;
    protected static final int MO_ARRAY_INDEX_MAX = 6;
    protected static final int BYTES_INDEX_MEDIA_SOURCE_BYTES = 0;
    protected static final int BYTES_INDEX_MEDIA_SOURCE_PATH0 = 100;
    protected static final int BYTES_INDEX_MEDIA_SOURCE_PATH_MAX = 200;
    protected static final int BYTES_INDEX_FILTER_PARAMETERS = 201;
    protected static final int DEFAULT_MEDIA_SOURCE_PATH_INDEX = 0;
    protected long m_lNativeHandle;
    private int This = -2147483648;
    private Object thing;
    protected final int EP_INDEX_FLAG = 0;
    public static final int MEDIA_LAYOUT_MODE_NONE = 0;
    public static final int MEDIA_LAYOUT_MODE_KEEP = 1;
    public static final int MEDIA_LAYOUT_MODE_EXPANDING = 2;

    protected M() {
        this.native_setup((M) null);
        this.native_setData(0, this.getMediaObjectType());
        this.setFadeInOutMax(100, 100, 0);
    }

    public M(M var1) {
        this.native_setup(var1);
        this.setId(this.hashCode());
        this.native_setData(0, this.getMediaObjectType());
    }

    public Object getTag() {
        return this.thing;
    }

    public void setTag(Object var1) {
        this.thing = var1;
    }

    protected abstract int getMediaObjectType();

    public int getSortWeight() {
        return this.This;
    }

    public void setSortWeight(int var1) {
        this.This = var1;
    }

    public void resetSortWeight() {
        this.This = -2147483648;
    }

    public boolean isDefaultSortWeight() {
        return this.This == -2147483648;
    }

    public abstract M clone();

    public int getId() {
        return this.native_getInteger(1);
    }

    protected void setId(int var1) {
        this.native_setData(1, var1);
    }

    protected void setIntrinsicDuration(int var1) {
        this.native_setData(3, var1);
    }

    public int getIntrinsicDuration() {
        return this.native_getInteger(3);
    }

    protected void setWidth(int var1) {
        if (var1 >= 0) {
            long var2 = this.native_getLong(2);
            var2 = (long) var1 << 32 | (long) this.getHeight();
            this.native_setData(2, var2);
        }

    }

    protected int getWidth() {
        long var1 = this.native_getLong(2);
        return (int) (var1 >> 32);
    }

    protected void setHeight(int var1) {
        if (var1 >= 0) {
            long var2 = this.native_getLong(2);
            long var4 = var2 >> 32;
            var2 = var4 << 32 | (long) var1;
            this.native_setData(2, var2);
        }

    }

    protected int getHeight() {
        long var1 = this.native_getLong(2);
        return (int) (var1 & -1L);
    }

    public int getDuration() {
        return this.getDuration(false);
    }

    protected int getDuration(boolean var1) {
        return Math.max(this.getTimeEnd() - this.getTimeStart(), 0);
    }

    public boolean setTimeRange(int var1, int var2) {
        if (var1 >= var2 && (var1 != var2 || var1 != 0)) {
            return false;
        } else {
            this.native_setData(5, Math.min(var1, this.getIntrinsicDuration()));
            this.native_setData(6, Math.min(var2, this.getIntrinsicDuration()));
            return true;
        }
    }

    public int getTimeStart() {
        return this.native_getInteger(5);
    }

    public int getTimeEnd() {
        int var1 = this.native_getInteger(6);
        if (0 == var1) {
            var1 = this.getIntrinsicDuration();
        }

        return var1;
    }

    public boolean setTimelineRange(int var1, int var2) {
        this.native_setData(7, var1);
        this.native_setData(8, var2);
        return true;
    }

    public int getTimelineFrom() {
        return this.native_getInteger(7);
    }

    public int getTimelineTo() {
        return this.native_getInteger(8);
    }

    public M setFadeInOut(int var1, int var2) {
        boolean var3 = false;
        int var4;
        if (var1 >= 0 && var1 < 65535) {
            var4 = this.native_getInteger(9) >> 16;
            this.native_setData(9, var4 << 16 | var1);
        }

        if (var2 >= 0 && var2 < 65535) {
            var4 = this.native_getInteger(10) >> 16;
            this.native_setData(10, var4 << 16 | var2);
        }

        return this;
    }

    public void setFadeInOutMax(int var1, int var2, int var3) {
        int var4 = this.native_getInteger(9);
        if (var3 < 0 || var3 > 100) {
            var3 = var4 >> 24;
        }

        if (var1 < 0 || var1 > 100) {
            var1 = var4 >> 16 & 255;
        }

        this.native_setData(9, var3 << 24 | var1 << 16 | var4 & '\uffff');
        if (var2 >= 0 && var2 <= 100) {
            var4 = this.native_getInteger(10);
            this.native_setData(10, var2 << 16 | var4);
        }

    }

    protected void setMediaFilePath(String var1) {
        this.setMediaSourcePath(0, 0L, var1);
    }

    public String getMediaFilePath() {
        return this.getMediaSourcePath(0);
    }

    protected boolean setMediaSourcePath(int var1, long var2, String var4) {
        boolean var5 = var1 < 0 || var1 >= this.native_getArrayDataSize(3);
        this.native_setArrayData(3, var1, var2 * 1000L);
        if (var5) {
            var1 = this.native_getArrayDataSize(3) - 1;
        }

        return this.native_setData(100 + var1, var4 == null ? null : var4.getBytes()) >= 0;
    }

    protected long getMediaSourceTime(int var1) {
        long var2 = this.native_getArrayData(3, var1);
        return var2 >= 0L ? var2 / 1000L : 0L;
    }

    protected String getMediaSourcePath(int var1) {
        byte[] var2 = this.native_getByteArray(100 + var1);
        return var2 != null ? new String(var2) : null;
    }

    protected void setExternalProperty(int var1, long var2) {
        this.native_setArrayData(4, var1, var2);
    }

    protected long getExternalProperty(int var1) {
        return this.native_getArrayData(4, var1);
    }

    protected boolean existsFlag(long var1) {
        long var3 = Math.max(0L, this.getExternalProperty(0));
        return (var3 & var1) == var1;
    }

    protected void appendFlag(long var1) {
        long var3 = Math.max(0L, this.getExternalProperty(0));
        var3 |= var1;
        this.setExternalProperty(0, var3);
    }

    protected void removeFlag(long var1) {
        long var3 = Math.max(0L, this.getExternalProperty(0));
        var3 &= ~var1;
        this.setExternalProperty(0, var3);
    }

    public boolean isRecycled() {
        return this.m_lNativeHandle == 0L;
    }

    public void recycle() {
        if (this.m_lNativeHandle != 0L) {
            this.native_finalize();
        }

    }

    protected void finalize() throws Throwable {
        try {
            this.recycle();
        } finally {
            super.finalize();
        }

    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeInt(this.This);

        int var3;
        for (var3 = 0; var3 <= 22; ++var3) {
            var1.writeLong(this.native_getLong(var3));
        }

        var3 = this.native_getArrayDataSize(3);
        var1.writeInt(var3);
        int var4;
        if (var3 > 0) {
            for (var4 = 0; var4 < var3; ++var4) {
                var1.writeLong(this.getMediaSourceTime(var4));
                var1.writeString(this.getMediaSourcePath(var4));
            }
        }

        var4 = this.native_getArrayDataSize(4);
        var1.writeInt(var4);

        for (int var5 = 0; var5 < var4; ++var5) {
            var1.writeLong(this.getExternalProperty(var5));
        }

        if (this.thing instanceof Serializable) {
            var1.writeByte((byte) 1);
            var1.writeSerializable((Serializable) this.thing);
        } else if (this.thing instanceof Parcelable) {
            var1.writeByte((byte) 2);
            var1.writeParcelable((Parcelable) this.thing, var2);
        } else {
            var1.writeByte((byte) 0);
        }

    }

    protected void readFromParcel(Parcel var1) {
        this.This = var1.readInt();

        int var2;
        for (var2 = 0; var2 <= 22; ++var2) {
            this.native_setData(var2, var1.readLong());
        }

        var2 = var1.readInt();
        int var3;
        if (var2 > 0) {
            for (var3 = 0; var3 < var2; ++var3) {
                long var4 = var1.readLong();
                String var6 = var1.readString();
                this.setMediaSourcePath(var3, var4, var6);
            }
        }

        var3 = var1.readInt();
        if (var3 > 0) {
            for (int var7 = 0; var7 < var3; ++var7) {
                this.setExternalProperty(-1, var1.readLong());
            }
        }

        byte var8 = var1.readByte();
        if (var8 == 1) {
            this.thing = var1.readSerializable();
        } else if (var8 == 2) {
            this.thing = var1.readParcelable(this.getClass().getClassLoader());
        }

    }

    public String toString() {
        return String.format(Locale.getDefault(), "Media path:%s,sort weight:%d,clip time(%d,%d),timeline(%d,%d),duration(%d,#%d),%s", this.getMediaFilePath(), this.getSortWeight(), this.getTimeStart(), this.getTimeEnd(), this.getTimelineFrom(), this.getTimelineTo(), this.getDuration(), this.getIntrinsicDuration(), super.toString());
    }

    protected void setShowRectangle(Rect var1, Rect var2) {
        this.native_setData(14, var1 != null && !var1.isEmpty() ? this.rectToLong(var1) : 0L);
        this.native_setData(15, var2 != null && !var2.isEmpty() ? this.rectToLong(var2) : 0L);
    }

    protected void setShowRectangle(RectF var1, RectF var2) {
        this.native_setData(14, var1 != null ? this.rectToLong(var1) : 0L);
        this.native_setData(15, var2 != null ? this.rectToLong(var2) : 0L);
    }

    protected long rectToLong(RectF var1) {
        Rect var2 = new Rect(Math.round(var1.left), Math.round(var1.top), Math.round(var1.right), Math.round(var1.bottom));
        return this.rectToLong(var2);
    }

    protected long rectToLong(Rect var1) {
        if (var1 == null) {
            return 0L;
        } else {
            long var2 = 0L;
            long var4 = (long) var1.left;
            if (var4 < 0L) {
                var4 += 65535L;
            }

            var2 |= var4;
            var4 = (long) var1.top;
            if (var4 < 0L) {
                var4 += 65535L;
            }

            var2 |= var4 << 16;
            var4 = (long) var1.right;
            if (var4 < 0L) {
                var4 += 65535L;
            }

            var2 |= var4 << 32;
            var4 = (long) var1.bottom;
            if (var4 < 0L) {
                var4 += 65535L;
            }

            var2 |= var4 << 48;
            return var2;
        }
    }

    protected Rect longToRect(long var1) {
        Rect var3 = new Rect();
        var3.left = (int) (var1 & 65535L);
        if (var3.left > 32767) {
            var3.left -= 65535;
        }

        var3.top = (int) (var1 >> 16 & 65535L);
        if (var3.top > 32767) {
            var3.top -= 65535;
        }

        var3.right = (int) (var1 >> 32 & 65535L);
        if (var3.right > 32767) {
            var3.right -= 65535;
        }

        var3.bottom = (int) (var1 >> 48 & 65535L);
        if (var3.bottom > 32767) {
            var3.bottom -= 65535;
        }

        return var3;
    }

    public static void getClipSrcRect(int var0, int var1, int var2, int var3, Rect var4) {
        getClipSrcRect(var0, var1, (float) var2 / (float) var3, var4);
    }

    protected static float floor1(float var0) {
        if (!Float.isNaN(var0)) {
            BigDecimal var1 = new BigDecimal((double) var0);
            return var1.setScale(1, 3).floatValue();
        } else {
            return var0;
        }
    }

    public static void getClipSrcRect(int var0, int var1, float var2, Rect var3) {
        float var4 = (float) var0 / (float) var1;
        int var5 = var2 > var4 ? var0 : Math.round((float) var1 * var2);
        int var6 = var2 < var4 ? var1 : Math.round((float) var0 / var2);
        var3.left = (var0 - var5) / 2;
        var3.right = var3.left + var5;
        var3.top = (var1 - var6) / 2;
        var3.bottom = var3.top + var6;
    }

    public static void getClipDstRect(float var0, int var1, int var2, Rect var3) {
        float var4 = (float) var1 / (float) var2;
        int var5 = var4 > var0 ? var1 : Math.round(var0 * (float) var2);
        int var6 = var4 < var0 ? var2 : Math.round((float) var1 / var0);
        var3.left = (var1 - var5) / 2;
        var3.right = var3.left + var5;
        var3.top = (var2 - var6) / 2;
        var3.bottom = var3.top + var6;
    }

    private static final native void native_init();

    private final native void native_setup(M var1);

    private final native void native_finalize();

    protected final native int native_setData(int var1, byte[] var2);

    protected final native byte[] native_getByteArray(int var1);

    protected final native void native_setData(int var1, int var2);

    protected final native void native_setData(int var1, long var2);

    protected final native int native_getInteger(int var1);

    protected final native long native_getLong(int var1);

    protected final native void native_setArrayData(int var1, int var2, long var3);

    protected final native int native_getArrayDataSize(int var1);

    protected final native long native_getArrayData(int var1, int var2);

    protected final native int native_removeArrayData(int var1);

    static {
        native_init();
    }

    public static enum doo {
        LINER,
        ACCELERATE_DECELERATE,
        ACCELERATE,
        DECELERATE,
        CYCLE;

        private doo() {
        }

        public static M.doo valueOf(int var0) {
            return var0 >= 0 && var0 < values().length ? values()[var0] : LINER;
        }
    }

    public static enum iff {
        MO_ANIMATION_TYPE_STATIC,
        MO_ANIMATION_TYPE_MOVE,
        MO_ANIMATION_TYPE_ZOOM_IN,
        MO_ANIMATION_TYPE_ZOOM_OUT,
        MO_ANIMATION_TYPE_FADE_IN,
        MO_ANIMATION_TYPE_FADE_OUT,
        MO_ANIMATION_TYPE_EXPAND,
        MO_ANIMATION_TYPE_SCROLL,
        MO_ANIMATION_TYPE_SHAKE,
        MO_ANIMATION_TYPE_STRETCH,
        MO_ANIMATION_TYPE_USER;

        private iff() {
        }

        public static M.iff valueOf(int var0) {
            return var0 >= 0 && var0 < values().length ? values()[var0] : MO_ANIMATION_TYPE_STATIC;
        }
    }
}
