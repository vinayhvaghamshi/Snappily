package com.rd.veuisdk.utils;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.Bitmap.Config;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class tryy {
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

    public static void This(Bitmap var0, String var1) {
        This(var0, var1, false);
    }

    public static Bitmap This(Drawable var0, int var1, int var2) {
        @SuppressLint("WrongConstant") Bitmap var3 = Bitmap.createBitmap(var1, var2, var0.getOpacity() != -1 ? Config.ARGB_8888 : Config.RGB_565);
        Canvas var4 = new Canvas(var3);
        var0.setBounds(0, 0, var1, var2);
        var0.draw(var4);
        return var3;
    }

    public static Bitmap This(Bitmap var0, int var1, int var2) {
        if (null != var0 && !var0.isRecycled()) {
            Bitmap var3 = Bitmap.createBitmap(var1, var2, Config.ARGB_8888);
            Canvas var4 = new Canvas(var3);
            var4.drawBitmap(var0, (Rect) null, new Rect(0, 0, var1, var2), new Paint());
            var4.save();
            return var3;
        } else {
            return null;
        }
    }
}
