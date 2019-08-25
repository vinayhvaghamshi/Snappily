package com.rd.vecore;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Bitmap.Config;
import java.nio.ByteBuffer;

public class RdVECoreHelper {
    private static RdVECoreHelper.M3U8Downloader This;

    public static RdVECoreHelper.M3U8Downloader getDownloader() {
        if (This == null) {
            This = new M3U8DownloaderImpl();
        }

        return This;
    }

    private RdVECoreHelper() {
    }

    public static Bitmap imageTransform(Bitmap var0, Rect var1, Point var2, Point var3, Point var4, Point var5, Rect var6) {
        float[] var7 = new float[4];
        byte[] var8 = apiImageTransform(var0, (float)var1.left * 1.0F, (float)var1.top * 1.0F, (float)var1.right * 1.0F, (float)var1.bottom * 1.0F, (float)var2.x * 1.0F, (float)var2.y * 1.0F, (float)var3.x * 1.0F, (float)var3.y * 1.0F, (float)var4.x * 1.0F, (float)var4.y * 1.0F, (float)var5.x * 1.0F, (float)var5.y * 1.0F, var7);
        int var9 = (int)(var7[2] - var7[0] + 1.0F);
        int var10 = (int)(var7[3] - var7[1] + 1.0F);
        if (var6 != null) {
            var6.left = (int)var7[0];
            var6.top = (int)var7[1];
            var6.right = (int)var7[2] + 1;
            var6.bottom = (int)var7[3] + 1;
        }

        Bitmap var11 = Bitmap.createBitmap(var9, var10, Config.ARGB_8888);
        var11.copyPixelsFromBuffer(ByteBuffer.wrap(var8));
        return var11;
    }

    public static Bitmap mergeBitmap(Bitmap var0, Bitmap var1, Rect var2) {
        if (var0 != null && !var0.isRecycled() && var1 != null && !var1.isRecycled()) {
            Bitmap var3 = Bitmap.createBitmap(var0.getWidth(), var0.getHeight(), Config.ARGB_8888);
            Canvas var4 = new Canvas(var3);
            Rect var5 = new Rect(0, 0, var0.getWidth(), var0.getHeight());
            var4.drawBitmap(var0, (Rect)null, var5, (Paint)null);
            var4.drawBitmap(var1, (Rect)null, var2, (Paint)null);
            return var3;
        } else {
            return null;
        }
    }

    private static native byte[] apiImageTransform(Bitmap var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11, float var12, float[] var13);

    static {
        System.loadLibrary("m3u8downloader");
        System.loadLibrary("RdVECoreHelper");
    }

    public interface DownloadListener {
        void onDownload(int var1);
    }

    public interface M3U8Downloader {
        void setOnDownloadListener(RdVECoreHelper.DownloadListener var1);

        boolean OpenM3U8(String var1);

        void CloseM3U8();

        boolean IsOpened();

        boolean PlaylistEof();

        double Duration(int var1);

        boolean StartDownload(String var1, double var2, double var4);

        void StopDownload();
    }
}
