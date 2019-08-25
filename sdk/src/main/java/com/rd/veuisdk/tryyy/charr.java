package com.rd.veuisdk.tryyy;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;

import com.rd.lib.utils.CoreUtils;
import com.rd.lib.utils.FileUtils;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.models.AnimationGroup;
import com.rd.vecore.models.AnimationObject;
import com.rd.vecore.models.AspectRatioFitMode;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MediaType;
import com.rd.vecore.models.PermutationMode;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.VisualFilterConfig;
import com.rd.vecore.utils.MiscUtils;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.model.AETextMediaInfo;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.voidd;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class charr {
    private List<charr.doo> This;

    public charr() {
    }

    public List<charr.doo> This() {
        return this.This;
    }

    public void This(charr.doo var1) {
        if (null != var1 && this.This != null) {
            int var2 = -1;
            int var3 = this.This.size();

            for (int var4 = 0; var4 < var3; ++var4) {
                if (var1.This != null && ((charr. doo)this.This.get(var4)).This == var1.This){
                    var2 = var4;
                    break;
                }
            }

            if (var2 >= 0) {
                this.This.set(var2, var1);
            }
        }

    }

    public String This(charr.doo var1, float var2) {
        if (null != var1) {
            String var3 = this.thing(var1) + "/";
            if (!TextUtils.isEmpty(var3)) {
                if (var2 == 1.0F) {
                    var3 = var3 + "1-1/";
                } else if (var2 == 1.7777778F) {
                    var3 = var3 + "16-9/";
                } else {
                    var3 = var3 + "9-16/";
                }

                return var3;
            }
        }

        return null;
    }

    private String thing(charr.doo var1) {
        return importt.I() + "/" + var1.I;
    }

    public void This(Context var1) {
        this.This = new ArrayList();
        AssetManager var2 = var1.getAssets();
        String var3 = importt.thing("Agnes-The Unicorn Song", ".mp3");
        if (!voidd.isExist(var3)) {
            CoreUtils.assetRes2File(var2, "quik/Agnes-The Unicorn Song.mp3", var3);
        }

        String var4 = importt.thing("Denny White - Colors", ".mp3");
        if (!voidd.isExist(var4)) {
            CoreUtils.assetRes2File(var2, "quik/Denny White - Colors.mp3", var4);
        }

        String var5 = importt.thing("Kalimba", ".mp3");
        if (!voidd.isExist(var5)) {
            CoreUtils.assetRes2File(var2, "quik/Kalimba.mp3", var5);
        }

        String var6 = importt.thing("Laleh - Colors", ".mp3");
        if (!voidd.isExist(var6)) {
            CoreUtils.assetRes2File(var2, "quik/Laleh - Colors.mp3", var6);
        }

        String var7 = importt.thing("Pushim - Colors", ".mp3");
        if (!voidd.isExist(var7)) {
            CoreUtils.assetRes2File(var2, "quik/Pushim - Colors.mp3", var7);
        }

        String var8 = importt.thing("Quintorigo-Grigio", ".mp3");
        if (!voidd.isExist(var8)) {
            CoreUtils.assetRes2File(var2, "quik/Quintorigo-Grigio.mp3", var8);
        }

        String var9 = importt.thing("Sleep Away", ".mp3");
        if (!voidd.isExist(var9)) {
            CoreUtils.assetRes2File(var2, "quik/Sleep Away.mp3", var9);
        }

        String var10 = importt.thing("Stefanie Heinzmann - Like A Bullet", ".mp3");
        if (!voidd.isExist(var10)) {
            CoreUtils.assetRes2File(var2, "quik/Stefanie Heinzmann - Like A Bullet.mp3", var10);
        }

        String var11 = importt.thing("The Pass - Colors", ".mp3");
        if (!voidd.isExist(var11)) {
            CoreUtils.assetRes2File(var2, "quik/The Pass - Colors.mp3", var11);
        }

        String var12 = importt.thing("Bebe-Siempre Me Quedará", ".mp3");
        if (!voidd.isExist(var12)) {
            CoreUtils.assetRes2File(var2, "quik/Bebe-Siempre Me Quedará.mp3", var12);
        }

        String var13 = importt.thing("Glee Cast-All About That Bass", ".mp3");
        if (!voidd.isExist(var13)) {
            CoreUtils.assetRes2File(var2, "quik/Glee Cast-All About That Bass.mp3", var13);
        }

        String var14 = importt.thing("Gala[欧美]-Faraway", ".mp3");
        if (!voidd.isExist(var14)) {
            CoreUtils.assetRes2File(var2, "quik/Gala[欧美]-Faraway.mp3", var14);
        }

        String var15 = importt.thing("tantan", ".mp3");
        if (!voidd.isExist(var15)) {
            CoreUtils.assetRes2File(var2, "quik/tantan.mp3", var15);
        }

        String[] var16 = new String[]{"Action.zip", "Grammy.zip", "Boxed.zip", "Epic.zip", "Slice.zip", "Sunny.zip", "Raw.zip", "Serene.zip", "Flick.zip", "Lapse2.zip", "Jolly.zip", "Light.lottie.zip"};
        int var17 = var16.length;

        String var20;
        for (int var18 = 0; var18 < var17; ++var18) {
            String var19 = var16[var18];
            if (!TextUtils.isEmpty(var19)) {
                var20 = importt.I() + "/" + var19;
                if (!FileUtils.isExist(var20)) {
                    CoreUtils.assetRes2File(var2, "quik/" + var19, var20);
                }

                try {
                    String var21 = voidd.unzip(var20, importt.I());
                } catch (IOException var23) {
                    var23.printStackTrace();
                }
            }
        }

        this.This.add(new charr. doo(charr. iff.thing, drawable.qk_action, var10, "Action", true));
        this.This.add(new charr. doo(charr. iff.of, drawable.qk_grammy, var11, "Grammy", true));
        this.This.add(new charr. doo(charr. iff.darkness, drawable.qk_boxed, var5, "Boxed", true));
        this.This.add(new charr. doo(charr. iff.I, drawable.qk_action, var12, "Epic", true));
        this.This.add(new charr. doo(charr. iff.acknowledge, drawable.qk_slice, var9, "Slice", true));
        this.This.add(new charr. doo(charr. iff.mine, drawable.qk_sunny, var4, "Sunny", true));
        this.This.add(new charr. doo(charr. iff.From, drawable.qk_action, var13, "Raw", false));
        this.This.add(new charr. doo(charr. iff.The, drawable.qk_serene, var14, "Serene", true));
        this.This.add(new charr. doo(charr. iff.Tempest, drawable.qk_flick, var5, "Flick", false));
        this.This.add(new charr. doo(charr. iff.Though, drawable.qk_lapse, var7, "Lapse2", true));
        this.This.add(new charr. doo(charr. iff.V, drawable.qk_jolly, var15, "Jolly", false));
        String var24 = (new File(importt.I(), "light.zip")).getAbsolutePath();
        if (!voidd.isExist(var24)) {
            CoreUtils.assetRes2File(var2, "quik/light.zip", var24);
        }

        try {
            File var25 = new File(var24);
            var20 = voidd.unzip(var24, var25.getParent());
            this.This.add(new charr. doo(charr. iff.
            i, drawable.qk_light, var20 + "music.mp3", var20 + "screen.mp4", "Light.lottie", false))
            ;
        } catch (IOException var22) {
            var22.printStackTrace();
        }

    }

    public void This(Scene var1, VirtualVideo var2, charr.iff var3, float var4, Context var5) {
        if (var3.equals(charr. iff.thing)){
            var1.setPermutationMode(PermutationMode.COMBINATION_MODE);
            com.rd.veuisdk. tryyy.doo.This(var1, var4);
        } else if (var3.equals(charr. iff.Though)){
            var1.setPermutationMode(PermutationMode.COMBINATION_MODE);
            bytee.This(var1, var4);
        } else if (var3.equals(charr. iff.of)){
            var1.setPermutationMode(PermutationMode.LINEAR_MODE);
            neww.This(var1, var2, var4);
        } else if (var3.equals(charr. iff.darkness)){
            var1.setPermutationMode(PermutationMode.COMBINATION_MODE);
            com.rd.veuisdk. tryyy.iff.This(var1, var4);
        } else if (var3.equals(charr. iff.I)){
            var1.setPermutationMode(PermutationMode.COMBINATION_MODE);
            forr.This(var1, var4);
        } else if (var3.equals(charr. iff.acknowledge)){
            var1.setPermutationMode(PermutationMode.COMBINATION_MODE);
            longg.This(var1, var4);
        } else if (var3.equals(charr. iff.mine)){
            var1.setPermutationMode(PermutationMode.COMBINATION_MODE);
            thisss.This(var1, var4);
        } else if (var3.equals(charr. iff.From)){
            var1.setPermutationMode(PermutationMode.COMBINATION_MODE);
        elsee.This(var1, var4);
        } else if (var3.equals(charr. iff.The)){
            var1.setPermutationMode(PermutationMode.COMBINATION_MODE);
        gotoo.This(var1, var4);
        } else if (var3.equals(charr. iff.V)){
            var1.setPermutationMode(PermutationMode.LINEAR_MODE);
            tryy.This(var1, var5, var4);
        } else if (var3.equals(charr. iff.Tempest)){
            var1.setPermutationMode(PermutationMode.COMBINATION_MODE);
            intt.This(var1, var4);
        } else if (var3.equals(charr. iff.i)){
            var1.setPermutationMode(PermutationMode.LINEAR_MODE);
        casee.This(var1, var4);
        } else{
            var1.setPermutationMode(PermutationMode.LINEAR_MODE);
        }

        if (var1.getPermutationMode() == PermutationMode.COMBINATION_MODE) {
            var1.setDisAspectRatio(var4);
        }

    }

    static RectF This(RectF var0, float var1) {
        if (var1 >= 0.0F) {
            Matrix var2 = new Matrix();
            var2.postScale(var1, var1, var0.centerX(), var0.centerY());
            RectF var3 = new RectF();
            var2.mapRect(var3, var0);
            var2 = null;
            return var3;
        } else {
            return new RectF(var0);
        }
    }

    static RectF This(RectF var0, float var1, float var2) {
        if (var1 < 0.0F && var2 < 0.0F) {
            return new RectF(var0);
        } else {
            Matrix var3 = new Matrix();
            var3.postScale(var1, var2, var0.centerX(), var0.centerY());
            RectF var4 = new RectF();
            var3.mapRect(var4, var0);
            var3 = null;
            return var4;
        }
    }

    static Rect This(Rect var0, float var1) {
        if (var1 >= 0.0F) {
            Matrix var2 = new Matrix();
            var2.postScale(var1, var1, (float) var0.centerX(), (float) var0.centerY());
            RectF var3 = new RectF();
            var2.mapRect(var3, new RectF(var0));
            var2 = null;
            return new Rect((int) var3.left, (int) var3.top, (int) var3.right, (int) var3.bottom);
        } else {
            return new Rect(var0);
        }
    }

    static RectF This(RectF var0, RectF var1) {
        RectF var2 = new RectF();
        float var3 = var0.width();
        float var4 = var0.height();
        var2.set(var0.left + var3 * var1.left, var0.top + var4 * var1.top, var0.left + var3 * var1.right, var0.top + var4 * var1.bottom);
        return var2;
    }

    static RectF This(float var0) {
        if (var0 == 1.0F) {
            return new RectF(0.0F, 0.0F, 1.0F, 1.0F);
        } else {
            float var1;
            if (var0 == 1.7777778F) {
                var1 = 0.21875F;
                return new RectF(0.0F, var1, 1.0F, 1.0F - var1);
            } else {
                var1 = 0.21875F;
                return new RectF(var1, 0.0F, 1.0F - var1, 1.0F);
            }
        }
    }

    public static void This(MediaObject var0, float var1) {
        if (var0.getMediaType() == MediaType.MEDIA_VIDEO_TYPE && var0.getWidth() < var0.getHeight()) {
            if (var1 != 0.56666666F) {
                Rect var2 = new Rect();
                float var3 = 1.0F;
                if (var1 == 1.7777778F) {
                    var3 = 1.7777778F;
                }

                MiscUtils.fixClipRect(var3, var0.getWidth(), var0.getHeight(), var2);
                var0.setClipRectF(new RectF(var2));
                var0.setBlendEnabled(true);
                var0.setBackgroundFilterType(65548, 0.1F);

                try {
                    var0.changeFilter((new VisualFilterConfig(0)).setFeatherX(0.1F));
                } catch (InvalidArgumentException var5) {
                    var5.printStackTrace();
                }
            } else {
                var0.setAspectRatioFitMode(AspectRatioFitMode.KEEP_ASPECTRATIO_EXPANDING);
            }
        }

    }

    public static void This(MediaObject var0, RectF var1, float var2) {
        ArrayList var3 = new ArrayList();
        AnimationObject var4 = new AnimationObject(0.0F);
        var4.setRectPosition(new RectF(0.0F, 0.0F, 1.0F, 1.0F));
        int var5 = var0.getWidth();
        int var6 = var0.getHeight();
        Rect var7 = new Rect();
        MiscUtils.fixClipRect(This(var1, var4.getRectPosition()), var5, var6, var7);
        var4.setClipRect(var7);
        var4.setAlpha(1.0F);
        var3.add(var4);
        var4 = new AnimationObject(var2);
        var4.setRectPosition(new RectF(0.0F, 0.0F, 1.0F, 1.0F));
        var7 = new Rect();
        MiscUtils.fixClipRect(This(var1, var4.getRectPosition()), var5, var6, var7);
        var4.setClipRect(var7);
        var4.setAlpha(0.1F);
        var3.add(var4);
        var0.addAnimationGroup(new AnimationGroup(var3));
    }

    public static float This(float var0, float var1) {
        float var2 = var1 - var0;
        BigDecimal var3 = new BigDecimal((double) var2);
        return var3.setScale(3, 4).floatValue();
    }

    public static enum iff {
        This,
        thing,
        of,
        darkness,
        I,
        acknowledge,
        mine,
        From,
        The,
        Tempest,
        V,
        i,
        Though;

        private iff() {
        }
    }

    public static class doo {
        public charr.iff This;
        public int thing;
        public String of;
        public String darkness;
        public String I;
        private List<AETextMediaInfo> acknowledge;
        private boolean mine;

        public doo(charr.iff var1, int var2, String var3, String var4, boolean var5) {
            this.mine = false;
            this.This = var1;
            this.thing = var2;
            this.of = var3;
            this.I = var4;
            this.mine = var5;
        }

        public doo(charr.iff var1, int var2, String var3, String var4, String var5, boolean var6) {
            this(var1, var2, var3, var5, var6);
            this.darkness = var4;
        }

        public String toString() {
            return "EffectInfo{mQuikTemplate=" + this.This + ", icon=" + this.thing + ", musicPath='" + this.of + '\'' + ", blendPath='" + this.darkness + '\'' + ", aeZipName='" + this.I + '\'' + ", mAETextMediaList=" + this.acknowledge + ", isPiantou=" + this.mine + '}';
        }

        public List<AETextMediaInfo> This() {
            return this.acknowledge;
        }

        public void This(List<AETextMediaInfo> var1) {
            this.acknowledge = var1;
        }

        public boolean thing() {
            return this.mine;
        }
    }
}
