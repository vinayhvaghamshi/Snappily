package com.rd.veuisdk.manager;

import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
//import android.util.//LogUtil

import com.rd.vecore.models.Watermark;
import com.rd.veuisdk.SdkEntry;

public class ExportConfiguration implements Parcelable {
    public final String saveDir;
    public final float trailerFadeDuration;
    public final String trailerPath;
    public final float trailerDuration;
    public final float exportVideoDuration;
    public final String watermarkPath;
    public boolean enableTextWatermark;
    public String textWatermarkContent;
    public int textWatermarkSize;
    public int textWatermarkColor;
    public int textWatermarkShadowColor;
    public final RectF watermarkShowRectF;
    public final int exportVideoFrameRate;
    private double This;
    private int thing;
    public float importVideoDuration;
    public int watermarkShowMode;
    public boolean useCustomExportGuide;
    public boolean useExportVideoSizeDialog;
    public RectF watermarkPortLayoutRectF;
    public RectF watermarkLandLayoutRectF;
    public static final Creator<ExportConfiguration> CREATOR = new Creator<ExportConfiguration>() {
        public ExportConfiguration createFromParcel(Parcel var1) {
            return new ExportConfiguration(var1);
        }

        public ExportConfiguration[] newArray(int var1) {
            return new ExportConfiguration[var1];
        }
    };

    public int getVideoMaxWH() {
        return Math.min(3480, this.thing);
    }

    public int getVideoBitratebps() {
        return (int)(this.This * 1000.0D * 1000.0D);
    }

    private ExportConfiguration(ExportConfiguration.Builder var1) {
        this.enableTextWatermark = false;
        this.textWatermarkContent = null;
        this.thing = 640;
        this.watermarkShowMode = Watermark.MODE_DEFAULT;
        this.useCustomExportGuide = false;
        this.useExportVideoSizeDialog = false;
        this.saveDir = var1.darkness;
        this.trailerPath = var1.I;
        this.trailerDuration = var1.acknowledge;
        this.trailerFadeDuration = var1.From;
        this.thing = var1.This;
        this.watermarkPath = var1.The;
        this.enableTextWatermark = var1.Tempest;
        this.textWatermarkContent = var1.V;
        this.textWatermarkSize = var1.i;
        this.textWatermarkColor = var1.Though;
        this.textWatermarkShadowColor = var1.thiss;
        this.watermarkShowRectF = var1.be;
        this.watermarkLandLayoutRectF = var1.yet;
        this.watermarkPortLayoutRectF = var1.madness;
        this.watermarkShowMode = var1.is;
        this.This = var1.thing;
        this.exportVideoDuration = var1.mine;
        this.exportVideoFrameRate = var1.of;
        this.importVideoDuration = var1.there;
        this.useCustomExportGuide = var1.method;
        this.useExportVideoSizeDialog = var1.in;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeString("190108ExportConfig");
        var1.writeInt(2);
        var1.writeInt(this.watermarkShowMode);
        var1.writeByte((byte)(this.useCustomExportGuide ? 1 : 0));
        var1.writeByte((byte)(this.useExportVideoSizeDialog ? 1 : 0));
        var1.writeParcelable(this.watermarkPortLayoutRectF, var2);
        var1.writeParcelable(this.watermarkLandLayoutRectF, var2);
        var1.writeString(this.saveDir);
        var1.writeFloat(this.trailerFadeDuration);
        var1.writeString(this.trailerPath);
        var1.writeFloat(this.trailerDuration);
        var1.writeFloat(this.exportVideoDuration);
        var1.writeString(this.watermarkPath);
        var1.writeByte((byte)(this.enableTextWatermark ? 1 : 0));
        var1.writeString(this.textWatermarkContent);
        var1.writeInt(this.textWatermarkSize);
        var1.writeInt(this.textWatermarkColor);
        var1.writeInt(this.textWatermarkShadowColor);
        var1.writeParcelable(this.watermarkShowRectF, var2);
        var1.writeInt(this.exportVideoFrameRate);
        var1.writeDouble(this.This);
        var1.writeInt(this.thing);
        var1.writeFloat(this.importVideoDuration);
    }

    protected ExportConfiguration(Parcel var1) {
        this.enableTextWatermark = false;
        this.textWatermarkContent = null;
        this.thing = 640;
        this.watermarkShowMode = Watermark.MODE_DEFAULT;
        this.useCustomExportGuide = false;
        this.useExportVideoSizeDialog = false;
        int var2 = var1.dataPosition();
        String var3 = var1.readString();
        if ("190108ExportConfig".equals(var3)) {
            int var4 = var1.readInt();
            this.watermarkShowMode = var1.readInt();
            this.useCustomExportGuide = var1.readByte() != 0;
            this.useExportVideoSizeDialog = var1.readByte() != 0;
            if (var4 >= 2) {
                this.watermarkPortLayoutRectF = (RectF)var1.readParcelable(RectF.class.getClassLoader());
                this.watermarkLandLayoutRectF = (RectF)var1.readParcelable(RectF.class.getClassLoader());
            }
        } else {
            var1.setDataPosition(var2);
        }

        this.saveDir = var1.readString();
        this.trailerFadeDuration = var1.readFloat();
        this.trailerPath = var1.readString();
        this.trailerDuration = var1.readFloat();
        this.exportVideoDuration = var1.readFloat();
        this.watermarkPath = var1.readString();
        this.enableTextWatermark = var1.readByte() != 0;
        this.textWatermarkContent = var1.readString();
        this.textWatermarkSize = var1.readInt();
        this.textWatermarkColor = var1.readInt();
        this.textWatermarkShadowColor = var1.readInt();
        this.watermarkShowRectF = (RectF)var1.readParcelable(RectF.class.getClassLoader());
        this.exportVideoFrameRate = var1.readInt();
        this.This = var1.readDouble();
        this.thing = var1.readInt();
        this.importVideoDuration = var1.readFloat();
    }

    public static class Builder {
        private int This = 640;
        private double thing = 4.0D;
        private int of = 30;
        private String darkness = null;
        private String I = null;
        private float acknowledge = 2.0F;
        private float mine = 0.0F;
        private float From = 0.5F;
        private String The = null;
        private boolean Tempest = false;
        private String V = "";
        private int i = 10;
        private int Though = 0;
        private int thiss = 0;
        private RectF be = null;
        private RectF madness = null;
        private RectF yet = null;
        private float there = 0.0F;
        private int is;
        private boolean method = false;
        private boolean in = false;

        public Builder() {
        }

        public ExportConfiguration.Builder setSavePath(String var1) {
            Builder.this.darkness = var1;
            return Builder.this;
        }

        public ExportConfiguration.Builder setVideoMaxWH(int var1) {
            Builder.this.This = Math.max(176, Math.min(var1, 3840));
            return Builder.this;
        }

        public ExportConfiguration.Builder setVideoBitRate(double var1) {
            Builder.this.thing = var1;
            SdkEntry.setVideoEncodingBitRate(Builder.this.thing);
            return Builder.this;
        }

        public ExportConfiguration.Builder setVideoFrameRate(int var1) {
            Builder.this.of = Math.max(10, Math.min(30, var1));
            return Builder.this;
        }

        public ExportConfiguration.Builder setVideoDuration(float var1) {
            Builder.this.mine = var1;
            if (var1 <= 0.0F) {
                Builder.this.mine = 0.0F;
            }

            return Builder.this;
        }

        public ExportConfiguration.Builder setTrailerPath(String var1) {
            Builder.this.I = var1;
            return Builder.this;
        }

        public ExportConfiguration.Builder setTrailerDuration(float var1) {
            Builder.this.acknowledge = Math.max(0.5F, var1);
            return Builder.this;
        }

        public ExportConfiguration.Builder setTrailerFadeDuration(float var1) {
            Builder.this.From = var1;
            return Builder.this;
        }

        public ExportConfiguration.Builder setWatermarkPath(String var1) {
            Builder.this.The = var1;
            return Builder.this;
        }

        public ExportConfiguration.Builder enableTextWatermark(boolean var1) {
            Builder.this.Tempest = var1;
            return Builder.this;
        }

        public ExportConfiguration.Builder setTextWatermarkContent(String var1) {
            Builder.this.V = var1;
            return Builder.this;
        }

        public ExportConfiguration.Builder setTextWatermarkSize(int var1) {
            Builder.this.i = var1;
            return Builder.this;
        }

        public ExportConfiguration.Builder setTextWatermarkColor(int var1) {
            Builder.this.Though = var1;
            return Builder.this;
        }

        public ExportConfiguration.Builder setTextWatermarkShadowColor(int var1) {
            Builder.this.thiss = var1;
            return Builder.this;
        }

        public ExportConfiguration.Builder setWatermarkPosition(RectF var11) {
            /*RectF var1 = new RectF(0, 0, 480, 854);
            if (var1 != null) {
                var1.left = Math.max(0.0F, Math.min(1.0F, var1.left));
                var1.top = Math.max(0.0F, Math.min(1.0F, var1.top));
                if (var1.right == 0.0F) {
                    var1.right = 1.0F;
                }

                if (var1.bottom == 0.0F) {
                    var1.bottom = 1.0F;
                }

                Builder.this.be = var1;
                Builder.this.madness = null;
                Builder.this.yet = null;
            }*/

            RectF var1 = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
            var1.right = Math.max(0.0F, Math.min(1.0F, var1.right));
            var1.bottom = Math.max(0.0F, Math.min(1.0F, var1.bottom));
            if (var1.left == 0.0F) {
                var1.left = 1.0F;
            }

            if (var1.top == 0.0F) {
                var1.top = 1.0F;
            }

            Builder.this.be = var1;
            Builder.this.madness = null;
            Builder.this.yet = null;

            return Builder.this;
        }

        public ExportConfiguration.Builder setWatermarkLayout(RectF var1, RectF var2) {
            if (var2 != null) {
                var2.left = Math.max(0.0F, Math.min(1.0F, var2.left));
                var2.right = Math.max(0.0F, Math.min(1.0F, var2.right));
                var2.top = Math.max(0.0F, Math.min(1.0F, var2.top));
                var2.bottom = Math.max(0.0F, Math.min(1.0F, var2.bottom));
            }

            if (var1 != null) {
                var1.left = Math.max(0.0F, Math.min(1.0F, var1.left));
                var1.right = Math.max(0.0F, Math.min(1.0F, var1.right));
                var1.top = Math.max(0.0F, Math.min(1.0F, var1.top));
                var1.bottom = Math.max(0.0F, Math.min(1.0F, var1.bottom));
            }

            Builder.this.madness = var2;
            Builder.this.yet = var1;
            Builder.this.be = null;
            return Builder.this;
        }

        public ExportConfiguration.Builder setWatermarkShowMode(int var1) {
            Builder.this.is = var1;
            return Builder.this;
        }

        public ExportConfiguration.Builder setImportVideoDuration(float var1) {
            Builder.this.there = var1;
            if (var1 <= 0.0F) {
                Builder.this.there = 0.0F;
            }

            return Builder.this;
        }

        public ExportConfiguration.Builder useCustomExportGuide(boolean var1) {
            Builder.this.method = var1;
            return Builder.this;
        }

        public ExportConfiguration.Builder useExportVideoSizeDialog(boolean var1) {
            Builder.this.in = var1;
            return Builder.this;
        }

        public ExportConfiguration get() {
            return new ExportConfiguration(Builder.this);
        }
    }
}
