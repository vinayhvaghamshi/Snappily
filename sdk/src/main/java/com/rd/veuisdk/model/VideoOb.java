package com.rd.veuisdk.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.VideoConfig;
import com.rd.veuisdk.utils.IMediaParamImp;

public class VideoOb implements Parcelable {
    public float This;
    public float thing;
    public float of;
    public float darkness;
    public float I;
    public float acknowledge;
    private ExtPicInfo The;
    private int Tempest = 0;
    private VideoObjectPack V;
    private IMediaParamImp i;
    private String Though;
    String mine = "VideoOb";
    public int From = 0;
    private final int thiss = 2;
    public static final Creator<VideoOb> CREATOR = new Creator<VideoOb>() {
        public VideoOb createFromParcel(Parcel var1) {
            return new VideoOb(var1);
        }

        public VideoOb[] newArray(int var1) {
            return new VideoOb[var1];
        }
    };

    public VideoOb(float var1, float var2, float var3, float var4, float var5, float var6, int var7, ExtPicInfo var8, int var9) {
        VideoOb.this.I = var1;
        VideoOb.this.acknowledge = var2;
        VideoOb.this.This = var3;
        VideoOb.this.thing = var4;
        VideoOb.this.of = var5;
        VideoOb.this.darkness = var6;
        VideoOb.this.From = var7;
        VideoOb.this.The = var8;
        VideoOb.this.Tempest = var9;
    }

    public VideoOb(MediaObject var1) {
        VideoOb.this.I = 0.0F;
        VideoOb.this.acknowledge = var1.getDuration();
        VideoOb.this.This = 0.0F;
        VideoOb.this.thing = var1.getDuration();
        VideoOb.this.of = 0.0F;
        VideoOb.this.darkness = var1.getDuration();
        VideoOb.this.From = 0;
        VideoOb.this.The = null;
        VideoOb.this.Tempest = 0;
    }

    public static VideoOb This(String var0) {
        float var1 = VirtualVideo.getMediaInfo(var0, (VideoConfig)null);
        if (var1 < 0.0F) {
            var1 = 0.0F;
        }

        return new VideoOb(0.0F, var1, 0.0F, var1, 0.0F, var1, 0, (ExtPicInfo)null, 0);
    }

    public String toString() {
        return "VideoOb{nStart=" + VideoOb.this.This + ", nEnd=" + VideoOb.this.thing + ", rStart=" + VideoOb.this.of + ", rEnd=" + VideoOb.this.darkness + ", TStart=" + VideoOb.this.I + ", TEnd=" + VideoOb.this.acknowledge + ", extpic=" + VideoOb.this.The + ", cropMode=" + VideoOb.this.Tempest + ", mVideoObjectPack=" + VideoOb.this.V + ", mMediaParamImp=" + VideoOb.this.i + ", isExtPic=" + VideoOb.this.From + ", ver=" + 2 + '}';
    }

    public IMediaParamImp This() {
        return VideoOb.this.i;
    }

    public void This(IMediaParamImp var1) {
        VideoOb.this.i = var1;
    }

    public VideoObjectPack thing() {
        return VideoOb.this.V;
    }

    public void This(VideoObjectPack var1) {
        VideoOb.this.V = var1;
    }

    public void thing(String var1) {
        if (null != VideoOb.this.V) {
            VideoOb.this.V.This(var1);
        }

    }

    public ExtPicInfo of() {
        return VideoOb.this.The;
    }

    public int darkness() {
        return VideoOb.this.Tempest;
    }

    public void This(int var1) {
        VideoOb.this.Tempest = var1;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeString("181204VideoOb");
        var1.writeInt(2);
        var1.writeString(VideoOb.this.Though);
        var1.writeParcelable(VideoOb.this.i, var2);
        var1.writeFloat(VideoOb.this.This);
        var1.writeFloat(VideoOb.this.thing);
        var1.writeFloat(VideoOb.this.of);
        var1.writeFloat(VideoOb.this.darkness);
        var1.writeFloat(VideoOb.this.I);
        var1.writeFloat(VideoOb.this.acknowledge);
        var1.writeParcelable(VideoOb.this.The, var2);
        var1.writeInt(VideoOb.this.Tempest);
        var1.writeParcelable(VideoOb.this.V, var2);
        var1.writeInt(VideoOb.this.From);
    }

    protected VideoOb(Parcel var1) {
        int var2 = var1.dataPosition();
        String var3 = var1.readString();
        if ("181204VideoOb".equals(var3)) {
            int var4 = var1.readInt();
            if (var4 > 1) {
                VideoOb.this.Though = var1.readString();
            }

            VideoOb.this.i = (IMediaParamImp)var1.readParcelable(IMediaParamImp.class.getClassLoader());
        } else {
            var1.setDataPosition(var2);
        }

        VideoOb.this.This = var1.readFloat();
        VideoOb.this.thing = var1.readFloat();
        VideoOb.this.of = var1.readFloat();
        VideoOb.this.darkness = var1.readFloat();
        VideoOb.this.I = var1.readFloat();
        VideoOb.this.acknowledge = var1.readFloat();
        VideoOb.this.The = (ExtPicInfo)var1.readParcelable(ExtPicInfo.class.getClassLoader());
        VideoOb.this.Tempest = var1.readInt();
        VideoOb.this.V = (VideoObjectPack)var1.readParcelable(VideoObjectPack.class.getClassLoader());
        VideoOb.this.From = var1.readInt();
    }
}
