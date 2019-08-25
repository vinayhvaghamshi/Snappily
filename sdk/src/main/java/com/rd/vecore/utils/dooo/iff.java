package com.rd.vecore.utils.dooo;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;

import com.rd.vecore.models.AnimationGroup;
import com.rd.vecore.models.AnimationObject;
import com.rd.vecore.models.AspectRatioFitMode;
import com.rd.vecore.models.FlipType;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MediaType;
import com.rd.vecore.models.MusicFilterType;
import com.rd.vecore.models.PermutationMode;
import com.rd.vecore.models.VisualFilterConfig;
import com.rd.vecore.models.MediaObject.BlendFactorType;
import com.rd.vecore.utils.MiscUtils;
import com.rd.xpk.editor.modal.AudioObject;
import com.rd.xpk.editor.modal.ImageObject;
import com.rd.xpk.editor.modal.M;
import com.rd.xpk.editor.modal.VideoObject;
import com.rd.xpk.editor.modal.VisualM;
import com.rd.xpk.editor.modal.neww;
import com.rd.xpk.editor.modal.M.doo;

import java.util.List;

public class iff {
    private static int This(float var0) {
        return finall.This(var0);
    }

    public static void This(Context var0, ImageObject var1, MediaObject var2, boolean var3, Rect var4, boolean var5) {
        if (var2.getMediaType() == MediaType.MEDIA_IMAGE_TYPE && var2.isClearImageDefaultAnimation()) {
            var1.setAnimationType(com.rd.xpk.editor.modal.M.iff.MO_ANIMATION_TYPE_STATIC);
        }

        RectF var6 = null;
        Rect var7 = null;
        boolean var8 = false;
        neww var13 = null;
        RectF var14;
        float var19;
        if (var2.isShowByRectF()) {
            var14 = var2.getShowRectF();
            AspectRatioFitMode var15 = var2.getAspectRatioFitMode();
            if (var15 == AspectRatioFitMode.KEEP_ASPECTRATIO_EXPANDING) {
                if (null == var14 || var14.isEmpty()) {
                    var14 = new RectF(0.0F, 0.0F, 1.0F, 1.0F);
                }
            } else if (var15 == AspectRatioFitMode.KEEP_ASPECTRATIO && var5 && (null == var14 || var14.isEmpty())) {
                var14 = new RectF(0.0F, 0.0F, 1.0F, 1.0F);
            }

            if (null != var14 && !var14.isEmpty()) {
                var8 = true;
                var6 = This(var14, var4);
            }
        } else {
            var8 = true;
            PointF var9 = This(var2.getLt(), var4);
            PointF var10 = This(var2.getRt(), var4);
            PointF var11 = This(var2.getLb(), var4);
            PointF var12 = This(var2.getRb(), var4);
            var13 = new neww(var9, var10, var11, var12);
            float var18 = Math.min(Math.min(var9.x, var10.x), Math.min(var11.x, var12.x));
            var19 = Math.max(Math.max(var9.x, var10.x), Math.max(var11.x, var12.x));
            float var16 = Math.min(Math.min(var9.y, var10.y), Math.min(var11.y, var12.y));
            float var17 = Math.max(Math.max(var9.y, var10.y), Math.max(var11.y, var12.y));
            var6 = new RectF(var18, var16, var19, var17);
        }

        if (var8) {
            if (var2.getAspectRatioFitMode() == AspectRatioFitMode.KEEP_ASPECTRATIO) {
                var1.setLayoutMode(1);
            } else if (var2.getAspectRatioFitMode() == AspectRatioFitMode.IGNORE_ASPECTRATIO) {
                var1.setLayoutMode(0);
            } else {
                var1.setLayoutMode(2);
            }
        }

        var14 = var2.getClipRectF();
        if (null != var14 && !var14.isEmpty()) {
            if (!var8) {
                var1.setLayoutMode(1);
            } else {
                var1.setLayoutMode(0);
            }

            var7 = new Rect();
            var7.left = (int) var14.left;
            var7.top = (int) var14.top;
            var7.right = var7.left + MiscUtils.alignValue((int) var14.width(), 2);
            var7.bottom = var7.top + MiscUtils.alignValue((int) var14.height(), 2);
        } else if (var8) {
            if (var2.getAspectRatioFitMode() == AspectRatioFitMode.KEEP_ASPECTRATIO_EXPANDING) {
                var7 = new Rect();
                MiscUtils.fixClipRect(var6, var2.getWidth(), var2.getHeight(), var7);
            } else if (var2.getAspectRatioFitMode() == AspectRatioFitMode.KEEP_ASPECTRATIO) {
                RectF var20 = new RectF();
                finall.This(var6.width(), var6.height(), (float) var2.getWidthInternal() / ((float) var2.getHeightInternal() + 0.0F), var20);
                var6 = new RectF(var6.left + var20.left, var6.top + var20.top, var6.left + var20.right, var20.bottom + var6.top);
                var7 = new Rect(0, 0, var2.getWidth(), var2.getHeight());
            } else {
                var7 = new Rect(0, 0, var2.getWidth(), var2.getHeight());
            }
        }

        if (var2.isShowByRectF()) {
            var1.setShowRectangle(var6, var6);
        } else {
            var1.setShowQuad2(var13);
        }

        var1.setClipRectangle(var7, var7);
        var1.setAngle(var2.getAngleInternal());
        if (var2.getIntrinsicDuration() > 0.0F) {
            var1.setIntrinsicDuration(This(var2.getIntrinsicDuration()));
        }

        var1.setTimeRange(This(var2.getTrimStart()), This(var2.getTrimEnd()));
        if (var2.getFlipType() == FlipType.FLIP_TYPE_HORIZONTAL) {
            var1.setFlipType(1);
        } else if (var2.getFlipType() == FlipType.FLIP_TYPE_VERTICAL) {
            var1.setFlipType(2);
        } else {
            var1.setFlipType(0);
        }

        if (var2.getTimelineTo() != 0.0F) {
            var1.setTimelineRange(This(var2.getTimelineFrom()), This(var2.getTimelineTo()));
        }

        var19 = var4 != null && !var4.isEmpty() ? (float) var4.width() / (float) var4.height() : 0.0F;
        if (var3) {
            constt.This(var1, var2, var19);
        } else {
            var2.bindImageObjectInternal(var1, var19);
        }

        int var21 = (int) (100.0F - var2.getAlpha() * 100.0F);
        var1.setFadeInOutMax(-1, -1, var21);
        var1.setBlendEnabled(var2.isBlendEnabled());
        var1.setBlendOneMode(var2.getBlendSrcFactor() == BlendFactorType.BLEND_GL_ONE);
        if (null != var2.getMaskObject() && MiscUtils.existsFile(var0, var2.getMaskObject().getMediaPath())) {
            var1.setGrayMediaFilePath(var2.getMaskObject().getMediaPath(), 1, 255, (Rect) null);
        }

    }

    public static int This(Context var0, List<VisualM> var1, PermutationMode var2, MediaObject var3, int var4, int var5, int var6, boolean var7, boolean var8, Rect var9) {
        int var10 = 0;
        int var11 = This(var3.getIntrinsicDuration());
        ImageObject var12 = new ImageObject(var3.getMediaPath(), var11, var3.getWidthInternal(), var3.getHeightInternal());
        var12.setBackgroundVisiable(var3.isBackgroundVisiable());
        if (var3.isBackgroundVisiable()) {
            var12.setBackgroundFilterType(var3.getBackgroundFilterType(), var3.getBackgroundFilterParam());
        }

        This(var0, var12, var3, var8, var9, var2 == PermutationMode.COMBINATION_MODE);
        if (var2 == PermutationMode.COMBINATION_MODE) {
            var12.setLayoutMode(0);
            var12.setAnimationType(com.rd.xpk.editor.modal.M.iff.MO_ANIMATION_TYPE_STATIC);
            if (var7) {
                var12.setTimelineRange(0, 0);
            } else if (var3.getTimelineFrom() >= 0.0F && var3.getTimelineTo() > var3.getTimelineFrom()) {
                var12.setTimelineRange(This(var3.getTimelineFrom()), This(var3.getTimelineTo()));
            } else {
                var12.setTimelineRange(0, This(var3.getDuration()));
            }
        } else {
            int var13 = var5 - var4;
            if (var5 != 0 && var11 > var13) {
                var12.setTimeRange(0, var13);
            }

            if (var7) {
                var12.setTimelineRange(0, 0);
            } else if (var3.getTimelineFrom() >= 0.0F && var3.getTimelineTo() > var3.getTimelineFrom()) {
                var12.setTimelineRange(This(var3.getTimelineFrom()), This(var3.getTimelineTo()));
            } else {
                var12.setTimelineRange(0, 0);
            }

            float var14 = var3.getLineDuration();
            var10 = (var14 > 0.0F ? This(var14) : var12.getIntrinsicDuration()) - var6;
        }

        var1.add(var12);
        return var10;
    }

    public static int This(Context var0, List<VisualM> var1, List<VideoObject> var2, PermutationMode var3, MediaObject var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10, Rect var11, MusicFilterType var12) {
        int var13 = This(var4.getIntrinsicDuration());
        VideoObject var14 = new VideoObject(var4.getMediaPath(), var13, var4.getWidthInternal(), var4.getHeightInternal(), var4.isHasAudio());
        This(var0, var14, var4, var9, var11, var3 == PermutationMode.COMBINATION_MODE);
        var14.setSpeed(var4.getSpeed());
        var14.setBackgroundVisiable(var4.isBackgroundVisiable());
        if (var4.isBackgroundVisiable()) {
            var14.setBackgroundFilterType(var4.getBackgroundFilterType(), var4.getBackgroundFilterParam());
        }

        var14.setMixFactor(var4.getMixFactor());
        var14.setSpeed(var4.getSpeed());
        var14.enableForceSW(var4.isForceSWDecoder());
        var14.setAudioType(var4.isIndependentMixFactor() ? 2 : 0);
        float var15;
        if (var3 == PermutationMode.COMBINATION_MODE) {
            var14.setLayoutMode(0);
            var14.setAnimationType(com.rd.xpk.editor.modal.M.iff.MO_ANIMATION_TYPE_STATIC);
            if (var8) {
                var14.setTimelineRange(0, 0);
            } else {
                var15 = var4.getLineDuration();
                if (var15 > 0.0F) {
                    var14.setTimelineRange(This(var4.getTimelineFrom()), This(var4.getTimelineTo()));
                    var14.setTimeRange(This(var4.getTrimStart()), This(var4.getTrimStart() + var15));
                } else {
                    var14.setTimelineRange(0, This(var4.getDuration()));
                }
            }
        } else if (var8) {
            var14.setTimelineRange(0, 0);
        } else {
            var15 = var4.getLineDuration();
            if (var15 > 0.0F) {
                var14.setTimelineRange(This(var4.getTimelineFrom()), This(var4.getTimelineTo()));
                var14.setTimeRange(This(var4.getTrimStart()), This(var4.getTrimStart() + var15));
            } else {
                var14.setTimelineRange(0, 0);
            }
        }

        if (var6 != 0 && var5 + var14.getDuration() > var6) {
            var14.setTimeRange(var14.getTimeStart(), var14.getTimeStart() + var6 - var5);
        }

        if (var4.isHasAudio()) {
            var14.setAudioMute(var4.isAudioMute());
            if (!var4.isAudioMute()) {
                var14.setAudioType(2);
                This(var14, var4, var12);
                var14.setMixFactor(var4.getMixFactor());
                var2.add(var14);
            }
        }

        int var16 = 0;
        if (var3 == PermutationMode.LINEAR_MODE) {
            var16 += var14.getDuration() - var7;
        }

        var1.add(var14);
        return var16;
    }

    public static int This(List<VisualM> var0, PermutationMode var1, MediaObject var2, AnimationGroup var3, int var4, int var5, boolean var6, int var7, int var8, Rect var9) {
        int var10 = 0;
        List var11 = var3.getAnimationObjectList();
        int var12 = var11.size();
        AnimationObject var13 = null;
        AnimationObject var14 = null;
        byte var15 = 0;
        var13 = (AnimationObject) var11.get(0);
        if (var13.getAtTime() == 0.0F) {
            var15 = 1;
            var14 = var13;
        } else {
            var14 = new AnimationObject(0.0F);
        }

        boolean var16 = false;

        float var18;
        for (int var17 = var15; var17 < var12; ++var17) {
            var13 = (AnimationObject) var11.get(var17);
            var18 = var2.getLineDuration();
            if (var13.getAtTime() <= 0.0F || var18 > 0.0F && var13.getAtTime() > var18) {
                Log.e("ApplyTimeEffectHandler", "createRectFImage: please check Image AnimationObject.setAtTime(float)！" + var13 + "  " + var2.getTimelineFrom() + "<>" + var2.getTimelineTo() + "   " + var18);
                break;
            }

            ImageObject var19 = new ImageObject(var2.getMediaPath(), (int) (var2.getIntrinsicDuration() * 1000.0F), var2.getWidthInternal(), var2.getHeightInternal());
            finall.This(var19, var2, var14, var13, var9);
            var19.setBackgroundVisiable(var2.isBackgroundVisiable());
            if (var2.isBackgroundVisiable()) {
                var19.setBackgroundFilterType(var2.getBackgroundFilterType(), var2.getBackgroundFilterParam());
            }

            if (var1 == PermutationMode.COMBINATION_MODE) {
                if (This(var19, var2, var3, var14, var13, var6)) {
                    var16 = true;
                    break;
                }
            } else {
                int var20 = var4 - var7;
                if (var4 != 0 && var19.getIntrinsicDuration() > var20) {
                    var19.setTimeRange(0, var20);
                }

                if (var6) {
                    var19.setTimelineRange(This(var14.getAtTime()), This(var13.getAtTime()));
                } else if (var2.getLineDuration() > 0.0F) {
                    var19.setTimelineRange(This(var2.getTimelineFrom() + var14.getAtTime()), This(var2.getTimelineFrom() + var13.getAtTime()));
                } else {
                    var19.setTimelineRange(var8 + This(var14.getAtTime()), var8 + This(var13.getAtTime()));
                }

                float var21 = var13.getAtTime() - var14.getAtTime();
                var10 += (var21 > 0.0F ? This(var21) : var19.getIntrinsicDuration()) - var5;
            }

            var0.add(var19);
            var14 = var13;
        }

        float var23 = ((AnimationObject) var11.get(var12 - 1)).getAtTime();
        var18 = var3.getLineDuration();
        float var24 = var2.getLineDuration();
        var24 = var24 > 0.0F ? var24 : var2.getIntrinsicDuration();
        var18 = var18 > 0.0F ? var18 : var24;
        if (!var16 && var23 > 0.0F && var23 < var18) {
            var13 = new AnimationObject(var18);
            ImageObject var25 = new ImageObject(var2.getMediaPath(), This(var2.getIntrinsicDuration()), var2.getWidthInternal(), var2.getHeightInternal());
            finall.This(var25, var2, var14, var13, var9);
            var25.setBackgroundVisiable(var2.isBackgroundVisiable());
            if (var2.isBackgroundVisiable()) {
                var25.setBackgroundFilterType(var2.getBackgroundFilterType(), var2.getBackgroundFilterParam());
            }

            var16 = false;
            if (var1 == PermutationMode.COMBINATION_MODE) {
                var16 = This(var25, var2, var3, var14, var13, var6);
            } else {
                int var26 = var4 - var7;
                if (var4 != 0 && var25.getIntrinsicDuration() > var26) {
                    var25.setTimeRange(0, var26);
                }

                if (var6) {
                    var25.setTimelineRange(This(var14.getAtTime()), This(var13.getAtTime()));
                } else if (var2.getLineDuration() > 0.0F) {
                    var25.setTimelineRange(This(var2.getTimelineFrom() + var14.getAtTime()), This(var2.getTimelineFrom() + var13.getAtTime()));
                } else {
                    var25.setTimelineRange(var8 + This(var14.getAtTime()), var8 + This(var13.getAtTime()));
                }

                float var22 = var13.getAtTime() - var14.getAtTime();
                var10 += (var22 > 0.0F ? This(var22) : var25.getIntrinsicDuration()) - var5;
            }

            if (!var16) {
                var0.add(var25);
            }
        }

        return var10;
    }

    private static boolean This(ImageObject var0, MediaObject var1, AnimationGroup var2, AnimationObject var3, AnimationObject var4, boolean var5) {
        boolean var6 = false;
        float var7 = var1.getTimelineTo() - var1.getTimelineFrom();
        float var8 = var2.getLineFrom();
        float var9 = var2.getLineTo();
        float var10;
        float var11;
        if (var8 >= 0.0F && var8 < var9 && var9 <= var7) {
            if (var5) {
                var10 = var8;
                var11 = Math.min(var7, var9);
            } else {
                var10 = var1.getTimelineFrom() + var8;
                var11 = Math.min(var1.getTimelineTo(), var1.getTimelineFrom() + var9);
            }

            float var12 = var10 + var3.getAtTime();
            float var13 = Math.min(var11, var10 + var4.getAtTime());
            if (var12 >= var11) {
                var6 = true;
                Log.e("ApplyTimeEffectHandler", "fixImageCombination: exception: target childAnimMedia:" + var12 + "<>" + var13 + "  group:" + var10 + "<>" + var11 + " " + var2 + " parentMedia :" + var1.getTimelineFrom() + "<>" + var1.getTimelineTo() + " object:" + var4);
                return var6;
            }

            var0.setTimelineRange(This(var12), This(var13));
        } else if (var1.getTimelineFrom() < var1.getTimelineTo()) {
            var10 = var1.getTimelineFrom() + var3.getAtTime();
            var11 = Math.min(var1.getTimelineTo(), var1.getTimelineFrom() + var4.getAtTime());
            if (var10 >= var1.getTimelineTo()) {
                var6 = true;
                Log.e("ApplyTimeEffectHandler", "fixImageCombination:xx exception:  target childAnimMedia 222:" + var10 + "<>" + var11 + "  group:" + var2 + " parentMedia :" + var1.getTimelineFrom() + "<>" + var1.getTimelineTo() + " object:" + var4 + " start:" + var3);
                return var6;
            }

            if (var5) {
                var0.setTimelineRange(This(var3.getAtTime()), This(var4.getAtTime()));
            } else {
                var0.setTimelineRange(This(var10), This(var11));
            }
        } else {
            var0.setTimelineRange(This(var3.getAtTime()), This(var4.getAtTime()));
        }

        return false;
    }

    public static int This(List<VisualM> var0, List<VideoObject> var1, PermutationMode var2, MediaObject var3, AnimationGroup var4, int var5, int var6, int var7, boolean var8, int var9, Rect var10) {
        int var11 = 0;
        List var12 = var4.getAnimationObjectList();
        int var13 = var12.size();
        AnimationObject var14 = null;
        AnimationObject var15 = null;
        byte var16 = 0;
        var14 = (AnimationObject) var12.get(0);
        if (var14.getAtTime() == 0.0F) {
            var16 = 1;
            var15 = var14;
        } else {
            var15 = new AnimationObject(0.0F);
        }

        boolean var17 = false;

        for (int var18 = var16; var18 < var13; ++var18) {
            var14 = (AnimationObject) var12.get(var18);
            if (var14.getAtTime() <= 0.0F) {
                Log.e("ApplyTimeEffectHandler", "createRectFVideo: please check video AnimationObject.setAtTime(float)！");
                break;
            }

            VideoObject var19 = new VideoObject(var3.getMediaPath(), (int) (var3.getDuration() * 1000.0F), var3.getWidthInternal(), var3.getHeightInternal(), var3.isHasAudio());
            finall.This(var19, var3, var15, var14, var10);
            var19.setBackgroundVisiable(var3.isBackgroundVisiable());
            if (var3.isBackgroundVisiable()) {
                var19.setBackgroundFilterType(var3.getBackgroundFilterType(), var3.getBackgroundFilterParam());
            }

            var19.setMixFactor(var3.getMixFactor());
            var19.setSpeed(var3.getSpeed());
            var19.enableForceSW(var3.isForceSWDecoder());
            var19.setAudioType(var3.isIndependentMixFactor() ? 2 : 0);
            if (var2 == PermutationMode.COMBINATION_MODE) {
                if (This(var19, var3, var4, var15, var14, var8)) {
                    var17 = true;
                    break;
                }
            } else {
                if (var8) {
                    var19.setTimelineRange(This(var15.getAtTime()), This(var14.getAtTime()));
                } else if (var3.getLineDuration() > 0.0F) {
                    var19.setTimelineRange(This(var3.getTimelineFrom() + var15.getAtTime()), This(var3.getTimelineFrom() + var14.getAtTime()));
                } else {
                    var19.setTimelineRange(var9 + This(var15.getAtTime()), var9 + This(var14.getAtTime()));
                }

                var11 += var19.getTimelineTo() - var19.getTimelineFrom() - var7;
            }

            if (var6 != 0 && var5 + var19.getDuration() > var6) {
                var19.setTimeRange(var19.getTimeStart(), var19.getTimeStart() + var6 - var5);
            }

            var0.add(var19);
            if (var3.isHasAudio()) {
                if (!var4.isAudioMute()) {
                    var19.setAudioMute(var3.isAudioMute());
                    if (!var3.isAudioMute()) {
                        var19.setMixFactor(var3.getMixFactor());
                        var1.add(var19);
                    }
                } else {
                    var19.setAudioMute(true);
                }
            }

            var15 = var14;
        }

        float var22 = ((AnimationObject) var12.get(var13 - 1)).getAtTime();
        float var23 = var4.getLineDuration();
        float var20 = var3.getLineDuration() > 0.0F ? var3.getLineDuration() : var3.getDuration();
        var23 = var23 > 0.0F ? var23 : var20;
        if (!var17 && var22 > 0.0F && var22 < var23) {
            if (var23 > 0.0F) {
                var14 = new AnimationObject(Math.min(var3.getLineDuration(), var4.getLineTo()));
            } else {
                var14 = new AnimationObject(var3.getDuration());
            }

            if (var14.getAtTime() > 0.0F) {
                VideoObject var21 = new VideoObject(var3.getMediaPath(), (int) (var20 * 1000.0F), var3.getWidthInternal(), var3.getHeightInternal(), var3.isHasAudio());
                finall.This(var21, var3, var15, var14, var10);
                var21.setBackgroundVisiable(var3.isBackgroundVisiable());
                if (var3.isBackgroundVisiable()) {
                    var21.setBackgroundFilterType(var3.getBackgroundFilterType(), var3.getBackgroundFilterParam());
                }

                var21.setMixFactor(var3.getMixFactor());
                var21.setSpeed(var3.getSpeed());
                var21.enableForceSW(var3.isForceSWDecoder());
                var21.setAudioType(var3.isIndependentMixFactor() ? 2 : 0);
                if (var2 == PermutationMode.COMBINATION_MODE) {
                    var17 = This(var21, var3, var4, var15, var14, var8);
                } else {
                    if (var8) {
                        var21.setTimelineRange(This(var15.getAtTime()), This(var14.getAtTime()));
                    } else if (var3.getLineDuration() > 0.0F) {
                        var21.setTimelineRange(This(var3.getTimelineFrom() + var15.getAtTime()), This(var3.getTimelineFrom() + var14.getAtTime()));
                    } else {
                        var21.setTimelineRange(var9 + This(var15.getAtTime()), var9 + This(var14.getAtTime()));
                    }

                    var11 += var21.getTimelineTo() - var21.getTimelineFrom() - var7;
                }

                if (var6 != 0 && var5 + var21.getDuration() > var6) {
                    var21.setTimeRange(var21.getTimeStart(), var21.getTimeStart() + var6 - var5);
                }

                if (!var17) {
                    var0.add(var21);
                    if (var3.isHasAudio()) {
                        if (!var4.isAudioMute()) {
                            var21.setAudioMute(var3.isAudioMute());
                            if (!var3.isAudioMute()) {
                                var21.setMixFactor(var3.getMixFactor());
                                var1.add(var21);
                            }
                        } else {
                            var21.setAudioMute(true);
                        }
                    }
                }
            }
        }

        return var11;
    }

    public static int thing(List<VisualM> var0, PermutationMode var1, MediaObject var2, AnimationGroup var3, int var4, int var5, boolean var6, int var7, int var8, Rect var9) {
        int var10 = 0;
        ImageObject var11 = new ImageObject(var2.getMediaPath(), This(var2.getIntrinsicDuration()), var2.getWidthInternal(), var2.getHeightInternal());
        This(var11, var2, var3, var9);
        var11.setBackgroundVisiable(var2.isBackgroundVisiable());
        if (var2.isBackgroundVisiable()) {
            var11.setBackgroundFilterType(var2.getBackgroundFilterType(), var2.getBackgroundFilterParam());
        }

        float var13;
        if (var1 == PermutationMode.COMBINATION_MODE) {
            var11.setLayoutMode(0);
            float var12 = var3.getLineFrom();
            var13 = var3.getLineTo();
            if (var12 >= 0.0F && var12 < var13 && var13 <= var2.getTimelineTo() - var2.getTimelineFrom()) {
                if (var6) {
                    var11.setTimelineRange(This(var12), This(var13));
                } else {
                    var11.setTimelineRange(This(var2.getTimelineFrom() + var12), This(var2.getTimelineFrom() + var13));
                }
            } else if (var2.getLineDuration() > 0.0F) {
                if (var6) {
                    var11.setTimelineRange(0, 0);
                } else {
                    var11.setTimelineRange(This(var2.getTimelineFrom()), This(var2.getTimelineTo()));
                }
            } else if (var6) {
                var11.setTimelineRange(0, 0);
            } else {
                var11.setTimelineRange(0, This(var2.getDuration()));
            }
        } else {
            int var14 = var4 - var7;
            if (var4 != 0 && var11.getIntrinsicDuration() > var14) {
                var11.setTimeRange(0, var14);
            }

            if (var6) {
                var11.setTimelineRange(0, var11.getIntrinsicDuration());
            } else if (var2.getLineDuration() > 0.0F) {
                var11.setTimelineRange(This(var2.getTimelineFrom()), This(var2.getTimelineTo()));
            } else {
                var11.setTimelineRange(var8, var8 + var11.getDuration());
            }

            var13 = var2.getLineDuration();
            var10 += (var13 > 0.0F ? This(var13) : var11.getIntrinsicDuration()) - var5;
        }

        Log.e("ApplyTimeEffectHandler", var1 + " createPointFImage: nTimelineTotal:" + var10 + " trim:" + var11.getTimeStart() + "<>" + var11.getTimeEnd() + ">>line:>" + var11.getTimelineFrom() + " < >" + var11.getTimelineTo() + ">>mo.line:" + var2.getTimelineFrom() + "<>" + var2.getTimelineTo() + ">>" + var11.getIntrinsicDuration());
        var0.add(var11);
        return var10;
    }

    public static int thing(List<VisualM> var0, List<VideoObject> var1, PermutationMode var2, MediaObject var3, AnimationGroup var4, int var5, int var6, int var7, boolean var8, int var9, Rect var10) {
        int var11 = 0;
        VideoObject var12 = new VideoObject(var3.getMediaPath(), (int) (var3.getIntrinsicDuration() * 1000.0F), var3.getWidthInternal(), var3.getHeightInternal(), var3.isHasAudio());
        This(var12, var3, var4, var10);
        var12.setSpeed(var3.getSpeed());
        var12.setBackgroundVisiable(var3.isBackgroundVisiable());
        if (var3.isBackgroundVisiable()) {
            var12.setBackgroundFilterType(var3.getBackgroundFilterType(), var3.getBackgroundFilterParam());
        }

        var12.setMixFactor(var3.getMixFactor());
        var12.setSpeed(var3.getSpeed());
        var12.enableForceSW(var3.isForceSWDecoder());
        var12.setAudioType(var3.isIndependentMixFactor() ? 2 : 0);
        if (var2 == PermutationMode.COMBINATION_MODE) {
            var12.setLayoutMode(0);
            float var13 = var4.getLineFrom();
            float var14 = var4.getLineTo();
            if (var13 >= 0.0F && var13 < var14 && var14 <= var3.getTimelineTo() - var3.getTimelineFrom()) {
                var12.setTimelineRange(This(var3.getTimelineFrom() + var13), This(var3.getTimelineFrom() + var14));
            } else if (var3.getTimelineFrom() >= 0.0F && var3.getTimelineTo() > var3.getTimelineFrom()) {
                var12.setTimelineRange(This(var3.getTimelineFrom()), This(var3.getTimelineTo()));
            } else {
                var12.setTimelineRange(0, This(var3.getDuration()));
            }
        } else if (var8) {
            var12.setTimelineRange(0, var12.getIntrinsicDuration());
        } else if (var3.getLineDuration() > 0.0F) {
            var12.setTimelineRange(This(var3.getTimelineFrom()), This(var3.getTimelineTo()));
        } else {
            var12.setTimelineRange(var9, var9 + var12.getDuration());
        }

        if (var6 != 0 && var5 + var12.getDuration() > var6) {
            var12.setTimeRange(var12.getTimeStart(), var12.getTimeStart() + var6 - var5);
        }

        var0.add(var12);
        if (var3.isHasAudio()) {
            if (!var4.isAudioMute()) {
                var12.setAudioMute(var3.isAudioMute());
                if (!var3.isAudioMute()) {
                    var12.setMixFactor(var3.getMixFactor());
                    var1.add(var12);
                }
            } else {
                var12.setAudioMute(true);
            }
        }

        if (var2 == PermutationMode.LINEAR_MODE) {
            var11 += var12.getDuration();
        }

        return var11;
    }

    private static void This(ImageObject var0, MediaObject var1, AnimationGroup var2, Rect var3) {
        if (var1.getMediaType() == MediaType.MEDIA_IMAGE_TYPE && var1.isClearImageDefaultAnimation()) {
            var0.setAnimationType(com.rd.xpk.editor.modal.M.iff.MO_ANIMATION_TYPE_STATIC);
        }

        List var8 = var2.getAnimationObjectList();
        AnimationObject var9 = (AnimationObject) var8.get(0);
        PointF var4 = This(var9.getLt(), var3);
        PointF var6 = This(var9.getRt(), var3);
        PointF var5 = This(var9.getLb(), var3);
        PointF var7 = This(var9.getRb(), var3);
        neww var10 = new neww(var4, var6, var5, var7);
        int var11 = (int) (100.0F - var9.getAlpha() * 100.0F);
        var0.addShowQuad2AndTime(var10, This(var9.getAtTime()), var11);
        float var12 = Math.min(Math.min(var4.x, var6.x), Math.min(var5.x, var7.x));
        float var13 = Math.max(Math.max(var4.x, var6.x), Math.max(var5.x, var7.x));
        float var14 = Math.min(Math.min(var4.y, var6.y), Math.min(var5.y, var7.y));
        float var15 = Math.max(Math.max(var4.y, var6.y), Math.max(var5.y, var7.y));
        RectF var16 = new RectF(var12, var14, var13, var15);
        Rect var17 = null;
        boolean var18 = true;
        if (var1.getClipRectF() != null && !var1.getClipRectF().isEmpty()) {
            if (!var18) {
                var0.setLayoutMode(1);
            }

            var17 = finall.This(var1.getClipRectF());
        } else if (var18) {
            if (var1.getAspectRatioFitMode() == AspectRatioFitMode.KEEP_ASPECTRATIO_EXPANDING) {
                var17 = new Rect();
                M.getClipSrcRect(var1.getWidthInternal(), var1.getHeightInternal(), var16.width() / var16.height(), var17);
            } else if (var1.getAspectRatioFitMode() == AspectRatioFitMode.KEEP_ASPECTRATIO) {
                RectF var19 = new RectF();
                finall.This(var16.width(), var16.height(), (float) var1.getWidthInternal() / ((float) var1.getHeightInternal() + 0.0F), var19);
                var17 = new Rect(0, 0, var1.getWidthInternal(), var1.getHeightInternal());
            } else {
                var17 = new Rect(0, 0, var1.getWidth(), var1.getHeight());
            }
        }

        int var33 = var8.size();
        float var20 = var1.getLineDuration();
        float var21 = var2.getLineDuration();
        float var22 = var21 > 0.0F ? var21 : (var20 > 0.0F ? var20 : var1.getDuration());
        float var23 = ((AnimationObject) var8.get(var33 - 1)).getAtTime() * var1.getSpeed();
        AnimationObject var24 = null;

        for (int var25 = 1; var25 < var33; ++var25) {
            var9 = (AnimationObject) var8.get(var25);
            var4 = This(var9.getLt(), var3);
            var6 = This(var9.getRt(), var3);
            var5 = This(var9.getLb(), var3);
            var7 = This(var9.getRb(), var3);
            var10 = new neww(var4, var6, var5, var7);
            var11 = (int) (100.0F - var9.getAlpha() * 100.0F);
            if (var9.getAtTime() <= var22) {
                var24 = var9;
                var23 = var9.getAtTime() * var1.getSpeed();
                var0.addShowQuad2AndTime(var10, This(var9.getAtTime()), var11);
            } else {
                Log.e("ApplyTimeEffectHandler", "buildMediaByAnimPointF: time error： atTime:" + var9.getAtTime() + ">> mo:" + var1.getIntrinsicDuration() + ">>" + var22);
            }
        }

        AnimationObject var34 = (AnimationObject) var8.get(0);
        Rect var26 = null != var34 && var34.clipIsValid() ? finall.This(new RectF(var34.getClipRect())) : new Rect(var17);
        Rect var27 = null != var24 && var24.clipIsValid() ? finall.This(new RectF(var24.getClipRect())) : new Rect(var17);
        var0.setClipRectangle(var26, var27);
        var0.setAngle(var1.getAngleInternal());
        var0.setLayoutMode(0);
        if (var9 != null && null != var9.getAnimationInterpolation()) {
            var0.setAnimationType(com.rd.xpk.editor.modal.M.iff.MO_ANIMATION_TYPE_MOVE, doo.valueOf(var9.getAnimationInterpolation().ordinal()));
        } else {
            var0.setAnimationType(com.rd.xpk.editor.modal.M.iff.MO_ANIMATION_TYPE_MOVE);
        }

        if (!(var0 instanceof VideoObject) && var1.getIntrinsicDuration() > 0.0F) {
            var0.setIntrinsicDuration((int) (var1.getIntrinsicDuration() * 1000.0F));
        }

        float var28 = ((AnimationObject) var8.get(0)).getAtTime() * var1.getSpeed();
        if (var2.getTrimStart() < var2.getTrimEnd() && var2.getTrimEnd() <= var1.getDuration()) {
            var0.setTimeRange(This(var1.getTrimStart() + var28 + var2.getTrimStart()), This(var1.getTrimStart() + var23 + var2.getTrimEnd()));
        } else {
            var0.setTimeRange(This(var1.getTrimStart() + var28), This(var1.getTrimEnd()));
        }

        if (var1.getFlipType() == FlipType.FLIP_TYPE_HORIZONTAL) {
            var0.setFlipType(1);
        } else if (var1.getFlipType() == FlipType.FLIP_TYPE_VERTICAL) {
            var0.setFlipType(2);
        } else {
            var0.setFlipType(0);
        }

        List var29 = ((AnimationObject) var8.get(var33 - 1)).getVisualFilterConfigList();
        int var31;
        int var35;
        if (null != var29 && var29.size() > 0) {
            var35 = var29.size();

            for (var31 = 0; var31 < var35; ++var31) {
                VisualFilterConfig var32 = (VisualFilterConfig) var29.get(var31);
                var0.addFilterType(var32.getId(), var32.build(), var31 == 0);
            }
        } else {
            List var30 = var1.getFilterList();

            for (var31 = 0; var30 != null && var31 < var30.size(); ++var31) {
                var0.addFilterType(((VisualFilterConfig) var30.get(var31)).getId(), ((VisualFilterConfig) var30.get(var31)).build(), var31 == 0);
            }
        }

        var0.addFilterTypeFinished();
        var1.addBindedImageObjectInternal(var0, (float) var3.width() / (float) var3.height());
        var35 = var0.getTimelineTo() - var0.getTimelineFrom();
        var0.setFadeInOut(var35, 0);
        if (null != var1.getMaskObject() && MiscUtils.existsFile((Context) null, var1.getMaskObject().getMediaPath())) {
            var0.setGrayMediaFilePath(var1.getMaskObject().getMediaPath(), 1, 255, (Rect) null);
        }

    }

    public static PointF This(PointF var0, Rect var1) {
        return null != var0 && var1 != null ? new PointF((float) var1.left + var0.x * (float) var1.width(), (float) var1.top + var0.y * (float) var1.height()) : null;
    }

    private static RectF This(RectF var0, Rect var1) {
        if (null != var0 && var1 != null) {
            int var2 = var1.width();
            int var3 = var1.height();
            return new RectF((float) var1.left + (float) var2 * var0.left, (float) var1.top + (float) var3 * var0.top, (float) var1.left + (float) var2 * var0.right, (float) var1.top + (float) var3 * var0.bottom);
        } else {
            return null;
        }
    }

    public static void This(AudioObject var0, MediaObject var1, MusicFilterType var2) {
        MusicFilterType var3 = var1.getMusicFilterType();
        if (null == var3) {
            var3 = var2;
        }

        if (null != var3) {
            var0.setAudioFilterType(var3.ordinal());
        } else {
            var0.setAudioFilterType(MusicFilterType.MUSIC_FILTER_NORMAL.ordinal());
        }

    }

    public static void This(VideoObject var0, MediaObject var1, MusicFilterType var2) {
        MusicFilterType var3 = var1.getMusicFilterType();
        if (null == var3) {
            var3 = var2;
        }

        if (null != var3) {
            var0.setAudioFilterType(var3.ordinal());
        } else {
            var0.setAudioFilterType(MusicFilterType.MUSIC_FILTER_NORMAL.ordinal());
        }

    }
}
