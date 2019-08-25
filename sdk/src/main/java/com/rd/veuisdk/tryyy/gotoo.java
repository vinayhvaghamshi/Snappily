package com.rd.veuisdk.tryyy;

import android.graphics.Rect;
import android.graphics.RectF;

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

class gotoo {
    private static RectF This;
    private static float thing = 1.0F;
    private static float of = 1.0F;

    public static void This(Scene var0, float var1) {
        var0.setPermutationMode(PermutationMode.COMBINATION_MODE);
        if (var1 == 1.7777778F) {
            thing = 0.56666666F;
            of = 1.0F;
        } else if (var1 == 0.56666666F) {
            thing = 1.0F;
            of = 0.56666666F;
        } else {
            thing = 1.0F;
            of = 1.0F;
        }

        This = charr.This(var1);
        ArrayList var2 = new ArrayList();
        var2.addAll(var0.getAllMedia());
        int var3 = var2.size();
        var0.getAllMedia().clear();
        float var4 = 0.0F;
        float var5 = 5.0F;
        boolean var6 = false;
        boolean var7 = true;
        ArrayList var8 = new ArrayList();

        int var9;
        for (var9 = 0; var9 < var3; ++var9) {
            MediaObject var10 = (MediaObject) var2.get(var9);
            float var11 = 0.0F;
            if (var9 == 0) {
                var10.setTimelineRange(var4, var4 + 5.0F);
                var11 = var10.getLineDuration();
                if (var10.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                    thing(var10, var11, var7);
                    var7 = !var7;
                } else {
                    This(var10, var11);
                }

                var8.add(var10);
            } else if (var9 == var3 - 1 && var9 > 1) {
                var4 -= 0.0F;
                var10.setTimelineRange(var4, var4 + 5.0F);
                var11 = var10.getTimelineTo() - var10.getTimelineFrom();
                mine(var10, var11);
                var8.add(var10);
            } else {
                int var12 = var9 % 14;
                if (var12 == 1) {
                    var4 -= 0.5F;
                    var10.setTimelineRange(var4, var4 + 5.0F);
                    var11 = var10.getTimelineTo() - var10.getTimelineFrom();
                    of(var10, var11);
                    var8.add(var10);
                } else {
                    MediaObject var13;
                    if (var12 == 2) {
                        var4 -= 0.25F;
                        var13 = ((MediaObject) var2.get(var9 - 1)).clone();
                        var13.clearAnimationGroup();
                        var13.setTimelineRange(var4, var4 + 5.0F);
                        var11 = var13.getTimelineTo() - var13.getTimelineFrom();
                        var13.setAnimationList(darkness(var13, var11));
                        var8.add(var13);
                        var10.setTimelineRange(var4, var4 + 5.0F);
                        var11 = var10.getTimelineTo() - var10.getTimelineFrom();
                        I(var10, var11);
                        var8.add(var10);
                    } else if (var12 == 3) {
                        var4 -= 0.25F;
                        var13 = ((MediaObject) var2.get(var9 - 3)).clone();
                        var13.clearAnimationGroup();
                        var13.setTimelineRange(var4, var4 + 4.0F);
                        var11 = var13.getTimelineTo() - var13.getTimelineFrom();
                        var13.setAnimationList(thing(var13, var11));
                        var8.add(var13);
                        var10.setTimelineRange(var4, var4 + 5.0F);
                        var11 = var10.getTimelineTo() - var10.getTimelineFrom();
                        var10.setTimelineRange(var4, var4 + 5.0F);
                        This(var10, var11);
                        var8.add(var10);
                    } else if (var12 == 4) {
                        if (var10.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                            var4 -= 0.5F;
                            var10.setTimelineRange(var4, var4 + 5.0F);
                            var11 = var10.getTimelineTo() - var10.getTimelineFrom();
                            of(var10, var11, var7);
                            var7 = !var7;
                        } else {
                            var4 -= 0.5F;
                            var10.setTimelineRange(var4, var4 + 5.0F);
                            var11 = var10.getTimelineTo() - var10.getTimelineFrom();
                            This(var10, var11, var9 == 1 ? new VisualFilterConfig(1) : null);
                        }

                        var8.add(var10);
                    } else {
                        if (var12 == 5) {
                            var4 -= 0.0F;
                            var10.setTimelineRange(var4, var4 + 5.0F);
                            var11 = var10.getTimelineTo() - var10.getTimelineFrom();
                            acknowledge(var10, var11);
                        } else if (var12 == 6) {
                            if (var9 <= var3 - 2) {
                                --var4;
                                var13 = (MediaObject) var2.get(var9 + 1);
                                var13.setTimelineRange(var4, var4 + 10.0F);
                                This(var13, 5.0F, 5.0F, 1);
                                var8.add(var13);
                                var10.setTimelineRange(var4, var4 + 5.0F);
                                var11 = var10.getTimelineTo() - var10.getTimelineFrom();
                                This(var10, var11, 0.0F, 0);
                                var11 = var13.getTimelineTo() - var13.getTimelineFrom();
                                ++var9;
                            } else {
                                var10.setTimelineRange(var4, var4 + 5.0F);
                                var11 = var10.getTimelineTo() - var10.getTimelineFrom();
                                This(var10, var11, 0.0F, 0);
                            }
                        } else if (var12 != 7) {
                            if (var12 == 8) {
                                var4 -= 0.25F;
                                if (var9 <= var3 - 2) {
                                    var13 = (MediaObject) var2.get(var9 + 1);
                                    if (var13.getMediaType() == MediaType.MEDIA_IMAGE_TYPE) {
                                        var13.setTimelineRange(var4, var4 + 5.0F);
                                        var11 = var13.getTimelineTo() - var13.getTimelineFrom();
                                        The(var13, var11);
                                        var8.add(var13);
                                        ++var9;
                                        var10.setTimelineRange(var4, var4 + 5.0F);
                                        var11 = var10.getTimelineTo() - var10.getTimelineFrom();
                                        From(var10, var11);
                                    } else {
                                        var10.setTimelineRange(var4, var4 + 5.0F);
                                        var11 = var10.getTimelineTo() - var10.getTimelineFrom();
                                        of(var10, var11, false);
                                        var8.add(var10);
                                        var4 += var11;
                                        var4 -= 0.5F;
                                        var10 = (MediaObject) var2.get(var9 + 1);
                                        var10.setTimelineRange(var4, var4 + 5.0F);
                                        var11 = var10.getTimelineTo() - var13.getTimelineFrom();
                                        of(var10, var11, false);
                                        ++var9;
                                    }
                                } else {
                                    var10.setTimelineRange(var4, var4 + 5.0F);
                                    var11 = var10.getTimelineTo() - var10.getTimelineFrom();
                                    From(var10, var11);
                                }
                            } else if (var12 != 9) {
                                var6 = false;
                                if (var12 == 10) {
                                    var6 = var9 < var3 - 4 && var10.getMediaType() == MediaType.MEDIA_IMAGE_TYPE && ((MediaObject) var2.get(var9 + 1)).getMediaType() == MediaType.MEDIA_IMAGE_TYPE && ((MediaObject) var2.get(var9 + 2)).getMediaType() == MediaType.MEDIA_IMAGE_TYPE && ((MediaObject) var2.get(var9 + 3)).getMediaType() == MediaType.MEDIA_IMAGE_TYPE;
                                }

                                if (var6) {
                                    var13 = (MediaObject) var2.get(var9 + 3);
                                    var13.setTimelineRange(var4, var4 + 20.0F);
                                    Tempest(var13, 5.0F);
                                    var8.add(var13);
                                    var13 = (MediaObject) var2.get(var9 + 2);
                                    var13.setTimelineRange(var4, var4 + 15.0F);
                                    V(var13, 5.0F);
                                    var8.add(var13);
                                    var13 = (MediaObject) var2.get(var9 + 1);
                                    var13.setTimelineRange(var4, var4 + 10.0F);
                                    i(var13, 5.0F);
                                    var8.add(var13);
                                    var10.setTimelineRange(var4, var4 + 5.0F);
                                    Though(var10, 5.0F);
                                    var9 += 3;
                                    var11 = 20.0F;
                                } else {
                                    var4 -= 0.5F;
                                    var10.setTimelineRange(var4, var4 + 5.0F);
                                    var11 = var10.getTimelineTo() - var10.getTimelineFrom();
                                    if (var10.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                                        of(var10, var11, var7);
                                    } else {
                                        This(var10, var11, var7);
                                    }

                                    var7 = !var7;
                                }
                            }
                        }

                        var8.add(var10);
                    }
                }
            }

            var4 += var11;
        }

        var2.clear();

        for (var9 = 0; var9 < var8.size(); ++var9) {
            var0.addMedia((MediaObject) var8.get(var9));
        }

    }

    static RectF This(RectF var0) {
        return charr.This(This, var0);
    }

    private static void This(MediaObject var0, float var1) {
        ArrayList var2 = new ArrayList();
        AnimationObject var3 = new AnimationObject(0.0F);
        RectF var4 = new RectF(0.4618182F, 0.19636364F, 0.67636365F, 0.4618182F);
        var4 = charr.This(var4, thing, of);
        RectF var5 = new RectF(var4);
        var5.offset(0.8F, 0.0F);
        var3.setRectPosition(var5);
        Rect var6 = new Rect();
        RectF var7 = This(var5);
        MiscUtils.fixClipRect(var7, var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(var6);
        var2.add(var3);
        var3 = new AnimationObject(var1 * 0.2F);
        var5 = new RectF(var4);
        var3.addVisualFilterConfig(new VisualFilterConfig(1));
        var3.setRectPosition(var5);
        var6 = new Rect();
        var7 = This(var4);
        MiscUtils.fixClipRect(var7, var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(var6);
        var2.add(var3);
        var3 = new AnimationObject(var1 * 0.3F);
        var5 = charr.This(new RectF(var5), 1.1F);
        var6 = new Rect();
        var7 = This(var5);
        MiscUtils.fixClipRect(var7, var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(var6);
        var3.addVisualFilterConfig(new VisualFilterConfig(1));
        var3.setAlpha(0.5F);
        var3.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
        var3.setRectPosition(var5);
        var2.add(var3);
        var3 = new AnimationObject(var1 * 0.8F);
        var5 = charr.This(new RectF(var5), 1.13F);
        var6 = new Rect();
        var7 = This(var5);
        MiscUtils.fixClipRect(var7, var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(var6);
        var3.addVisualFilterConfig(new VisualFilterConfig(1));
        var3.setAlpha(0.5F);
        var3.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
        var3.setRectPosition(var5);
        var2.add(var3);
        var3 = new AnimationObject(var1);
        var3.addVisualFilterConfig(new VisualFilterConfig(1));
        var3.setAnimationInterpolation(AnimationInterpolation.ACCELERATE);
        var5 = charr.This(new RectF(var5), 1.0F);
        var3.setAlpha(0.5F);
        var6 = new Rect();
        var7 = This(var5);
        MiscUtils.fixClipRect(var7, var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(var6);
        var5.offset(-0.7F, -0.105F);
        var3.setRectPosition(var5);
        var2.add(var3);
        var0.addAnimationGroup(new AnimationGroup(0.0F, var1, var2));
        var2 = new ArrayList();
        var3 = new AnimationObject(0.0F);
        var4 = new RectF(0.19636364F, 0.26909092F, 0.5272727F, 0.74545455F);
        var4 = charr.This(var4, thing, of);
        var5 = new RectF(var4);
        var5.offset(0.8F, 0.2F);
        var3.setRectPosition(var5);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(var6);
        var2.add(var3);
        var3 = new AnimationObject(var1 * 0.2F);
        var5 = new RectF(var4);
        var3.setAnimationInterpolation(AnimationInterpolation.ACCELERATE);
        var3.setRectPosition(var5);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(var6);
        var2.add(var3);
        var3 = new AnimationObject(var1 * 0.3F);
        var5 = charr.This(new RectF(var4), 1.05F);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(var6);
        var3.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
        var3.setRectPosition(var5);
        var2.add(var3);
        var3 = new AnimationObject(var1 * 0.8F);
        var5 = charr.This(new RectF(var5), 1.25F);
        var3.setRectPosition(var5);
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(var6);
        var2.add(var3);
        var3 = new AnimationObject(var1);
        var5 = charr.This(var5, 1.0F);
        var5.offset(-0.95F, 0.0F);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(var6);
        var3.setAnimationInterpolation(AnimationInterpolation.ACCELERATE);
        var3.setRectPosition(var5);
        var2.add(var3);
        var0.addAnimationGroup(new AnimationGroup(var2));
    }

    private static List<AnimationObject> thing(MediaObject var0, float var1) {
        RectF var2 = new RectF(0.047272727F, 0.24727273F, 0.27272728F, 0.53090906F);
        RectF var3 = new RectF(-0.06909091F, 0.24727273F, 0.14909092F, 0.53090906F);
        RectF var4 = new RectF(0.9756098F, 0.28292683F, 1.1512195F, 0.5731707F);
        var4 = charr.This(var4, thing, of);
        var2 = charr.This(var2, thing, of);
        var3 = charr.This(var3, thing, of);
        ArrayList var5 = new ArrayList();
        AnimationObject var6 = new AnimationObject(0.0F);
        var6.setRectPosition(var4);
        Rect var7 = new Rect();
        MiscUtils.fixClipRect(This(var4), var0.getWidth(), var0.getHeight(), var7);
        var6.setClipRect(var7);
        var6.addVisualFilterConfig(new VisualFilterConfig(1));
        var6.setAlpha(0.2F);
        var5.add(var6);
        var6 = new AnimationObject(var1 * 0.3F);
        var6.addVisualFilterConfig(new VisualFilterConfig(1));
        var6.setRectPosition(var3);
        var7 = new Rect();
        MiscUtils.fixClipRect(This(var3), var0.getWidth(), var0.getHeight(), var7);
        var6.setClipRect(var7);
        var6.setAlpha(1.0F);
        var5.add(var6);
        var6 = new AnimationObject(var1);
        var6.setRectPosition(var2);
        var7 = new Rect();
        MiscUtils.fixClipRect(This(var2), var0.getWidth(), var0.getHeight(), var7);
        var6.setClipRect(var7);
        var6.addVisualFilterConfig(new VisualFilterConfig(1));
        var5.add(var6);
        return var5;
    }

    private static void of(MediaObject var0, float var1) {
        ArrayList var2 = new ArrayList();
        AnimationObject var3 = new AnimationObject(0.0F);
        RectF var4 = new RectF(0.29090908F, 0.5527273F, 0.57454544F, 0.75272727F);
        var4 = charr.This(var4, thing, of);
        RectF var5 = new RectF(var4);
        var5.offset(0.3F, 0.0F);
        var3.setRectPosition(var5);
        Rect var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(var6);
        var2.add(var3);
        var3 = new AnimationObject(var1 * 0.2F);
        var5 = charr.This(new RectF(var4), 1.0F);
        var3.addVisualFilterConfig(new VisualFilterConfig(1));
        var3.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
        var3.setRectPosition(var5);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(var6);
        var2.add(var3);
        var3 = new AnimationObject(var1 * 0.8F);
        var5 = charr.This(new RectF(var5), 1.33F);
        var3.addVisualFilterConfig(new VisualFilterConfig(1));
        var3.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
        var3.setRectPosition(var5);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(var6);
        var2.add(var3);
        var3 = new AnimationObject(var1);
        var3.addVisualFilterConfig(new VisualFilterConfig(65548));
        var3.addVisualFilterConfig(new VisualFilterConfig(1));
        var5 = charr.This(new RectF(var5), 1.0F);
        var5.offset(-0.6F, -0.105F);
        var3.setRectPosition(var5);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(var6);
        var2.add(var3);
        var0.addAnimationGroup(new AnimationGroup(0.0F, var1, var2));
        var2 = new ArrayList();
        var3 = new AnimationObject(0.0F);
        var4 = new RectF(0.24727273F, 0.6545454F, 0.53090906F, 0.8545455F);
        var4 = charr.This(var4, thing, of);
        var5 = new RectF(var4);
        var5.offset(0.35F, 0.102F);
        var3.setRectPosition(var5);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(var6);
        var2.add(var3);
        var3 = new AnimationObject(var1 * 0.2F);
        var5 = charr.This(new RectF(var4), 1.0F);
        var3.setAlpha(0.6F);
        var3.addVisualFilterConfig(new VisualFilterConfig(1));
        var3.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
        var3.setRectPosition(var5);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(var6);
        var2.add(var3);
        var3 = new AnimationObject(var1 * 0.8F);
        var3.setAlpha(0.6F);
        var5 = charr.This(new RectF(var5), 1.2F);
        var3.addVisualFilterConfig(new VisualFilterConfig(1));
        var3.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
        var3.setRectPosition(var5);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(var6);
        var2.add(var3);
        var3 = new AnimationObject(var1);
        var3.addVisualFilterConfig(new VisualFilterConfig(1));
        var3.setAlpha(0.6F);
        var5 = charr.This(new RectF(var5), 1.0F);
        var5.offset(-0.9F, 0.005F);
        var3.setRectPosition(var5);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(var6);
        var2.add(var3);
        var0.addAnimationGroup(new AnimationGroup(0.0F, var1, var2));
        var2 = new ArrayList();
        var3 = new AnimationObject(0.0F);
        var4 = new RectF(0.16727273F, 0.23636363F, 0.92F, 0.8F);
        var4 = charr.This(var4, thing, of);
        var5 = charr.This(new RectF(var4), 0.8F);
        var5.offset(0.8F, 0.0F);
        var3.setRectPosition(var5);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(var6);
        var2.add(var3);
        var3 = new AnimationObject(var1 * 0.2F);
        var5 = charr.This(new RectF(var4), 0.9F);
        var3.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
        var3.setRectPosition(var5);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(var6);
        var2.add(var3);
        var3 = new AnimationObject(var1 * 0.8F);
        var5 = charr.This(new RectF(var4), 1.0F);
        var3.setRectPosition(var5);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(var6);
        var2.add(var3);
        var3 = new AnimationObject(var1);
        var5 = charr.This(var5, 1.0F);
        var5.offset(0.0F - var5.right, 0.0F);
        var3.setRectPosition(var5);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(var6);
        var2.add(var3);
        var0.addAnimationGroup(new AnimationGroup(0.0F, var1, var2));
    }

    private static List<AnimationObject> darkness(MediaObject var0, float var1) {
        ArrayList var2 = new ArrayList();
        float var3 = 330.0F;
        float var4 = 330.0F;
        AnimationObject var5 = new AnimationObject(0.0F);
        RectF var6 = new RectF(0.5121212F, 0.46666667F, 0.73030305F, 0.75151515F);
        var6 = charr.This(var6, thing, of);
        var6.offset(0.05F, 0.0F);
        Rect var7 = new Rect();
        MiscUtils.fixClipRect(This(var6), var0.getWidth(), var0.getHeight(), var7);
        var5.setClipRect(var7);
        var0.setClipRectF(new RectF(var7));
        var0.setShowRectF(var6);
        var5.setRectPosition(new RectF(var6));
        var2.add(var5);
        var5 = new AnimationObject(var1 * 0.2F);
        var6 = new RectF(-0.018181818F, 0.4848485F, 0.14545454F, 0.7151515F);
        var6 = charr.This(var6, thing, of);
        var5.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
        var5.setRectPosition(var6);
        var7 = new Rect();
        MiscUtils.fixClipRect(This(var6), var0.getWidth(), var0.getHeight(), var7);
        var5.setClipRect(var7);
        var2.add(var5);
        var5 = new AnimationObject(var1 * 0.8F);
        var6 = charr.This(new RectF(var6), 1.33F);
        var5.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
        var5.setRectPosition(var6);
        var7 = new Rect();
        MiscUtils.fixClipRect(This(var6), var0.getWidth(), var0.getHeight(), var7);
        var5.setClipRect(var7);
        var2.add(var5);
        var5 = new AnimationObject(var1);
        var6 = charr.This(new RectF(var6), 0.95F);
        var5.setRectPosition(var6);
        var5.setAlpha(0.5F);
        var7 = new Rect();
        MiscUtils.fixClipRect(This(var6), var0.getWidth(), var0.getHeight(), var7);
        var5.setClipRect(var7);
        var2.add(var5);
        return var2;
    }

    private static void I(MediaObject var0, float var1) {
        float var3 = 330.0F;
        float var4 = 330.0F;
        ArrayList var2 = new ArrayList();
        AnimationObject var5 = new AnimationObject(0.0F);
        RectF var6 = new RectF(0.73030305F, 0.24545455F, 0.8909091F, 0.5242424F);
        var6 = charr.This(var6, thing, of);
        RectF var7 = new RectF(var6);
        var5.setRectPosition(var7);
        Rect var8 = new Rect();
        MiscUtils.fixClipRect(This(var7), var0.getWidth(), var0.getHeight(), var8);
        var5.setClipRect(var8);
        var2.add(var5);
        var5 = new AnimationObject(var1 * 0.2F);
        var7 = new RectF(0.0F, 0.23030303F, 0.1969697F, 0.5030303F);
        var7 = charr.This(var7, thing, of);
        var5.setAlpha(0.6F);
        var5.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
        var5.setRectPosition(var7);
        var8 = new Rect();
        MiscUtils.fixClipRect(This(var7), var0.getWidth(), var0.getHeight(), var8);
        var5.setClipRect(var8);
        var2.add(var5);
        var5 = new AnimationObject(var1 * 0.8F);
        var7 = charr.This(new RectF(var7), 1.1F);
        var7.offset(0.15F, 0.0F);
        var5.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
        var5.setRectPosition(var7);
        var8 = new Rect();
        MiscUtils.fixClipRect(This(var7), var0.getWidth(), var0.getHeight(), var8);
        var5.setClipRect(var8);
        var2.add(var5);
        var5 = new AnimationObject(var1);
        var5.setAlpha(0.6F);
        var7 = new RectF(var7);
        var5.setAnimationInterpolation(AnimationInterpolation.ACCELERATE_DECELERATE);
        var7.offset(-0.1F, 0.0F);
        var5.setRectPosition(var7);
        var8 = new Rect();
        MiscUtils.fixClipRect(This(var7), var0.getWidth(), var0.getHeight(), var8);
        var5.setClipRect(var8);
        var2.add(var5);
        var0.addAnimationGroup(new AnimationGroup(0.0F, var1, var2));
        var2 = new ArrayList();
        var5 = new AnimationObject(0.0F);
        var6 = new RectF(0.8060606F, 0.37575758F, 0.91818184F, 0.58181816F);
        var6 = charr.This(var6, thing, of);
        var6.offset(1.0F, 0.0F);
        var7 = charr.This(new RectF(var6), 1.5F);
        var5.setRectPosition(var7);
        var8 = new Rect();
        MiscUtils.fixClipRect(This(var7), var0.getWidth(), var0.getHeight(), var8);
        var5.setClipRect(var8);
        var2.add(var5);
        var5 = new AnimationObject(var1 * 0.2F);
        var7 = new RectF(var7);
        var7.offset(-1.0F, 0.0F);
        var5.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
        var5.setRectPosition(var7);
        var8 = new Rect();
        MiscUtils.fixClipRect(This(var7), var0.getWidth(), var0.getHeight(), var8);
        var5.setClipRect(var8);
        var2.add(var5);
        var5 = new AnimationObject(var1 * 0.8F);
        var7 = charr.This(new RectF(var7), 1.1F);
        var5.setAnimationInterpolation(AnimationInterpolation.ACCELERATE_DECELERATE);
        var5.setRectPosition(var7);
        var8 = new Rect();
        MiscUtils.fixClipRect(This(var7), var0.getWidth(), var0.getHeight(), var8);
        var5.setClipRect(var8);
        var2.add(var5);
        var5 = new AnimationObject(var1);
        var5.setRectPosition(new RectF(var7));
        var8 = new Rect();
        var5.setAlpha(0.5F);
        MiscUtils.fixClipRect(This(var7), var0.getWidth(), var0.getHeight(), var8);
        var5.setClipRect(var8);
        var2.add(var5);
        AnimationGroup var9 = new AnimationGroup(0.0F, var1, var2);
        var9.setAudioMute(true);
        var0.addAnimationGroup(var9);
        var2 = new ArrayList();
        var5 = new AnimationObject(0.0F);
        var6 = new RectF(0.23333333F, 0.121212125F, 0.8333333F, 0.91818184F);
        var6 = charr.This(var6, thing, of);
        var7 = charr.This(new RectF(var6), 1.0F);
        var7.offset(1.0F, 0.0F);
        var5.setRectPosition(var7);
        var8 = new Rect();
        MiscUtils.fixClipRect(This(var7), var0.getWidth(), var0.getHeight(), var8);
        var5.setClipRect(var8);
        var2.add(var5);
        var5 = new AnimationObject(var1 * 0.2F);
        var6 = new RectF(var7);
        var6.offset(-1.0F, 0.0F);
        var7 = charr.This(new RectF(var6), 1.0F);
        var5.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
        var5.setRectPosition(var7);
        var8 = new Rect();
        MiscUtils.fixClipRect(This(var7), var0.getWidth(), var0.getHeight(), var8);
        var5.setClipRect(var8);
        var2.add(var5);
        var5 = new AnimationObject(var1 * 0.8F);
        var7 = charr.This(new RectF(var6), 1.05F);
        var5.setRectPosition(var7);
        var8 = new Rect();
        MiscUtils.fixClipRect(This(var7), var0.getWidth(), var0.getHeight(), var8);
        var5.setClipRect(var8);
        var2.add(var5);
        var5 = new AnimationObject(var1);
        var7 = charr.This(var6, 1.0F);
        var5.setRectPosition(var7);
        var8 = new Rect();
        MiscUtils.fixClipRect(This(var7), var0.getWidth(), var0.getHeight(), var8);
        var5.setClipRect(var8);
        var5.setAlpha(0.8F);
        var2.add(var5);
        var9 = new AnimationGroup(0.0F, var1, var2);
        var9.setAudioMute(true);
        var0.addAnimationGroup(var9);
    }

    private static void This(MediaObject var0, float var1, VisualFilterConfig var2) {
        ArrayList var3 = new ArrayList();
        AnimationObject var4 = new AnimationObject(0.0F);
        float var5 = 230.0F;
        RectF var6 = new RectF(0.29565218F, 0.4304348F, 0.62608695F, 0.7478261F);
        var6 = charr.This(var6, thing, of);
        Rect var7 = new Rect();
        MiscUtils.fixClipRect(This(var6), var0.getWidth(), var0.getHeight(), var7);
        var4.setClipRect(var7);
        var0.setClipRectF(new RectF(var7));
        var4.setRectPosition(var6);
        var3.add(var4);
        var4 = new AnimationObject(var1 * (null == var2 ? 0.2F : 0.5F));
        var4.addVisualFilterConfig(var2);
        var6 = new RectF(0.2826087F, 0.41304347F, 0.65217394F, 0.7695652F);
        var6 = charr.This(var6, thing, of);
        var7 = new Rect();
        MiscUtils.fixClipRect(This(var6), var0.getWidth(), var0.getHeight(), var7);
        var4.setClipRect(var7);
        var4.setRectPosition(var6);
        var3.add(var4);
        var4 = new AnimationObject(var1 * 0.8F);
        var4.setAnimationInterpolation(AnimationInterpolation.ACCELERATE_DECELERATE);
        var6 = new RectF(0.08260869F, 0.073913045F, 0.9173913F, 0.92608696F);
        var6 = charr.This(var6, thing, of);
        var7 = new Rect();
        MiscUtils.fixClipRect(This(var6), var0.getWidth(), var0.getHeight(), var7);
        var4.setClipRect(var7);
        var4.setRectPosition(var6);
        var3.add(var4);
        var4 = new AnimationObject(var1);
        var6 = new RectF(0.0F, 0.0F, 1.0F, 1.0F);
        var7 = new Rect();
        MiscUtils.fixClipRect(This(var6), var0.getWidth(), var0.getHeight(), var7);
        var4.setClipRect(var7);
        var4.setRectPosition(var6);
        var4.setAlpha(0.8F);
        var3.add(var4);
        var0.setAnimationList(var3);
    }

    private static void This(MediaObject var0, float var1, boolean var2) {
        float var3 = 305.0F;
        ArrayList var4 = new ArrayList();
        AnimationObject var5 = new AnimationObject(0.0F);
        RectF var6 = new RectF(0.24918033F, 0.27213115F, 0.50491804F, 0.6360656F);
        var6 = charr.This(var6, thing, of);
        Rect var7 = new Rect();
        MiscUtils.fixClipRect(This(var6), var0.getWidth(), var0.getHeight(), var7);
        var5.setClipRect(var7);
        var5.setRectPosition(var6);
        var4.add(var5);
        var5 = new AnimationObject(var1 * 0.4F);
        var6 = new RectF(0.19016394F, 0.06557377F, 0.7672131F, 0.90163934F);
        var6 = charr.This(var6, thing, of);
        var7 = new Rect();
        MiscUtils.fixClipRect(This(var6), var0.getWidth(), var0.getHeight(), var7);
        var5.setClipRect(var7);
        var5.setRectPosition(var6);
        var4.add(var5);
        var5 = new AnimationObject(var1 * 0.8F);
        var6 = new RectF(0.14098361F, 0.026229508F, 0.8098361F, 0.95409834F);
        var6 = charr.This(var6, thing, of);
        var7 = new Rect();
        MiscUtils.fixClipRect(This(var6), var0.getWidth(), var0.getHeight(), var7);
        var5.setClipRect(var7);
        var5.setRectPosition(var6);
        var5.setAnimationInterpolation(AnimationInterpolation.ACCELERATE_DECELERATE);
        var4.add(var5);
        var5 = new AnimationObject(var1);
        var5.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
        var6 = new RectF(var6);
        var6 = charr.This(var6, 2.0F);
        var6.offset(0.1F - var6.right, 0.0F);
        var7 = new Rect();
        MiscUtils.fixClipRect(This(var6), var0.getWidth(), var0.getHeight(), var7);
        var5.setClipRect(var7);
        var5.setRectPosition(var6);
        var5.setAlpha(0.0F);
        var4.add(var5);
        var0.setAnimationList(var4);
    }

    private static void acknowledge(MediaObject var0, float var1) {
        ArrayList var2 = new ArrayList();
        AnimationObject var3 = new AnimationObject(0.0F);
        float var4 = 270.0F;
        RectF var5 = new RectF(0.5185185F, 0.44074073F, 0.95185184F, 0.7037037F);
        var5 = charr.This(var5, thing, of);
        Rect var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(new Rect(var6));
        var3.setRectPosition(var5);
        var2.add(var3);
        var3 = new AnimationObject(var1 * 0.4F);
        var5 = new RectF(0.06666667F, 0.2888889F, 0.95185184F, 0.76666665F);
        var5 = charr.This(var5, thing, of);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var3.setRectPosition(var5);
        var3.setClipRect(new Rect(var6));
        var2.add(var3);
        var3 = new AnimationObject(var1 * 0.8F);
        var3.setAnimationInterpolation(AnimationInterpolation.ACCELERATE_DECELERATE);
        RectF var7 = new RectF(-0.022222223F, 0.21111111F, 1.0111111F, 0.76666665F);
        var5 = charr.This(var5, thing, of);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var7), var0.getWidth(), var0.getHeight(), var6);
        var3.setRectPosition(new RectF(var7));
        var3.setClipRect(new Rect(var6));
        var2.add(var3);
        var3 = new AnimationObject(var1);
        var3.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
        var7 = new RectF(var7);
        var7 = charr.This(var7, 2.0F);
        var7.offset(0.95F - var7.left, 0.0F);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var7), var0.getWidth(), var0.getHeight(), var6);
        var3.setRectPosition(new RectF(var7));
        var3.setClipRect(new Rect(var6));
        var3.setAlpha(0.1F);
        var2.add(var3);
        var0.setAnimationList(var2);
    }

    private static void mine(MediaObject var0, float var1) {
        ArrayList var2 = new ArrayList();
        AnimationObject var3 = new AnimationObject(0.0F);
        float var4 = 265.0F;
        RectF var5 = new RectF(0.0F, 0.23396227F, 1.0F, 0.7773585F);
        var5 = charr.This(var5, thing, of);
        Rect var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(new Rect(var6));
        var3.setRectPosition(var5);
        var2.add(var3);
        var3 = new AnimationObject(var1 * 0.8F);
        var5 = new RectF(0.09056604F, 0.24150944F, 0.8603774F, 0.7056604F);
        var5 = charr.This(var5, thing, of);
        var6 = new Rect();
        var3.setAnimationInterpolation(AnimationInterpolation.ACCELERATE_DECELERATE);
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var3.setRectPosition(var5);
        var3.setClipRect(new Rect(var6));
        var2.add(var3);
        var3 = new AnimationObject(var1);
        var3.setAnimationInterpolation(AnimationInterpolation.DECELERATE);
        var5 = charr.This(new RectF(var5), 0.95F);
        var3.setRectPosition(new RectF(var5));
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var3.setClipRect(new Rect(var6));
        var3.setAlpha(0.1F);
        var2.add(var3);
        var0.setAnimationList(var2);
    }

    private static void This(MediaObject var0, float var1, float var2, int var3) {
        float var4 = 230.0F;
        ArrayList var5 = new ArrayList();
        AnimationObject var6 = new AnimationObject(0.0F);
        RectF var7 = new RectF(0.5043478F, 0.3F, 0.8956522F, 0.7F);
        var7 = charr.This(var7, thing, of);
        if (var3 > 0) {
            var7 = charr.This(new RectF(var7), 1.0F + 0.05F * (float) var3);
            var7.offset(var7.width() * 0.05F * (float) var3, -(var7.height() * 0.1F * (float) var3));
        }

        Rect var8 = new Rect();
        MiscUtils.fixClipRect(This(var7), var0.getWidth(), var0.getHeight(), var8);
        var6.setClipRect(new Rect(var8));
        var0.setClipRectF(new RectF(var8));
        var6.setRectPosition(var7);
        var5.add(var6);
        if (var3 > 0) {
            var6 = new AnimationObject(var2 / 2.0F);
            var7 = new RectF(var7);
            var7.offset(0.1F, 0.0F);
            var6.setRectPosition(var7);
            var6.setAnimationInterpolation(AnimationInterpolation.ACCELERATE_DECELERATE);
            var6.addVisualFilterConfig(new VisualFilterConfig(1));
            var6.setClipRect(new Rect(var8));
            var5.add(var6);
        }

        var7 = new RectF(var7);
        if (var3 > 0) {
            var6 = new AnimationObject(var2 - var1 * 0.11F);
            var7.offset(-0.1F, 0.0F);
            var6.addVisualFilterConfig(new VisualFilterConfig(1));
        } else {
            var6 = new AnimationObject(var2 + var1 * 0.11F);
            var6.setAnimationInterpolation(AnimationInterpolation.ACCELERATE_DECELERATE);
            var7.offset(-0.05F, 0.05F);
        }

        var6.setRectPosition(var7);
        var6.setClipRect(new Rect(var8));
        var5.add(var6);
        var6 = new AnimationObject(var2 + var1 * 0.5F);
        var7 = charr.This(new RectF(var7), 1.2F);
        var7.offset(-var7.width() / 2.0F, var7.height() / 2.0F);
        var8 = new Rect();
        MiscUtils.fixClipRect(This(var7), var0.getWidth(), var0.getHeight(), var8);
        var6.setClipRect(new Rect(var8));
        var6.setRectPosition(var7);
        var5.add(var6);
        var6 = new AnimationObject(var2 + var1 * 0.8F);
        RectF var9 = new RectF(0.0F, 0.0F, 1.0F, 1.0F);
        var8 = new Rect();
        MiscUtils.fixClipRect(This(var9), var0.getWidth(), var0.getHeight(), var8);
        var6.setClipRect(new Rect(var8));
        var6.setRectPosition(var9);
        var6.setAnimationInterpolation(AnimationInterpolation.ACCELERATE_DECELERATE);
        var5.add(var6);
        var6 = new AnimationObject(var2 + var1);
        var9 = new RectF(var9);
        var9.offset(-var9.width(), 0.0F);
        var6.setRectPosition(var9);
        var8 = new Rect();
        MiscUtils.fixClipRect(This(var9), var0.getWidth(), var0.getHeight(), var8);
        var6.setClipRect(new Rect(var8));
        var5.add(var6);
        var0.setAnimationList(var5);
    }

    private static void From(MediaObject var0, float var1) {
        float var2 = 330.0F;
        ArrayList var3 = new ArrayList();
        AnimationObject var4 = new AnimationObject(0.0F);
        RectF var5 = new RectF(0.25454545F, 0.28181818F, 0.5181818F, 0.6575758F);
        var5 = charr.This(var5, thing, of);
        Rect var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(new Rect(var6));
        var4.setRectPosition(var5);
        var3.add(var4);
        var4 = new AnimationObject(var1 * 0.8F);
        RectF var7 = new RectF(0.13636364F, 0.0F, 0.869697F, 1.0F);
        var7 = charr.This(var7, thing, of);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var7), var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(new Rect(var6));
        var4.setRectPosition(var7);
        var4.setAnimationInterpolation(AnimationInterpolation.ACCELERATE_DECELERATE);
        var3.add(var4);
        var4 = new AnimationObject(var1);
        var7 = charr.This(new RectF(var7), 2.0F);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var7), var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(new Rect(var6));
        var4.setAlpha(0.8F);
        var4.setRectPosition(var7);
        var3.add(var4);
        var0.setAnimationList(var3);
    }

    private static void The(MediaObject var0, float var1) {
        float var2 = 330.0F;
        ArrayList var3 = new ArrayList();
        AnimationObject var4 = new AnimationObject(0.0F);
        RectF var5 = new RectF(0.45151514F, 0.4030303F, 0.6454545F, 0.57878786F);
        var5 = charr.This(var5, thing, of);
        Rect var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(new Rect(var6));
        var4.setRectPosition(var5);
        var3.add(var4);
        var4 = new AnimationObject(var1 * 0.75F);
        RectF var7 = new RectF(0.4939394F, 0.4030303F, 0.8727273F, 0.669697F);
        var7 = charr.This(var7, thing, of);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var7), var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(new Rect(var6));
        var4.setRectPosition(var7);
        var4.setAnimationInterpolation(AnimationInterpolation.ACCELERATE_DECELERATE);
        var3.add(var4);
        var4 = new AnimationObject(var1);
        var7 = new RectF(var7);
        var7.offset(0.01F, 0.0F);
        var4.setAlpha(0.1F);
        var4.setClipRect(new Rect(var6));
        var4.setRectPosition(var7);
        var3.add(var4);
        var0.setAnimationList(var3);
    }

    private static void Tempest(MediaObject var0, float var1) {
        float var2 = 410.0F;
        ArrayList var3 = new ArrayList();
        AnimationObject var4 = new AnimationObject(0.0F);
        RectF var5 = new RectF(134.0F / var2, 179.0F / var2, 184.0F / var2, 220.0F / var2);
        var5 = charr.This(var5, thing, of);
        Rect var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(new Rect(var6));
        var4.addVisualFilterConfig(new VisualFilterConfig(1));
        var4.setRectPosition(var5);
        var3.add(var4);
        var2 = 320.0F;
        var4 = new AnimationObject(var1 * 0.45F);
        var5 = new RectF(140.0F / var2, 146.0F / var2, 189.0F / var2, 184.0F / var2);
        var5 = charr.This(var5, thing, of);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(new Rect(var6));
        var4.addVisualFilterConfig(new VisualFilterConfig(1));
        var4.setRectPosition(var5);
        var3.add(var4);
        var4 = new AnimationObject(var1 + var1 * 0.45F);
        var5 = new RectF(76.0F / var2, 146.0F / var2, 109.0F / var2, 186.0F / var2);
        var5 = charr.This(var5, thing, of);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(new Rect(var6));
        var4.addVisualFilterConfig(new VisualFilterConfig(1));
        var4.setRectPosition(var5);
        var3.add(var4);
        var4 = new AnimationObject(2.0F * var1 + var1 * 0.85F);
        var5 = new RectF(194.0F / var2, 146.0F / var2, 244.0F / var2, 216.0F / var2);
        var5 = charr.This(var5, thing, of);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(new Rect(var6));
        var4.setRectPosition(var5);
        var4.setAnimationInterpolation(AnimationInterpolation.ACCELERATE_DECELERATE);
        var3.add(var4);
        var4 = new AnimationObject(var1 * 3.0F + var1 * 0.25F);
        var2 = 408.0F;
        var5 = new RectF(24.0F / var2, 61.0F / var2, 386.0F / var2, 345.0F / var2);
        var5 = charr.This(var5, thing, of);
        var4.setRectPosition(var5);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(new Rect(var6));
        var3.add(var4);
        var4 = new AnimationObject(var1 * 3.0F + var1 * 0.8F);
        var5 = charr.This(var5, 1.2F);
        var4.setRectPosition(var5);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(new Rect(var6));
        var3.add(var4);
        var4 = new AnimationObject(var1 * 4.0F);
        var4.setAlpha(0.1F);
        var5 = charr.This(var5, 2.0F);
        var4.setRectPosition(var5);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(new Rect(var6));
        var3.add(var4);
        var0.setAnimationList(var3);
    }

    private static void V(MediaObject var0, float var1) {
        float var2 = 410.0F;
        ArrayList var3 = new ArrayList();
        AnimationObject var4 = new AnimationObject(0.0F);
        RectF var5 = new RectF(104.0F / var2, 147.0F / var2, 136.0F / var2, 206.0F / var2);
        var5 = charr.This(var5, thing, of);
        Rect var6 = new Rect();
        MiscUtils.fixClipRect(var5, var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(new Rect(var6));
        var4.addVisualFilterConfig(new VisualFilterConfig(1));
        var4.setRectPosition(var5);
        var3.add(var4);
        var2 = 320.0F;
        var4 = new AnimationObject(var1 * 0.45F);
        var5 = new RectF(111.0F / var2, 112.0F / var2, 147.0F / var2, 174.0F / var2);
        var5 = charr.This(var5, thing, of);
        var6 = new Rect();
        MiscUtils.fixClipRect(var5, var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(new Rect(var6));
        var4.addVisualFilterConfig(new VisualFilterConfig(1));
        var4.setRectPosition(var5);
        var3.add(var4);
        var4 = new AnimationObject(var1 + var1 * 0.45F);
        var5 = new RectF(4.0F / var2, 90.0F / var2, 53.0F / var2, 185.0F / var2);
        var5 = charr.This(var5, thing, of);
        var6 = new Rect();
        MiscUtils.fixClipRect(var5, var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(new Rect(var6));
        var4.addVisualFilterConfig(new VisualFilterConfig(1));
        var4.setRectPosition(var5);
        var3.add(var4);
        var4 = new AnimationObject(var1 + var1 * 0.8F);
        var5 = charr.This(var5, 1.1F);
        var6 = new Rect();
        MiscUtils.fixClipRect(var5, var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(new Rect(var6));
        var4.addVisualFilterConfig(new VisualFilterConfig(1));
        var4.setRectPosition(var5);
        var3.add(var4);
        var4 = new AnimationObject(2.0F * var1 + var1 * 0.25F);
        var5 = new RectF(87.0F / var2, 20.0F / var2, 208.0F / var2, 258.0F / var2);
        var5 = charr.This(var5, thing, of);
        var6 = new Rect();
        MiscUtils.fixClipRect(var5, var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(new Rect(var6));
        var4.setRectPosition(var5);
        var4.setAnimationInterpolation(AnimationInterpolation.ACCELERATE_DECELERATE);
        var3.add(var4);
        var4 = new AnimationObject(2.0F * var1 + var1 * 0.8F);
        var5 = charr.This(new RectF(var5), 1.2F);
        var6 = new Rect();
        MiscUtils.fixClipRect(var5, var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(new Rect(var6));
        var4.setRectPosition(var5);
        var4.setAnimationInterpolation(AnimationInterpolation.ACCELERATE_DECELERATE);
        var3.add(var4);
        var4 = new AnimationObject(3.0F * var1);
        var5 = charr.This(var5, 2.0F);
        var5.offset(-0.5F, 0.5F);
        var4.setAlpha(0.1F);
        var4.setClipRect(new Rect(var6));
        var4.setRectPosition(var5);
        var3.add(var4);
        var0.setAnimationList(var3);
    }

    private static void i(MediaObject var0, float var1) {
        float var2 = 410.0F;
        ArrayList var3 = new ArrayList();
        AnimationObject var4 = new AnimationObject(0.0F);
        RectF var5 = new RectF(175.0F / var2, 131.0F / var2, 215.0F / var2, 218.0F / var2);
        var5 = charr.This(var5, thing, of);
        Rect var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(new Rect(var6));
        var4.setRectPosition(var5);
        var3.add(var4);
        var2 = 320.0F;
        var4 = new AnimationObject(var1 * 0.45F);
        var4.setAnimationInterpolation(AnimationInterpolation.ACCELERATE_DECELERATE);
        var5 = new RectF(225.0F / var2, 89.0F / var2, 279.0F / var2, 197.0F / var2);
        var5 = charr.This(var5, thing, of);
        var5.offset(0.08F, 0.0F);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(new Rect(var6));
        var4.setRectPosition(var5);
        var3.add(var4);
        var4 = new AnimationObject(var1 * 0.8F);
        var6 = new Rect();
        var5 = charr.This(var5, 1.025F);
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(new Rect(var6));
        var4.setRectPosition(var5);
        var3.add(var4);
        var4 = new AnimationObject(var1 + var1 * 0.45F);
        var4.setClipRect(new Rect(var6));
        var4.setAnimationInterpolation(AnimationInterpolation.ACCELERATE_DECELERATE);
        var5 = new RectF(89.0F / var2, 20.0F / var2, 217.0F / var2, 278.0F / var2);
        var5 = charr.This(var5, thing, of);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(new Rect(var6));
        var4.setRectPosition(var5);
        var3.add(var4);
        var4 = new AnimationObject(var1 + var1 * 0.8F);
        var5 = charr.This(new RectF(var5), 1.2F);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(new Rect(var6));
        var4.setRectPosition(var5);
        var4.setAnimationInterpolation(AnimationInterpolation.ACCELERATE_DECELERATE);
        var3.add(var4);
        var4 = new AnimationObject(var1 + var1);
        var4.setAlpha(0.1F);
        var5 = charr.This(var5, 2.0F);
        var5.offset(0.5F, 0.5F);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(new Rect(var6));
        var4.setRectPosition(var5);
        var3.add(var4);
        var0.setAnimationList(var3);
    }

    private static void Though(MediaObject var0, float var1) {
        float var2 = 410.0F;
        ArrayList var3 = new ArrayList();
        AnimationObject var4 = new AnimationObject(0.0F);
        RectF var5 = new RectF(0.0F / var2, 105.0F / var2, 116.0F / var2, 254.0F / var2);
        var5 = charr.This(var5, thing, of);
        Rect var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(new Rect(var6));
        var4.setRectPosition(var5);
        var3.add(var4);
        var4 = new AnimationObject(var1 * 0.45F);
        var4.setAnimationInterpolation(AnimationInterpolation.ACCELERATE_DECELERATE);
        var5 = new RectF(69.0F / var2, 24.0F / var2, 338.0F / var2, 384.0F / var2);
        var5 = charr.This(var5, thing, of);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(new Rect(var6));
        var4.setRectPosition(var5);
        var3.add(var4);
        var4 = new AnimationObject(var1 * 0.8F);
        var5 = charr.This(new RectF(var5), 1.2F);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(new Rect(var6));
        var4.setRectPosition(var5);
        var4.setAnimationInterpolation(AnimationInterpolation.ACCELERATE_DECELERATE);
        var3.add(var4);
        var4 = new AnimationObject(var1);
        var4.setAlpha(0.1F);
        var5 = charr.This(var5, 2.0F);
        var5.offset(-0.5F, 0.5F);
        var6 = new Rect();
        MiscUtils.fixClipRect(This(var5), var0.getWidth(), var0.getHeight(), var6);
        var4.setClipRect(new Rect(var6));
        var4.setRectPosition(var5);
        var3.add(var4);
        var0.setAnimationList(var3);
    }

    private static void thing(MediaObject var0, float var1, boolean var2) {
        float var3 = 410.0F;
        ArrayList var4 = new ArrayList();
        AnimationObject var5 = new AnimationObject(0.0F);
        RectF var6 = new RectF(98.0F / var3, 43.0F / var3, 289.0F / var3, 372.0F / var3);
        var6 = charr.This(var6, thing, of);
        Rect var7 = new Rect();
        MiscUtils.fixClipRect(This(var6), var0.getWidth(), var0.getHeight(), var7);
        var5.setClipRect(new Rect(var7));
        var5.setRectPosition(var6);
        var4.add(var5);
        var5 = new AnimationObject(var1 * 0.8F);
        var6 = charr.This(var6, 1.2F);
        var7 = new Rect();
        MiscUtils.fixClipRect(This(var6), var0.getWidth(), var0.getHeight(), var7);
        var5.setClipRect(new Rect(var7));
        var5.setRectPosition(var6);
        var4.add(var5);
        var5 = new AnimationObject(var1);
        var6 = new RectF(var6);
        var6.offset(0.0F - var6.right, 0.0F);
        var7 = new Rect();
        MiscUtils.fixClipRect(This(var6), var0.getWidth(), var0.getHeight(), var7);
        var5.setClipRect(new Rect(var7));
        var5.setAlpha(0.8F);
        var5.setRectPosition(var6);
        var4.add(var5);
        var0.setAnimationList(var4);
    }

    private static void of(MediaObject var0, float var1, boolean var2) {
        float var3 = 410.0F;
        ArrayList var4 = new ArrayList();
        AnimationObject var5 = new AnimationObject(0.0F);
        RectF var6 = new RectF(98.0F / var3, 43.0F / var3, 289.0F / var3, 372.0F / var3);
        var6 = charr.This(var6, thing, of);
        var6.offset(1.0F - var6.left, 0.0F);
        Rect var7 = new Rect();
        MiscUtils.fixClipRect(This(var6), var0.getWidth(), var0.getHeight(), var7);
        var5.setClipRect(new Rect(var7));
        var5.setRectPosition(var6);
        var4.add(var5);
        var5 = new AnimationObject(var1 * 0.2F);
        var6 = new RectF(98.0F / var3, 43.0F / var3, 289.0F / var3, 372.0F / var3);
        var6 = charr.This(var6, thing, of);
        var5.setAnimationInterpolation(AnimationInterpolation.ACCELERATE_DECELERATE);
        var7 = new Rect();
        MiscUtils.fixClipRect(This(var6), var0.getWidth(), var0.getHeight(), var7);
        var5.setClipRect(new Rect(var7));
        var5.setRectPosition(var6);
        var4.add(var5);
        var5 = new AnimationObject(var1 * 0.8F);
        var6 = new RectF(0.0F, 0.0F, 1.0F, 1.0F);
        var6 = charr.This(var6, thing, of);
        var5.setAnimationInterpolation(AnimationInterpolation.ACCELERATE_DECELERATE);
        var7 = new Rect();
        MiscUtils.fixClipRect(This(var6), var0.getWidth(), var0.getHeight(), var7);
        var5.setClipRect(new Rect(var7));
        var5.setRectPosition(var6);
        var4.add(var5);
        var5 = new AnimationObject(var1);
        var6 = new RectF(var6);
        var6.offset(0.0F - var6.right, 0.0F);
        var7 = new Rect();
        MiscUtils.fixClipRect(This(var6), var0.getWidth(), var0.getHeight(), var7);
        var5.setClipRect(new Rect(var7));
        var5.setAlpha(0.8F);
        var5.setRectPosition(var6);
        var4.add(var5);
        var0.setAnimationList(var4);
    }
}
