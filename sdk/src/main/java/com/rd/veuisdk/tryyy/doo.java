package com.rd.veuisdk.tryyy;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;

import com.rd.vecore.models.AnimationObject;
import com.rd.vecore.models.AspectRatioFitMode;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MediaType;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.AnimationObject.AnimationInterpolation;
import com.rd.vecore.utils.MiscUtils;

import java.util.ArrayList;
import java.util.List;

class doo {
    private static RectF This;

    private static RectF This(RectF var0) {
        return charr.This(This, var0);
    }

    public static void This(Scene var0, float var1) {
        This = charr.This(var1);
        List var2 = var0.getAllMedia();
        float[] var3 = new float[]{2.4F, 2.5F, 3.25F, 3.1F, 2.8F, 2.4F};
        int var4 = var2.size();
        float var5 = 0.0F;

        for (int var6 = 0; var6 < var4; ++var6) {
            MediaObject var7 = (MediaObject) var2.get(var6);
            float var8 = var3[var6 % var3.length];
            if (var7.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                var8 = Math.min(var8, var7.getIntrinsicDuration());
                var8 = charr.This(var5, var8 + var5);
            } else {
                var7.setIntrinsicDuration(var8);
            }

            float var9 = var5 + var8;
            var7.setTimelineRange(var5, var9);
            if (var6 == var4 - 1) {
                charr.This(var7, This, var8);
            } else if (var7.getMediaType() == MediaType.MEDIA_VIDEO_TYPE && var7.getWidth() < var7.getHeight() && var1 != 0.56666666F) {
                charr.This(var7, var1);
            } else {
                if (var6 == 0) {
                    var7.setAnimationList(mine(var7, 0.0F, var8));
                } else {
                    int var10 = var6 % 6;
                    if (var10 == 1) {
                        var7.setAnimationList(This(var7, 0.0F, var8));
                    } else if (var10 == 2) {
                        var7.setAnimationList(thing(var7, 0.0F, var8));
                    } else if (var10 == 3) {
                        var7.setAnimationList(of(var7, 0.0F, var8));
                    } else if (var10 == 4) {
                        var7.setAnimationList(darkness(var7, 0.0F, var8));
                    } else if (var10 == 5) {
                        var7.setAnimationList(I(var7, 0.0F, var8));
                    } else if (var10 == 6) {
                        var7.setAnimationList(acknowledge(var7, 0.0F, var8));
                    }
                }

                var7.setAspectRatioFitMode(AspectRatioFitMode.KEEP_ASPECTRATIO_EXPANDING);
            }

            var5 = var9;
        }

    }

    private static List<AnimationObject> This(MediaObject var0, float var1, float var2) {
        ArrayList var3 = new ArrayList();
        AnimationObject var4 = new AnimationObject(var1);
        var4.setRectPosition(new RectF(1.0F, -1.0F, 2.0F, 1.0F));
        Rect var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        var4 = new AnimationObject(var1 + 0.15F);
        var4.setRectPosition(new RectF(-0.5F, -1.0F, 1.5F, 1.0F));
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var4.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
        var3.add(var4);
        var4 = new AnimationObject(var2);
        var4.setRectPosition(new RectF(-0.5F, 0.0F, 1.5F, 2.0F));
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        float var6 = 0.5F;
        AnimationObject var7 = (AnimationObject) var3.get(1);
        AnimationObject var8 = (AnimationObject) var3.get(2);
        float var9 = var7.getAtTime();
        float var10 = var8.getAtTime();
        float var11 = var10 - var9;
        float var12 = var10 - var6;
        RectF var13 = var7.getRectPosition();
        RectF var14 = var8.getRectPosition();
        float var15 = (var14.left - var13.left) * var12 / var11 + var13.left;
        float var16 = (var14.top - var13.top) * var12 / var11 + var13.top;
        float var17 = (var14.right - var13.right) * var12 / var11 + var13.right;
        float var18 = (var14.bottom - var13.bottom) * var12 / var11 + var13.bottom;
        RectF var19 = new RectF(var15, var16, var17, var18);
        var8.setAtTime(var12);
        var8.setRectPosition(var19);
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var8.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var8.setClipRect(var5);
        var4 = new AnimationObject(var10);
        var4.setAlpha(0.0F);
        var4.setRectPosition(var14);
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        return var3;
    }

    private static List<AnimationObject> thing(MediaObject var0, float var1, float var2) {
        ArrayList var3 = new ArrayList();
        AnimationObject var4 = new AnimationObject(var1);
        var4.setRectPosition(new RectF(0.0F, 0.0F, 1.0F, 1.0F));
        Rect var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var4.setAlpha(0.0F);
        var3.add(var4);
        var4 = new AnimationObject(var2);
        Matrix var6 = new Matrix();
        var6.postScale(1.1F, 1.1F, 0.5F, 0.5F);
        RectF var7 = new RectF();
        var6.mapRect(var7, new RectF(0.0F, 0.0F, 1.0F, 1.0F));
        var4.setRectPosition(var7);
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        AnimationObject var8 = (AnimationObject) var3.get(0);
        AnimationObject var9 = (AnimationObject) var3.get(1);
        float var10 = var8.getAtTime();
        float var11 = var9.getAtTime();
        float var12 = var11 - var10;
        float var13 = 0.5F;
        RectF var15 = var8.getRectPosition();
        RectF var16 = var9.getRectPosition();
        float var17 = (var16.left - var15.left) * var13 / var12 + var15.left;
        float var18 = (var16.top - var15.top) * var13 / var12 + var15.top;
        float var19 = (var16.right - var15.right) * var13 / var12 + var15.right;
        float var20 = (var16.bottom - var15.bottom) * var13 / var12 + var15.bottom;
        RectF var21 = new RectF(var17, var18, var19, var20);
        var9.setAtTime(var13);
        var9.setRectPosition(var21);
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var9.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var9.setClipRect(var5);
        var9.setAlpha(1.0F);
        var4 = new AnimationObject(var11);
        var4.setRectPosition(var16);
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var16), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        return var3;
    }

    private static List<AnimationObject> of(MediaObject var0, float var1, float var2) {
        float var3 = 0.25F;
        ArrayList var4 = new ArrayList();
        AnimationObject var5 = new AnimationObject(var1);
        var5.setAlpha(0.0F);
        Matrix var6 = new Matrix();
        var6.postScale(3.0F, 3.0F, 0.5F, 0.5F);
        RectF var7 = new RectF();
        var6.mapRect(var7, new RectF(0.0F, 0.0F, 1.0F, 1.0F));
        var5.setRectPosition(var7);
        Rect var8 = new Rect();
        MiscUtils.fixClipRect(This(var5.getRectPosition()), var0.getWidth(), var0.getHeight(), var8);
        var5.setClipRect(var8);
        var4.add(var5);
        var5 = new AnimationObject(var3);
        var5.setRectPosition(new RectF(0.0F, 0.0F, 1.0F, 1.0F));
        var5.setAlpha(1.0F);
        var5.setAnimationInterpolation(AnimationInterpolation.ACCELERATE);
        var8 = new Rect();
        MiscUtils.fixClipRect(This(var5.getRectPosition()), var0.getWidth(), var0.getHeight(), var8);
        var5.setClipRect(var8);
        var4.add(var5);
        var5 = new AnimationObject(var2 - 0.34F);
        var6.reset();
        var6.postScale(1.1F, 1.1F, 0.5F, 0.5F);
        RectF var9 = new RectF();
        var6.mapRect(var9, new RectF(0.0F, 0.0F, 1.0F, 1.0F));
        var5.setRectPosition(var9);
        var8 = new Rect();
        MiscUtils.fixClipRect(This(var5.getRectPosition()), var0.getWidth(), var0.getHeight(), var8);
        var5.setClipRect(var8);
        var4.add(var5);
        var5 = new AnimationObject(var2);
        var6.reset();
        var6.postScale(3.0F, 3.0F, 0.5F, 0.5F);
        RectF var10 = new RectF();
        var6.mapRect(var10, new RectF(0.0F, 0.0F, 1.0F, 1.0F));
        var5.setRectPosition(var10);
        var8 = new Rect();
        MiscUtils.fixClipRect(This(var5.getRectPosition()), var0.getWidth(), var0.getHeight(), var8);
        var5.setClipRect(var8);
        var5.setAlpha(0.0F);
        var5.setAnimationInterpolation(AnimationInterpolation.ACCELERATE);
        var4.add(var5);
        return var4;
    }

    private static List<AnimationObject> darkness(MediaObject var0, float var1, float var2) {
        float var3 = 0.15F;
        ArrayList var4 = new ArrayList();
        AnimationObject var5 = new AnimationObject(var1);
        var5.setAlpha(0.3F);
        Matrix var6 = new Matrix();
        var6.postScale(1.5F, 1.5F, 0.5F, 0.5F);
        RectF var7 = new RectF();
        var6.mapRect(var7, new RectF(0.0F, 0.0F, 1.0F, 1.0F));
        var5.setRectPosition(var7);
        Rect var8 = new Rect();
        MiscUtils.fixClipRect(This(var5.getRectPosition()), var0.getWidth(), var0.getHeight(), var8);
        var5.setClipRect(var8);
        var4.add(var5);
        var5 = new AnimationObject(var1 + var3);
        var5.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
        var5.setAlpha(1.0F);
        var6.reset();
        var6.postScale(1.1F, 1.1F, 0.5F, 0.5F);
        RectF var9 = new RectF();
        var6.mapRect(var9, new RectF(0.0F, 0.0F, 1.0F, 1.0F));
        var5.setRectPosition(var9);
        var8 = new Rect();
        MiscUtils.fixClipRect(This(var5.getRectPosition()), var0.getWidth(), var0.getHeight(), var8);
        var5.setClipRect(var8);
        var4.add(var5);
        var5 = new AnimationObject(var2 - 0.34F);
        var5.setRectPosition(new RectF(0.0F, 0.0F, 1.0F, 1.0F));
        var8 = new Rect();
        MiscUtils.fixClipRect(This(var5.getRectPosition()), var0.getWidth(), var0.getHeight(), var8);
        var5.setClipRect(var8);
        var4.add(var5);
        var5 = new AnimationObject(var2);
        var6.reset();
        var6.postScale(3.0F, 3.0F, 0.5F, 0.5F);
        RectF var10 = new RectF();
        var6.mapRect(var10, new RectF(0.0F, 0.0F, 1.0F, 1.0F));
        var5.setRectPosition(var10);
        var5.setRotate(15);
        var5.setAlpha(0.3F);
        var8 = new Rect();
        MiscUtils.fixClipRect(This(var5.getRectPosition()), var0.getWidth(), var0.getHeight(), var8);
        var5.setClipRect(var8);
        var5.setAnimationInterpolation(AnimationInterpolation.ACCELERATE);
        var4.add(var5);
        return var4;
    }

    private static List<AnimationObject> I(MediaObject var0, float var1, float var2) {
        ArrayList var3 = new ArrayList();
        AnimationObject var4 = new AnimationObject(var1);
        Matrix var5 = new Matrix();
        var5.postScale(1.1F, 1.1F, 0.5F, 0.5F);
        RectF var6 = new RectF();
        var5.mapRect(var6, new RectF(0.0F, 0.0F, 1.0F, 1.0F));
        var4.setRectPosition(var6);
        var4.setAlpha(0.3F);
        var4.setRotate(352);
        Rect var7 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var7);
        var4.setClipRect(var7);
        var3.add(var4);
        var4 = new AnimationObject(var1 + 0.15F);
        var4.setAlpha(1.0F);
        var4.setRotate(360);
        var4.setRectPosition(new RectF(0.0F, 0.0F, 1.0F, 1.0F));
        var7 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var7);
        var4.setClipRect(var7);
        var4.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
        var3.add(var4);
        var4 = new AnimationObject(var2);
        var5.reset();
        var5.postScale(1.1F, 1.1F, 0.5F, 0.5F);
        var4.setRotate(360);
        RectF var8 = new RectF();
        var5.mapRect(var8, new RectF(0.0F, 0.0F, 1.0F, 1.0F));
        var4.setRectPosition(var8);
        var7 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var7);
        var4.setClipRect(var7);
        var3.add(var4);
        return var3;
    }

    private static List<AnimationObject> acknowledge(MediaObject var0, float var1, float var2) {
        ArrayList var3 = new ArrayList();
        AnimationObject var4 = new AnimationObject(var1);
        var4.setRectPosition(new RectF(-0.5F, -1.0F, 1.5F, 1.0F));
        var4.setAlpha(0.0F);
        Rect var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        var4 = new AnimationObject(var2);
        var4.setRectPosition(new RectF(-0.5F, 0.0F, 1.5F, 2.0F));
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        float var6 = 0.5F;
        AnimationObject var7 = (AnimationObject) var3.get(0);
        AnimationObject var8 = (AnimationObject) var3.get(1);
        float var9 = var7.getAtTime();
        float var10 = var8.getAtTime();
        float var11 = var10 - var9;
        RectF var13 = var7.getRectPosition();
        RectF var14 = var8.getRectPosition();
        float var15 = (var14.left - var13.left) * var6 / var11 + var13.left;
        float var16 = (var14.top - var13.top) * var6 / var11 + var13.top;
        float var17 = (var14.right - var13.right) * var6 / var11 + var13.right;
        float var18 = (var14.bottom - var13.bottom) * var6 / var11 + var13.bottom;
        RectF var19 = new RectF(var15, var16, var17, var18);
        var8.setAtTime(var6);
        var8.setRectPosition(var19);
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var8.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var8.setClipRect(var5);
        var8.setAlpha(1.0F);
        var4 = new AnimationObject(var10 - 0.3F);
        var4.setRectPosition(var14);
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        var4 = new AnimationObject(var10 - 0.15F);
        var4.setRectPosition(new RectF(-1.0F, 0.0F, 1.0F, 2.0F));
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var4.setAnimationInterpolation(AnimationInterpolation.ACCELERATE);
        var3.add(var4);
        var4 = new AnimationObject(var10);
        var4.setRectPosition(new RectF(-2.0F, 0.0F, 0.0F, 2.0F));
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var4.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
        var3.add(var4);
        return var3;
    }

    private static List<AnimationObject> mine(MediaObject var0, float var1, float var2) {
        ArrayList var3 = new ArrayList();
        AnimationObject var4 = new AnimationObject(var1);
        var4.setRectPosition(new RectF(-0.5F, -1.0F, 1.5F, 1.0F));
        Rect var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        var4 = new AnimationObject(var2);
        var4.setRectPosition(new RectF(-0.5F, 0.0F, 1.5F, 2.0F));
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        float var6 = 0.5F;
        AnimationObject var7 = (AnimationObject) var3.get(0);
        AnimationObject var8 = (AnimationObject) var3.get(1);
        float var9 = var7.getAtTime();
        float var10 = var8.getAtTime();
        float var11 = var10 - var9;
        float var12 = var10 - var6;
        RectF var13 = var7.getRectPosition();
        RectF var14 = var8.getRectPosition();
        float var15 = (var14.left - var13.left) * var12 / var11 + var13.left;
        float var16 = (var14.top - var13.top) * var12 / var11 + var13.top;
        float var17 = (var14.right - var13.right) * var12 / var11 + var13.right;
        float var18 = (var14.bottom - var13.bottom) * var12 / var11 + var13.bottom;
        RectF var19 = new RectF(var15, var16, var17, var18);
        var8.setAtTime(var12);
        var8.setRectPosition(var19);
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var8.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var8.setClipRect(var5);
        var4 = new AnimationObject(var10);
        var4.setAlpha(0.0F);
        var4.setRectPosition(var14);
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        return var3;
    }
}
