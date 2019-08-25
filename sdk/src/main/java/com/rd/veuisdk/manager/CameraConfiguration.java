package com.rd.veuisdk.manager;

import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
//import android.util.//LogUtil
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.VirtualVideo.Size;
import com.rd.veuisdk.manager.VEOSDBuilder.OSDState;
import com.rd.veuisdk.model.CloudAuthorizationInfo;
import java.util.ArrayList;

public class CameraConfiguration implements Parcelable {
    public static final int ORIENTATION_AUTO = 0;
    public static final int ORIENTATION_PORTRAIT = 1;
    public static final int ORIENTATION_LANDSCAPE = 2;
    private final double This;
    public final int recordVideoKeyFrameTime;
    private int thing = 640;
    private int of = 24;
    public final int videoMaxTime;
    public final int videoMinTime;
    public static final int WIDE_SCREEN_CAN_CHANGE = 0;
    public static final int SQUARE_SCREEN_CAN_CHANGE = 1;
    public static final int ONLY_SQUARE_SCREEN = 2;
    public static final int ONLY_WIDE_SCREEN = 3;
    public final int cameraUIType;
    public final boolean audioMute;
    public final boolean dafaultRearCamera;
    public final boolean useMultiShoot;
    public final boolean isSaveToAlbum;
    public final boolean enableWatermark;
    public final float cameraTrailerTime;
    public final float cameraOsdHeader;
    public final float cameraOsdEnd;
    public final boolean enablePlayMusic;
    public final boolean enableAlbum;
    public final boolean useCustomAlbum;
    public final boolean enableFaceU;
    public final boolean enableAntiChange;
    public final RectF cameraWatermarkRectF;
    public final boolean hideMV;
    public final String cloudMusicUrl;
    public final CloudAuthorizationInfo mCloudAuthorizationInfo;
    public final String fitlerUrl;
    public final boolean hideRec;
    public final boolean hidePhoto;
    public final int cameraMVMinTime;
    public final int cameraMVMaxTime;
    public final byte[] pack;
    public final int orientation;
    public final boolean enableBeauty;
    public final boolean enableFrontMirror;
    private final int darkness = 1;
    public static final Creator<CameraConfiguration> CREATOR = new Creator<CameraConfiguration>() {
        public CameraConfiguration createFromParcel(Parcel var1) {
            return new CameraConfiguration(var1);
        }

        public CameraConfiguration[] newArray(int var1) {
            return new CameraConfiguration[var1];
        }
    };

    public int getRecordVideoBitRate() {
        return (int)(this.This * 1000.0D * 1000.0D);
    }

    public boolean getRecordVideoSize(float var1, Size var2, boolean var3, boolean var4) {
        if (var1 > 0.0F) {
            var2.set(0, this.thing);
            VirtualVideo.getMediaObjectOutSize(new ArrayList(), var1, var2, var3, var4);
            return true;
        } else {
            return false;
        }
    }

    public int getRecordVideoFrameRate() {
        return this.of;
    }

    public CameraConfiguration(CameraConfiguration.Builder var1) {
        this.This = var1.What;
        this.recordVideoKeyFrameTime = var1.s;
        this.of = var1.name;
        this.thing = var1.a;
        this.cameraUIType = var1.darkness;
        this.audioMute = var1.This;
        this.dafaultRearCamera = var1.I;
        this.useMultiShoot = var1.acknowledge;
        this.isSaveToAlbum = var1.mine;
        this.enableWatermark = var1.From;
        this.enableFaceU = var1.thiss;
        this.enableAntiChange = var1.be;
        this.pack = var1.madness;
        this.enableAlbum = var1.V;
        this.enablePlayMusic = var1.Though;
        this.useCustomAlbum = var1.i;
        this.hideMV = var1.there;
        this.hidePhoto = var1.is;
        boolean var2 = false;
        boolean var3 = false;
        int var4 = Math.max(0, var1.in);
        int var5;
        if (var1.t <= var1.in && var1.t != 0) {
            var5 = 0;
        } else {
            var5 = Math.max(0, var1.t);
        }

        this.cameraMVMinTime = var4;
        this.cameraMVMaxTime = var5;
        if (this.hideMV && this.hidePhoto && var1.method) {
            //LogUtile(this.toString(), "不能同时隐藏所有功能，现已显示视频拍摄功能");
            this.hideRec = false;
        } else {
            this.hideRec = var1.method;
        }

        this.cameraWatermarkRectF = var1.yet;
        var2 = false;
        var3 = false;
        var4 = Math.max(0, var1.of);
        if (var1.thing <= var1.of && var1.thing != 0) {
            var5 = 0;
        } else {
            var5 = Math.max(0, var1.thing);
        }

        this.videoMinTime = var4;
        this.videoMaxTime = var5;
        this.cameraOsdHeader = var1.The;
        this.cameraOsdEnd = var1.Tempest;
        this.cameraTrailerTime = var1.Tempest;
        this.enableFrontMirror = var1.Hamlet;
        this.orientation = var1.II;
        this.enableBeauty = var1.ii;
        this.cloudMusicUrl = var1.which;
        this.fitlerUrl = var1.That;
        this.mCloudAuthorizationInfo = var1.we;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeString("181127cameraconfig");
        var1.writeInt(1);
        var1.writeParcelable(this.mCloudAuthorizationInfo, var2);
        var1.writeDouble(this.This);
        var1.writeInt(this.recordVideoKeyFrameTime);
        var1.writeInt(this.thing);
        var1.writeInt(this.of);
        var1.writeInt(this.videoMaxTime);
        var1.writeInt(this.videoMinTime);
        var1.writeInt(this.cameraUIType);
        var1.writeByte((byte)(this.audioMute ? 1 : 0));
        var1.writeByte((byte)(this.dafaultRearCamera ? 1 : 0));
        var1.writeByte((byte)(this.useMultiShoot ? 1 : 0));
        var1.writeByte((byte)(this.isSaveToAlbum ? 1 : 0));
        var1.writeByte((byte)(this.enableWatermark ? 1 : 0));
        var1.writeFloat(this.cameraTrailerTime);
        var1.writeFloat(this.cameraOsdHeader);
        var1.writeFloat(this.cameraOsdEnd);
        var1.writeByte((byte)(this.enablePlayMusic ? 1 : 0));
        var1.writeByte((byte)(this.enableAlbum ? 1 : 0));
        var1.writeByte((byte)(this.useCustomAlbum ? 1 : 0));
        var1.writeByte((byte)(this.enableFaceU ? 1 : 0));
        var1.writeByte((byte)(this.enableAntiChange ? 1 : 0));
        var1.writeParcelable(this.cameraWatermarkRectF, var2);
        var1.writeByte((byte)(this.hideMV ? 1 : 0));
        var1.writeByte((byte)(this.hideRec ? 1 : 0));
        var1.writeByte((byte)(this.hidePhoto ? 1 : 0));
        var1.writeInt(this.cameraMVMinTime);
        var1.writeInt(this.cameraMVMaxTime);
        var1.writeByteArray(this.pack);
        var1.writeInt(this.orientation);
        var1.writeByte((byte)(this.enableBeauty ? 1 : 0));
        var1.writeByte((byte)(this.enableFrontMirror ? 1 : 0));
        var1.writeString(this.cloudMusicUrl);
        var1.writeString(this.fitlerUrl);
    }

    protected CameraConfiguration(Parcel var1) {
        int var2 = var1.dataPosition();
        String var3 = var1.readString();
        if ("181127cameraconfig".equals(var3)) {
            int var4 = var1.readInt();
            this.mCloudAuthorizationInfo = (CloudAuthorizationInfo)var1.readParcelable(CloudAuthorizationInfo.class.getClassLoader());
        } else {
            this.mCloudAuthorizationInfo = null;
            var1.setDataPosition(var2);
        }

        this.This = var1.readDouble();
        this.recordVideoKeyFrameTime = var1.readInt();
        this.thing = var1.readInt();
        this.of = var1.readInt();
        this.videoMaxTime = var1.readInt();
        this.videoMinTime = var1.readInt();
        this.cameraUIType = var1.readInt();
        this.audioMute = var1.readByte() != 0;
        this.dafaultRearCamera = var1.readByte() != 0;
        this.useMultiShoot = var1.readByte() != 0;
        this.isSaveToAlbum = var1.readByte() != 0;
        this.enableWatermark = var1.readByte() != 0;
        this.cameraTrailerTime = var1.readFloat();
        this.cameraOsdHeader = var1.readFloat();
        this.cameraOsdEnd = var1.readFloat();
        this.enablePlayMusic = var1.readByte() != 0;
        this.enableAlbum = var1.readByte() != 0;
        this.useCustomAlbum = var1.readByte() != 0;
        this.enableFaceU = var1.readByte() != 0;
        this.enableAntiChange = var1.readByte() != 0;
        this.cameraWatermarkRectF = (RectF)var1.readParcelable(RectF.class.getClassLoader());
        this.hideMV = var1.readByte() != 0;
        this.hideRec = var1.readByte() != 0;
        this.hidePhoto = var1.readByte() != 0;
        this.cameraMVMinTime = var1.readInt();
        this.cameraMVMaxTime = var1.readInt();
        this.pack = var1.createByteArray();
        this.orientation = var1.readInt();
        this.enableBeauty = var1.readByte() != 0;
        this.enableFrontMirror = var1.readByte() != 0;
        this.cloudMusicUrl = var1.readString();
        this.fitlerUrl = var1.readString();
    }

    public static class Builder {
        private boolean This;
        private int thing = 0;
        private int of = 0;
        private int darkness = 0;
        private boolean I = false;
        private boolean acknowledge = false;
        private boolean mine = false;
        private boolean From = false;
        private float The = 0.0F;
        private float Tempest = 0.0F;
        private boolean V = true;
        private boolean i = false;
        private boolean Though = false;
        private boolean thiss = false;
        private boolean be = false;
        private byte[] madness = null;
        private RectF yet = null;
        private boolean there = false;
        private boolean is = false;
        private boolean method = false;
        private int in = 0;
        private int t = 0;
        private boolean Hamlet = false;
        private int II = 0;
        private boolean ii = true;
        private double What = 4.0D;
        private int s = 1;
        private int a = 640;
        private int name = 24;
        private String That;
        private String which = "";
        private CloudAuthorizationInfo we = null;

        public Builder() {
        }

        public CameraConfiguration.Builder setFilterUrl(String var1) {
            Builder.this.That = var1;
            return Builder.this;
        }

        public CameraConfiguration.Builder setCloudMusicUrl(String var1) {
            Builder.this.which = var1;
            return Builder.this;
        }

        public CameraConfiguration.Builder setCloudMusicUrl(String var1, String var2, String var3, String var4, String var5, String var6) {
            Builder.this.setCloudMusicUrl(var1);
            Builder.this.we = new CloudAuthorizationInfo(var2, var3, var4, var5, var6);
            return Builder.this;
        }

        public CameraConfiguration.Builder setRecordVideoBitRate(double var1) {
            Builder.this.What = Math.max(1.0D, var1);
            return Builder.this;
        }

        public CameraConfiguration.Builder setRecordVideoKeyFrameTime(int var1) {
            Builder.this.s = Math.max(0, var1);
            return Builder.this;
        }

        public CameraConfiguration.Builder setRecordVideoMaxWH(int var1) {
            Builder.this.a = Math.max(176, Math.min(var1, 3840));
            return Builder.this;
        }

        public CameraConfiguration.Builder setRecordVideoFrameRate(int var1) {
            Builder.this.name = Math.max(10, Math.min(30, var1));
            return Builder.this;
        }

        public CameraConfiguration.Builder enableBeauty(boolean var1) {
            Builder.this.ii = var1;
            return Builder.this;
        }

        public CameraConfiguration.Builder setOrientation(int var1) {
            Builder.this.II = Math.max(0, Math.min(var1, 2));
            return Builder.this;
        }

        public CameraConfiguration.Builder enableFrontMirror(boolean var1) {
            Builder.this.Hamlet = var1;
            return Builder.this;
        }

        public CameraConfiguration.Builder enableFaceu(boolean var1) {
            Builder.this.thiss = var1;
            return Builder.this;
        }

        public CameraConfiguration.Builder enableAntiChange(boolean var1) {
            Builder.this.be = var1;
            return Builder.this;
        }

        public CameraConfiguration.Builder setPack(byte[] var1) {
            Builder.this.madness = var1;
            return Builder.this;
        }

        /** @deprecated */
        @Deprecated
        public CameraConfiguration.Builder setTakePhotoReturn(boolean var1) {
            Builder.this.acknowledge = !var1;
            return Builder.this;
        }

        public CameraConfiguration.Builder setVideoMaxTime(int var1) {
            if (var1 < 0) {
                var1 = 0;
            }

            Builder.this.thing = var1;
            return Builder.this;
        }

        public CameraConfiguration.Builder setVideoMinTime(int var1) {
            if (var1 < 0) {
                var1 = 0;
            }

            Builder.this.of = var1;
            return Builder.this;
        }

        public CameraConfiguration.Builder setCameraMVMinTime(int var1) {
            if (var1 <= 0) {
                var1 = 0;
            }

            Builder.this.in = var1;
            return Builder.this;
        }

        public CameraConfiguration.Builder setCameraMVMaxTime(int var1) {
            if (var1 <= 0) {
                var1 = 15;
            }

            Builder.this.t = var1;
            return Builder.this;
        }

        public CameraConfiguration.Builder setCameraUIType(int var1) {
            Builder.this.darkness = Math.max(0, Math.min(var1, 3));
            return Builder.this;
        }

        public CameraConfiguration.Builder setAudioMute(boolean var1) {
            Builder.this.This = var1;
            return Builder.this;
        }

        public CameraConfiguration.Builder setDefaultRearCamera(boolean var1) {
            Builder.this.I = var1;
            return Builder.this;
        }

        public CameraConfiguration.Builder useMultiShoot(boolean var1) {
            Builder.this.acknowledge = var1;
            return Builder.this;
        }

        public CameraConfiguration.Builder setSingleCameraSaveToAlbum(boolean var1) {
            Builder.this.mine = var1;
            return Builder.this;
        }

        public CameraConfiguration.Builder enableAlbum(boolean var1) {
            Builder.this.V = var1;
            return Builder.this;
        }

        public CameraConfiguration.Builder enablePlayMusic(boolean var1) {
            Builder.this.Though = var1;
            return Builder.this;
        }

        public CameraConfiguration.Builder useCustomAlbum(boolean var1) {
            Builder.this.i = var1;
            return Builder.this;
        }

        public CameraConfiguration.Builder enableWatermark(boolean var1) {
            Builder.this.From = var1;
            return Builder.this;
        }

        /** @deprecated */
        @Deprecated
        public CameraConfiguration.Builder setCameraTrailerTime(float var1) {
            Builder.this.Tempest = Math.min(2.0F, Math.max(0.0F, var1));
            return Builder.this;
        }

        public CameraConfiguration.Builder setCameraTrailerTime(OSDState var1, float var2) {
            if (var1 == OSDState.header) {
                Builder.this.The = Math.min(2.0F, Math.max(0.0F, var2));
            } else if (var1 == OSDState.end) {
                Builder.this.Tempest = Math.min(2.0F, Math.max(0.0F, var2));
            } else {
                //LogUtile("CameraConfiguration", "无效的设置");
            }

            return Builder.this;
        }

        public CameraConfiguration.Builder hideRec(boolean var1) {
            Builder.this.method = var1;
            return Builder.this;
        }

        public CameraConfiguration.Builder hideMV(boolean var1) {
            Builder.this.there = var1;
            return Builder.this;
        }

        public CameraConfiguration.Builder hidePhoto(boolean var1) {
            Builder.this.is = var1;
            return Builder.this;
        }

        public CameraConfiguration get() {
            return new CameraConfiguration(Builder.this);
        }
    }
}
