package com.rd.vecore.utils.dooo;

import android.graphics.Bitmap;
import android.graphics.Bitmap.CompressFormat;
import android.text.TextUtils;
import android.util.SparseArray;
import com.rd.vecore.models.caption.FrameInfo;
import com.rd.vecore.models.caption.TimeArray;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

public class neww {
private static String This = neww.class.getName();

public neww() {
        }

public static void This(Bitmap var0, String var1, boolean var2) {
        if (!TextUtils.isEmpty(var1)) {
        File var3 = new File(var1);
        if (var3.exists()) {
        try {
        var3.createNewFile();
        } catch (IOException var6) {
        var6.printStackTrace();
        }
        }

        try {
        FileOutputStream var4 = new FileOutputStream(var3);
        if (var2) {
        var0.compress(CompressFormat.PNG, 98, var4);
        } else {
        var0.compress(CompressFormat.JPEG, 90, var4);
        }

        var4.flush();
        var4.close();
        } catch (Exception var5) {
        var5.printStackTrace();
        }

        }
        }

public static FrameInfo This(int var0, SparseArray<FrameInfo> var1, ArrayList<TimeArray> var2, boolean var3, int var4) {
        FrameInfo var6 = null;
        boolean var7 = false;
        int var18;
        if (null != var1 && (var18 = var1.size()) > 0) {
        boolean var8 = true;

        int var19;
        try {
        var19 = ((FrameInfo)var1.valueAt(1)).time - ((FrameInfo)var1.valueAt(0)).time;
        } catch (Exception var17) {
        var19 = 100;
        }

        int var9 = var2.size();
        FrameInfo var5;
        int var10;
        int var11;
        int var12;
        int var13;
        int var14;
        int var15;
        int var16;
        TimeArray var20;
        if (var9 == 3) {
        var10 = ((TimeArray)var2.get(0)).getDuration() / var19;
        var11 = ((TimeArray)var2.get(0)).getDuration();
        if (var0 <= var11) {
        var12 = Math.abs(((FrameInfo)var1.valueAt(0)).time - var0);

        for(var13 = 0; var13 < var10; ++var13) {
        var5 = (FrameInfo)var1.valueAt(var13);
        var14 = Math.abs(var5.time - var0);
        if (var14 <= var12) {
        var12 = var14;
        var6 = var5;
        }
        }
        } else if (var3) {
        var20 = (TimeArray)var2.get(1);
        var13 = var20.getDuration();
        var14 = (var0 - var11) % var13 / var19;
        var6 = (FrameInfo)var1.valueAt(var20.getBegin() / var19 + var14);
        } else {
        var20 = (TimeArray)var2.get(2);
        if (var0 < var4 - var20.getDuration()) {
        TimeArray var21 = (TimeArray)var2.get(1);
        var14 = var21.getDuration();
        var15 = (var0 - var11) % var14 / var19;
        var6 = (FrameInfo)var1.valueAt(var21.getBegin() / var19 + var15);
        } else if (var0 <= var4) {
        var13 = var4 - var0;
        var14 = var13 / var19;
        var15 = var20.getEnd() / var19 - 1 - var14;
        var16 = Math.min(var18 - 1, Math.max(0, var15));
        var6 = (FrameInfo)var1.valueAt(var16);
        } else {
        var6 = (FrameInfo)var1.valueAt(var18 - 1);
        }
        }
        } else if (var9 == 2) {
        var10 = ((TimeArray)var2.get(0)).getDuration();
        var11 = var10 / var19;
        if (var0 <= var10) {
        var12 = Math.abs(((FrameInfo)var1.valueAt(0)).time - var0);

        for(var13 = 0; var13 < var11; ++var13) {
        var5 = (FrameInfo)var1.valueAt(var13);
        var14 = Math.abs(var5.time - var0);
        if (var14 <= var12) {
        var12 = var14;
        var6 = var5;
        }
        }
        } else if (var3) {
        var20 = (TimeArray)var2.get(1);
        var13 = var20.getDuration();
        var14 = (var0 - var10) % var13 / var19;
        var15 = var20.getBegin() / var19 + var14;
        var16 = Math.max(0, Math.min(var15, var1.size() - 1));
        var6 = (FrameInfo)var1.valueAt(var16);
        } else {
        var20 = (TimeArray)var2.get(1);
        if (var0 < var4) {
        var13 = var20.getDuration();
        var14 = (var0 - var10) % var13 / var19;
        var15 = var20.getBegin() / var19 + var14;
        var16 = Math.max(0, Math.min(var15, var1.size() - 1));
        var6 = (FrameInfo)var1.valueAt(var16);
        }
        }
        } else {
        var10 = Math.abs(((FrameInfo)var1.valueAt(0)).time - var0);

        for(var11 = 0; var11 < var18; ++var11) {
        var5 = (FrameInfo)var1.valueAt(var11);
        var12 = Math.abs(var5.time - var0);
        if (var12 <= var10) {
        var10 = var12;
        var6 = var5;
        }
        }
        }
        }

        return var6;
        }
        }
