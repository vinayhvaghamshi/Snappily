package com.rd.veuisdk.tryyy;

import android.content.Context;

import com.rd.vecore.models.AspectRatioFitMode;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.Scene;

import java.util.List;

public class tryy {
    private static String[] This = null;

    public static String[] This(float var0) {
        String var1;
        if (var0 == 1.0F) {
            var1 = "tantan/";
        } else if (var0 == 1.7777778F) {
            var1 = "tantan16-9/";
        } else {
            var1 = "tantan9-16/";
        }

        This = new String[]{var1 + "1.json", var1 + "2.json", var1 + "3.json", var1 + "4.json", var1 + "5.json", var1 + "6.json"};
        return This;
    }

    public static void This(Scene var0, Context var1, float var2) {
        This(var2);
        List var3 = var0.getAllMedia();

        for (int var4 = 0; var4 < var3.size(); ++var4) {
            MediaObject var5 = (MediaObject) var3.get(var4);
            var5.setAspectRatioFitMode(AspectRatioFitMode.KEEP_ASPECTRATIO_EXPANDING);
        }

    }
}
