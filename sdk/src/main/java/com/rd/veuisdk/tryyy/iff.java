package com.rd.veuisdk.tryyy;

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
import java.util.List;

class iff {
    private static RectF This;

    static RectF This(RectF var0) {
        return charr.This(This, var0);
    }

    public static void This(Scene var0, float var1) {
        List var2 = var0.getAllMedia();
        This = charr.This(var1);
        float var3 = 0.0F;
        int var4 = var2.size();

        for (int var5 = 0; var5 < var4; ++var5) {
            MediaObject var6 = (MediaObject) var2.get(var5);
            float var8 = 3.0F;
            if (var6.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                var8 = Math.min(var8, var6.getIntrinsicDuration());
            } else {
                var6.setIntrinsicDuration(var8);
            }

            float var7 = var3 + var8;
            var6.setTimelineRange(var3, var7);
            if (var6.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                if (var6.getWidth() < var6.getHeight()) {
                    charr.This(var6, var1);
                } else {
                    var6.setAspectRatioFitMode(AspectRatioFitMode.KEEP_ASPECTRATIO_EXPANDING);
                }
            } else {
                var6.addAnimationGroup(This(var6, var5, 0.0F, var6.getLineDuration(), var1));
            }

            var3 = var7;
        }

    }

    private static AnimationGroup This(MediaObject var0, int var1, float var2, float var3, float var4) {
        float var5 = (float) var0.getWidth() / (float) var0.getHeight();
        float var7 = 0.1F;
        if (var5 >= 2.2222223F) {
            var7 = 0.0F;
        }

        float var8 = 1.0F - 2.0F * var7;
        RectF var6;
        float var9;
        float var10;
        if (var4 == 1.7777778F) {
            var9 = var8 * var5;
            var10 = (1.0F - var9) / 2.0F;
            var6 = new RectF(var10, var7, 1.0F - var10, 1.0F - var7);
        } else if (var4 == 1.0F) {
            var9 = var8 * var5;
            var10 = (1.0F - var9) / 2.0F;
            var6 = new RectF(var10, var7, 1.0F - var10, 1.0F - var7);
        } else {
            if (var5 >= 2.2222223F) {
                var7 = 0.0F;
            } else {
                var7 = 0.05F;
            }

            var8 = 1.0F - 2.0F * var7;
            var9 = var8 * var5;
            var10 = (1.0F - var9) / 2.0F;
            var6 = new RectF(var7, var10, 1.0F - var7, 1.0F - var10);
        }

        var9 = var8 / Math.max(var6.width(), var6.height());
        RectF var17 = charr.This(var6, var9);
        boolean var11 = var1 % 4 < 2;
        ArrayList var12 = new ArrayList();
        AnimationObject var13 = new AnimationObject(var2);
        RectF var14 = new RectF(var17);
        var13.setRectPosition(var14);
        Rect var15 = new Rect();
        MiscUtils.fixClipRect(This(var13.getRectPosition()), var0.getWidth(), var0.getHeight(), var15);
        var13.setClipRect(charr.This(var15, var11 ? 1.0F : 0.6F));
        var12.add(var13);
        var13 = new AnimationObject(var3 - 0.35F);
        RectF var16 = new RectF(var17);
        var13.setRectPosition(var16);
        var15 = new Rect();
        MiscUtils.fixClipRect(This(var13.getRectPosition()), var0.getWidth(), var0.getHeight(), var15);
        var13.setClipRect(charr.This(var15, var11 ? 0.75F : 0.95F));
        var12.add(var13);
        var13 = new AnimationObject(var3);
        var13.setRectPosition(new RectF(var17));
        var15 = new Rect();
        MiscUtils.fixClipRect(This(var13.getRectPosition()), var0.getWidth(), var0.getHeight(), var15);
        var13.setClipRect(charr.This(var15, var11 ? 0.65F : 1.0F));
        var13.setAnimationInterpolation(AnimationInterpolation.ACCELERATE);
        var12.add(var13);
        return new AnimationGroup(var12);
    }
}
