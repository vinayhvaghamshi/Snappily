package com.rd.veuisdk.manager;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class TrimConfiguration implements Parcelable {
    public static final int TRIM_TYPE_FREE = 0;
    public static final int TRIM_TYPE_SINGLE_FIXED = 1;
    public static final int TRIM_TYPE_DOUBLE_FIXED = 2;
    public static final int TRIM_RETURN_MEDIA = 0;
    public static final int TRIM_RETURN_TIME = 1;
    public static final int TRIM_DYNAMIC_RETURN = 2;
    public final boolean default1x1CropMode;
    public final boolean enable1x1;
    public final int trimReturnMode;
    public final int trimType;
    public final String savePath;
    public final int trimSingleFixDuration;
    public final int trimDuration1;
    public int trimDuration2;
    public final String title;
    public final int titleBarColor;
    public final String buttonCancelText;
    public final String buttonConfirmText;
    public final int buttonColor;
    private int This = 640;
    public final double exportVideoBitRate;
    public static final Creator<TrimConfiguration> CREATOR = new Creator<TrimConfiguration>() {
        public TrimConfiguration createFromParcel(Parcel var1) {
            return new TrimConfiguration(var1);
        }

        public TrimConfiguration[] newArray(int var1) {
            return new TrimConfiguration[var1];
        }
    };

    public int getVideoMaxWH() {
        return Math.min(3480, this.This);
    }

    public int getVideoBitratebps() {
        return (int)(this.exportVideoBitRate * 1000.0D * 1000.0D);
    }

    public TrimConfiguration(TrimConfiguration.Builder var1) {
        this.This = var1.thiss;
        this.exportVideoBitRate = var1.be;
        this.enable1x1 = var1.This;
        this.trimType = var1.thing;
        this.trimReturnMode = var1.of;
        this.default1x1CropMode = var1.The;
        this.buttonCancelText = var1.Tempest;
        this.buttonConfirmText = var1.V;
        this.titleBarColor = var1.i;
        this.buttonColor = var1.Though;
        this.title = var1.From;
        if (var1.acknowledge < 1) {
            if (var1.acknowledge == 0) {
                var1.acknowledge = 8;
            } else {
                var1.acknowledge = 1;
            }
        }

        if (var1.mine < 1) {
            if (var1.mine == 0) {
                var1.mine = 16;
            } else {
                var1.mine = 1;
            }
        }

        if (var1.I < 1) {
            if (var1.I == 0) {
                var1.I = 15;
            } else {
                var1.I = 1;
            }
        }

        this.trimSingleFixDuration = var1.I;
        this.trimDuration1 = var1.acknowledge;
        this.trimDuration2 = var1.mine;
        this.savePath = var1.darkness;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeByte((byte)(this.default1x1CropMode ? 1 : 0));
        var1.writeByte((byte)(this.enable1x1 ? 1 : 0));
        var1.writeInt(this.trimReturnMode);
        var1.writeInt(this.trimType);
        var1.writeString(this.savePath);
        var1.writeInt(this.trimSingleFixDuration);
        var1.writeInt(this.trimDuration1);
        var1.writeInt(this.trimDuration2);
        var1.writeString(this.title);
        var1.writeInt(this.titleBarColor);
        var1.writeString(this.buttonCancelText);
        var1.writeString(this.buttonConfirmText);
        var1.writeInt(this.buttonColor);
        var1.writeInt(this.This);
        var1.writeDouble(this.exportVideoBitRate);
    }

    protected TrimConfiguration(Parcel var1) {
        this.default1x1CropMode = var1.readByte() != 0;
        this.enable1x1 = var1.readByte() != 0;
        this.trimReturnMode = var1.readInt();
        this.trimType = var1.readInt();
        this.savePath = var1.readString();
        this.trimSingleFixDuration = var1.readInt();
        this.trimDuration1 = var1.readInt();
        this.trimDuration2 = var1.readInt();
        this.title = var1.readString();
        this.titleBarColor = var1.readInt();
        this.buttonCancelText = var1.readString();
        this.buttonConfirmText = var1.readString();
        this.buttonColor = var1.readInt();
        this.This = var1.readInt();
        this.exportVideoBitRate = var1.readDouble();
    }

    public static class Builder {
        private boolean This = true;
        private int thing = 0;
        private int of = 2;
        private String darkness = null;
        private int I = 0;
        private int acknowledge = 0;
        private int mine = 0;
        private String From = null;
        private boolean The = false;
        private String Tempest = null;
        private String V = null;
        private int i = 0;
        private int Though = 0;
        private int thiss = 640;
        private double be = 4.0D;

        public Builder() {
        }

        public TrimConfiguration.Builder setTitle(String var1) {
            Builder.this.From = var1;
            return Builder.this;
        }

        public TrimConfiguration.Builder setConfirmButtonText(String var1) {
            Builder.this.V = var1;
            return Builder.this;
        }

        public TrimConfiguration.Builder setCancelButtonText(String var1) {
            Builder.this.Tempest = var1;
            return Builder.this;
        }

        public TrimConfiguration.Builder setTitleBarColor(int var1) {
            Builder.this.i = var1;
            return Builder.this;
        }

        public TrimConfiguration.Builder setButtonColor(int var1) {
            Builder.this.Though = var1;
            return Builder.this;
        }

        public TrimConfiguration.Builder enable1x1(boolean var1) {
            Builder.this.This = var1;
            return Builder.this;
        }

        public TrimConfiguration.Builder setSavePath(String var1) {
            Builder.this.darkness = var1;
            return Builder.this;
        }

        public TrimConfiguration.Builder setDefault1x1CropMode(boolean var1) {
            Builder.this.The = var1;
            return Builder.this;
        }

        public TrimConfiguration.Builder setTrimDuration(int var1, int var2) {
            Builder.this.acknowledge = var1;
            Builder.this.mine = var2;
            return Builder.this;
        }

        public TrimConfiguration.Builder setTrimDuration(int var1) {
            Builder.this.I = var1;
            return Builder.this;
        }

        public TrimConfiguration.Builder setTrimType(int var1) {
            Builder.this.thing = Math.min(Math.max(0, var1), 2);
            return Builder.this;
        }

        public TrimConfiguration.Builder setTrimReturnMode(int var1) {
            Builder.this.of = Math.min(Math.max(0, var1), 2);
            return Builder.this;
        }

        public TrimConfiguration.Builder setVideoMaxWH(int var1) {
            Builder.this.thiss = Math.max(176, Math.min(var1, 3840));
            return Builder.this;
        }

        public TrimConfiguration.Builder setVideoBitRate(double var1) {
            Builder.this.be = var1;
            return Builder.this;
        }

        public TrimConfiguration get() {
            return new TrimConfiguration(Builder.this);
        }
    }
}
