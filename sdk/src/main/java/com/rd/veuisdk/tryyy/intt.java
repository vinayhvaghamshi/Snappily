package com.rd.veuisdk.tryyy;

import android.graphics.Rect;
import android.graphics.RectF;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.models.AnimationGroup;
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

class intt {
private static RectF This = new RectF(0.15384616F, 0.0F, 0.65384614F, 1.0F);
private static RectF thing;
private static float of;

public static void This(Scene var0, float var1) {
        of = var1;
        if (of == 1.7777778F) {
        This.set(0.15384616F, 0.0F, 0.65384614F, 1.0F);
        } else if (of == 1.0F) {
        This.set(0.2F, 0.0F, 0.8F, 1.0F);
        } else {
        This.set(0.0F, 0.0F, 1.0F, 1.0F);
        }

        var0.setPermutationMode(PermutationMode.COMBINATION_MODE);
        thing = charr.This(var1);
        ArrayList var2 = new ArrayList();
        var2.addAll(var0.getAllMedia());
        int var3 = var2.size();
        var0.getAllMedia().clear();
        float var4 = 0.0F;

        for(int var5 = 0; var5 < var3; ++var5) {
        MediaObject var6 = (MediaObject)var2.get(var5);
        var6.setTimelineRange(var4, var4 + 1.0F);
        float var7 = var6.getTimelineTo() - var6.getTimelineFrom();
        if (var5 == 0) {
        var6.setClipRectF((RectF)null);
        if (var6.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
        var6.setTimeRange(var6.getLineDuration(), var6.getIntrinsicDuration());
        }

        var6.setTimelineRange(var4, var4 + Math.min(4.0F, var6.getIntrinsicDuration()));
        var7 = var6.getTimelineTo() - var6.getTimelineFrom();
        var6.setAnimationList(This(var6, var7, new RectF(0.0F, 0.0F, 1.0F, 1.0F)));
        var0.addMedia(var6);
        } else {
        Rect var8;
        if (var5 == 1) {
        var8 = new Rect();
        This(var6, var8);
        var0.addMedia(var6);
        var4 += var7;
        MediaObject var14 = var6.clone();
        var14.setClipRectF((RectF)null);
        if (var6.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
        var14.setTimeRange(var6.getLineDuration(), var14.getIntrinsicDuration());
        }

        var14.setTimelineRange(var4, var4 + 4.0F);
        var7 = var14.getTimelineTo() - var14.getTimelineFrom();
        var14.setAnimationList(This(var14, var7, This));
        var0.addMedia(var14);
        } else {
        MediaObject var16;
        if (var5 == var3 - 1 && var5 > 2) {
        var6.setTimelineRange(var4, var4 + 3.0F);
        var8 = new Rect();
        RectF var13 = new RectF(0.0F, 0.0F, 1.0F, 1.0F);
        MiscUtils.fixClipRect(This(var13), var6.getWidth(), var6.getHeight(), var8);
        Rect var15 = charr.This(var8, 0.5F);
        var6.setAnimationList(This(var6, new Rect(var15), var13));
        var0.addMedia(var6);
        var7 = var6.getTimelineTo() - var6.getTimelineFrom();
        var16 = var6.clone();
        var16.clearAnimationGroup();
        var4 += var7;
        var16.setTimelineRange(var4, var4 + 2.0F);
        if (var16.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
        var16.setTimeRange(var6.getLineDuration(), var16.getIntrinsicDuration());
        }

        of(var16, new Rect(var15));
        var0.addMedia(var16);
        var7 = var16.getTimelineTo() - var16.getTimelineFrom();
        } else {
        var8 = new Rect();
        int var9 = var5 % 3;
        RectF var10;
        if (var9 == 2) {
        var6.setTimelineRange(var4, var4 + 4.0F);
        var10 = new RectF(0.0F, 0.0F, 1.0F, 1.0F);
        MiscUtils.fixClipRect(This(var10), var6.getWidth(), var6.getHeight(), var8);
        Rect var11 = charr.This(var8, 0.5F);
        var6.addAnimationGroup(new AnimationGroup(This(var6, new Rect(var11), var10)));
        var0.addMedia(var6);
        var7 = var6.getLineDuration();
        var4 += var7;
        MediaObject var12 = var6.clone();
        var12.clearAnimationGroup();
        if (var12.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
        var12.setTimeRange(var6.getLineDuration(), var12.getIntrinsicDuration());
        }

        var12.setTimelineRange(var4, var4 + 2.0F);
        darkness(var12, new Rect(var11));
        var0.addMedia(var12);
        var7 = var12.getTimelineTo() - var12.getTimelineFrom();
        } else {
        if (var9 == 1) {
        var10 = thing(var6, var8);
        } else {
        var4 -= var7 * 0.2F;
        var6.setTimelineRange(var4, var4 + 1.0F);
        var10 = This(var6, var8);
        }

        var0.addMedia(var6);
        var7 = var6.getLineDuration();
        var4 += var7;
        var16 = var6.clone();
        var16.clearAnimationGroup();
        var16.setTimelineRange(var4, var4 + 3.0F);
        if (var16.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
        var16.setTimeRange(var6.getLineDuration(), var16.getIntrinsicDuration());
        }

        var7 = var16.getTimelineTo() - var16.getTimelineFrom();
        var16.setAnimationList(This(var16, var7, new RectF(var10), new Rect(var8)));
        var0.addMedia(var16);
        }
        }
        }
        }

        var4 += var7;
        }

        }

private static RectF This(RectF var0) {
        return charr.This(thing, var0);
        }

private static RectF This(MediaObject var0, Rect var1) {
        Object var2 = null;
        Object var3 = null;
        boolean var4 = var0.getMediaType() == MediaType.MEDIA_IMAGE_TYPE;
        float[] var19;
        float[] var20;
        if (var4) {
        var19 = new float[]{0.1F, 0.15F, 0.1F, 0.2F};
        var20 = new float[]{0.7F, 0.75F, 0.8F, 0.85F};
        } else {
        var19 = new float[]{0.1F, 0.1F, 0.1F, 0.1F};
        var20 = new float[]{0.7F, 0.7F, 0.7F, 0.7F};
        }

        float var5 = (float)var19.length;
        RectF var6 = new RectF(This);
        Rect var7 = new Rect();
        MiscUtils.fixClipRect(This(var6), var0.getWidth(), var0.getHeight(), var7);
        RectF var8 = new RectF(var6.left, var6.top, var6.left + var6.width() / var5, var6.bottom);
        RectF var9 = charr.This(new RectF(var7), 0.5F);
        var1.set((int)var9.left, (int)var9.top, (int)var9.right, (int)var9.bottom);
        var0.setClipRectF(var9);

        try {
        var0.changeFilter(new VisualFilterConfig(1));
        } catch (InvalidArgumentException var18) {
        var18.printStackTrace();
        }

        float var10 = var6.width() / var5;
        int var11 = (int)(var9.width() / var5);
        Rect var12 = new Rect((int)var9.left, (int)var9.top, (int)(var9.left + (float)var11), (int)var9.bottom);
        float var13 = var0.getLineDuration();

        for(int var14 = 0; (float)var14 < var5; ++var14) {
        var12 = new Rect(var12);
        if (var14 > 0) {
        var12.offset(var11, 0);
        }

        var8 = new RectF(var8);
        if (var14 > 0) {
        var8.offset(var10, 0.0F);
        }

        RectF var15 = new RectF(var8);
        var15.offset(0.0F, (float)(1 * (var14 + 1)));
        ArrayList var16 = new ArrayList();
        AnimationObject var17;
        if (var4) {
        var17 = new AnimationObject(0.0F);
        var17.setRectPosition(var15);
        var17.setClipRect(new Rect(var12));
        var16.add(var17);
        var17 = new AnimationObject(var13 * var19[var14]);
        var17.setRectPosition(var15);
        var17.setClipRect(new Rect(var12));
        var16.add(var17);
        } else {
        var17 = new AnimationObject(0.0F);
        var17.setRectPosition(var15);
        var17.setClipRect(new Rect(var12));
        var16.add(var17);
        }

        var17 = new AnimationObject(var13 * var20[var14]);
        var17.setRectPosition(var8);
        var17.setClipRect(new Rect(var12));
        var17.setAnimationInterpolation(var14 % 2 == 0 ? AnimationInterpolation.ACCELERATE_DECELERATE : AnimationInterpolation.DECELERATE);
        var16.add(var17);
        var17 = new AnimationObject(var13);
        var17.setRectPosition(var8);
        var17.setClipRect(new Rect(var12));
        var16.add(var17);
        var0.addAnimationGroup(new AnimationGroup(0.0F, var13, var16));
        }

        return var6;
        }

private static RectF thing(MediaObject var0, Rect var1) {
        RectF var2 = new RectF(0.0F, 0.0F, 1.0F, 1.0F);
        RectF var3 = new RectF(var2);
        MiscUtils.fixClipRect(This(var3), var0.getWidth(), var0.getHeight(), var1);
        Object var4 = null;
        Object var5 = null;
        float[] var18;
        float[] var19;
        if (var0.getMediaType() == MediaType.MEDIA_IMAGE_TYPE) {
        if (of == 1.7777778F) {
        var18 = new float[]{0.1F, 2.0F, 0.0F, 1.5F, 0.5F, 1.5F, 3.0F};
        var19 = new float[]{6.0F, 6.5F, 7.0F, 7.5F, 7.8F, 8.0F, 8.2F};
        } else {
        var18 = new float[]{0.1F, 2.0F, 0.0F, 1.5F, 0.5F, 1.5F, 3.0F, 3.5F, 4.0F};
        var19 = new float[]{6.0F, 6.5F, 7.0F, 7.5F, 7.8F, 8.0F, 8.2F, 8.3F, 8.5F};
        }
        } else if (of == 1.7777778F) {
        var18 = new float[]{0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F};
        var19 = new float[]{8.0F, 8.0F, 8.0F, 8.0F, 8.0F, 8.0F, 8.0F};
        } else {
        var18 = new float[]{0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F};
        var19 = new float[]{8.0F, 8.0F, 8.0F, 8.0F, 8.0F, 8.0F, 8.0F, 8.0F, 8.0F};
        }

        float var6 = (float)var18.length;
        RectF var7 = new RectF(var3.left, var3.top, var3.right, var3.top + var3.height() / var6);
        float var8 = var3.height() / var6;
        int var9 = var1.height();
        int var10 = (int)((float)var9 / var6);
        Rect var11 = new Rect(var1.left, var1.top, var1.right, var1.top + var10);
        float var12 = var0.getLineDuration();
        boolean var13 = var0.getMediaType() == MediaType.MEDIA_IMAGE_TYPE;

        for(int var14 = 0; (float)var14 < var6; ++var14) {
        var11 = new Rect(var11);
        if (var14 > 0) {
        var11.offset(0, var10);
        }

        var7 = new RectF(var7);
        if (var14 > 0) {
        var7.offset(0.0F, var8);
        }

        RectF var15 = new RectF(var7);
        var15.offset(1.0F, 0.0F);
        ArrayList var16 = new ArrayList();
        AnimationObject var17;
        if (var13) {
        var17 = new AnimationObject(0.0F);
        var17.setClipRect(var11);
        var17.setRectPosition(var15);
        var16.add(var17);
        var17 = new AnimationObject(var12 / 10.0F * var18[var14]);
        } else {
        var17 = new AnimationObject(var12 / 10.0F * var18[var14]);
        var15.offset(0.5F * (float)var14, 0.0F);
        }

        var17.setRectPosition(var15);
        var17.setClipRect(var11);
        var16.add(var17);
        var17 = new AnimationObject(var12 / 10.0F * var19[var14]);
        var17.setRectPosition(var7);
        var17.setClipRect(var11);
        var17.setAnimationInterpolation(var14 % 2 == 0 ? AnimationInterpolation.ACCELERATE_DECELERATE : AnimationInterpolation.DECELERATE);
        var16.add(var17);
        var17 = new AnimationObject(var12);
        var17.setRectPosition(var7);
        var17.setClipRect(var11);
        var16.add(var17);
        var0.addAnimationGroup(new AnimationGroup(var16));
        }

        return var2;
        }

private static void of(MediaObject var0, Rect var1) {
        RectF var2 = new RectF(0.0F, 0.0F, 1.0F, 1.0F);
        Object var3 = null;
        Object var4 = null;
        boolean var5 = var0.getMediaType() == MediaType.MEDIA_IMAGE_TYPE;
        float[] var16;
        float[] var10000;
        if (var5) {
        if (of == 1.7777778F) {
        var16 = new float[]{0.1F, 1.5F, 1.0F, 1.2F, 1.9F, 2.3F};
        var10000 = new float[]{5.0F, 5.5F, 6.0F, 6.5F, 7.0F, 7.5F};
        } else {
        var16 = new float[]{0.1F, 1.5F, 1.0F, 1.2F, 1.9F, 2.3F, 2.5F, 3.0F};
        var10000 = new float[]{5.0F, 5.5F, 6.0F, 6.5F, 7.0F, 7.5F, 7.8F, 8.1F};
        }
        } else if (of == 1.7777778F) {
        var16 = new float[]{0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F};
        var10000 = new float[]{8.0F, 8.0F, 8.0F, 8.0F, 8.0F, 8.0F};
        } else {
        var16 = new float[]{0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F};
        var10000 = new float[]{8.0F, 8.0F, 8.0F, 8.0F, 8.0F, 8.0F, 8.0F, 8.0F};
        }

        float var6 = (float)var16.length;
        RectF var7 = new RectF(var2.left, var2.top, var2.right, var2.top + var2.height() / var6);
        float var8 = var2.height() / var6;
        int var9 = var1.height();
        int var10 = (int)((float)var9 / var6);
        var1 = new Rect(var1.left, var1.top, var1.right, var1.top + var10);
        float var11 = var0.getTimelineTo() - var0.getTimelineFrom();

        for(int var12 = 0; (float)var12 < var6; ++var12) {
        var1 = new Rect(var1);
        if (var12 > 0) {
        var1.offset(0, var10);
        }

        var7 = new RectF(var7);
        if (var12 > 0) {
        var7.offset(0.0F, var8);
        }

        ArrayList var13 = new ArrayList();
        AnimationObject var14;
        if (var5) {
        var14 = new AnimationObject(0.0F);
        var14.setRectPosition(var7);
        var14.setClipRect(new Rect(var1));
        var13.add(var14);
        var14 = new AnimationObject(var11 / 10.0F * var16[var12]);
        var14.setRectPosition(var7);
        var14.setClipRect(new Rect(var1));
        var13.add(var14);
        } else {
        var14 = new AnimationObject(0.0F);
        var14.setRectPosition(var7);
        var14.setClipRect(new Rect(var1));
        var13.add(var14);
        }

        var14 = new AnimationObject(var11);
        RectF var15 = new RectF(var7);
        if (var5) {
        var15.offset(-1.0F, 0.0F);
        } else {
        var15.offset(-1.0F + (var6 - (float)var12) * -0.5F, 0.0F);
        }

        var14.setClipRect(new Rect(var1));
        var14.setRectPosition(var15);
        var14.setAnimationInterpolation(AnimationInterpolation.ACCELERATE_DECELERATE);
        var13.add(var14);
        var0.addAnimationGroup(new AnimationGroup(var13));
        }

        }

private static List<AnimationObject> This(MediaObject var0, float var1, RectF var2) {
        ArrayList var3 = new ArrayList();
        AnimationObject var4 = new AnimationObject(0.0F);
        var4.setRectPosition(var2);
        Rect var5 = new Rect();
        MiscUtils.fixClipRect(This(var2), var0.getWidth(), var0.getHeight(), var5);
        Rect var6 = new Rect(var5);
        RectF var7 = charr.This(new RectF(var6), 0.5F);
        var4.setClipRect(new Rect((int)var7.left, (int)var7.top, (int)var7.right, (int)var7.bottom));
        var0.setShowRectF(var2);

        try {
        var0.changeFilter((VisualFilterConfig)null);
        } catch (InvalidArgumentException var9) {
        var9.printStackTrace();
        }

        var3.add(var4);
        var4 = new AnimationObject(var1);
        var4.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
        var4.setRectPosition(var2);
        MiscUtils.fixClipRect(This(var2), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        return var3;
        }

private static List<AnimationObject> This(MediaObject var0, float var1, RectF var2, Rect var3) {
        var0.setShowRectF(new RectF(var2));
        var0.setClipRectF(new RectF(var3));
        ArrayList var4 = new ArrayList();
        AnimationObject var5 = new AnimationObject(0.0F);
        var5.setRectPosition(var2);
        var5.setClipRect(new Rect(var3));
        var4.add(var5);
        var5 = new AnimationObject(var1);
        var5.setRectPosition(new RectF(var2));
        var5.setClipRect(charr.This(var3, 0.5F));
        var4.add(var5);
        return var4;
        }

private static List<AnimationObject> This(MediaObject var0, Rect var1, RectF var2) {
        float var3 = var0.getLineDuration();
        ArrayList var4 = new ArrayList();
        AnimationObject var5 = new AnimationObject(0.0F);
        var5.setRectPosition(var2);
        Rect var6 = new Rect();
        MiscUtils.fixClipRect(This(var2), var0.getWidth(), var0.getHeight(), var6);
        var5.setClipRect(var6);
        var0.setShowRectF(var2);
        var4.add(var5);
        var5 = new AnimationObject(var3);
        var5.setRectPosition(var2);
        var5.setClipRect(var1);
        var4.add(var5);
        return var4;
        }

private static RectF darkness(MediaObject var0, Rect var1) {
        boolean var2 = var0.getMediaType() == MediaType.MEDIA_IMAGE_TYPE;
        Object var3 = null;
        Object var4 = null;
        float[] var18;
        float[] var19;
        if (var2) {
        if (of == 0.56666666F) {
        var18 = new float[]{0.1F, 1.5F, 1.0F, 2.0F, 2.1F};
        var19 = new float[]{9.0F, 8.5F, 8.0F, 10.0F, 9.4F};
        } else {
        var18 = new float[]{0.1F, 1.5F, 1.0F, 2.0F, 2.1F, 2.5F, 1.9F};
        var19 = new float[]{9.0F, 8.5F, 8.0F, 10.0F, 9.4F, 8.3F, 9.9F};
        }
        } else if (of == 0.56666666F) {
        var18 = new float[]{0.0F, 0.0F, 0.0F, 0.0F, 0.0F};
        var19 = new float[]{10.0F, 10.0F, 10.0F, 10.0F, 10.0F};
        } else {
        var18 = new float[]{0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F};
        var19 = new float[]{10.0F, 10.0F, 10.0F, 10.0F, 10.0F, 10.0F, 10.0F};
        }

        float var5 = (float)var18.length;
        RectF var6 = new RectF(0.0F, 0.0F, 1.0F, 1.0F);
        Rect var7 = new Rect();
        MiscUtils.fixClipRect(This(var6), var0.getWidth(), var0.getHeight(), var7);
        RectF var8 = new RectF(var6.left, var6.top, var6.left + var6.width() / var5, var6.bottom);
        Rect var9 = charr.This(new Rect(var7), 0.5F);
        var1.set(var9.left, var9.top, var9.right, var9.bottom);
        float var10 = var6.width() / var5;
        int var11 = (int)((float)var9.width() / var5);
        Rect var12 = new Rect(var9.left, var9.top, var9.left + var11, var9.bottom);
        float var13 = var0.getLineDuration();

        for(int var14 = 0; (float)var14 < var5; ++var14) {
        var12 = new Rect(var12);
        if (var14 > 0) {
        var12.offset(var11, 0);
        }

        var8 = new RectF(var8);
        if (var14 > 0) {
        var8.offset(var10, 0.0F);
        }

        ArrayList var15 = new ArrayList();
        AnimationObject var16;
        if (var2) {
        var16 = new AnimationObject(0.0F);
        var16.setRectPosition(new RectF(var8));
        var16.setClipRect(var12);
        var15.add(var16);
        var16 = new AnimationObject(var13 / 10.0F * var18[var14]);
        var16.setRectPosition(new RectF(var8));
        var16.setClipRect(var12);
        var15.add(var16);
        } else {
        var16 = new AnimationObject(0.0F);
        var16.setRectPosition(new RectF(var8));
        var16.setClipRect(new Rect(var12));
        var15.add(var16);
        }

        RectF var17;
        if (var2) {
        var16 = new AnimationObject(var13 / 10.0F * var19[var14]);
        var17 = new RectF(var8);
        var17.offset(0.0F, -1.0F);
        var16.setRectPosition(var17);
        var16.setClipRect(var12);
        var16.setAnimationInterpolation(var14 % 2 == 0 ? AnimationInterpolation.ACCELERATE_DECELERATE : AnimationInterpolation.DECELERATE);
        var15.add(var16);
        var16 = new AnimationObject(var13);
        var16.setRectPosition(var17);
        var16.setClipRect(var12);
        var15.add(var16);
        } else {
        var17 = new RectF(var8);
        var17.offset(0.0F, -1.0F + -0.5F * (float)var14);
        var16 = new AnimationObject(var13);
        var16.setAnimationInterpolation(var14 % 2 == 0 ? AnimationInterpolation.ACCELERATE_DECELERATE : AnimationInterpolation.DECELERATE);
        var16.setRectPosition(var17);
        var16.setClipRect(var12);
        var15.add(var16);
        }

        var0.addAnimationGroup(new AnimationGroup(var15));
        }

        return var6;
        }
        }
