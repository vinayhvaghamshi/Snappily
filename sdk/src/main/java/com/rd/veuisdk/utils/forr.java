package com.rd.veuisdk.utils;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;

import com.rd.vecore.models.AnimationObject;
import com.rd.vecore.models.AnimationObject.AnimationInterpolation;

import java.util.ArrayList;
import java.util.List;

public class forr {
    String This = "AnimHanlder";

    public forr() {
    }

    public List<AnimationObject> This(int var1, RectF var2, float var3) {
        Object var4 = new ArrayList();
        AnimationObject var5;
        RectF var6;
        RectF var7;
        if (var1 == 1) {
            var5 = new AnimationObject(0.0F);
            var6 = new RectF(var2);
            var6.offset(0.0F, var6.height());
            var5.setAlpha(1.0F);
            var5.setRectPosition(var6);
            ((List) var4).add(var5);
            var5 = new AnimationObject(var3 / 2.0F);
            var5.setRectPosition(var2);
            var5.setAnimationInterpolation(AnimationInterpolation.ACCELERATE);
            var5.setAlpha(0.5F);
            ((List) var4).add(var5);
            var5 = new AnimationObject(var3);
            var7 = new RectF(var6);
            var5.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
            var7.offset(0.5F, 0.2F);
            var5.setRectPosition(var7);
            var5.setAlpha(0.9F);
            ((List) var4).add(var5);
        } else if (var1 == 2) {
            var5 = new AnimationObject(0.0F);
            var6 = this.This(var2, 0.01F);
            var5.setAlpha(0.2F);
            var5.setRectPosition(var6);
            ((List) var4).add(var5);
            var5 = new AnimationObject(var3 / 2.0F);
            var5.setRectPosition(new RectF(var2));
            var5.setAlpha(0.9F);
            ((List) var4).add(var5);
            var5 = new AnimationObject(var3);
            var5.setRectPosition(new RectF(var6));
            var5.setAlpha(0.3F);
            ((List) var4).add(var5);
        } else if (var1 == 3) {
            var5 = new AnimationObject(0.0F);
            var6 = new RectF(var2);
            var5.setAlpha(0.25F);
            var6.offset(-var6.width(), 0.0F);
            var7 = this.This(var6, 0.01F);
            var5.setRectPosition(var7);
            ((List) var4).add(var5);
            var5 = new AnimationObject(var3 / 2.0F);
            var5.setAlpha(0.5F);
            var5.setRectPosition(new RectF(var2));
            ((List) var4).add(var5);
            var5 = new AnimationObject(var3);
            RectF var8 = new RectF(var2);
            var8.offset(var8.width(), 0.0F);
            var5.setRectPosition(this.This(var8, 0.1F));
            ((List) var4).add(var5);
        } else if (var1 == 4) {
            var5 = new AnimationObject(0.0F);
            var5.setRotate(0);
            var5.setRectPosition(new RectF(var2));
            ((List) var4).add(var5);
            var5 = new AnimationObject(var3 / 2.0F);
            var5.setRotate(180);
            ((List) var4).add(var5);
            var5 = new AnimationObject(var3);
            var5.setRotate(0);
            ((List) var4).add(var5);
        } else if (var1 == 5) {
            var5 = new AnimationObject(0.0F);
            var5.setRotate(0);
            var6 = this.This(var2, 0.1F);
            var5.setRectPosition(var6);
            ((List) var4).add(var5);
            var5 = new AnimationObject(var3 / 2.0F);
            var5.setAnimationInterpolation(AnimationInterpolation.ACCELERATE);
            var5.setRotate(1080);
            ((List) var4).add(var5);
            var5 = new AnimationObject(var3);
            var5.setRectPosition(new RectF(var6));
            var5.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
            var5.setRotate(0);
            ((List) var4).add(var5);
        } else if (var1 == 6) {
            var5 = new AnimationObject(0.0F);
            var5.setAlpha(0.0F);
            ((List) var4).add(var5);
            var5 = new AnimationObject(var3 / 2.0F);
            var5.setAlpha(1.0F);
            ((List) var4).add(var5);
            var5 = new AnimationObject(var3);
            var5.setAlpha(0.0F);
            ((List) var4).add(var5);
        } else if (var1 == 7) {
            var5 = new AnimationObject();
            var5.setAtTime(0.0F);
            var5.setRotate(45);
            var6 = new RectF(var2);
            var6.offset(var6.width(), 0.0F);
            var5.setRectPosition(new RectF(var6));
            ((List) var4).add(var5);
            var5 = new AnimationObject(var3 / 2.0F);
            var5.setRotate(45);
            ((List) var4).add(var5);
            var5 = new AnimationObject(var3);
            var5.setRectPosition(new RectF(var6));
            var5.setRotate(45);
            ((List) var4).add(var5);
        } else if (var1 == 8) {
            var5 = new AnimationObject(0.0F);
            var6 = new RectF(var2);
            var6.offset(var6.width(), 0.0F);
            var5.setRectPosition(var6);
            ((List) var4).add(var5);
            var5 = new AnimationObject(var3 / 2.0F);
            var5.setAnimationInterpolation(AnimationInterpolation.ACCELERATE);
            var5.setRectPosition(var2);
            ((List) var4).add(var5);
            var5 = new AnimationObject(var3);
            var5.setRectPosition(new RectF(var6));
            var5.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
            ((List) var4).add(var5);
        } else if (var1 == 100) {
            var4 = (new defaultt()).This();
        } else {
            int var9;
            int var10;
            AnimationObject var11;
            PointF var12;
            int var13;
            float var14;
            int var15;
            float var16;
            float var19;
            if (var1 == 101) {
                var19 = 0.06666667F;
                var15 = (int) (var3 / var19);
                var14 = 0.5F / (float) var15;
                var16 = 1.0F / (float) (var15 / 2);
                var9 = 1800 / var15;

                for (var10 = 0; var10 < var15; ++var10) {
                    var11 = new AnimationObject((float) var10 * var19);
                    var12 = new PointF(var14 * (float) var10, 0.0F);
                    var13 = var15 / 2;
                    if (var10 > var13) {
                        var11.setAlpha(1.5F - (float) (var10 - var13) * var16);
                    } else {
                        var11.setAlpha(var16 * (float) var10);
                    }

                    var11.setRotate(var9 * var10);
                    var11.setShowPointFs(var12, new PointF(1.0F, 0.0F), new PointF(var14 * (float) var10, 0.5F), new PointF(0.8F, 1.0F - var14 * (float) var10));
                    ((List) var4).add(var11);
                }
            } else if (var1 == 102) {
                var19 = 0.06666667F;
                var15 = (int) (var3 / var19);
                var14 = 0.5F / (float) var15;
                var16 = 1.0F / (float) (var15 / 2);
                var9 = 1800 / var15;

                for (var10 = 0; var10 < var15; ++var10) {
                    var11 = new AnimationObject((float) var10 * var19);
                    var12 = new PointF(var14 * (float) var10, 0.5F);
                    var13 = var15 / 2;
                    if (var10 > var13) {
                        var11.setAlpha(1.5F - (float) (var10 - var13) * var16);
                    } else {
                        var11.setAlpha(var16 * (float) var10);
                    }

                    var11.setRotate(var9 * var10);
                    var11.setShowPointFs(var12, new PointF(1.0F, 0.6F), new PointF(var14 * (float) var10, 0.98F), new PointF(0.9F, 0.85F));
                    ((List) var4).add(var11);
                }
            } else {
                byte var20 = 2;

                for (var15 = 0; var15 < var20; ++var15) {
                    AnimationObject var17 = new AnimationObject((float) var15 * var3 / (float) (var20 + 1));
                    var17.setAlpha(0.1F + 0.3F * (float) var15);
                    var17.setRotate(30 + 350 * var15 / (var20 + 1));
                    var16 = (float) Math.random();
                    float var18 = (float) Math.random();
                    var17.setRectPosition(new RectF(var16, var18, var16 + 0.2F, var18 + 0.2F));
                    ((List) var4).add(var17);
                }
            }
        }

        return (List) var4;
    }

    private RectF This(RectF var1, float var2) {
        if (var2 >= 0.0F) {
            Matrix var3 = new Matrix();
            var3.postScale(var2, var2, var1.centerX(), var1.centerY());
            RectF var4 = new RectF();
            var3.mapRect(var4, var1);
            var3 = null;
            return var4;
        } else {
            return new RectF(var1);
        }
    }
}
