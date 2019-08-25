package com.rd.gallery;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.BitmapFactory.Options;
import android.media.ExifInterface;
import android.net.Uri;
import android.util.Log;
import java.io.IOException;

public class Image extends BaseImage implements IImage {
    private ExifInterface This;
    private double thing;
    private double of;
    private int darkness;

    public Image(BaseImageList var1, ContentResolver var2, long var3, int var5, Uri var6, String var7, String var8, long var9, String var11, int var12, double var13, double var15) {
        super(var1, var2, var3, var5, var6, var7, var8, var9, var11);
        this.darkness = var12;
        this.thing = var13;
        this.of = var15;
    }

    public int getDegreesRotated() {
        return this.darkness;
    }

    protected void setDegreesRotated(int var1) {
        if (this.darkness != var1) {
            this.darkness = var1;
            ContentValues var2 = new ContentValues();
            var2.put("orientation", this.darkness);
            this.mContentResolver.update(this.mUri, var2, (String)null, (String[])null);
        }
    }

    public boolean isReadonly() {
        String var1 = this.getMimeType();
        return !"image/jpeg".equals(var1) && !"image/png".equals(var1);
    }

    public boolean isDrm() {
        return false;
    }

    public void replaceExifTag(String var1, String var2) {
        if (this.This == null) {
            this.This();
        }

        this.This.setAttribute(var1, var2);
        this.This.getAttributeDouble("", 0.0D);
    }

    private void This() {
        try {
            this.This = new ExifInterface(this.mDataPath);
        } catch (IOException var2) {
            Log.e("BaseImage", "cannot read exif", var2);
        }

    }

    private void thing() throws IOException {
        if (this.This != null) {
            this.This.saveAttributes();
        }

    }

    private void This(int var1) {
        try {
            var1 %= 360;
            if (var1 < 0) {
                var1 += 360;
            }

            byte var2 = 1;
            switch(var1) {
                case 0:
                    var2 = 1;
                    break;
                case 90:
                    var2 = 6;
                    break;
                case 180:
                    var2 = 3;
                    break;
                case 270:
                    var2 = 8;
            }

            this.replaceExifTag("Orientation", Integer.toString(var2));
            this.thing();
        } catch (Exception var3) {
            Log.e("BaseImage", "unable to save exif data with new orientation " + this.fullSizeImageUri(), var3);
        }

    }

    public boolean rotateImageBy(int var1) {
        int var2 = (this.getDegreesRotated() + var1) % 360;
        this.This(var2);
        this.setDegreesRotated(var2);
        return true;
    }

    public Bitmap thumbBitmap(boolean var1) {
        Bitmap var2 = null;
        Options var3 = new Options();
        var3.inDither = false;
        var3.inPreferredConfig = Config.ARGB_8888;
        var2 = BitmapManager.instance().getThumbnail(this.mContentResolver, this.mId, 1, var3, false);
        if (var2 != null && var1) {
            var2 = Util.rotate(var2, this.getDegreesRotated());
        }

        return var2;
    }

    public long getId() {
        return this.mId;
    }

    public double getLatitudeLocation() {
        return this.thing;
    }

    public double getLongitudeLocation() {
        return this.of;
    }
}
