package com.rd.veuisdk.tryyy;

import android.graphics.Rect;
import android.graphics.RectF;
import com.rd.vecore.models.AnimationObject;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MediaType;
import com.rd.vecore.models.PermutationMode;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.AnimationObject.AnimationInterpolation;
import com.rd.vecore.utils.MiscUtils;
import java.util.ArrayList;
import java.util.List;

class elsee {
private static RectF This;

private static RectF This(RectF var0) {
        return charr.This(This, var0);
        }

public static void This(Scene var0, float var1) {
        var0.setPermutationMode(PermutationMode.COMBINATION_MODE);
        This = charr.This(var1);
        List var2 = var0.getAllMedia();
        float var3 = 0.0F;

        for(int var4 = 0; var4 < var2.size(); ++var4) {
        MediaObject var5 = (MediaObject)var2.get(var4);
        float var6 = 5.0F;
        if (var5.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
        var6 = Math.min(var6, var5.getIntrinsicDuration());
        } else {
        var5.setIntrinsicDuration(var6);
        }

        var5.setTimelineRange(var3, var3 + var6);
        if (var4 == 0) {
        var5.setAnimationList(This(var5, var6));
        } else if (var4 == var2.size() - 1 && var4 > 1) {
        var5.setTimelineRange(var3, var3 + var6);
        var5.setAnimationList(This(var5, var6, var1 == 1.0F));
        } else if (var4 % 2 == 1) {
        if (var1 == 1.0F) {
        var3 -= 2.0F;
        var5.setTimelineRange(var3, var3 + var6);
        var5.setAnimationList(thing(var5, var6));
        } else {
        var5.setTimelineRange(var3, var3 + var6);
        var5.setAnimationList(This(var5, var6));
        }
        } else {
        var5.setTimelineRange(var3, var3 + var6);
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
        Rect var6 = new Rect();
        MiscUtils.fixClipRect(This, var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(var6);
        var4.setRectPosition(var5);
        var2.add(var4);
        var4 = new AnimationObject(var1);
        var5 = charr.This(new RectF(var5), 0.7F);
        var6 = new Rect();
        MiscUtils.fixClipRect(This, var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(var6);
        var4.setRectPosition(var5);
        var4.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
        var2.add(var4);
        return var2;
        }

private static List<AnimationObject> thing(MediaObject var0, float var1) {
        ArrayList var2 = new ArrayList();
        AnimationObject var3 = new AnimationObject(0.0F);
        RectF var4 = new RectF(0.15F, 0.15F, 0.85F, 0.85F);
        var3.setRotate(45);
        RectF var5 = charr.This(var4, 0.5F);
        var3.setRectPosition(var5);
        Rect var6 = new Rect();
        MiscUtils.fixClipRect(This, var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(var6);
        var2.add(var3);
        var3 = new AnimationObject(var1 * 0.15F);
        var3.setRotate(45);
        var6 = new Rect();
        MiscUtils.fixClipRect(This, var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(var6);
        var3.setRectPosition(new RectF(var4));
        var2.add(var3);
        var3 = new AnimationObject(var1 * 0.195F);
        var3.setAnimationInterpolation(AnimationInterpolation.ACCELERATE);
        var4 = new RectF(-0.1F, -0.1F, 1.1F, 1.1F);
        var6 = new Rect();
        MiscUtils.fixClipRect(This, var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(var6);
        var3.setRectPosition(var4);
        var2.add(var3);
        var3 = new AnimationObject(var1);
        var4 = charr.This(new RectF(var4), 1.5F);
        var6 = new Rect();
        MiscUtils.fixClipRect(This, var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(var6);
        var3.setRectPosition(var4);
        var3.setRotate(0);
        var2.add(var3);
        return var2;
        }

private static List<AnimationObject> This(MediaObject var0, float var1, boolean var2) {
        ArrayList var3 = new ArrayList();
        AnimationObject var4 = new AnimationObject(0.0F);
        RectF var5 = new RectF(0.15F, 0.15F, 0.85F, 0.85F);
        boolean var6 = var0.getMediaType() == MediaType.MEDIA_IMAGE_TYPE;
        if (var6 && var2) {
        var4.setRotate(45);
        }

        RectF var7 = charr.This(var5, 1.0F);
        var4.setRectPosition(var7);
        Rect var8 = new Rect();
        MiscUtils.fixClipRect(This(var7), var0.getWidth(), var0.getHeight(), var8);
        var4.setClipRect(var8);
        var3.add(var4);
        var4 = new AnimationObject(var1);
        if (var6 && var2) {
        var4.setRotate(45);
        }

        var4.setAnimationInterpolation(AnimationInterpolation.ACCELERATE);
        var7 = charr.This(new RectF(var5), var6 && var2 ? 0.2F : 0.1F);
        var4.setRectPosition(var7);
        var8 = new Rect();
        MiscUtils.fixClipRect(This(var7), var0.getWidth(), var0.getHeight(), var8);
        var4.setClipRect(var8);
        var3.add(var4);
        return var3;
        }
        }
