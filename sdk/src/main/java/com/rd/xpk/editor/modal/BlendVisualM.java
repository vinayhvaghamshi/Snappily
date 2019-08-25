package com.rd.xpk.editor.modal;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.xpk.editor.modal.VisualM.doo;

public class BlendVisualM extends VisualM {
    public static final int BLEND_TYPE_OVERLAY_ALPHA = 1;
    public static final int BLEND_TYPE_SCREEN = 2;
    public static final int BLEND_TYPE_SCREEN_REVERSE = 3;
    public static final int BLEND_TYPE_MASK = 4;
    public static final int BLEND_TYPE_MASK_REVERSE = 5;
    public static final int BLEND_TYPE_ADD = 6;
    public static final int BLEND_TYPE_ACV_FILTER = 65536;
    private MGroup This;
    private ImageObject thing;
    public static final Creator<BlendVisualM> CREATOR = new Creator<BlendVisualM>() {
        public BlendVisualM createFromParcel(Parcel var1) {
            BlendVisualM var2 = new BlendVisualM();
            var2.readFromParcel(var1);
            return var2;
        }

        public BlendVisualM[] newArray(int var1) {
            return new BlendVisualM[var1];
        }
    };

    public BlendVisualM(String var1, int var2, int var3, int var4) {
        this(var1, var2, var3, var4, 2, (String)null);
    }

    public BlendVisualM(String var1, int var2, int var3, int var4, int var5) {
        this(var1, var2, var3, var4, var5, (String)null);
    }

    public BlendVisualM(String var1, int var2, int var3, int var4, int var5, String var6) {
        this.setIntrinsicDuration(var2);
        this.setWidth(var3);
        this.setHeight(var4);
        this.This(var5);
        this.setMediaFilePath(var1);
        if (var1 == null) {
            this.thing = new ImageObject();
            this.thing.setMediaFilePath("Main_Picture");
        }

        if (var5 != 4 && var5 != 5) {
            if (var1 == null && var6 == null) {
                throw new IllegalArgumentException("Mix media path invalid.");
            }
        } else if (var6 != null) {
            this.setMediaSourcePath(1, 0L, var6);
        } else {
            if (var1 == null) {
                throw new IllegalArgumentException("Mix media path invalid.");
            }

            this.setMediaSourcePath(1, 0L, var1);
        }

    }

    public BlendVisualM(int var1, String var2) {
        this((String)null, 0, 0, 0, var1, var2);
    }

    public BlendVisualM(int var1, MGroup var2) {
        this.setIntrinsicDuration(0);
        this.setWidth(0);
        this.setHeight(0);
        this.This(var1);
        this.setMediaFilePath((String)null);
        this.thing = new ImageObject();
        this.thing.setMediaFilePath("Main_Picture");
        this.This = var2;
        this.This.setTimelineRange(0, 0);
    }

    public BlendVisualM(BlendVisualM var1) {
        super(var1);
    }

    private BlendVisualM() {
    }

    public void recycle() {
        this.thing = null;
        this.This = null;
        this.native_setArrayData(2, 1, 0L);
        this.native_setArrayData(2, 2, 0L);
        super.recycle();
    }

    public void setIntrinsicDuration(int var1) {
        super.setIntrinsicDuration(var1);
    }

    public int getBlendType() {
        return (int)this.getExternalProperty(6);
    }

    private void This(int var1) {
        this.setExternalProperty(6, (long)var1);
    }

    public boolean setBlendSourceFilterType(int var1) {
        return this.setBlendSourceFilterType(var1, (doo)null);
    }

    public boolean setBlendSourceFilterType(int var1, doo var2) {
        if (this.thing != null) {
            this.thing.setNeedAppendNormalFilter(false);
            this.thing.setFilterType(var1, var2);
            return true;
        } else {
            return false;
        }
    }

    public void addFilterType(int var1, doo var2, boolean var3) {
        super.addFilterType(var1, var2, var3);
    }

    public boolean setTimelineRange(int var1, int var2) {
        if (var2 > 0 && var1 > 0 && var2 - var1 < 0) {
            throw new IllegalArgumentException("Timeline range invalid!");
        } else {
            return super.setTimelineRange(var1, var2);
        }
    }

    public boolean setTimeRange(int var1, int var2) {
        if (this.getBlendType() == 65536) {
            throw new IllegalArgumentException("Not supported!");
        } else {
            return super.setTimeRange(var1, var2);
        }
    }

    public void applyOutputRectangle(int var1, int var2, EnhanceVideoEditor var3) {
        super.applyOutputRectangle(var1, var2, var3);
        this.native_setArrayData(2, 1, this.thing == null ? 0L : this.thing.m_lNativeHandle);
        this.native_setArrayData(2, 2, this.This == null ? 0L : this.This.m_lNativeHandle);
    }

    protected int getMediaObjectType() {
        this.setId(this.hashCode());
        return 6;
    }

    public M clone() {
        return new BlendVisualM(this);
    }

    protected void readFromParcel(Parcel var1) {
        super.readFromParcel(var1);
        if (var1.readByte() == 1) {
            this.thing = (ImageObject)var1.readParcelable(ImageObject.class.getClassLoader());
        }

        if (var1.readByte() == 1) {
            this.This = (MGroup)var1.readParcelable(MGroup.class.getClassLoader());
        }

    }

    public void writeToParcel(Parcel var1, int var2) {
        super.writeToParcel(var1, var2);
        if (this.thing != null) {
            var1.writeByte((byte)1);
            var1.writeParcelable(this.thing, var2);
        } else {
            var1.writeByte((byte)0);
        }

        if (this.This != null) {
            var1.writeByte((byte)1);
            var1.writeParcelable(this.This, var2);
        } else {
            var1.writeByte((byte)0);
        }

    }
}
