package com.rd.vecore.utils;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.utils.dooo.constt;
import com.rd.xpk.editor.modal.M;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

public class MiscUtils {
    public MiscUtils() {
    }

    public static int alignValue(int var0, int var1) {
        return var0 + (var1 - 1) & ~(var1 - 1);
    }

    public static boolean existsFile(Context var0, String var1) {
        if (TextUtils.isEmpty(var1)) {
            return false;
        } else if (var1.startsWith("asset://") && var0 != null) {
            if (var1.startsWith("asset:///")) {
                var1 = var1.replace("asset:///", "");
            } else {
                var1 = var1.replace("asset://", "");
            }

            InputStream var2 = null;

            boolean var4;
            try {
                var2 = var0.getAssets().open(var1);
                boolean var3 = true;
                return var3;
            } catch (IOException var14) {
                var4 = false;
            } finally {
                if (var2 != null) {
                    try {
                        var2.close();
                    } catch (IOException var13) {
                    }

                    var2 = null;
                }

            }

            return var4;
        } else {
            return (new File(var1)).exists();
        }
    }

    public static void fixZoomTarget(int var0, int var1, Rect var2, int var3) {
        constt.This(var0, var1, var2, var3);
    }

    public static void fixClipRect(RectF var0, int var1, int var2, Rect var3) {
        if (null != var0 && !var0.isEmpty()) {
            fixClipRect(var0.width() / var0.height(), var1, var2, var3);
        }

    }

    public static void fixClipRect(float var0, int var1, int var2, Rect var3) {
        M.getClipSrcRect(var1, var2, var0, var3);
    }

    public static void fixZoomTarget(int var0, int var1, Rect var2, int var3, int var4) {
        constt.This(var0, var1, var2, var3, var4);
    }

    public static void fixClipRect(MediaObject var0, float var1) {
        Rect var2 = new Rect();
        RectF var3 = new RectF();
        M.getClipSrcRect(var0.getWidth(), var0.getHeight(), var1, var2);
        var3.set((float)var2.left, (float)var2.top, (float)var2.right, (float)var2.bottom);
        var0.setClipRectF(var3);
    }

    public static String getAEPath() {
        return constt.of();
    }

    public static boolean enableMVDir(String var0, long var1) {
        return constt.This(var0, var1);
    }

    public static void setMVDirModifi(String var0) {
        constt.This(var0);
    }
}
