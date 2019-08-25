package com.rd.cache;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Bitmap.Config;
import android.graphics.BitmapFactory.Options;
import android.util.Log;
import com.rd.lib.utils.CoreUtils;
import java.io.FileDescriptor;

public class ImageResizer extends ImageWorker {
    protected int mImageWidth;
    protected int mImageHeight;

    public ImageResizer(Context var1, int var2, int var3) {
        super(var1);
        this.setImageSize(var2, var3);
    }

    public ImageResizer(Context var1, int var2) {
        super(var1);
        this.setImageSize(var2);
    }

    public void setImageSize(int var1, int var2) {
        this.mImageWidth = var1;
        this.mImageHeight = var2;
    }

    public void setImageSize(int var1) {
        this.setImageSize(var1, var1);
    }

    private Bitmap This(int var1) {
        return decodeSampledBitmapFromResource(this.mResources, var1, this.mImageWidth, this.mImageHeight, this.getImageCache());
    }

    protected Bitmap processBitmap(Object var1) {
        return this.This(Integer.parseInt(String.valueOf(var1)));
    }

    public static Bitmap decodeSampledBitmapFromResource(Resources var0, int var1, int var2, int var3, ImageCache var4) {
        Options var5 = new Options();
        var5.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(var0, var1, var5);
        var5.inSampleSize = calculateInSampleSize(var5, var2, var3);
        if (CoreUtils.hasHoneycomb()) {
            This(var5, var4);
        }

        var5.inJustDecodeBounds = false;
        return BitmapFactory.decodeResource(var0, var1, var5);
    }

    public static Bitmap decodeSampledBitmapFromFile(String var0, int var1, int var2, ImageCache var3) {
        Options var4 = new Options();
        var4.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(var0, var4);
        var4.inSampleSize = calculateInSampleSize(var4, var1, var2);
        if (CoreUtils.hasHoneycomb()) {
            This(var4, var3);
        }

        var4.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(var0, var4);
    }

    public static Bitmap decodeSampledBitmapFromDescriptor(FileDescriptor var0, int var1, int var2, ImageCache var3) {
        Options var4 = new Options();
        var4.inJustDecodeBounds = true;
        BitmapFactory.decodeFileDescriptor(var0, (Rect)null, var4);
        var4.inSampleSize = calculateInSampleSize(var4, var1, var2);
        var4.inJustDecodeBounds = false;
        if (CoreUtils.hasHoneycomb()) {
            This(var4, var3);
        }

        Bitmap var5 = null;

        try {
            var5 = BitmapFactory.decodeFileDescriptor(var0, (Rect)null, var4);
        } catch (OutOfMemoryError var7) {
            var3.clear();
        } catch (Exception var8) {
            Log.d("ImageResizer", "create bitmap exception");
        }

        return var5;
    }

    @TargetApi(11)
    private static void This(Options var0, ImageCache var1) {
        var0.inMutable = true;
        if (var1 != null) {
            Bitmap var2 = var1.getBitmapFromReusableSet(var0);
            if (var2 != null) {
                var0.inBitmap = var2;
            }
        }

    }

    public static int calculateInSampleSize(Options var0, int var1, int var2) {
        int var3 = var0.outHeight;
        int var4 = var0.outWidth;
        int var5 = 1;
        if (var3 > var2 || var4 > var1) {
            int var6 = Math.round((float)var3 / (float)var2);
            int var7 = Math.round((float)var4 / (float)var1);
            var5 = var6 < var7 ? var6 : var7;
            float var8 = (float)(var4 * var3);

            for(float var9 = (float)(var1 * var2 * 2); var8 / (float)(var5 * var5) > var9; ++var5) {
            }
        }

        return var5;
    }

    public static Bitmap extractSampledBitmapFromBitmap(Bitmap var0, int var1, int var2, ImageCache var3) {
        if (var0 == null) {
            return null;
        } else {
            Options var4 = new Options();
            var4.outWidth = var0.getWidth();
            var4.outHeight = var0.getHeight();
            var4.inSampleSize = calculateInSampleSize(var4, var1, var2);
            if (CoreUtils.hasHoneycomb()) {
                This(var4, var3);
            }

            return This(var0, var1, var2, var4);
        }
    }

    @TargetApi(11)
    private static Bitmap This(Bitmap var0, int var1, int var2, Options var3) {
        Paint var4 = new Paint();
        var4.setFilterBitmap(true);
        var4.setAntiAlias(true);
        Bitmap var5;
        if (CoreUtils.hasHoneycomb() && var3.inBitmap != null) {
            var5 = var3.inBitmap;
            var1 = var5.getWidth();
            var2 = var5.getHeight();
        } else {
            var5 = Bitmap.createBitmap(var1, var2, Config.ARGB_8888);
        }

        Canvas var6 = new Canvas(var5);
        float var11 = (float)var0.getWidth() / (float)var0.getHeight();
        Rect var7 = new Rect(0, 0, var0.getWidth(), var0.getHeight());
        int var9;
        int var10;
        if (var1 < var2) {
            var9 = var1;
            var10 = (int)((float)var1 / var11);
            if (var10 > var2) {
                var10 = var2;
                var9 = (int)((float)var2 * var11);
            }
        } else {
            var10 = var2;
            var9 = (int)((float)var2 * var11);
            if (var9 < var1) {
                var9 = var1;
                var10 = (int)((float)var1 / var11);
            }
        }

        int var12 = (var1 - var9) / 2;
        int var13 = (var2 - var10) / 2;
        Rect var8 = new Rect(var12, var13, var12 + var9, var13 + var10);
        var6.drawBitmap(var0, var7, var8, var4);
        return var5;
    }

    public String getImageCacheFilePath(String var1) {
        ImageCache var2 = this.getImageCache();
        return var2 != null ? var2.getImageCacheFilePath(var1) : null;
    }
}
