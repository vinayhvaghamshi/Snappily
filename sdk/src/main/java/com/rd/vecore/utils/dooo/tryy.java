package com.rd.vecore.utils.dooo;

import com.rd.vecore.Music;
import com.rd.vecore.models.BlendEffectObject;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.Trailer;
import com.rd.vecore.models.WatermarkBuilder;
import com.rd.vecore.models.caption.CaptionLiteObject;
import com.rd.vecore.models.caption.CaptionObject;
import com.rd.vecore.models.dooo.doo;
import com.rd.vecore.models.dooo.intt;
import com.rd.xpk.editor.modal.AnimationEffects;
import java.util.List;

public class tryy {
public static MediaObject This(float var0, int var1, int var2, boolean var3, List<Music> var4, WatermarkBuilder var5, Trailer var6, List<Scene> var7, int var8, List<CaptionLiteObject> var9, List<CaptionLiteObject> var10, List<CaptionObject> var11, List<BlendEffectObject> var12, List<AnimationEffects> var13, List<intt> var14, List<doo> var15) {
        if (var2 != 0) {
        return null;
        } else if (var3) {
        return null;
        } else if (var4 != null && var4.size() > 0) {
        return null;
        } else if (null != var5) {
        return null;
        } else if (var6 != null) {
        return null;
        } else {
        MediaObject var16 = null;
        if (var7.size() == 1) {
        List var17 = ((Scene)var7.get(0)).getAllMedia();
        if (null != var17 && var17.size() == 1) {
        MediaObject var18 = (MediaObject)var17.get(0);
        if (var18.getInternalObj().thing()) {
        var16 = var18;
        }
        }
        }

        if (null != var16) {
        if (var16.getWidth() != var1 || (float)var16.getWidth() / (float)var16.getHeight() != var0) {
        return null;
        }

        if (var8 != 0 && (float)var8 != var16.getIntrinsicDuration()) {
        return null;
        }

        if (var9 == null || var9.size() > 0) {
        return null;
        }

        if (null == var10 || var10.size() > 0) {
        return null;
        }

        if (null == var11 || var11.size() > 0) {
        return null;
        }

        if (null == var12 || var12.size() > 0) {
        return null;
        }

        if (null == var13 || var13.size() > 0) {
        return null;
        }

        if (null == var14 || var14.size() > 0) {
        return null;
        }

        if (null == var15 || var15.size() > 0) {
        return null;
        }
        }

        return var16;
        }
        }
        }
