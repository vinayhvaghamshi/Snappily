package com.rd.gallery;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.util.Log;

import java.io.IOException;
import java.io.InputStream;

@SuppressLint({"NewApi"})
public class VideoObject extends BaseImage implements IVideo {
    private long This;
    private String thing;
    private double of;
    private double darkness;
    private String I;
    private boolean acknowledge;
    private String mine;
    private long From;
    private int The;
    private int Tempest;
    private boolean V;

    protected VideoObject(BaseImageList var1, ContentResolver var2, long var3, int var5, Uri var6, String var7, String var8, long var9, String var11, long var12, String var14, String var15, double var16, double var18, String var20, String var21, long var22, boolean var24, int var25, int var26) {
        super(var1, var2, var3, var5, var6, var7, var8, var9, var11);
        this.V = var24;
        this.This = var12;
        this.thing = var14;
        this.of = var16;
        this.darkness = var18;
        this.I = var15;
        this.acknowledge = var20.indexOf("17rd") >= 0;
        this.mine = var21;
        this.From = var22;
        this.The = var25;
        this.Tempest = var26;
    }

    public boolean equals(Object var1) {
        return var1 != null && var1 instanceof VideoObject ? this.fullSizeImageUri().equals(((VideoObject) var1).fullSizeImageUri()) : false;
    }

    public int hashCode() {
        return this.fullSizeImageUri().toString().hashCode();
    }

    public Bitmap fullSizeBitmap(int var1, int var2, boolean var3, boolean var4) {
        return ThumbnailUtils.createVideoThumbnail(this.mDataPath, 1);
    }

    public InputStream fullSizeImageData() {
        try {
            InputStream var1 = this.mContentResolver.openInputStream(this.fullSizeImageUri());
            return var1;
        } catch (IOException var2) {
            return null;
        }
    }

    public int getHeight() {
        return this.Tempest;
    }

    public int getWidth() {
        return this.The;
    }

    public long getDuration() {
        return this.This;
    }

    public boolean isReadonly() {
        return false;
    }

    public boolean isDrm() {
        return false;
    }

    public boolean rotateImageBy(int var1) {
        return false;
    }

    public Bitmap thumbBitmap(boolean var1) {
        return this.fullSizeBitmap(320, 196608);
    }

    public Bitmap miniThumbBitmap() {
        Bitmap var1 = null;

        try {
            if (!this.V) {
                var1 = ThumbnailUtils.createVideoThumbnail(this.mDataPath, 1);
            } else {
                var1 = BitmapManager.instance().getThumbnail(this.mContentResolver, this.mId, 1, (Options) null, true);
            }

            return var1;
        } catch (Throwable var3) {
            Log.e("VideoObject", "miniThumbBitmap got exception", var3);
            return null;
        }
    }

    public long getId() {
        return this.mId;
    }

    public String getAuthor() {
        return this.thing;
    }

    public String getLocation() {
        return this.I;
    }

    public double getLatitudeLocation() {
        return this.of;
    }

    public double getLongitudeLocation() {
        return this.darkness;
    }

    public boolean isRdVideo() {
        return this.acknowledge;
    }

    public String getResolution() {
        return this.mine;
    }

    public long getFileSize() {
        return this.From;
    }
}
