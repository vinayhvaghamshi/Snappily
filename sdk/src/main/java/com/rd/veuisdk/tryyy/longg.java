package com.rd.veuisdk.tryyy;

import android.graphics.Rect;
import android.graphics.RectF;
import com.rd.vecore.models.AnimationObject;
import com.rd.vecore.models.AspectRatioFitMode;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MediaType;
import com.rd.vecore.models.PermutationMode;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.VisualFilterConfig;
import com.rd.vecore.models.AnimationObject.AnimationInterpolation;
import com.rd.vecore.utils.MiscUtils;
import java.util.ArrayList;
import java.util.List;

class longg {
private static final RectF This = new RectF(0.51F, 0.0F, 1.0F, 1.0F);
private static final RectF thing = new RectF(0.5F, -0.15F, 1.1F, 1.2F);
private static final RectF of = new RectF(0.0F, 0.0F, 0.49F, 1.0F);
private static final RectF darkness = new RectF(-0.1F, -0.15F, 0.5F, 1.2F);
private static RectF I;
private static String acknowledge = "Slice";

public static void This(Scene var0, float var1) {
        I = charr.This(var1);
        var0.setPermutationMode(PermutationMode.COMBINATION_MODE);
        ArrayList var2 = new ArrayList();
        var2.addAll(var0.getAllMedia());
        int var3 = var2.size();
        var0.getAllMedia().clear();
        float var4 = 0.0F;

        for(int var5 = 0; var5 < var3; ++var5) {
        MediaObject var6 = (MediaObject)var2.get(var5);
        float var7 = 2.0F;
        if (var6.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
        var7 = Math.min(var7, var6.getIntrinsicDuration());
        } else {
        var6.setIntrinsicDuration(var7);
        }

        var6.setTimelineRange(var4, var4 + var7);
        if (var5 == 0) {
        if (var6.getMediaType() == MediaType.MEDIA_IMAGE_TYPE) {
        This(var0.getAllMedia(), var6, var7);
        } else {
        thing(var0.getAllMedia(), var6, var7);
        }
        } else if (var5 == var3 - 1 && var5 > 1) {
        if (var6.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
        if (var6.getWidth() < var6.getHeight()) {
        charr.This(var6, var1);
        } else {
        var6.setAspectRatioFitMode(AspectRatioFitMode.KEEP_ASPECTRATIO_EXPANDING);
        }

        var0.addMedia(var6);
        } else {
        darkness(var0.getAllMedia(), var6, var7);
        }
        } else {
        int var8 = var5 % 4;
        if (var8 == 1) {
        var6.setAnimationList(This(var6, var7));
        var0.addMedia(var6);
        } else {
        MediaObject var9;
        RectF var10;
        RectF var11;
        if (var8 == 2) {
        I(var0.getAllMedia(), var6, var7);
        var4 += var7;
        var9 = var6.clone();
        var9.clearAnimationGroup();
        var9.setTimelineRange(var4, var4 + 4.0F);
        var7 = var9.getTimelineTo() - var9.getTimelineFrom();
        var10 = new RectF(0.0F, 0.0F, 1.0F, 1.0F);
        var11 = charr.This(var10, 1.2F);
        var9.setAnimationList(This(var6, var10, var11, var7));
        var0.addMedia(var9);
        } else if (var8 == 3) {
        var9 = var6.clone();
        var9.clearAnimationGroup();
        var9.setTimelineRange(var4, var4 + 4.0F);
        var7 = var9.getTimelineTo() - var9.getTimelineFrom();
        var10 = new RectF(0.0F, 0.0F, 1.0F, 1.0F);
        var11 = charr.This(var10, 1.2F);
        var9.setAnimationList(This(var6, var11, var10, var7));
        var0.addMedia(var9);
        var4 += var7;
        var6.setTimelineRange(var4, var4 + 2.0F);
        var7 = var6.getTimelineTo() - var6.getTimelineFrom();
        acknowledge(var0.getAllMedia(), var6, var7);
        } else {
        of(var0.getAllMedia(), var6, var7);
        }
        }
        }

        var4 += var7;
        }

        }

private static void This(List<MediaObject> var0, MediaObject var1, float var2) {
        ArrayList var3 = new ArrayList();
        Rect var4 = new Rect();
        MiscUtils.fixClipRect(I, var1.getWidth(), var1.getHeight(), var4);
        var1.setClipRectF(new RectF((float)var4.left, (float)var4.top, (float)var4.centerX(), (float)var4.bottom));
        AnimationObject var5 = new AnimationObject(0.0F);
        var5.setRectPosition(of);
        var1.setShowRectF(of);
        var3.add(var5);
        var5 = new AnimationObject(var2);
        var5.setRectPosition(darkness);
        var3.add(var5);
        var1.setAnimationList(var3);
        var0.add(var1);
        MediaObject var6 = var1.clone();
        var2 = var6.getTimelineTo() - var6.getTimelineFrom();
        var3 = new ArrayList();
        var6.setClipRectF(new RectF((float)var4.centerX(), (float)var4.top, (float)var4.right, (float)var4.bottom));
        var5 = new AnimationObject(0.0F);
        var5.setRectPosition(This);
        var5.setAlpha(0.0F);
        var6.setShowRectF(This);
        var3.add(var5);
        float var7 = var2 / 10.0F * 1.99F;
        float var8 = var7 / var2;
        var5 = new AnimationObject(var7);
        var5.setRectPosition(This(This, thing, var8));
        var5.setAlpha(0.0F);
        var3.add(var5);
        var6.setAnimationList(var3);
        var7 = var2 / 10.0F * 2.0F;
        var8 = var7 / var2;
        var5 = new AnimationObject(var7);
        var5.setRectPosition(This(This, thing, var8));
        var5.setAlpha(1.0F);
        var3.add(var5);
        var6.setAnimationList(var3);
        var5 = new AnimationObject(var2);
        var5.setRectPosition(thing);
        var3.add(var5);
        var6.setAnimationList(var3);
        var0.add(var6);
        }

private static void thing(List<MediaObject> var0, MediaObject var1, float var2) {
        ArrayList var3 = new ArrayList();
        Rect var4 = new Rect();
        MiscUtils.fixClipRect(I, var1.getWidth(), var1.getHeight(), var4);
        var1.setClipRectF(new RectF((float)var4.left, (float)var4.top, (float)var4.centerX(), (float)var4.bottom));
        AnimationObject var5 = new AnimationObject(0.0F);
        var5.setRectPosition(of);
        var1.setShowRectF(of);
        var3.add(var5);
        var5 = new AnimationObject(var2);
        var5.setRectPosition(darkness);
        var3.add(var5);
        var1.setAnimationList(var3);
        var0.add(var1);
        MediaObject var6 = var1.clone();
        var6.setAudioMute(true);
        var2 = var6.getTimelineTo() - var6.getTimelineFrom();
        var3 = new ArrayList();
        var6.setClipRectF(new RectF((float)var4.centerX(), (float)var4.top, (float)var4.right, (float)var4.bottom));
        var5 = new AnimationObject(0.0F);
        var5.setRectPosition(This);
        var6.setShowRectF(This);
        var3.add(var5);
        var5 = new AnimationObject(var2);
        var5.setRectPosition(thing);
        var5.addVisualFilterConfig(new VisualFilterConfig(1));
        var3.add(var5);
        var6.setAnimationList(var3);
        var0.add(var6);
        }

private static RectF This(RectF var0, RectF var1, float var2) {
        return new RectF(var0.left + (var1.left - var0.left) * var2, var0.top + (var1.top - var0.top) * var2, var0.right + (var1.right - var0.right) * var2, var0.bottom + (var1.bottom - var0.bottom) * var2);
        }

private static void of(List<MediaObject> var0, MediaObject var1, float var2) {
        ArrayList var3 = new ArrayList();
        Rect var4 = new Rect();
        MiscUtils.fixClipRect(I, var1.getWidth(), var1.getHeight(), var4);
        var1.setClipRectF(new RectF((float)var4.left, (float)var4.top, (float)var4.centerX(), (float)var4.bottom));
        AnimationObject var5 = new AnimationObject(0.0F);
        var5.setRectPosition(of);
        var1.setShowRectF(of);
        var3.add(var5);
        var5 = new AnimationObject(var2);
        var5.setRectPosition(darkness);
        var3.add(var5);
        var1.setAnimationList(var3);
        var0.add(var1);
        MediaObject var6 = var1.clone();
        if (var6.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
        var6.setAudioMute(true);
        }

        var2 = var6.getTimelineTo() - var6.getTimelineFrom();
        var3 = new ArrayList();
        var6.setClipRectF(new RectF((float)var4.centerX(), (float)var4.top, (float)var4.right, (float)var4.bottom));
        var5 = new AnimationObject(0.0F);
        var5.setRectPosition(This);
        var6.setShowRectF(This);
        var3.add(var5);
        var5 = new AnimationObject(var2);
        var5.setRectPosition(thing);
        var3.add(var5);
        var6.setAnimationList(var3);
        var0.add(var6);
        }

private static List<AnimationObject> This(MediaObject var0, float var1) {
        RectF var2 = new RectF(0.0F, 0.0F, 1.0F, 1.0F);
        RectF var3 = charr.This(new RectF(var2), 1.3F);
        var3.offset(0.15F, -0.1F);
        return This(var0, var2, var3, var1);
        }

private static List<AnimationObject> This(MediaObject var0, RectF var1, RectF var2, float var3) {
        ArrayList var4 = new ArrayList();
        RectF var5 = new RectF(var1);
        AnimationObject var6 = new AnimationObject(0.0F);
        Rect var7 = new Rect();
        MiscUtils.fixClipRect(I, var0.getWidth(), var0.getHeight(), var7);
        var0.setClipRectF(new RectF(var7));
        var6.setClipRect(new Rect(var7));
        var6.setRectPosition(var5);
        var4.add(var6);
        var6 = new AnimationObject(var3);
        var6.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
        var6.setRectPosition(var2);
        var7 = new Rect();
        MiscUtils.fixClipRect(I, var0.getWidth(), var0.getHeight(), var7);
        var6.setClipRect(new Rect(var7));
        var4.add(var6);
        return var4;
        }

private static RectF This(RectF var0) {
        return charr.This(I, var0);
        }

private static void darkness(List<MediaObject> var0, MediaObject var1, float var2) {
        ArrayList var3 = new ArrayList();
        Rect var4 = new Rect();
        MiscUtils.fixClipRect(This(new RectF(0.0F, 0.0F, 1.0F, 1.0F)), var1.getWidth(), var1.getHeight(), var4);
        var1.setClipRectF(new RectF((float)var4.left, (float)var4.top, (float)var4.centerX(), (float)var4.bottom));
        AnimationObject var5 = new AnimationObject(0.0F);
        var5.setRectPosition(of);
        var5.setAlpha(0.0F);
        var1.setShowRectF(of);
        var3.add(var5);
        float var6 = var2 / 10.0F * 1.99F;
        float var7 = var6 / var2;
        var5 = new AnimationObject(var6);
        var5.setRectPosition(This(of, darkness, var7));
        var5.setAlpha(0.0F);
        var3.add(var5);
        var6 = var2 / 10.0F * 2.0F;
        var7 = var6 / var2;
        var5 = new AnimationObject(var6);
        var5.setRectPosition(This(of, darkness, var7));
        var5.setAlpha(1.0F);
        var3.add(var5);
        var5 = new AnimationObject(var2);
        var5.setRectPosition(darkness);
        var3.add(var5);
        var1.setAnimationList(var3);
        var0.add(var1);
        MediaObject var8 = var1.clone();
        var2 = var8.getTimelineTo() - var8.getTimelineFrom();
        var3 = new ArrayList();
        var8.setClipRectF(new RectF((float)var4.centerX(), (float)var4.top, (float)var4.right, (float)var4.bottom));
        var5 = new AnimationObject(0.0F);
        RectF var9 = new RectF(This);
        var5.setRectPosition(var9);
        var8.setShowRectF(var9);
        var3.add(var5);
        var5 = new AnimationObject(var2);
        var5.setRectPosition(thing);
        var3.add(var5);
        var8.setAnimationList(var3);
        var0.add(var8);
        }

private static void I(List<MediaObject> var0, MediaObject var1, float var2) {
        RectF var3 = new RectF(0.0F, 0.0F, 1.0F, 1.0F);
        ArrayList var4 = new ArrayList();
        Rect var5 = new Rect();
        MiscUtils.fixClipRect(I, var1.getWidth(), var1.getHeight(), var5);
        Rect var6 = new Rect(var5.left, var5.top, var5.centerX(), var5.bottom);
        var1.setClipRectF(new RectF(var6));
        AnimationObject var7 = new AnimationObject(0.0F);
        RectF var8 = new RectF(var3.left, var3.top, var3.centerX(), var3.bottom);
        RectF var9 = new RectF(var8);
        var9.offset(0.0F, 1.0F);
        var7.setRectPosition(var9);
        var7.setClipRect(var6);
        var1.setShowRectF(var9);
        var4.add(var7);
        var7 = new AnimationObject(var2);
        var7.setClipRect(new Rect(var6));
        var7.setRectPosition(var8);
        var4.add(var7);
        var1.setAnimationList(var4);
        var0.add(var1);
        MediaObject var10 = var1.clone();
        if (var10.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
        var10.setAudioMute(true);
        }

        var2 = var10.getTimelineTo() - var10.getTimelineFrom();
        var4 = new ArrayList();
        var10.setClipRectF(new RectF((float)var6.right, (float)var5.top, (float)var5.right, (float)var5.bottom));
        var7 = new AnimationObject(0.0F);
        RectF var11 = new RectF(var8.right, var3.top, var3.right, var3.bottom);
        var11.offset(0.0F, -1.0F);
        var7.setRectPosition(var11);
        var10.setShowRectF(var11);
        var4.add(var7);
        var7 = new AnimationObject(var2);
        var8 = new RectF(var11);
        var8.offset(0.0F, 1.0F);
        var7.setRectPosition(new RectF(var8));
        var4.add(var7);
        var10.setAnimationList(var4);
        var0.add(var10);
        }

private static void acknowledge(List<MediaObject> var0, MediaObject var1, float var2) {
        ArrayList var3 = new ArrayList();
        Rect var4 = new Rect();
        MiscUtils.fixClipRect(I, var1.getWidth(), var1.getHeight(), var4);
        Rect var5 = new Rect(var4.left, var4.top, var4.centerX(), var4.bottom);
        var1.setClipRectF(new RectF(var5));
        AnimationObject var6 = new AnimationObject(0.0F);
        RectF var7 = new RectF(0.0F, 0.0F, 0.5F, 1.0F);
        RectF var8 = new RectF(var7);
        var6.setClipRect(new Rect(var5));
        var6.setRectPosition(var8);
        var1.setShowRectF(var8);
        var3.add(var6);
        var6 = new AnimationObject(var2);
        var7 = new RectF(var7);
        var7.offset(0.0F, -1.0F);
        var6.setRectPosition(var7);
        var3.add(var6);
        var1.setAnimationList(var3);
        var0.add(var1);
        MediaObject var9 = var1.clone();
        if (var9.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
        var9.setAudioMute(true);
        }

        var2 = var9.getTimelineTo() - var9.getTimelineFrom();
        var3 = new ArrayList();
        var9.setClipRectF(new RectF((float)var5.right, (float)var4.top, (float)var4.right, (float)var4.bottom));
        var6 = new AnimationObject(0.0F);
        RectF var10 = new RectF(0.5F, 0.0F, 1.0F, 1.0F);
        var6.setRectPosition(var10);
        var9.setShowRectF(var10);
        var3.add(var6);
        var6 = new AnimationObject(var2);
        var7 = new RectF(var10);
        var7.offset(0.0F, 1.0F);
        var6.setRectPosition(var7);
        var3.add(var6);
        var9.setAnimationList(var3);
        var0.add(var9);
        }
        }
