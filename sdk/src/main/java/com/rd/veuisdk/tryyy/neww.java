package com.rd.veuisdk.tryyy;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.models.AnimationGroup;
import com.rd.vecore.models.AnimationObject;
import com.rd.vecore.models.EffectType;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MediaType;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.VisualFilterConfig;
import com.rd.vecore.models.AnimationObject.AnimationInterpolation;
import com.rd.vecore.utils.MiscUtils;
import java.util.ArrayList;
import java.util.List;

public class neww {
private static RectF This;

private static RectF This(RectF var0) {
        return charr.This(This, var0);
        }

public static void This(Scene var0, VirtualVideo var1, float var2) {
        This = charr.This(var2);
        List var3 = var0.getAllMedia();
        float var4 = 0.0F;
        int var5 = var3.size();

        for(int var6 = 0; var6 < var5; ++var6) {
        MediaObject var7 = (MediaObject)var3.get(var6);
        int var8 = var6 % 7;
        neww.doo var9;
        if (var8 == 0) {
        var9 = This(var7, 0.0F, Math.min(var7.getIntrinsicDuration(), 5.0F));
        } else if (var8 == 1) {
        var9 = thing(var7, 0.0F, Math.min(var7.getIntrinsicDuration(), 2.6F));
        } else if (var8 == 2) {
        var9 = of(var7, 0.0F, Math.min(var7.getIntrinsicDuration(), 2.5F));
        } else if (var8 == 3) {
        var9 = darkness(var7, 0.0F, Math.min(var7.getIntrinsicDuration(), 2.5F));
        } else if (var8 == 4) {
        var9 = I(var7, 0.0F, Math.min(var7.getIntrinsicDuration(), 1.3F));
        } else if (var8 == 5) {
        var9 = acknowledge(var7, 0.0F, Math.min(var7.getIntrinsicDuration(), 1.25F));
        } else {
        var9 = mine(var7, 0.0F, Math.min(var7.getIntrinsicDuration(), 2.5F));
        }

        float var10 = var4;
        var4 += var9.darkness;
        if (var9.thing != null && null != var1) {
        try {
        var1.addEffect(var9.thing, var4 - 1.0F, var4, new Object[0]);
        } catch (InvalidArgumentException var12) {
        var12.printStackTrace();
        }
        }

        if (var7.getMediaType() == MediaType.MEDIA_IMAGE_TYPE) {
        var7.setIntrinsicDuration(var9.darkness);
        }

        var7.setTimelineRange(var10, var4);
        if (var7.getMediaType() == MediaType.MEDIA_VIDEO_TYPE && var7.getWidth() < var7.getHeight() && var2 != 0.56666666F) {
        charr.This(var7, var2);
        } else {
        var7.addAnimationGroup(var9.This);
        }
        }

        }

private static neww.doo This(MediaObject var0, float var1, float var2) {
        ArrayList var3 = new ArrayList();
        AnimationObject var4 = new AnimationObject(var1);
        var4.setRectPosition(new RectF(-0.1F, -0.2F, 1.1F, 1.0F));
        Rect var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        var4 = new AnimationObject(var1 + 4.2F);
        var4.setRectPosition(new RectF(-0.1F, 0.0F, 1.1F, 1.2F));
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        var4 = new AnimationObject(var2);
        Matrix var6 = new Matrix();
        var6.postScale(1.3F, 1.3F, 0.5F, 0.5F);
        RectF var7 = new RectF();
        var6.mapRect(var7, new RectF(-0.1F, 0.0F, 1.1F, 1.2F));
        var4.setRectPosition(var7);
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var4.setAnimationInterpolation(AnimationInterpolation.ACCELERATE);
        var3.add(var4);
        neww.doo var8 = new neww.doo(new AnimationGroup(var3), EffectType.GAUSSIAN_BLUR, var1, var2);
        return var8;
        }

private static neww.doo thing(MediaObject var0, float var1, float var2) {
        ArrayList var3 = new ArrayList();
        AnimationObject var4 = new AnimationObject(var1);
        var4.setRectPosition(new RectF(-0.05F, -0.1F, 1.05F, 1.0F));
        Rect var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        var4 = new AnimationObject(var1 + 2.0F);
        var4.setRectPosition(new RectF(-0.05F, 0.0F, 1.05F, 1.1F));
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        var4 = new AnimationObject(var1 + 2.2F);
        VisualFilterConfig var6 = new VisualFilterConfig(65548);
        var6.setDefaultValue(0.01F);
        var4.addVisualFilterConfig(var6);
        var4.setRectPosition(new RectF(-0.05F, 0.0F, 1.05F, 1.1F));
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        var4 = new AnimationObject(var2);
        var6 = new VisualFilterConfig(65548);
        var6.setDefaultValue(0.02F);
        var4.addVisualFilterConfig(var6);
        var4.setRectPosition(new RectF(-0.05F, 0.0F, 1.05F, 1.1F));
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        neww.doo var7 = new neww.doo(new AnimationGroup(var3), (EffectType)null, var1, var2);
        return var7;
        }

private static neww.doo of(MediaObject var0, float var1, float var2) {
        ArrayList var3 = new ArrayList();
        AnimationObject var4 = new AnimationObject(var1);
        var4.setRectPosition(new RectF(-0.05F, -0.1F, 1.05F, 1.0F));
        Rect var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        var4 = new AnimationObject(var1 + 1.9F);
        var4.setRectPosition(new RectF(-0.05F, 0.0F, 1.05F, 1.1F));
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        var4 = new AnimationObject(var1 + 1.901F);
        Matrix var6 = new Matrix();
        var6.postScale(1.3F, 1.3F, 0.5F, 0.5F);
        RectF var7 = new RectF();
        var6.mapRect(var7, new RectF(-0.05F, 0.0F, 1.05F, 1.1F));
        var4.setRectPosition(var7);
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        var4 = new AnimationObject(var2);
        VisualFilterConfig var8 = new VisualFilterConfig(1);
        var4.addVisualFilterConfig(var8);
        var4.setRectPosition(var7);
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        neww.doo var9 = new neww.doo(new AnimationGroup(var3), (EffectType)null, var1, var2);
        return var9;
        }

private static neww.doo darkness(MediaObject var0, float var1, float var2) {
        ArrayList var3 = new ArrayList();
        AnimationObject var4 = new AnimationObject(var1);
        var4.setRectPosition(new RectF(-0.05F, -0.1F, 1.05F, 1.0F));
        Rect var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        var4 = new AnimationObject(var1 + 1.8F);
        var4.setRectPosition(new RectF(-0.05F, 0.0F, 1.05F, 1.1F));
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        var4 = new AnimationObject(var2);
        VisualFilterConfig var6 = new VisualFilterConfig(65548);
        var6.setDefaultValue(0.2F);
        var4.addVisualFilterConfig(var6);
        var4.setRectPosition(new RectF(-0.05F, 0.0F, 1.05F, 1.1F));
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        neww.doo var7 = new neww.doo(new AnimationGroup(var3), (EffectType)null, var1, var2);
        return var7;
        }

private static neww.doo I(MediaObject var0, float var1, float var2) {
        ArrayList var3 = new ArrayList();
        AnimationObject var4 = new AnimationObject(var1);
        var4.setRectPosition(new RectF(-0.05F, -0.1F, 1.05F, 1.0F));
        Rect var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        var4 = new AnimationObject(var1 + 0.9F);
        var4.setRectPosition(new RectF(-0.05F, 0.0F, 1.05F, 1.1F));
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        var4 = new AnimationObject(var1 + 0.901F);
        Matrix var6 = new Matrix();
        var6.postScale(1.2F, 1.2F, 0.5F, 0.5F);
        RectF var7 = new RectF();
        var6.mapRect(var7, new RectF(-0.05F, 0.0F, 1.05F, 1.1F));
        var4.setRectPosition(var7);
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        var4 = new AnimationObject(var1 + 1.1F);
        var4.setRectPosition(var7);
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        var4 = new AnimationObject(var1 + 1.101F);
        var6.reset();
        var6.postScale(1.4F, 1.4F, 0.5F, 0.5F);
        RectF var8 = new RectF();
        var6.mapRect(var8, new RectF(-0.05F, 0.0F, 1.05F, 1.1F));
        var4.setRectPosition(var8);
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        var4 = new AnimationObject(var2);
        var4.setRectPosition(var8);
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        neww.doo var9 = new neww.doo(new AnimationGroup(var3), (EffectType)null, var1, var2);
        return var9;
        }

private static neww.doo acknowledge(MediaObject var0, float var1, float var2) {
        ArrayList var3 = new ArrayList();
        AnimationObject var4 = new AnimationObject(var1);
        Matrix var5 = new Matrix();
        var5.postScale(1.1F, 1.1F, 0.5F, 0.5F);
        RectF var6 = new RectF();
        var5.mapRect(var6, new RectF(0.0F, 0.0F, 1.0F, 1.0F));
        var4.setRectPosition(var6);
        Rect var7 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var7);
        var4.setClipRect(var7);
        var3.add(var4);
        var4 = new AnimationObject(var2);
        var4.setRectPosition(new RectF(0.0F, 0.0F, 1.0F, 1.0F));
        var7 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var7);
        var4.setClipRect(var7);
        var3.add(var4);
        neww.doo var8 = new neww.doo(new AnimationGroup(var3), (EffectType)null, var1, var2);
        return var8;
        }

private static neww.doo mine(MediaObject var0, float var1, float var2) {
        ArrayList var3 = new ArrayList();
        AnimationObject var4 = new AnimationObject(var1);
        var4.setRectPosition(new RectF(0.0F, 0.0F, 1.0F, 1.0F));
        Rect var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        var4 = new AnimationObject(var2 - 0.6F);
        Matrix var6 = new Matrix();
        var6.postScale(1.1F, 1.1F, 0.5F, 0.5F);
        RectF var7 = new RectF();
        var6.mapRect(var7, new RectF(0.0F, 0.0F, 1.0F, 1.0F));
        var4.setRectPosition(var7);
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var3.add(var4);
        var4 = new AnimationObject(var2);
        var6.reset();
        var6.postScale(1.3F, 1.3F, 0.5F, 0.5F);
        RectF var8 = new RectF();
        var6.mapRect(var8, new RectF(0.0F, 0.0F, 1.0F, 1.0F));
        var4.setRectPosition(var8);
        var5 = new Rect();
        MiscUtils.fixClipRect(This(var4.getRectPosition()), var0.getWidth(), var0.getHeight(), var5);
        var4.setClipRect(var5);
        var4.setAnimationInterpolation(AnimationInterpolation.ACCELERATE);
        var3.add(var4);
        neww.doo var9 = new neww.doo(new AnimationGroup(var3), EffectType.GAUSSIAN_BLUR, var1, var2);
        return var9;
        }

private static class doo {
private AnimationGroup This;
private EffectType thing;
private float of;
private float darkness;

public doo(AnimationGroup var1, EffectType var2, float var3, float var4) {
        this.This = var1;
        this.thing = var2;
        this.of = var3;
        this.darkness = var4;
        }
        }
        }
