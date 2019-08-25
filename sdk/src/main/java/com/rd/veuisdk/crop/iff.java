package com.rd.veuisdk.crop;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Matrix.ScaleToFit;
import android.graphics.Paint.Style;
import android.graphics.Region.Op;
import android.graphics.drawable.Drawable;

public abstract class iff {
public static void This(Canvas var0, RectF var1) {
        Paint var2 = new Paint();
        var2.setStyle(Style.STROKE);
        var2.setColor(Color.argb(128, 255, 255, 255));
        var2.setStrokeWidth(2.0F);
        float var3 = var1.width() / 3.0F;
        float var4 = var1.height() / 3.0F;
        float var5 = var1.left + var3;
        float var6 = var1.top + var4;

        int var7;
        for(var7 = 0; var7 < 2; ++var7) {
        var0.drawLine(var5, var1.top, var5, var1.bottom, var2);
        var5 += var3;
        }

        for(var7 = 0; var7 < 2; ++var7) {
        var0.drawLine(var1.left, var6, var1.right, var6, var2);
        var6 += var4;
        }

        }

public static void thing(Canvas var0, RectF var1) {
        Paint var2 = new Paint();
        var2.setStyle(Style.STROKE);
        var2.setColor(-1);
        var2.setStrokeWidth(3.0F);
        var0.drawRect(var1, var2);
        }

public static void This(Canvas var0, Drawable var1, int var2, float var3, float var4) {
        int var5 = (int)var3 - var2 / 2;
        int var6 = (int)var4 - var2 / 2;
        var1.setBounds(var5, var6, var5 + var2, var6 + var2);
        var1.draw(var0);
        }

public static void This(Canvas var0, Drawable[] var1, int var2, RectF var3, boolean var4, int var5) {
        boolean var6 = var5 == 0;
        if (var5 == 3 || var6) {
        This(var0, var1[0], var2, var3.left, var3.top);
        }

        if (var5 == 6 || var6) {
        This(var0, var1[1], var2, var3.right, var3.top);
        }

        if (var5 == 9 || var6) {
        This(var0, var1[2], var2, var3.left, var3.bottom);
        }

        if (var5 == 12 || var6) {
        This(var0, var1[3], var2, var3.right, var3.bottom);
        }

        if (!var4) {
        if ((var5 & 1) != 0 || var6) {
        This(var0, var1[4], var2, var3.left, var3.centerY());
        }

        if ((var5 & 4) != 0 || var6) {
        This(var0, var1[4], var2, var3.right, var3.centerY());
        }

        if ((var5 & 2) != 0 || var6) {
        This(var0, var1[5], var2, var3.centerX(), var3.top);
        }

        if ((var5 & 8) != 0 || var6) {
        This(var0, var1[5], var2, var3.centerX(), var3.bottom);
        }
        }

        }

public static void This(Canvas var0, RectF var1, float var2, float var3, Paint var4, Paint var5) {
        float var6 = var1.width() * var2;
        float var7 = var1.height() * var3;
        float var8 = var1.centerX();
        float var9 = var1.centerY();
        RectF var10 = new RectF(var8 - var6 / 2.0F, var9 - var7 / 2.0F, var8 + var6 / 2.0F, var9 + var7 / 2.0F);
        RectF var12 = new RectF(var8 - var7 / 2.0F, var9 - var6 / 2.0F, var8 + var7 / 2.0F, var9 + var6 / 2.0F);
        var0.save();
        var0.clipRect(var1);
        var0.clipRect(var10, Op.DIFFERENCE);
        var0.clipRect(var12, Op.DIFFERENCE);
        var0.drawPaint(var5);
        var0.restore();
        Path var13 = new Path();
        var13.moveTo(var10.left, var10.top);
        var13.lineTo(var10.right, var10.top);
        var13.moveTo(var10.left, var10.top);
        var13.lineTo(var10.left, var10.bottom);
        var13.moveTo(var10.left, var10.bottom);
        var13.lineTo(var10.right, var10.bottom);
        var13.moveTo(var10.right, var10.top);
        var13.lineTo(var10.right, var10.bottom);
        var13.moveTo(var12.left, var12.top);
        var13.lineTo(var12.right, var12.top);
        var13.moveTo(var12.right, var12.top);
        var13.lineTo(var12.right, var12.bottom);
        var13.moveTo(var12.left, var12.bottom);
        var13.lineTo(var12.right, var12.bottom);
        var13.moveTo(var12.left, var12.top);
        var13.lineTo(var12.left, var12.bottom);
        var0.drawPath(var13, var4);
        }

public static void This(Canvas var0, Paint var1, RectF var2, RectF var3) {
        var0.drawRect(var3.left, var3.top, var2.right, var2.top, var1);
        var0.drawRect(var2.right, var3.top, var3.right, var2.bottom, var1);
        var0.drawRect(var2.left, var2.bottom, var3.right, var3.bottom, var1);
        var0.drawRect(var3.left, var2.top, var2.left, var3.bottom, var1);
        }

public static boolean This(Matrix var0, RectF var1, RectF var2, int var3) {
        RectF var4 = new RectF();
        var0.setRotate((float)var3, var1.centerX(), var1.centerY());
        if (!var0.mapRect(var4, var1)) {
        return false;
        } else {
        boolean var5 = var0.setRectToRect(var4, var2, ScaleToFit.CENTER);
        boolean var6 = var0.preRotate((float)var3, var1.centerX(), var1.centerY());
        return var5 && var6;
        }
        }
        }
