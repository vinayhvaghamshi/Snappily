package com.rd.vecore.utils.dooo;

//import com.rd.lib.utils.//LogUtil;
import com.rd.vecore.models.EffectType;
import com.rd.vecore.models.dooo.intt;
import com.rd.xpk.editor.modal.MGroup;
import com.rd.xpk.editor.modal.VideoObject;
import com.rd.xpk.editor.modal.VisualM;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class catchh {
    static String This = "TimeEffectUtils";
    private static Map<EffectType, catchh.doo> thing = new HashMap();

    static VideoObject This(VideoObject var0) {
        VideoObject var1 = (VideoObject) var0.clone();
        var1.enableForceSW(true);
        var1.enablePreloading(true);
        var1.setAudioMute(false);
        return var1;
    }

    static VideoObject This(List<VisualM> var0) {
        Object var1 = var0.get(0);
        VideoObject var2 = null;
        if (var1 instanceof MGroup) {
            MGroup var3 = (MGroup) var1;
            var2 = (VideoObject) var3.getChildAt(0);
        } else {
            var2 = (VideoObject) var1;
        }

        return var2;
    }

    private static void This(EffectType var0, catchh.doo var1) {
        thing.put(var0, var1);
    }

    public static List<VisualM> This(intt var0, List<VisualM> var1, Object... var2) {
        catchh.doo var3 = (catchh.doo) thing.get(var0.of());
        if (var0.darkness() < var0.I() && var3 != null) {
            return var3.This(var1, var0.darkness(), var0.I(), var2);
        } else {
            //LogUtil.i(This, "parseEffect: null");
            return null;
        }
    }

    static {
        This(EffectType.SLOW, new thisss());
        This(EffectType.REPEAT, new longg());
    }

    public interface doo {
        List<VisualM> This(List<VisualM> var1, float var2, float var3, Object... var4);
    }
}
