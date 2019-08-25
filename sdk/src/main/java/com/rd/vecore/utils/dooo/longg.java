package com.rd.vecore.utils.dooo;

import com.rd.vecore.utils.dooo.catchh.doo;
import com.rd.xpk.editor.modal.VideoObject;
import com.rd.xpk.editor.modal.VisualM;
import java.util.List;

class longg implements doo {
        String This = "RepeatTimeEffectGenerator";

        longg() {
        }

public List<VisualM> This(List<VisualM> var1, float var2, float var3, Object... var4) {
        if (var1.size() > 1) {
        return var1;
        } else {
        int var5 = (int)(var2 * 1000.0F);
        int var6 = (int)(var3 * 1000.0F);
        int var7 = var6 - var5;
        VideoObject var8 = catchh.This(var1);
        float var9 = var8.getSpeed();
        int var10 = var8.getDuration();
        int var11 = var8.getIntrinsicDuration();
        var1.clear();
        int var12 = 0;
        int var13 = var8.getTimelineFrom();
        int var14 = var8.getTimelineTo() == 0 ? var10 : var8.getTimelineTo();
        int var15 = var13 + 0;
        VideoObject var16 = catchh.This(var8);
        int var17;
        int var18;
        if (var5 > 0) {
        var17 = var8.getTimeStart();
        var18 = (int)((float)var17 + (float)var5 * var9);
        var16.setTimeRange(var17, var18);
        int var19 = Math.min(var15 + var5, var14);
        var16.setTimelineRange(var15, var19);
        var1.add(var16);
        var12 = var18;
        var15 = var19;
        }

        var16 = catchh.This(var8);
        var17 = (int)((float)var12 + (float)var7 * var9);
        var16.setTimeRange(var12, var17);
        var18 = Math.min(var14, var13 + var6);
        var16.setTimelineRange(var15, var18);
        var16.setSpeed(2.0F * var9);
        var16.setAudioMute(true);
        var16.enableRepeat(true);
        var1.add(var16);
        var12 = var16.getTimeEnd();
        if (var6 < var10) {
        var16 = catchh.This(var8);
        var16.setTimeRange(var12, var8.getTimeEnd());
        var16.setTimelineRange(var18, var14);
        float var20 = ((float)(var16.getTimeEnd() - var16.getTimeStart()) + 0.0F) / (float)(var16.getTimelineTo() - var16.getTimelineFrom());
        var16.setSpeed(var20);
        var1.add(var16);
        }

        return var1;
        }
        }
        }
