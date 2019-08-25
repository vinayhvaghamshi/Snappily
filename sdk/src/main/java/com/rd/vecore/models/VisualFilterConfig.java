package com.rd.vecore.models;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import com.rd.xpk.editor.modal.VisualM.doo;

public class VisualFilterConfig implements Parcelable {
    public static final int FILTER_ID_NORMAL = 0;
    public static final int FILTER_ID_GRAY = 1;
    public static final int FILTER_ID_SEPIA = 2;
    public static final int FILTER_ID_COLD = 3;
    public static final int FILTER_ID_WARM = 4;
    public static final int FILTER_ID_ACV_START = 5;
    public static final int FILTER_ID_LOOKUP = 65537;
    public static final int FILTER_ID_DARK = 65547;
    public static final int FILTER_ID_GAUSSIAN_BLUR = 65548;
    public static final int FILTER_ID_PIXELATE = 65554;
    public static final int FILTER_ID_BEAUTIFY = 65549;
    public static final int FILTER_ID_VIGNETTE = 65553;
    public static final int FILTER_ID_ECHO = 65557;
    private int This;
    private float thing;
    private float of;
    private float darkness;
    private float I;
    private float acknowledge;
    private float mine;
    private float From;
    private String The;
    public static final Creator<VisualFilterConfig> CREATOR = new Creator<VisualFilterConfig>() {
        public VisualFilterConfig createFromParcel(Parcel var1) {
            return new VisualFilterConfig(var1);
        }

        public VisualFilterConfig[] newArray(int var1) {
            return new VisualFilterConfig[var1];
        }
    };

    public VisualFilterConfig(int var1, float[] var2) {
        this(var1);
        if (var2 != null) {
            if (var1 >= 65537) {
                if (var2.length > 0) {
                    this.setDefaultValue(var2[0]);
                }
            } else {
                if (var2.length > 0) {
                    this.setBrightness(var2[0]);
                }

                if (var2.length > 1) {
                    this.setExposure(var2[1]);
                }

                if (var2.length > 2) {
                    this.setContrast(var2[2]);
                }

                if (var2.length > 3) {
                    this.setSaturation(var2[3]);
                }

                if (var2.length > 4) {
                    this.setWhiteBalance(var2[4]);
                }

                if (var2.length > 5) {
                    this.setSharpen(var2[5]);
                }
            }
        }

    }

    public VisualFilterConfig(int var1, float var2, float var3, float var4, float var5, float var6) {
        this.This = 0;
        this.thing = 0.0F / 0.0F;
        this.of = 0.0F / 0.0F;
        this.darkness = 0.0F / 0.0F;
        this.I = 0.0F / 0.0F;
        this.acknowledge = 0.0F / 0.0F;
        this.mine = 0.0F / 0.0F;
        this.From = 0.0F / 0.0F;
        this.This = var1;
        this.thing = var2;
        this.of = var3;
        this.darkness = var4;
        this.I = var5;
        this.acknowledge = var6;
    }

    /** @deprecated */
    @Deprecated
    public VisualFilterConfig(int var1, String var2) {
        this.This = 0;
        this.thing = 0.0F / 0.0F;
        this.of = 0.0F / 0.0F;
        this.darkness = 0.0F / 0.0F;
        this.I = 0.0F / 0.0F;
        this.acknowledge = 0.0F / 0.0F;
        this.mine = 0.0F / 0.0F;
        this.From = 0.0F / 0.0F;
        this.This = var1;
        this.The = var2;
    }

    public VisualFilterConfig(String var1) {
        this.This = 0;
        this.thing = 0.0F / 0.0F;
        this.of = 0.0F / 0.0F;
        this.darkness = 0.0F / 0.0F;
        this.I = 0.0F / 0.0F;
        this.acknowledge = 0.0F / 0.0F;
        this.mine = 0.0F / 0.0F;
        this.From = 0.0F / 0.0F;
        this.This = 65537;
        this.The = var1;
    }

    public VisualFilterConfig(int var1) {
        this.This = 0;
        this.thing = 0.0F / 0.0F;
        this.of = 0.0F / 0.0F;
        this.darkness = 0.0F / 0.0F;
        this.I = 0.0F / 0.0F;
        this.acknowledge = 0.0F / 0.0F;
        this.mine = 0.0F / 0.0F;
        this.From = 0.0F / 0.0F;
        this.This = var1;
    }

    public int getId() {
        return this.This;
    }

    public boolean isValid() {
        return this.This != 0 || !Float.isNaN(this.thing) || !Float.isNaN(this.of) || !Float.isNaN(this.darkness) || !Float.isNaN(this.I) || !Float.isNaN(this.acknowledge) || !Float.isNaN(this.mine) || !Float.isNaN(this.From);
    }

    public VisualFilterConfig setId(int var1) {
        if (var1 >= 0) {
            this.This = var1;
        } else {
            this.This = 0;
        }

        return this;
    }

    public VisualFilterConfig setDefaultValue(float var1) {
        return this.setSharpen(var1);
    }

    public VisualFilterConfig setFeatherX(float var1) {
        this.From = Math.max(0.0F, Math.min(1.0F, var1));
        return this;
    }

    public float getFeatherX() {
        return this.From;
    }

    public float getBrightness() {
        return this.thing;
    }

    public VisualFilterConfig setBrightness(float var1) {
        if (var1 >= -1.0F && var1 <= 1.0F) {
            this.thing = var1;
        }

        return this;
    }

    public float getExposure() {
        return this.of;
    }

    public VisualFilterConfig setExposure(float var1) {
        if (var1 >= -10.0F && var1 <= 10.0F) {
            this.of = var1;
        }

        return this;
    }

    public float getContrast() {
        return this.darkness;
    }

    public VisualFilterConfig setContrast(float var1) {
        if (var1 >= 0.0F && var1 <= 4.0F) {
            this.darkness = var1;
        }

        return this;
    }

    public float getSaturation() {
        return this.I;
    }

    public VisualFilterConfig setSaturation(float var1) {
        if (var1 >= 0.0F && var1 <= 2.0F) {
            this.I = var1;
        }

        return this;
    }

    public float getWhiteBalance() {
        return this.acknowledge;
    }

    public VisualFilterConfig setWhiteBalance(float var1) {
        if (var1 >= 0.0F && var1 <= 1.0F) {
            this.acknowledge = var1;
        }

        return this;
    }

    public float getSharpen() {
        return this.mine;
    }

    public VisualFilterConfig setSharpen(float var1) {
        if (var1 >= 0.0F && var1 <= 1.0F) {
            this.mine = var1;
        }

        return this;
    }

    public String getFilterFilePath() {
        return this.The;
    }

    public VisualFilterConfig setFilterFilePath(String var1) {
        this.The = var1;
        return this;
    }

    public doo build() {
        doo var1 = new doo();
        var1.put("brightness", this.thing);
        var1.put("contrast", this.darkness);
        var1.put("exposure", this.of);
        var1.put("saturation", this.I);
        var1.put("whiteblance", this.acknowledge);
        var1.put("default", this.mine);
        var1.put("feather", this.From);
        if (!TextUtils.isEmpty(this.The) && this.getId() == 65537) {
            var1.put("lookupfilterpath", this.The);
        }

        return var1;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeInt(this.This);
        var1.writeFloat(this.thing);
        var1.writeFloat(this.of);
        var1.writeFloat(this.darkness);
        var1.writeFloat(this.I);
        var1.writeFloat(this.acknowledge);
        var1.writeFloat(this.mine);
        var1.writeString(this.The);
        var1.writeFloat(this.From);
    }

    protected VisualFilterConfig(Parcel var1) {
        this.This = 0;
        this.thing = 0.0F / 0.0F;
        this.of = 0.0F / 0.0F;
        this.darkness = 0.0F / 0.0F;
        this.I = 0.0F / 0.0F;
        this.acknowledge = 0.0F / 0.0F;
        this.mine = 0.0F / 0.0F;
        this.From = 0.0F / 0.0F;
        this.This = var1.readInt();
        this.thing = var1.readFloat();
        this.of = var1.readFloat();
        this.darkness = var1.readFloat();
        this.I = var1.readFloat();
        this.acknowledge = var1.readFloat();
        this.mine = var1.readFloat();
        this.The = var1.readString();
        this.From = var1.readFloat();
    }
}
