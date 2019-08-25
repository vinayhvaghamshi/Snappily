package com.rd.veuisdk.tryyy;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;

import com.rd.vecore.models.AnimationGroup;
import com.rd.vecore.models.AnimationObject;
import com.rd.vecore.models.AspectRatioFitMode;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MediaType;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.AnimationObject.AnimationInterpolation;
import com.rd.vecore.utils.MiscUtils;

import java.util.ArrayList;
import java.util.Iterator;

class bytee {
    private static RectF thing;
    static String This = "Lapse";

    public static void This(Scene var0, float var1) {
        thing = charr.This(var1);
        float var2 = 0.0F;

        float var5;
        for (Iterator var3 = var0.getAllMedia().iterator(); var3.hasNext(); var2 = var5) {
            MediaObject var4 = (MediaObject) var3.next();
            float var6 = 3.0F;
            if (var4.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                var6 = Math.min(var6, var4.getIntrinsicDuration());
            } else {
                var4.setIntrinsicDuration(var6);
            }

            var5 = var2 + var6;
            var4.setTimelineRange(var2, var5);
            if (var4.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                if (var4.getWidth() < var4.getHeight()) {
                    charr.This(var4, var1);
                } else {
                    var4.setAspectRatioFitMode(AspectRatioFitMode.KEEP_ASPECTRATIO_EXPANDING);
                }
            } else {
                var4.addAnimationGroup(This(var4, 0.0F, var6));
                var4.setAspectRatioFitMode(AspectRatioFitMode.KEEP_ASPECTRATIO_EXPANDING);
            }
        }

    }

    private static RectF This(RectF var0) {
        return charr.This(thing, var0);
    }

    private static AnimationGroup This(MediaObject var0, float var1, float var2) {
        ArrayList var3 = new ArrayList();
        AnimationObject var4 = new AnimationObject(var1);
        RectF var5 = new RectF(-0.5F, -1.0F, 1.5F, 1.0F);
        var4.setRectPosition(var5);
        Rect var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(var6);
        var3.add(var4);
        var4 = new AnimationObject(var2 - 0.6F);
        var5 = new RectF(-0.5F, -0.5F, 1.5F, 1.5F);
        var4.setRectPosition(var5);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(var6);
        var4.setAnimationInterpolation(AnimationInterpolation.ACCELERATE_DECELERATE);
        var3.add(var4);
        var4 = new AnimationObject(var2);
        Matrix var7 = new Matrix();
        var7.postScale(3.0F, 3.0F, 0.5F, 0.5F);
        RectF var8 = new RectF();
        var7.mapRect(var8, new RectF(-0.5F, -0.5F, 1.5F, 1.5F));
        var4.setRectPosition(var8);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var8), var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(var6);
        var4.setRotate(15);
        var4.setAlpha(0.3F);
        var4.setAnimationInterpolation(AnimationInterpolation.ACCELERATE);
        var3.add(var4);
        return new AnimationGroup(var3);
    }
}
