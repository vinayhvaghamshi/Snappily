package com.rd.recorder;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Bitmap.Config;
import android.graphics.Paint.Style;
import android.hardware.Camera.Face;
import android.os.Handler;

class neww {
private static Paint This;
private static Matrix thing = null;
private static RectF of = null;
private static int darkness;
private static int I;
private static int acknowledge;
private static intt mine;
private static int From;
private static boolean The = false;
private static Face[] Tempest;
private static boolean V = false;
private static boolean i = true;
private static Paint Though = null;
private static Handler thiss = new Handler();
private static Runnable be = new Runnable() {
public void run() {
        neww.Tempest = null;
        }
        };

static void This(String var0) {
        if (null != mine) {
        mine.darkness();
        mine.This(var0);
        }

        }

@SuppressLint("ResourceType")
static void This(Context var0, int var1, int var2, int var3, int var4) {
        This(true);
        if (null == mine) {
        mine = new intt(var0);
        }

        darkness = var3;
        I = var4;
        thing();
        acknowledge = var0.getResources().getColor(17170445);
        From = var1;
        if (From == 0) {
        The = false;
        } else if (From == 1) {
        The = true;
        }

        thing = new Matrix();
        of = new RectF();
        This(thing, The, var2, darkness, I);
        }

static void This() {
        V = false;
        if (null != mine) {
        mine.darkness();
        mine = null;
        }

        if (null != This) {
        This.reset();
        This = null;
        }

        if (null != thing) {
        thing = null;
        }

        if (null != of) {
        of = null;
        }

        if (null != Tempest) {
        Tempest = null;
        }

        if (null != Though) {
        Though = null;
        }

        }

static void This(boolean var0) {
        if (i != var0) {
        i = var0;
        }

        }

static Bitmap This(Face[] var0) {
        if (i && null != thing) {
        boolean var1 = false;
        int var14;
        boolean var2 = null != var0 && (var14 = var0.length) >= 1;
        if (!var2) {
        V = false;
        return null;
        } else {
        if (var2) {
        thiss.removeCallbacks(be);
        var14 = var0.length;
        if (null != Tempest) {
        Tempest = null;
        }

        Tempest = new Face[var14];

        for(int var3 = 0; var3 < var14; ++var3) {
        Tempest[var3] = var0[var3];
        }
        }

        Face var15 = Tempest[0];
        Bitmap var4 = Bitmap.createBitmap(darkness, I, Config.ARGB_8888);
        Canvas var5 = new Canvas(var4);
        var5.drawColor(acknowledge);
        if (The) {
        Matrix var6 = new Matrix();
        var6.postScale(-1.0F, 1.0F);
        var6.postTranslate((float)var4.getWidth(), 0.0F);
        var5.setMatrix(var6);
        }

        thing.postRotate(0.0F);
        var5.rotate(0.0F);
        if (null != var15) {
        of.set(var15.rect);
        thing.mapRect(of);
        if (mine.This()) {
        byte var16 = 0;
        boolean var7 = var15.leftEye != null && var15.rightEye != null && var15.mouth != null;
        if (var7) {
        float[] var8 = new float[2];
        float[] var9 = new float[2];
        float[] var10 = new float[2];
        float[] var11 = new float[]{(float)var15.leftEye.x, (float)var15.leftEye.y};
        float[] var12 = new float[]{(float)var15.rightEye.x, (float)var15.rightEye.y};
        thing.mapPoints(var8, var11);
        thing.mapPoints(var9, var12);
        int var17 = This(var8, var9);
        if (Math.abs(var17) > 30) {
        var5.save();
        var4.recycle();
        return null;
        }

        float[] var13 = new float[]{(float)var15.mouth.x, (float)var15.mouth.y};
        thing.mapPoints(var10, var13);
        if (!The) {
        var17 = -var17;
        }

        if (!mine.thing()) {
        mine.of();
        }

        mine.This(var5, var17, darkness, I, (int)(of.left + of.width() / 2.0F), (int)(of.top + of.height() / 2.0F), new int[]{(int)var8[0], (int)var8[1]}, new int[]{(int)var9[0], (int)var9[1]}, new int[]{(int)var10[0], (int)var10[1]}, of);
        } else {
        if (!mine.thing()) {
        mine.of();
        }

        mine.This(var5, var16, darkness, I, (int)(of.left + of.width() / 2.0F), (int)(of.top + of.height() / 2.0F), (int[])null, (int[])null, (int[])null, of);
        }
        }
        }

        var5.save();
        if (null != var4 && !var4.isRecycled()) {
        Bitmap var18 = This(var4);
        if (null != var18) {
        var4.recycle();
        return var18;
        }
        }

        return var4;
        }
        } else {
        return null;
        }
        }

private static Bitmap This(Bitmap var0) {
        if (null == Though) {
        Though = new Paint();
        Though.setAntiAlias(true);
        }

        int var1 = var0.getWidth() / 2;
        int var2 = var0.getHeight() / 2;
        Bitmap var3 = Bitmap.createBitmap(var1, var2, Config.ARGB_8888);
        Canvas var4 = new Canvas(var3);
        Matrix var5 = new Matrix();
        var5.postScale(0.5F, 0.5F);
        var4.drawBitmap(var0, var5, Though);
        var4.save();
        return var3;
        }

private static int This(float[] var0, float[] var1) {
        int var2 = (int)Math.abs(var0[0] - var1[0]);
        int var3 = (int)Math.abs(var0[1] - var1[1]);
        double var4 = Math.sqrt((double)(var2 * var2 + var3 * var3));
        int var6 = Math.round((float)(Math.asin((double)var3 / var4) / 3.141592653589793D * 180.0D));
        return var0[1] < var1[1] ? -var6 : var6;
        }

private static void thing() {
        This = new Paint(1);
        int var0 = Color.rgb(98, 212, 68);
        This.setColor(var0);
        This.setStyle(Style.STROKE);
        This.setStrokeWidth(5.0F);
        This.setAlpha(180);
        This.setTextSize(40.0F);
        }

public static void This(Matrix var0, boolean var1, int var2, int var3, int var4) {
        var0.setScale(var1 ? -1.0F : 1.0F, 1.0F);
        var0.postRotate((float)var2);
        var0.postScale((float)var3 / 2000.0F, (float)var4 / 2000.0F);
        var0.postTranslate((float)var3 / 2.0F, (float)var4 / 2.0F);
        }
        }
