package com.rd.veuisdk.tryyy;

import android.graphics.Rect;
import android.graphics.RectF;

import com.rd.vecore.models.AnimationObject;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MediaType;
import com.rd.vecore.models.PermutationMode;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.VisualFilterConfig;
import com.rd.vecore.models.AnimationObject.AnimationInterpolation;
import com.rd.vecore.utils.MiscUtils;

import java.util.ArrayList;
import java.util.List;

class thisss {
    private static RectF This;

    public static void This(Scene var0, float var1) {
        var0.setPermutationMode(PermutationMode.COMBINATION_MODE);
        This = charr.This(var1);
        List var2 = var0.getAllMedia();
        float var3 = 0.0F;

        for (int var4 = 0; var4 < var2.size(); ++var4) {
            MediaObject var5 = (MediaObject) var2.get(var4);
            float var6 = 5.0F;
            if (var5.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                var6 = Math.min(var6, var5.getIntrinsicDuration());
            } else {
                var5.setIntrinsicDuration(var6);
            }

            if (var4 == 0) {
                var5.setTimelineRange(var3, var3 + var6);
                var6 = var5.getTimelineTo() - var5.getTimelineFrom();
                var5.setAnimationList(This(var5, var6));
            } else if (var4 % 3 == 1) {
                var3 -= 2.0F;
                var5.setTimelineRange(var3, var3 + var6);
                var6 = var5.getTimelineTo() - var5.getTimelineFrom();
                var5.setAnimationList(of(var5, var6));
            } else if (var4 % 3 == 2) {
                var5.setTimelineRange(var3, var3 + var6);
                var6 = var5.getTimelineTo() - var5.getTimelineFrom();
                var5.setAnimationList(thing(var5, var6));
            } else {
                var5.setTimelineRange(var3, var3 + var6);
                var6 = var5.getTimelineTo() - var5.getTimelineFrom();
                var5.setAnimationList(This(var5, var6));
            }

            var3 += var6;
        }

    }

    private static List<AnimationObject> This(MediaObject var0, float var1) {
        ArrayList var2 = new ArrayList();
        RectF var3 = new RectF(0.0F, 0.0F, 1.0F, 1.0F);
        AnimationObject var4 = new AnimationObject(0.0F);
        RectF var5 = new RectF(var3);
        var5 = charr.This(new RectF(var5), 2.5F);
        var4.setRectPosition(var5);
        Rect var6 = new Rect();
        MiscUtils.fixClipRect(This, var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(var6);
        var2.add(var4);
        var4 = new AnimationObject(var1);
        var5 = charr.This(new RectF(var5), 0.7F);
        var4.addVisualFilterConfig(new VisualFilterConfig(4));
        var4.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
        var4.setRectPosition(var5);
        var6 = new Rect();
        MiscUtils.fixClipRect(This, var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(var6);
        var2.add(var4);
        return var2;
    }

    private static List<AnimationObject> thing(MediaObject var0, float var1) {
        ArrayList var2 = new ArrayList();
        RectF var3 = new RectF(0.0F, 0.0F, 1.0F, 1.0F);
        AnimationObject var4 = new AnimationObject(0.0F);
        var4.setRectPosition(var3);
        Rect var5 = new Rect();
        MiscUtils.fixClipRect(This, var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var2.add(var4);
        var4 = new AnimationObject(var1);
        var3 = charr.This(new RectF(var3), 1.3F);
        var3.offset(0.15F, -0.1F);
        var4.addVisualFilterConfig(new VisualFilterConfig(4));
        var4.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
        var4.setRectPosition(var3);
        var5 = new Rect();
        MiscUtils.fixClipRect(This, var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var2.add(var4);
        return var2;
    }

    private static List<AnimationObject> of(MediaObject var0, float var1) {
        ArrayList var2 = new ArrayList();
        AnimationObject var3 = new AnimationObject(0.0F);
        RectF var4 = new RectF(-0.05F, -0.05F, 1.05F, 1.05F);
        var4.offset(0.0F, -1.0F);
        var3.setRectPosition(new RectF(var4));
        Rect var5 = new Rect();
        MiscUtils.fixClipRect(This, var0.getWidth(), var0.getHeight(), var5);
        var3.setClipRect(var5);
        var2.add(var3);
        var3 = new AnimationObject(var1 * 0.105F);
        var4 = new RectF(var4);
        var4.offset(0.0F, 1.0F);
        var3.addVisualFilterConfig(new VisualFilterConfig(4));
        var3.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
        var3.setRectPosition(var4);
        var5 = new Rect();
        MiscUtils.fixClipRect(This, var0.getWidth(), var0.getHeight(), var5);
        var3.setClipRect(var5);
        var2.add(var3);
        var3 = new AnimationObject(var1);
        var4 = new RectF(-0.1F, -0.1F, 1.1F, 1.1F);
        var4 = charr.This(new RectF(var4), 1.5F);
        var3.addVisualFilterConfig(new VisualFilterConfig(4));
        var3.setRectPosition(var4);
        var5 = new Rect();
        MiscUtils.fixClipRect(This, var0.getWidth(), var0.getHeight(), var5);
        var3.setClipRect(var5);
        var2.add(var3);
        return var2;
    }
}
