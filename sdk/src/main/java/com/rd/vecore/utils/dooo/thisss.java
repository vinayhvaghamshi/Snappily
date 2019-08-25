package com.rd.vecore.utils.dooo;

import com.rd.vecore.utils.dooo.catchh.doo;
import com.rd.xpk.editor.modal.VideoObject;
import com.rd.xpk.editor.modal.VisualM;
import java.util.List;

class thisss implements doo {
private final int thing;
private final float of;
        String This;

public thisss(int var1, float var2) {
        this.This = "SlowTimeEffectGenerator";
        this.thing = var1;
        this.of = var2;
        }

public thisss() {
        this(1000, 0.5F);
        }

public List<VisualM> This(List<VisualM> var1, float var2, float var3, Object... var4) {
        if (var1.size() > 1) {
        return var1;
        } else {
        VideoObject var5 = catchh.This(var1);
        int var6 = var5.getIntrinsicDuration();
        int var7 = var5.getDuration();
        int var8 = (int)(var2 * 1000.0F);
        int var9 = (int)(var3 * 1000.0F);
        int var10 = Math.max(this.thing, var9 - var8);
        var1.clear();
        int var11 = 0;
        int var12 = var5.getTimelineFrom();
        int var13 = var5.getTimelineTo() == 0 ? var7 : var5.getTimelineTo();
        int var14 = var12 + 0;
        VideoObject var15 = catchh.This(var5);
        int var16;
        int var17;
        if (var8 > 0 && var2 < (float)var13) {
        var16 = var5.getTimeStart();
        var17 = (int)((float)var16 + (float)var8 * var15.getSpeed());
        var15.setTimeRange(var16, var17);
        int var18 = Math.min(var14 + var8, var13);
        var15.setTimelineRange(var14, var18);
        var1.add(var15);
        var11 = var17;
        var14 = var18;
        }

        var15 = catchh.This(var5);
        var16 = var11 + (int)((float)(var10 / 2) * var5.getSpeed());
        var15.setTimeRange(var11, var16);
        var17 = Math.min(var13, var12 + var9);
        var15.setTimelineRange(var14, var17);
        float var20 = ((float)(var15.getTimeEnd() - var15.getTimeStart()) + 0.0F) / (float)(var17 - var14);
        var15.setSpeed(var20);
        var15.setAudioMute(false);
        var1.add(var15);
        var11 = var16 + (int)((float)(var10 / 2) * var5.getSpeed());
        var15 = catchh.This(var5);
        if (var9 < var7) {
        var15.setTimeRange(var11, var5.getTimeEnd());
        var15.setTimelineRange(var17, var13);
        float var19 = ((float)(var15.getTimeEnd() - var15.getTimeStart()) + 0.0F) / (float)(var15.getTimelineTo() - var15.getTimelineFrom());
        var15.setSpeed(var19);
        var1.add(var15);
        } else {
        var15.recycle();
        }

        return var1;
        }
        }
        }
