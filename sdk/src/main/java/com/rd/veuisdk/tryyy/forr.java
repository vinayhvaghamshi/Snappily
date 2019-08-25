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
import com.rd.vecore.utils.MiscUtils;

import java.util.ArrayList;
import java.util.List;

class forr {
    private static RectF This;

    static RectF This(RectF var0) {
        return charr.This(This, var0);
    }

    public static void This(Scene var0, float var1) {
        List var2 = var0.getAllMedia();
        This = charr.This(var1);
        float[] var3 = new float[]{2.5F, 1.5F, 2.1F, 1.6F, 0.92F, 0.93F, 1.6F};
        float var4 = 0.0F;

        for (int var5 = 0; var5 < var2.size(); ++var5) {
            MediaObject var6 = (MediaObject) var2.get(var5);
            float var7 = var3[var5 % var3.length];
            if (var6.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                var7 = Math.min(var7, var6.getIntrinsicDuration());
            } else {
                var6.setIntrinsicDuration(var7);
            }

            int var8 = var5 % 7;
            forr.doo var9 = null;
            if (var8 == 0) {
                var9 = This(var6, 0.0F, var7);
            } else if (var8 == 1) {
                var9 = This(var6, 0.0F, var7);
            } else if (var8 == 2) {
                var9 = This(var6, 0.0F, var7);
            } else if (var8 == 3) {
                var9 = This(var6, 0.0F, var7, false);
            } else if (var8 == 4) {
                var9 = This(var6, 0.0F, var7);
            } else if (var8 == 5) {
                var9 = This(var6, 0.0F, var7);
            } else if (var8 == 6) {
                var9 = This(var6, 0.0F, var7);
            }

            var6.setTimelineRange(var4, var4 + var7);
            var6.setIntrinsicDuration(var9.of);
            var6.addAnimationGroup(var9.This);
            var6.setAspectRatioFitMode(AspectRatioFitMode.KEEP_ASPECTRATIO_EXPANDING);
            var4 += var7;
        }

    }

    private static forr.doo This(MediaObject var0, float var1, float var2, boolean var3) {
        RectF var4 = new RectF(-0.5F, 0.0F, 1.5F, 2.0F);
        RectF var5 = new RectF(-0.5F, -1.0F, 1.5F, 1.0F);
        ArrayList var6 = new ArrayList();
        AnimationObject var7 = new AnimationObject(var1);
        if (var3) {
            var7.setRectPosition(var4);
        } else {
            var7.setRectPosition(var5);
        }

        Rect var8 = new Rect();
        MiscUtils.fixClipRect(This(var7.getRectPosition()), var0.getWidth(), var0.getHeight(), var8);
        var7.setClipRect(var8);
        var6.add(var7);
        var7 = new AnimationObject(var2);
        if (var3) {
            var7.setRectPosition(var5);
        } else {
            var7.setRectPosition(var4);
        }

        var8 = new Rect();
        MiscUtils.fixClipRect(This(var7.getRectPosition()), var0.getWidth(), var0.getHeight(), var8);
        var7.setClipRect(var8);
        var6.add(var7);
        return new forr.doo(new AnimationGroup(var6), var1, var2);
    }

    private static forr.doo This(MediaObject var0, float var1, float var2) {
        ArrayList var3 = new ArrayList();
        AnimationObject var4 = new AnimationObject(var1);
        var4.setRectPosition(new RectF(0.0F, 0.0F, 1.0F, 1.0F));
        Rect var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        var4 = new AnimationObject(var2);
        Matrix var6 = new Matrix();
        var6.postScale(1.09F, 1.09F, 0.5F, 0.5F);
        RectF var7 = new RectF();
        var6.mapRect(var7, new RectF(0.0F, 0.0F, 1.0F, 1.0F));
        var4.setRectPosition(var7);
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        return new forr.doo(new AnimationGroup(var3), var1, var2);
    }

    private static class doo {
        private AnimationGroup This;
        private float thing;
        private float of;

        public doo(AnimationGroup var1, float var2, float var3) {
            this.This = var1;
            this.thing = var2;
            this.of = var3;
        }
    }
}
