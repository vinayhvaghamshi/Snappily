package com.rd.recorder.ifff;

import android.annotation.SuppressLint;
import android.content.Context;
import android.hardware.Camera;
import android.hardware.Camera.CameraInfo;
import android.hardware.Camera.Parameters;
import android.hardware.Camera.Size;
import android.view.WindowManager;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class iff {
    public static boolean This(String var0, List<String> var1) {
        return var1 != null && var1.indexOf(var0) >= 0;
    }

    public static int This(int var0, int var1) {
        boolean var2 = false;
        if (var1 == -1) {
            var2 = true;
        } else {
            int var3 = Math.abs(var0 - var1);
            var3 = Math.min(var3, 360 - var3);
            var2 = var3 >= 50;
        }

        return var2 ? (var0 + 45) / 90 * 90 % 360 : var1;
    }

    public static int This(Context var0, int var1) {
        return thing(This(var0), var1);
    }

    private static int thing(int var0, int var1) {
        CameraInfo var3 = new CameraInfo();
        Camera.getCameraInfo(var1, var3);
        int var2;
        if (var3.facing == 1) {
            var2 = (var3.orientation + var0) % 360;
            var2 = (360 - var2) % 360;
        } else {
            var2 = (var3.orientation - var0 + 360) % 360;
        }

        return var2;
    }

    public static int This(Context var0) {
        @SuppressLint("WrongConstant") int var1 = ((WindowManager) var0.getSystemService("window")).getDefaultDisplay().getRotation();
        switch (var1) {
            case 0:
                return 0;
            case 1:
                return 90;
            case 2:
                return 180;
            case 3:
                return 270;
            default:
                return 0;
        }
    }

    public static int This(Parameters var0, int var1) {
        List var2 = var0.getSupportedPreviewFpsRange();
        int var3 = -1;
        boolean var4 = true;
        Iterator var5 = var2.iterator();

        while (var5.hasNext()) {
            int[] var6 = (int[]) var5.next();
            if (var3 == -1) {
                var3 = var6[0];
            }

            if (var6[0] <= var3 && var6[1] == var1) {
                var3 = var6[0];
                var0.setPreviewFpsRange(var6[0], var6[1]);
                var4 = true;
            }
        }

        if (var4) {
            return var1;
        } else {
            int[] var7 = new int[2];
            var0.getPreviewFpsRange(var7);
            int var8;
            if (var7[0] == var7[1]) {
                var8 = var7[0];
            } else {
                var8 = var7[1] / 2;
            }

            return var8;
        }
    }

    public static void This(Size var0, List<Size> var1) {
        float var2 = (float) var0.width / (float) var0.height;
        float var3 = 0.0F;
        int var4 = var0.width;
        int var5 = var0.height;
        int var6 = Math.max(var4, var5);
        boolean var7 = false;
        int var8 = var1.size();
        ArrayList var9 = new ArrayList();

        int var10;
        Size var11;
        for (var10 = 0; var10 < var8; ++var10) {
            var11 = (Size) var1.get(var10);
            var3 = (float) var11.width / (float) var11.height;
            int var12 = Math.max(var11.width, var11.height);
            if (var3 == var2 && var6 <= var12 && var12 <= 1280) {
                var0.width = var11.width;
                var0.height = var11.height;
                var7 = true;
                var9.add(var11);
            }
        }

        if (var7) {
            var10 = var9.size();

            for (int var13 = 0; var13 < var10; ++var13) {
                Size var14 = (Size) var9.get(var13);
                if (var14.width == var4 && var5 == var14.height) {
                    var0.width = var14.width;
                    var0.height = var14.height;
                }
            }
        }

        if (!var7) {
            for (var10 = 0; var10 < var8; ++var10) {
                var11 = (Size) var1.get(var10);
                var3 = (float) var11.width / (float) var11.height;
                if (var11.width <= var4 && var3 == var2 && var0.width == 640) {
                    var0.width = var11.width;
                    var0.height = var11.height;
                    var7 = true;
                    break;
                }
            }
        }

        if (!var7) {
            var0.width = 640;
            var0.height = 480;
        }

    }

    public static boolean This(Camera var0, int var1) {
        Parameters var2 = var0.getParameters();
        if (null != var2) {
            int var3 = var2.getMinExposureCompensation();
            int var4 = var2.getMaxExposureCompensation();
            if (var3 <= var1 && var1 <= var4) {
                var2.setExposureCompensation(var1);
                var0.setParameters(var2);
                return true;
            }
        }

        return false;
    }
}
