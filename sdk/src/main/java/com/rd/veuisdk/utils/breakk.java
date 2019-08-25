package com.rd.veuisdk.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Bitmap.Config;
import android.graphics.Paint.Style;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
//import android.util.//LogUtil

public class breakk {
    private static float This = 10.0F;
    private static float thing = 10.0F;
    private static int of = 7;

    public static Bitmap This(Bitmap var0, int var1, int var2, int var3) {
        Bitmap var4 = Bitmap.createBitmap(var0.getWidth(), var0.getHeight(), Config.ARGB_8888);
        Canvas var5 = new Canvas(var4);
        int var6 = -12434878;
        Paint var7 = new Paint();
        Rect var8 = new Rect(0, 0, var0.getWidth(), var0.getHeight());
        RectF var9 = new RectF(var8);
        float var10 = (float) var1;
        var7.setAntiAlias(true);
        var7.setColor(-12434878);
        var5.drawARGB(0, 0, 0, 0);
        var5.drawRoundRect(var9, var10, var10, var7);
        var7.setXfermode(new PorterDuffXfermode(Mode.SRC_IN));
        var5.drawBitmap(var0, var8, var8, var7);
        var7.setStyle(Style.STROKE);
        var7.setColor(var3);
        var7.setStrokeWidth((float) var2);
        var5.drawRoundRect(var9, var10, var10, var7);
        return var4;
    }

    public static Bitmap This(Bitmap var0, int var1) {
        int var2 = var0.getWidth();
        int var3 = var0.getHeight();
        Bitmap var4 = Bitmap.createBitmap(var2, var3, Config.ARGB_8888);
        Canvas var5 = new Canvas(var4);
        int var6 = -16777216;
        Paint var7 = new Paint();
        Rect var8 = new Rect(0, 0, var2, var3);
        RectF var9 = new RectF(var8);
        var7.setAntiAlias(true);
        var7.setColor(var6);
        var5.drawRoundRect(var9, (float) var1, (float) var1, var7);
        var7.setXfermode(new PorterDuffXfermode(Mode.SRC_IN));
        var5.drawBitmap(var0, var8, var8, var7);
        return var4;
    }

    public static Bitmap This(Drawable var0, int var1, int var2) {
        Bitmap var3 = Bitmap.createBitmap(var1, var2, Config.ARGB_8888);
        Canvas var4 = new Canvas(var3);
        if (var0 instanceof BitmapDrawable) {
            BitmapDrawable var5 = (BitmapDrawable) var0;
            if (var5.getBitmap().isRecycled()) {
                var3.recycle();
                //LogUtile("GraphicsHelper", "getBitmap:  is recyced");
                return null;
            }
        }

        var0.setBounds(0, 0, var1, var2);
        var0.draw(var4);
        return var3;
    }

    public static Bitmap This(Drawable var0) {
        Rect var1 = var0.getBounds();
        if (null != var1 && !var1.isEmpty()) {
            return This(var0, var1.width(), var1.height());
        } else {
            int var2 = var0.getIntrinsicWidth();
            int var3 = var0.getIntrinsicHeight();
            return var2 > 0 && var3 > 0 ? This(var0, var2, var3) : null;
        }
    }

    public static Bitmap This(Bitmap var0, int var1, int var2) {
        int var3 = var0.getWidth();
        int var4 = var0.getHeight();
        Matrix var5 = new Matrix();
        float var6 = (float) var1 / (float) var3;
        float var7 = (float) var2 / (float) var4;
        var5.postScale(var6, var7);
        Bitmap var8 = Bitmap.createBitmap(var0, 0, 0, var3, var4, var5, true);
        return var8;
    }

    public static void This(Canvas var0, int var1, int var2, Bitmap var3, int var4, int var5, int var6, int var7, boolean var8, int var9) {
        Bitmap var10 = This(var3, var1, var2);
        var3 = This(var10, var4, var5, 0);
        var10.recycle();
        Rect var11 = new Rect(var5, var5, var1 - var5, var2 - var5);
        RectF var12 = new RectF(var11);
        Paint var13 = new Paint();
        var13.setAntiAlias(true);
        var13.setColor(var7);
        var0.drawRoundRect(var12, (float) var4, (float) var4, var13);
        var13.setStrokeWidth(1.0F);
        var13.setColor(-16777216);
        var0.drawBitmap(var3, new Rect(0, 0, var1, var2), var11, var13);
        var3.recycle();
        if (var8) {
            var13.setColor(var6);
            var13.setStyle(Style.STROKE);
            var13.setStrokeWidth((float) var5);
            var0.drawArc(new RectF(var11), 270.0F, (float) (var9 * 360 / 100), false, var13);
        }

    }

    public static void This(Canvas var0, int var1, int var2, Bitmap var3, int var4, int var5, int var6, int var7) {
        Bitmap var8 = This(var3, var1, var2);
        var3 = This(var8, var7);
        var8.recycle();
        RectF var9 = new RectF((float) var4, (float) var4, (float) (var1 - var4), (float) (var2 - var4));
        Paint var10 = new Paint();
        var10.setAntiAlias(true);
        var10.setColor(var6);
        var0.drawRoundRect(var9, (float) var7, (float) var7, var10);
        var10.setColor(-16777216);
        Rect var11 = new Rect(0, 0, var1, var2);
        var0.drawBitmap(var3, var11, var9, var10);
        var3.recycle();
        var10.setColor(var5);
        var10.setStyle(Style.STROKE);
        var10.setStrokeWidth((float) var4);
        var0.drawRoundRect(var9, (float) var7, (float) var7, var10);
    }
}
