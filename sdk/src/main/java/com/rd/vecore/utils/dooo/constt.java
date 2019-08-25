package com.rd.vecore.utils.dooo;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.Bitmap.Config;
import android.os.Environment;
import android.view.View;

import com.rd.vecore.RdVECore;
import com.rd.vecore.models.AspectRatioFitMode;
import com.rd.vecore.models.EffectInfo;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.VideoConfig;
import com.rd.vecore.models.VisualFilterConfig;
import com.rd.vecore.utils.MiscUtils;
import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.xpk.editor.modal.ImageObject;
import com.rd.xpk.editor.modal.tryy;
import com.rd.xpk.editor.utils.EditorUtils.doo;

import java.io.File;
import java.io.FileOutputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class constt {
    private static doo This = new doo() {
        public String getTempPath() {
            return gotoo.thing();
        }

        public String getTempFileNameForSdcard(String var1, String var2) {
            return gotoo.This(var1, var2);
        }

        public String getFileLogPath() {
            return gotoo.of();
        }

        public String getAssetsPath() {
            return gotoo.darkness();
        }
    };
    private static SharedPreferences thing;

    public static void This(Context var0, String var1) throws IllegalAccessException {
        File var2 = null;
        if (null != var1) {
            var2 = new File(var1);
        }

        thing = var0.getSharedPreferences("coreData", 0);
        gotoo.This(var0, var2);
        gotoo.This("sub_");
        gotoo.This("sub_text_");
    }

    public static doo This() {
        return This;
    }

    public static String thing() {
        return gotoo.I();
    }

    public static String of() {
        return gotoo.acknowledge();
    }

    public static String darkness() {
        return gotoo.This();
    }

    public static boolean This(String var0, long var1) {
        boolean var3 = false;
        if (null != thing) {
            var3 = var1 <= thing.getLong(var0, 0L);
        }

        return var3;
    }

    public static void This(String var0) {
        if (null != thing) {
            Editor var1 = thing.edit();
            if (null != var1) {
                var1.putLong(var0, System.currentTimeMillis());
                var1.commit();
                var1 = null;
            }
        }

    }

    public static void I() {
        gotoo.This("sub_");
        gotoo.This("sub_text_");
    }

    public static void This(View var0, String var1) {
        var0.measure(0, 0);
        var0.layout(0, 0, var0.getMeasuredWidth(), var0.getMeasuredHeight());
        Bitmap var2 = This(var0);

        try {
            boolean var4 = Environment.getExternalStorageState().equals("mounted");
            if (!var4) {
                throw new Exception("水印文件创建失败!");
            }

            File var5 = new File(var1);
            FileOutputStream var3 = new FileOutputStream(var5);
            var2.compress(CompressFormat.PNG, 100, var3);
            var3.flush();
            var3.close();
        } catch (Exception var6) {
            var6.printStackTrace();
        }

        var0.destroyDrawingCache();
    }

    private static Bitmap This(View var0) {
        int var1 = var0.getWidth();
        int var2 = var0.getHeight();
        Bitmap var3 = Bitmap.createBitmap(var1, var2, Config.ARGB_8888);
        Canvas var4 = new Canvas(var3);
        var0.layout(0, 0, var1, var2);
        var0.draw(var4);
        return var3;
    }

    public static void This(int var0, int var1, Rect var2, int var3, int var4) {
        if (null != var2) {
            float var5 = (float) var0 / ((float) var1 + 0.0F);
            float var6 = (float) var3 / ((float) var4 + 0.0F);
            int var8;
            if (var5 > var6) {
                var8 = (int) ((float) var4 * var6);
                var2.set(0, 0, var8, var4);
            } else {
                var8 = (int) ((float) var3 / var6);
                var2.set(0, 0, var3, var8);
            }
        }

    }

    public static void This(int var0, int var1, Rect var2, int var3) {
        if (null != var2) {
            var3 = Math.max(176, Math.min(3840, var3));
            if (var0 <= var3 && var1 <= var3) {
                var2.set(0, 0, var0, var1);
            } else {
                int var4 = Math.max(var0, var1);
                float var5 = (float) var3 / ((float) var4 + 0.0F);
                int var6;
                int var7;
                if (var0 >= var1) {
                    var6 = var3;
                    var7 = (int) (var5 * (float) var1);
                } else {
                    var7 = var3;
                    var6 = (int) ((float) var0 * var5);
                }

                var2.set(0, 0, MiscUtils.alignValue(var6, 2), MiscUtils.alignValue(var7, 2));
            }
        }

    }

    public static float This(String var0, VideoConfig var1, boolean var2) {
        tryy var3 = null;
        com.rd.xpk.editor.modal.doo var4 = null;
        String[] var5 = new String[1];
        if (null != var1) {
            var3 = var1.getVideoConfiguration();
            if (var2) {
                var4 = var1.getAudioConfiguration();
                if (var4 == null) {
                    var4 = new com.rd.xpk.editor.modal.doo();
                }
            }
        }

        int var6 = EnhanceVideoEditor.getMediaInfo(var0, var3, var4, var5, var2);
        if (null != var1) {
            var1.setVideoDescription(var5[0]);
        }

        if (var2 && var4 != null) {
            var1.setAudioEncodingParameters(var4.getNumChannels(), var4.getInSamplerate(), var4.getBitrate());
        }

        return var6 > 0 ? (float) var6 / 1000.0F : (float) var6;
    }

    public static float This(float var0, int var1) {
        if (!Float.isNaN(var0)) {
            BigDecimal var2 = new BigDecimal((double) var0);
            return var2.setScale(var1, 3).floatValue();
        } else {
            return var0;
        }
    }

    public static void This(ImageObject var0, MediaObject var1, float var2) {
        if (null != var0 && var1 != null) {
            var2 = This(var2, 2);
            Object var3 = var1.getFilterList();
            if (var3 == null || ((List) var3).size() == 0) {
                var3 = new ArrayList();
                ((List) var3).add(new VisualFilterConfig(0));
            }

            boolean var5 = true;

            for (int var6 = 0; var6 < ((List) var3).size(); ++var6) {
                VisualFilterConfig var4 = (VisualFilterConfig) ((List) var3).get(var6);
                com.rd.xpk.editor.modal.VisualM.doo var7 = var4.build();
                if (var6 == 0 && var1.isBackgroundVisiable() && var1.getAspectRatioFitMode() != null && var1.getAspectRatioFitMode() == AspectRatioFitMode.KEEP_ASPECTRATIO && var2 >= 1.0F && This(var1.getDisAspectRatio(0.0F), 2) + 0.05F < var2 && Float.isNaN(var4.getFeatherX()) && !Float.isNaN(RdVECore.getGlobalFilterFeatherX())) {
                    var7.put("feather", RdVECore.getGlobalFilterFeatherX());
                    var1.setBlendEnabled(true);
                    var0.setBlendEnabled(true);
                }

                var0.addFilterType(var4.getId(), var7, var5);
                var5 = false;
            }

            ArrayList var10 = var1.getEffectInfos();
            if (null != var10) {
                int var11 = var10.size();

                for (int var8 = 0; var8 < var11; ++var8) {
                    EffectInfo var9 = (EffectInfo) var10.get(var8);
                    if (var9.getFilterId() != -1) {
                        if (var9.getStartTime() < var9.getEndTime() && var9.getEndTime() > 0.0F) {
                            var0.addFilterType(var9.getFilterId(), (new com.rd.xpk.editor.modal.VisualM.doo()).setTimelineRange(finall.This(var9.getStartTime()), finall.This(var9.getEndTime())), var5);
                        } else {
                            var0.addFilterType(var9.getFilterId(), new com.rd.xpk.editor.modal.VisualM.doo(), var5);
                        }

                        var5 = false;
                    }
                }
            }

            var0.addFilterTypeFinished();
        }

    }
}
