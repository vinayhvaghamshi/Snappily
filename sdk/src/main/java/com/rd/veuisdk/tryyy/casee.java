package com.rd.veuisdk.tryyy;

import com.rd.vecore.models.AspectRatioFitMode;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MediaType;
import com.rd.vecore.models.Scene;
import java.util.List;

class casee {
public static void This(Scene var0, float var1) {
        List var2 = var0.getAllMedia();
        float[] var3 = new float[]{1.0F, 6.0F, 3.7F};
        float var4 = 0.0F;

        for(int var5 = 0; var5 < var2.size(); ++var5) {
        MediaObject var6 = (MediaObject)var2.get(var5);
        float var7 = var3[var5 % var3.length];
        if (var6.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
        var7 = Math.min(var7, var6.getIntrinsicDuration());
        } else {
        var6.setIntrinsicDuration(var7);
        }

        float var8 = var4 + var7;
        var6.setTimelineRange(var4, var8);
        if (var6.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
        var6.setTimeRange(0.0F, Math.min(var6.getLineDuration(), var6.getIntrinsicDuration()));
        if (var6.getWidth() < var6.getHeight()) {
        charr.This(var6, var1);
        } else {
        var6.setAspectRatioFitMode(AspectRatioFitMode.KEEP_ASPECTRATIO_EXPANDING);
        }
        } else {
        var6.setAspectRatioFitMode(AspectRatioFitMode.KEEP_ASPECTRATIO_EXPANDING);
        }

        var4 = var8;
        }

        }
        }
