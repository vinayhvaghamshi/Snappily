package com.rd.vecore.utils.dooo;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.Log;
import com.rd.vecore.VirtualVideo.Size;
import com.rd.vecore.models.AnimationObject;
import com.rd.vecore.models.VisualFilterConfig;
import com.rd.vecore.models.caption.CaptionAnimation;
import com.rd.vecore.models.caption.CaptionLiteObject;
import com.rd.vecore.models.caption.CaptionAnimation.CaptionAnimationType;
import com.rd.xpk.editor.modal.SEO;
import com.rd.xpk.editor.modal.neww;
import com.rd.xpk.editor.modal.M.doo;
import com.rd.xpk.editor.modal.M.iff;
import java.util.ArrayList;
import java.util.List;

public class intt {
private Size This = new Size(0, 0);

private static PointF This(PointF var0, Size var1) {
        return null != var0 && var1 != null ? new PointF(var0.x * (float)var1.width, var0.y * (float)var1.height) : null;
        }

public intt() {
        }

public static SEO This(CaptionLiteObject var0, Size var1) {
        SEO var2 = new SEO(var0.getPath(), var0.getWidth(), var0.getHeight());
        var2.setBlendOneMode(true);
        RectF var3 = This(var0.getShowRectF(), var1);
        var2.setTimelineRange(This(var0.getTimelineStart()), This(var0.getTimelineEnd()));
        var2.setFadeInOut(This(var0.getFadeInTime()), This(var0.getFadeOutTime()));
        var2.setShowRectangle(var3, var3);
        return var2;
        }

private static RectF This(RectF var0, Size var1) {
        if (var0 != null) {
        RectF var2 = new RectF(var0);
        var2.left *= (float)var1.width;
        var2.right *= (float)var1.width;
        var2.top *= (float)var1.height;
        var2.bottom *= (float)var1.height;
        return var2;
        } else {
        return null;
        }
        }

private static SEO This(CaptionLiteObject var0, AnimationObject var1, AnimationObject var2, Size var3) {
        SEO var4 = new SEO(var0.getPath(), var0.getWidth(), var0.getHeight());
        if (var2 != null && null != var2.getAnimationInterpolation()) {
        var4.setAnimationType(iff.MO_ANIMATION_TYPE_MOVE, doo.valueOf(var2.getAnimationInterpolation().ordinal()));
        } else {
        var4.setAnimationType(iff.MO_ANIMATION_TYPE_MOVE);
        }

        var4.setBlendOneMode(true);
        RectF var5 = var1.getRectPosition();
        RectF var6 = This(var5, var3);
        RectF var7 = This(var2.getRectPosition(), var3);
        var4.setShowRectangle(null == var6 ? This(var0.getShowRectF(), var3) : var6, var7 == null ? This(var0.getShowRectF(), var3) : var7);
        int var8 = (int)(100.0F - var1.getAlpha() * 100.0F);
        int var9 = (int)(100.0F - var2.getAlpha() * 100.0F);
        var4.setFadeInOutMax(var8, var9, var9);
        int var10 = This(var1.getAtTime());
        int var11 = This(var2.getAtTime());
        var4.setTimelineRange(var10, var11);
        var4.setFadeInOut(var11 - var10, 0);
        var4.setShowAngle(var1.getRotate(), var2.getRotate());
        List var12 = var2.getVisualFilterConfigList();
        if (null != var12 && var12.size() > 0) {
        This(var12, var4);
        } else {
        This(var0.getFilterList(), var4);
        }

        return var4;
        }

private static void This(List<VisualFilterConfig> var0, SEO var1) {
        if (null != var0 && var0.size() > 0) {
        int var2 = var0.size();

        for(int var3 = 0; var3 < var2; ++var3) {
        VisualFilterConfig var4 = (VisualFilterConfig)var0.get(var3);
        var1.addFilterType(var4.getId(), var4.build(), var3 == 0);
        }

        var1.addFilterTypeFinished();
        }

        }

public static List<SEO> thing(CaptionLiteObject var0, Size var1) {
        ArrayList var2 = new ArrayList();
        List var3 = var0.getAnimationList();
        SEO var4;
        RectF var5;
        PointF var8;
        if (null != var3 && var3.size() > 0) {
        var4 = null;
        var5 = null;
        byte var23 = 0;
        AnimationObject var20 = (AnimationObject)var3.get(0);
        AnimationObject var22;
        if (var20.getAtTime() == 0.0F) {
        var23 = 1;
        var22 = var20;
        } else {
        var22 = new AnimationObject(0.0F);
        }

        float var24 = var0.getTimelineEnd() - var0.getTimelineStart();
        if (var22.isShowByRectF()) {
        boolean var25 = false;
        int var9 = var3.size();

        for(int var10 = var23; var10 < var9; ++var10) {
        var20 = (AnimationObject)var3.get(var10);
        if (var20.getAtTime() <= 0.0F || var20.getAtTime() > var24) {
        Log.e("CaptionEffectHandler", "createSubtitleEffectsObjectList: please check CaptionLiteObject AnimationObject.setAtTime(float)！");
        break;
        }

        SEO var11 = This(var0, var22, var20, var1);
        var2.add(var11);
        var22 = var20;
        }

        float var27 = var22.getAtTime();
        if (!var25 && var27 > 0.0F && var27 < var24) {
        var20 = new AnimationObject(var24);
        var2.add(This(var0, var22, var20, var1));
        }
        } else {
        AnimationObject var12 = (AnimationObject)var3.get(0);
        var8 = This(var12.getLt(), var1);
        PointF var28 = This(var12.getRt(), var1);
        PointF var26 = This(var12.getLb(), var1);
        PointF var29 = This(var12.getRb(), var1);
        neww var13 = new neww(var8, var28, var26, var29);
        int var14 = (int)(100.0F - var12.getAlpha() * 100.0F);
        SEO var15 = new SEO(var0.getPath(), var0.getWidth(), var0.getHeight());
        if (var20 != null && null != var20.getAnimationInterpolation()) {
        var15.setAnimationType(iff.MO_ANIMATION_TYPE_MOVE, doo.valueOf(var20.getAnimationInterpolation().ordinal()));
        } else {
        var15.setAnimationType(iff.MO_ANIMATION_TYPE_MOVE);
        }

        var15.addShowQuad2AndTime(var13, This(var12.getAtTime()), var14);
        float var16 = var0.getTimelineEnd() - var0.getTimelineStart();
        int var17 = var3.size();

        int var18;
        for(var18 = 1; var18 < var17; ++var18) {
        var12 = (AnimationObject)var3.get(var18);
        var8 = This(var12.getLt(), var1);
        var28 = This(var12.getRt(), var1);
        var26 = This(var12.getLb(), var1);
        var29 = This(var12.getRb(), var1);
        var13 = new neww(var8, var28, var26, var29);
        var14 = (int)(100.0F - var12.getAlpha() * 100.0F);
        if (var12.getAtTime() <= var16) {
        var15.addShowQuad2AndTime(var13, This(var12.getAtTime()), var14);
        } else {
        Log.e("CaptionEffectHandler", "createSEO: time error： atTime:" + var12.getAtTime() + " subline:" + var16);
        }
        }

        var18 = This(var0.getTimelineStart());
        int var19 = This(var0.getTimelineEnd());
        var15.setTimelineRange(var18, var19);
        var15.setLayoutMode(0);
        This(var0.getFilterList(), var15);
        var2.add(var15);
        }
        } else {
        var4 = new SEO(var0.getPath(), var0.getWidth(), var0.getHeight());
        var4.setBlendOneMode(false);
        var4.setTimelineRange(This(var0.getTimelineStart()), This(var0.getTimelineEnd()));
        var4.setFadeInOut(This(var0.getFadeInTime()), This(var0.getFadeOutTime()));
        This(var0.getFilterList(), var4);
        if (var0.isShowByRectF()) {
        var5 = This(var0.getShowRectF(), var1);
        var4.setShowRectangle(var5, var5);
        var2.add(var4);
        } else {
        PointF var21 = This(var0.getLt(), var1);
        PointF var7 = This(var0.getRt(), var1);
        PointF var6 = This(var0.getLb(), var1);
        var8 = This(var0.getRb(), var1);
        if (null != var21 && null != var7 && null != var6 && null != var8) {
        var4.setShowQuad2(new neww(var21, var7, var6, var8));
        var2.add(var4);
        } else {
        Log.e("CaptionEffectHandler", "createSubtitleEffectsObjectList:  lt:" + var0.getLt() + " rt:" + var0.getRt() + " lb:" + var0.getLb() + "  rb:" + var0.getRb());
        }
        }
        }

        return var2;
        }

public void This(Size var1) {
        this.This.set(var1.width, var1.height);
        }

private RectF This(RectF var1, PointF var2) {
        if (null != var2) {
        float var3 = var1.width();
        float var4 = var1.height();
        float var5 = (float)this.This.width * var2.x;
        float var6 = (float)this.This.height * var2.y;
        float var7 = var3 / 2.0F;
        float var8 = var4 / 2.0F;
        return new RectF(var5 - var7, var6 - var8, var5 + var7, var6 + var8);
        } else {
        return new RectF(var1);
        }
        }

private static int This(float var0) {
        return (int)(var0 * 1000.0F);
        }

private RectF This(RectF var1, float var2) {
        if (var2 < 0.0F) {
        return new RectF(var1);
        } else {
        Matrix var3 = new Matrix();
        var3.postScale(var2, var2, var1.centerX(), var1.centerY());
        RectF var4 = new RectF();
        var3.mapRect(var4, var1);
        var3 = null;
        float var5 = var4.width();
        float var6 = var4.height();
        if (var5 < 1.6F || var6 < 1.6F) {
        var4.set(var4.left, var4.top, Math.max(1.6F, var5) + var4.left, var4.top + Math.max(1.6F, var6));
        }

        return var4;
        }
        }

public ArrayList<SEO> This(CaptionLiteObject var1) {
        ArrayList var2 = new ArrayList();
        SEO var3 = new SEO(var1.getPath(), var1.getWidth(), var1.getHeight());
        var3.setBlendOneMode(true);
        RectF var4 = This(var1.getShowRectF(), this.This);
        CaptionAnimation var5 = var1.getCaptionAnimation();
        if (null != var5) {
        float var6 = 0.0F;
        float var7 = 0.0F;
        if (var5.isFade()) {
        var6 = (float)This(var1.getFadeInTime());
        var7 = (float)This(var1.getFadeOutTime());
        var3.setFadeInOut(This(var6), This(var7));
        } else {
        var3.setFadeInOut(This(var6), This(var7));
        }

        var3.setAnimationType(iff.MO_ANIMATION_TYPE_MOVE);
        float var8 = var1.getTimelineEnd() - var1.getTimelineStart();
        CaptionAnimationType var9 = var5.getAnimationType();
        float var10;
        float var11;
        float var12;
        float var13;
        float var14;
        boolean var15;
        int var16;
        int var17;
        SEO var18;
        int var19;
        if (var9 == CaptionAnimationType.MO_ANIMATION_TYPE_ZOOM) {
        var10 = var5.getZoomIn();
        var11 = var5.getZoomOut();
        var12 = var5.getInDuration();
        var13 = var5.getOutDuration();
        var14 = var12 + var13 + 2.0F;
        var15 = var14 >= var8;
        if (var15) {
        var12 = var8 * var12 / var14;
        var13 = var8 * var13 / var14;
        }

        var3.setShowRectangle(this.This(var4, var10), var4, this.This.width, this.This.height);
        var16 = This(var1.getTimelineStart() + var12);
        var3.setTimelineRange(This(var1.getTimelineStart()), var16);
        var3.setFadeInOut(This(Math.min(var6, var12)), 0);
        if (var3.getTimelineTo() - var3.getTimelineFrom() > 0) {
        var2.add(var3);
        } else {
        var3.recycle();
        }

        if (var2.size() >= 1) {
        var17 = ((SEO)var2.get(var2.size() - 1)).getTimelineTo();
        } else {
        var17 = This(var1.getTimelineStart());
        }

        var18 = new SEO(var1.getPath(), var1.getWidth(), var1.getHeight());
        var18.setBlendOneMode(true);
        var18.setAnimationType(iff.MO_ANIMATION_TYPE_MOVE);
        var18.setTimelineRange(var17, This(var1.getTimelineEnd() - var13));
        var18.setFadeInOut(0, 0);
        var18.setShowRectangle(var4, var4, this.This.width, this.This.height);
        var2.add(var18);
        if (var2.size() >= 1) {
        var17 = ((SEO)var2.get(var2.size() - 1)).getTimelineTo();
        } else {
        var17 = This(var1.getTimelineStart());
        }

        var19 = This(var1.getTimelineEnd());
        if (var17 < var19) {
        SEO var20 = new SEO(var1.getPath(), var1.getWidth(), var1.getHeight());
        var20.setBlendOneMode(true);
        var20.setAnimationType(iff.MO_ANIMATION_TYPE_MOVE);
        var20.setTimelineRange(var17, var19);
        var20.setFadeInOut(0, Math.min(var20.getTimelineTo() - var20.getTimelineFrom(), This(var7)));
        var20.setShowRectangle(var4, this.This(var4, var11), this.This.width, this.This.height);
        var2.add(var20);
        }
        } else if (var9 == CaptionAnimationType.MO_ANIMATION_TYPE_MOVE) {
        PointF var23 = var5.getPushStartPointF();
        PointF var24 = var5.getPushEndPointF();
        if (null == var23) {
        var23 = new PointF(var4.centerX() / (float)this.This.width, var4.centerY() / (float)this.This.height);
        }

        if (null == var24) {
        var24 = new PointF(var4.centerX() / (float)this.This.width, var4.centerY() / (float)this.This.height);
        }

        var12 = var5.getInDuration();
        var13 = var5.getOutDuration();
        var14 = var12 + var13 + 2.0F;
        var15 = var14 >= var8;
        if (var15) {
        var12 = var8 * var12 / var14;
        var13 = var8 * var13 / var14;
        }

        var3.setShowRectangle(this.This(var4, var23), var4, this.This.width, this.This.height);
        var16 = This(var1.getTimelineStart() + var12);
        var3.setTimelineRange(This(var1.getTimelineStart()), var16);
        var17 = var3.getTimelineTo() - var3.getTimelineFrom();
        var3.setFadeInOut(Math.min(var17, This(var6)), 0);
        if (var17 > 0) {
        var2.add(var3);
        } else {
        var3.recycle();
        }

        var18 = new SEO(var1.getPath(), var1.getWidth(), var1.getHeight());
        var18.setBlendOneMode(true);
        if (var2.size() >= 1) {
        var19 = ((SEO)var2.get(var2.size() - 1)).getTimelineTo();
        } else {
        var19 = This(var1.getTimelineStart());
        }

        var18.setTimelineRange(var19, This(var1.getTimelineEnd() - var13));
        var18.setFadeInOut(0, 0);
        var18.setAnimationType(iff.MO_ANIMATION_TYPE_MOVE);
        var18.setShowRectangle(var4, var4, this.This.width, this.This.height);
        var2.add(var18);
        if (var2.size() >= 1) {
        var19 = ((SEO)var2.get(var2.size() - 1)).getTimelineTo();
        } else {
        var19 = This(var1.getTimelineStart());
        }

        int var30 = This(var1.getTimelineEnd());
        if (var19 < var30) {
        SEO var21 = new SEO(var1.getPath(), var1.getWidth(), var1.getHeight());
        var21.setBlendOneMode(true);
        var21.setTimelineRange(var19, var30);
        var21.setFadeInOut(0, Math.min(var21.getTimelineTo() - var21.getTimelineFrom(), This(var7)));
        var21.setAnimationType(iff.MO_ANIMATION_TYPE_MOVE);
        RectF var22 = this.This(var4, var24);
        var21.setShowRectangle(var4, var22, this.This.width, this.This.height);
        var2.add(var21);
        }
        } else {
        boolean var26;
        if (var9 == CaptionAnimationType.MO_ANIMATION_TYPE_EXPAND) {
        var10 = var5.getInDuration();
        var11 = 0.0F;
        var12 = var10 + var11 + 2.0F;
        var26 = var12 > var8;
        if (var26) {
        var10 = var8 * var10 / var12;
        var11 = var8 * var11 / var12;
        }

        var3.setAnimationType(iff.MO_ANIMATION_TYPE_EXPAND);
        var3.setShowRectangle(var4, var4, this.This.width, this.This.height);
        int var25 = This(var1.getTimelineStart() + var10);
        var3.setTimelineRange(This(var1.getTimelineStart()), var25);
        int var27 = var3.getTimelineTo() - var3.getTimelineFrom();
        var3.setFadeInOut(Math.min(var27, This(var6)), 0);
        if (var27 > 0) {
        var2.add(var3);
        } else {
        var3.recycle();
        }

        SEO var28 = new SEO(var1.getPath(), var1.getWidth(), var1.getHeight());
        var28.setBlendOneMode(true);
        if (var2.size() >= 1) {
        var17 = ((SEO)var2.get(var2.size() - 1)).getTimelineTo();
        } else {
        var17 = This(var1.getTimelineStart());
        }

        var28.setTimelineRange(var17, This(var1.getTimelineEnd() - var11));
        var28.setFadeInOut(0, 0);
        var28.setAnimationType(iff.MO_ANIMATION_TYPE_MOVE);
        var28.setShowRectangle(var4, var4, this.This.width, this.This.height);
        var2.add(var28);
        if (var2.size() >= 1) {
        var17 = ((SEO)var2.get(var2.size() - 1)).getTimelineTo();
        } else {
        var17 = This(var1.getTimelineStart());
        }

        int var29 = This(var1.getTimelineEnd());
        if (var11 > 0.0F && var17 < var29) {
        SEO var31 = new SEO(var1.getPath(), var1.getWidth(), var1.getHeight());
        var31.setBlendOneMode(true);
        var31.setTimelineRange(var17, var29);
        var31.setFadeInOut(0, Math.min(var31.getTimelineTo() - var31.getTimelineFrom(), This(var7)));
        var31.setAnimationType(iff.MO_ANIMATION_TYPE_EXPAND);
        var31.setShowRectangle(var4, var4, this.This.width, this.This.height);
        var2.add(var31);
        }
        } else if (var9 == CaptionAnimationType.MO_ANIMATION_TYPE_FADE) {
        var3.setTimelineRange(This(var1.getTimelineStart()), This(var1.getTimelineEnd()));
        var10 = var5.getFadeIn();
        var11 = var5.getFadeOut();
        var12 = var10 + var11 + 2.0F;
        var26 = var12 > var8;
        if (var26) {
        var10 = var8 * var10 / var12;
        var11 = var8 * var11 / var12;
        }

        var3.setFadeInOut(This(var10), This(var11));
        var3.setAnimationType(iff.MO_ANIMATION_TYPE_MOVE);
        var3.setShowRectangle(var4, var4, this.This.width, this.This.height);
        if (var3.getTimelineTo() - var3.getTimelineFrom() > 0) {
        var2.add(var3);
        } else {
        var3.recycle();
        }
        }
        }
        } else {
        var3.setTimelineRange(This(var1.getTimelineStart()), This(var1.getTimelineEnd()));
        var3.setFadeInOut(This(var1.getFadeInTime()), This(var1.getFadeOutTime()));
        var3.setShowRectangle(var4, var4, this.This.width, this.This.height);
        if (var3.getTimelineTo() - var3.getTimelineFrom() > 0) {
        var2.add(var3);
        } else {
        var3.recycle();
        }
        }

        return var2;
        }
        }
