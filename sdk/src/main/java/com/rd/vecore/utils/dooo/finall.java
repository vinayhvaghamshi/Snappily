package com.rd.vecore.utils.dooo;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;

import com.rd.vecore.models.AnimationObject;
import com.rd.vecore.models.AspectRatioFitMode;
import com.rd.vecore.models.FlipType;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MediaType;
import com.rd.vecore.models.VisualFilterConfig;
import com.rd.vecore.utils.MiscUtils;
import com.rd.xpk.editor.modal.ImageObject;
import com.rd.xpk.editor.modal.M;
import com.rd.xpk.editor.modal.M.doo;
import com.rd.xpk.editor.modal.M.iff;

import java.util.List;

public class finall {
    public static void This(ImageObject var0, MediaObject var1, AnimationObject var2, AnimationObject var3, Rect var4) {
        if (var1.getMediaType() == MediaType.MEDIA_IMAGE_TYPE && var1.isClearImageDefaultAnimation()) {
            var0.setAnimationType(iff.MO_ANIMATION_TYPE_STATIC);
        }

        RectF var5 = null;
        Rect var6 = null;
        boolean var7 = false;
        RectF var8 = null;
        if (null != var3 && var3.getRectPosition() != null && !var3.getRectPosition().isEmpty()) {
            var8 = var3.getRectPosition();
        } else {
            var8 = var1.getShowRectF();
        }

        if (var8 != null && !var8.isEmpty()) {
            var7 = true;
            var5 = This(var8, var4);
        }

        if (var7) {
            if (var1.getAspectRatioFitMode() == AspectRatioFitMode.KEEP_ASPECTRATIO) {
                var0.setLayoutMode(1);
            } else if (var1.getAspectRatioFitMode() == AspectRatioFitMode.IGNORE_ASPECTRATIO) {
                var0.setLayoutMode(0);
            } else {
                var0.setLayoutMode(2);
            }
        }

        if (var3.getClipRect() == null || var3.getClipRect().isEmpty()) {
            if (var1.getClipRectF() != null && !var1.getClipRectF().isEmpty()) {
                if (!var7) {
                    var0.setLayoutMode(1);
                }

                var6 = This(var1.getClipRectF());
            } else if (var7) {
                int var9 = var1.getWidthInternal();
                int var10 = var1.getHeightInternal();
                if (var1.getAspectRatioFitMode() == AspectRatioFitMode.KEEP_ASPECTRATIO_EXPANDING) {
                    var6 = new Rect();
                    M.getClipSrcRect(var9, var10, var5.width() / var5.height(), var6);
                } else if (var1.getAspectRatioFitMode() == AspectRatioFitMode.KEEP_ASPECTRATIO) {
                    RectF var11 = new RectF();
                    This(var5.width(), var5.height(), (float) var9 / ((float) var10 + 0.0F), var11);
                    var5 = new RectF(var5.left + var11.left, var5.top + var11.top, var5.left + var11.right, var11.bottom + var5.top);
                    var6 = new Rect(0, 0, var9, var10);
                } else {
                    var6 = new Rect(0, 0, var1.getWidth(), var1.getHeight());
                }
            }
        }

        RectF var18 = null;
        if (null != var2.getRectPosition()) {
            var18 = This(var2.getRectPosition(), var4);
        }

        if (null == var18) {
            var18 = This(var1.getShowRectF(), var4);
        }

        if (null != var18) {
            var0.setShowRectangle(var18, var5);
        } else {
            RectF var19 = null;
            if (var1.getShowRectF() != null && var1.getShowRectF().isEmpty()) {
                var19 = This(var1.getShowRectF(), var4);
            }

            if (null != var19 && !var19.isEmpty()) {
                var0.setShowRectangle(var19, var5);
            } else {
                var0.setShowRectangle(var5, var5);
            }
        }

        Rect var20 = var2.clipIsValid() ? This(new RectF(var2.getClipRect())) : new Rect(var6);
        Rect var21 = var3.clipIsValid() ? This(new RectF(var3.getClipRect())) : new Rect(var6);
        var0.setClipRectangle(var20, var21);
        var0.setAngle(var1.getAngleInternal());
        var0.setLayoutMode(0);
        if (var3 != null && null != var3.getAnimationInterpolation()) {
            var0.setAnimationType(iff.MO_ANIMATION_TYPE_MOVE, doo.valueOf(var3.getAnimationInterpolation().ordinal()));
        } else {
            var0.setAnimationType(iff.MO_ANIMATION_TYPE_MOVE);
        }

        if (var1.getIntrinsicDuration() > 0.0F) {
            var0.setIntrinsicDuration((int) (var1.getIntrinsicDuration() * 1000.0F));
        }

        float var12 = var2.getAtTime() * var1.getSpeed();
        float var13 = 0.0F;
        if (var3 != null) {
            var13 = var3.getAtTime() * var1.getSpeed();
        }

        var0.setTimeRange(This(var1.getTrimStart() + var12), This(var1.getTrimStart() + var13));
        if (var0.getTimeEnd() == var0.getTimeStart() && var0.getTimeStart() > 0) {
            var0.setTimeRange(var0.getTimeStart() - 1, var0.getTimeEnd());
        }

        if (var1.getFlipType() == FlipType.FLIP_TYPE_HORIZONTAL) {
            var0.setFlipType(1);
        } else if (var1.getFlipType() == FlipType.FLIP_TYPE_VERTICAL) {
            var0.setFlipType(2);
        } else {
            var0.setFlipType(0);
        }

        if (var1.getTimelineTo() != 0.0F) {
            var0.setTimelineRange(This(var1.getTimelineFrom() + var12), This(var1.getTimelineFrom() + var13));
        } else {
            var0.setTimelineRange(This(var1.getTimelineFrom() + var12), This(var1.getTimelineFrom() + var13));
        }

        List var14 = var3.getVisualFilterConfigList();
        int var16;
        int var22;
        if (null != var14 && var14.size() > 0) {
            var22 = var14.size();

            for (var16 = 0; var16 < var22; ++var16) {
                VisualFilterConfig var17 = (VisualFilterConfig) var14.get(var16);
                var0.addFilterType(var17.getId(), var17.build(), var16 == 0);
            }
        } else {
            List var15 = var1.getFilterList();

            for (var16 = 0; var15 != null && var16 < var15.size(); ++var16) {
                var0.addFilterType(((VisualFilterConfig) var15.get(var16)).getId(), ((VisualFilterConfig) var15.get(var16)).build(), var16 == 0);
            }
        }

        var0.addFilterTypeFinished();
        if (null == var3.getAnchorPoint()) {
            var0.setShowAngle(var2.getRotate(), var3.getRotate());
        } else {
            var0.setShowAngle(var2.getRotate(), var3.getRotate(), var3.getAnchorPoint());
        }

        var1.addBindedImageObjectInternal(var0, (float) var4.width() / ((float) var4.height() + 0.0F));
        var22 = (int) (100.0F - var2.getAlpha() * 100.0F);
        var16 = (int) (100.0F - var3.getAlpha() * 100.0F);
        var0.setFadeInOutMax(var22, var16, var16);
        int var23 = var0.getTimelineTo() - var0.getTimelineFrom();
        var0.setFadeInOut(var23, 0);
        if (null != var1.getMaskObject() && MiscUtils.existsFile((Context) null, var1.getMaskObject().getMediaPath())) {
            var0.setGrayMediaFilePath(var1.getMaskObject().getMediaPath(), 1, 255, (Rect) null);
        }

    }

    static Rect This(RectF var0) {
        Rect var1 = new Rect();
        var1.left = (int) var0.left;
        var1.top = (int) var0.top;
        var1.right = var1.left + MiscUtils.alignValue((int) var0.width(), 2);
        var1.bottom = var1.top + MiscUtils.alignValue((int) var0.height(), 2);
        return var1;
    }

    public static int This(float var0) {
        return (int) (var0 * 1000.0F);
    }

    public static float This(int var0) {
        return (float) var0 / 1000.0F;
    }

    static void This(float var0, float var1, float var2, RectF var3) {
        int var4 = Math.round(var1 * var2);
        if (var0 >= (float) var4) {
            var3.left = (var0 - (float) var4) / 2.0F;
            var3.right = var3.left + (float) var4;
            var3.top = 0.0F;
            var3.bottom = var1;
        } else {
            int var5 = (int) (var0 / var2);
            var3.left = 0.0F;
            var3.right = var0;
            var3.top = (var1 - (float) var5) / 2.0F;
            var3.bottom = var3.top + (float) var5;
        }

    }

    private static RectF This(RectF var0, Rect var1) {
        RectF var2 = null;
        if (var0 != null && !var0.isEmpty()) {
            var2 = new RectF(var0);
            if (var1 != null) {
                int var3 = var1.width();
                int var4 = var1.height();
                var2.set((float) var1.left + (float) var3 * var2.left, (float) var1.top + (float) var4 * var2.top, (float) var1.left + (float) var3 * var2.right, (float) var1.top + (float) var4 * var2.bottom);
            }

            float var5 = var2.width();
            float var6 = var2.height();
            if (var5 < 1.6F || var6 < 1.6F) {
                var2.set(var2.left, var2.top, Math.max(1.6F, var5) + var2.left, var2.top + Math.max(1.6F, var6));
            }
        }

        return var2;
    }
}
