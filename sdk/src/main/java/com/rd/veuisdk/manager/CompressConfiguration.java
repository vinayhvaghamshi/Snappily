package com.rd.veuisdk.manager;

import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.rd.vecore.utils.ExportUtils.CompressConfig;

public class CompressConfiguration implements Parcelable {
    public static final int WATERMARK_LEFT_BOTTOM = 0;
    public static final int WATERMARK_LEFT_TOP = 1;
    public static final int WATERMARK_RIGHT_BOTTOM = 2;
    public static final int WATERMARK_RIGHT_TOP = 3;
    private final double This;
    public final boolean enableWatermark;
    private final boolean thing;
    private final int of;
    private final int darkness;
    private final int I;
    public final String savePath;
    private final RectF acknowledge;
    public static final Creator<CompressConfiguration> CREATOR = new Creator<CompressConfiguration>() {
        public CompressConfiguration createFromParcel(Parcel var1) {
            return new CompressConfiguration(var1);
        }

        public CompressConfiguration[] newArray(int var1) {
            return new CompressConfiguration[var1];
        }
    };

    public CompressConfig toCompressConfig() {
        return new CompressConfig(this.This, this.enableWatermark, this.thing, this.of, this.darkness, this.I, this.acknowledge);
    }

    public CompressConfiguration(CompressConfiguration.Builder var1) {
        this.This = var1.This;
        this.enableWatermark = var1.thing;
        this.of = var1.of;
        this.darkness = var1.darkness;
        this.I = var1.I;
        this.thing = var1.mine;
        this.savePath = var1.acknowledge;
        this.acknowledge = var1.From;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeDouble(this.This);
        var1.writeByte((byte)(this.enableWatermark ? 1 : 0));
        var1.writeByte((byte)(this.thing ? 1 : 0));
        var1.writeInt(this.of);
        var1.writeInt(this.darkness);
        var1.writeInt(this.I);
        var1.writeString(this.savePath);
        var1.writeParcelable(this.acknowledge, var2);
    }

    protected CompressConfiguration(Parcel var1) {
        this.This = var1.readDouble();
        this.enableWatermark = var1.readByte() != 0;
        this.thing = var1.readByte() != 0;
        this.of = var1.readInt();
        this.darkness = var1.readInt();
        this.I = var1.readInt();
        this.savePath = var1.readString();
        this.acknowledge = (RectF)var1.readParcelable(RectF.class.getClassLoader());
    }

    public static class Builder {
        double This = 4.0D;
        boolean thing = false;
        int of = 0;
        int darkness = 0;
        int I = 0;
        String acknowledge = null;
        boolean mine = true;
        RectF From = null;

        public Builder() {
        }

        public CompressConfiguration.Builder setBitRate(double var1) {
            this.This = Math.max(1.0D, var1);
            return this;
        }

        public CompressConfiguration.Builder enableHWCode(boolean var1) {
            this.mine = var1;
            return this;
        }

        public CompressConfiguration.Builder enableWatermark(boolean var1) {
            this.thing = var1;
            return this;
        }

        /** @deprecated */
        @Deprecated
        public CompressConfiguration.Builder setWatermarkPosition(int var1) {
            this.of = Math.max(0, Math.min(3, var1));
            return this;
        }

        public CompressConfiguration.Builder setWatermarkPosition(RectF var1) {
            if (var1 != null) {
                var1.left = Math.max(0.0F, Math.min(1.0F, var1.left));
                var1.top = Math.max(0.0F, Math.min(1.0F, var1.top));
                if (var1.right == 0.0F) {
                    var1.right = 1.0F;
                }

                if (var1.bottom == 0.0F) {
                    var1.bottom = 1.0F;
                }

                this.From = var1;
            }

            return this;
        }

        public CompressConfiguration.Builder setVideoSize(int var1, int var2) {
            if (var1 != 0) {
                this.darkness = Math.max(240, Math.min(var1, 1280));
            }

            if (var2 != 0) {
                this.I = Math.max(240, Math.min(var2, 1280));
            }

            return this;
        }

        public CompressConfiguration.Builder setSavePath(String var1) {
            this.acknowledge = var1;
            return this;
        }

        public CompressConfiguration get() {
            return new CompressConfiguration(this);
        }
    }
}
