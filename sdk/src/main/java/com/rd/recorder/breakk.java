package com.rd.recorder;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Bitmap.Config;
import android.graphics.Matrix.ScaleToFit;
import android.graphics.Paint.Style;
import android.text.TextUtils;
import android.util.Log;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.Map.Entry;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

class breakk {
    private boolean thing = false;
    private String of;
    private JSONObject darkness;
    private int I;
    private double acknowledge;
    private int mine;
    private double From;
    private Context The;
    private String Tempest;
    public String This;
    private String V;
    private breakk.iff i;
    private boolean Though;
    private AssetManager thiss;
    private HashMap<Integer, ArrayList<bytee>> be;
    private Paint madness;

    public breakk(Context var1) {
        breakk.this.of = breakk.this.toString();
        breakk.this.darkness = null;
        breakk.this.I = -1;
        breakk.this.acknowledge = -1.0D;
        breakk.this.mine = 0;
        breakk.this.From = 0.0D;
        breakk.this.Tempest = null;
        breakk.this.This = "frame_shot";
        breakk.this.V = "frame_shot";
        breakk.this.i = breakk.iff.of;
        breakk.this.Though = false;
        breakk.this.This(var1);
    }

    boolean This() {
        return breakk.this.thing;
    }

    void This(String var1) {
        breakk.this.thing = false;
        Set var2;
        if (null != breakk.this.be && breakk.this.be.size() > 0) {
            var2 = breakk.this.be.entrySet();
            Iterator var4 = var2.iterator();

            while (var4.hasNext()) {
                Entry var5 = (Entry) var4.next();
                ArrayList var6 = (ArrayList) var5.getValue();

                for (int var7 = 0; var7 < var6.size(); ++var7) {
                    bytee var3 = (bytee) var6.remove(var7);
                    if (null != var3) {
                        var3.This();
                    }
                }

                var6.clear();
            }

            breakk.this.be.clear();
        }

        var2 = null;
        File var8;
        if (null != var1 && !TextUtils.isEmpty(var1) && (var8 = new File(var1)).exists()) {
            breakk.this.i = breakk.iff.thing;
            breakk.this.Tempest = var8.getName();
            breakk.this.V = var8.getParent();
            breakk.this.of();
            breakk.this.thing = true;
        } else {
            breakk.this.thing = false;
        }

    }

    void This(Context var1) {
        breakk.this.The = var1;
        breakk.this.madness = new Paint();
        breakk.this.madness.setAntiAlias(true);
        breakk.this.madness.setColor(-16777216);
    }

    private boolean of() {
        breakk.this.Though = false;
        if (breakk.this.Tempest != null && breakk.this.V != null) {
            if (breakk.this.thiss == null) {
                breakk.this.thiss = breakk.this.The.getAssets();
            }

            breakk.this.darkness = breakk.this.I();
            if (breakk.this.darkness == null) {
                Log.e("mjson", "[ERROR] flajson file read error");
                return false;
            } else {
                breakk.this.darkness();
                breakk.this.Though = true;
                return true;
            }
        } else {
            Log.e("init", "[ERROR] mFlashName/mFlashDir is null");
            return false;
        }
    }

    void This(double var1) {
        breakk.this.From += var1;
    }

    private void This(int var1, bytee var2) {
        if (null == breakk.this.be) {
            breakk.this.be = new HashMap();
        }

        if (breakk.this.be.containsKey(var1)) {
            ((ArrayList) breakk.this.be.get(var1)).add(var2);
        } else {
            ArrayList var3 = new ArrayList();
            var3.add(var2);
            breakk.this.be.put(var1, var3);
        }

    }

    private void darkness() {
        int var1;
        int var3;
        if (null != breakk.this.be) {
            for (var1 = 0; var1 < breakk.this.be.size(); ++var1) {
                ArrayList var2 = (ArrayList) breakk.this.be.remove(0);
                if (null != var2 && var2.size() > 0) {
                    for (var3 = 0; var3 < var2.size(); ++var3) {
                        ((bytee) var2.get(0)).This();
                    }
                }
            }

            breakk.this.be.clear();
        }

        try {
            var1 = 0;
            breakk.this.acknowledge = (double) breakk.this.darkness.getInt("frameDuration");
            JSONArray var10 = breakk.this.darkness.getJSONArray("itemList");
            var3 = var10.length();

            int var4;
            JSONObject var5;
            int var6;
            for (var4 = 0; var4 < var3; ++var4) {
                var5 = var10.getJSONObject(var4);
                var6 = var5.getInt("frames");
                var1 = Math.max(var1, var6);
            }

            for (var4 = 0; var4 < var3; ++var4) {
                var5 = var10.getJSONObject(var4);
                var6 = var5.getInt("frames");

                for (int var7 = 0; var7 < var1; ++var7) {
                    bytee var8 = new bytee(var5);
                    if (var6 != var1) {
                        var8.darkness = breakk.this.V + "/" + breakk.this.Tempest + "/" + var8.This + "/" + var8.This + "_" + 0 + ".png";
                        var8.I = breakk.this.thing(var8.This + "/" + var8.This + "_" + var7 % var6 + ".png");
                        var8.acknowledge = var7;
                    } else {
                        var8.darkness = breakk.this.V + "/" + breakk.this.Tempest + "/" + var8.This + "/" + var8.This + "_" + var7 + ".png";
                        var8.I = breakk.this.thing(var8.This + "/" + var8.This + "_" + var7 + ".png");
                        var8.acknowledge = var7;
                    }

                    breakk.this.This(var7, var8);
                }
            }
        } catch (JSONException var9) {
            var9.printStackTrace();
        }

        breakk.this.I = breakk.this.be.size();
    }

    double thing() {
        return breakk.this.Though ? breakk.this.acknowledge : 0.0D;
    }

    private JSONObject I() {
        JSONObject var1 = null;
        String var2 = breakk.this.V + "/" + breakk.this.Tempest + "/params.json";

        try {
            String var3 = breakk.this.This(var2, breakk.forr.This).This;
            var1 = new JSONObject(var3);
        } catch (JSONException var4) {
            var4.printStackTrace();
        }

        return var1;
    }

    private Bitmap thing(String var1) {
        String var2 = breakk.this.V + "/" + breakk.this.Tempest + "/" + var1;
        byte[] var3 = breakk.this.This(var2, breakk.forr.thing).thing;
        return BitmapFactory.decodeByteArray(var3, 0, var3.length);
    }

    private breakk.doo This(String var1, breakk.forr var2) {
        String var3;
        byte[] var4;
        var3 = null;
        var4 = null;
        label221:
        switch (breakk.this.i.ordinal()) {
            case 1:
                InputStream var5 = null;

                try {
                    try {
                        var5 = breakk.this.thiss.open(var1);
                        switch (var2.ordinal()) {
                            case 1:
                                var3 = breakk.this.This(var5);
                                break label221;
                            case 2:
                                var4 = breakk.this.thing(var5);
                        }
                    } catch (IOException var32) {
                        var32.printStackTrace();
                    }
                    break;
                } finally {
                    if (var5 != null) {
                        try {
                            var5.close();
                        } catch (IOException var29) {
                            var29.printStackTrace();
                        }
                    }

                }
            case 2:
                File var6 = new File(var1);
                if (var6.isFile()) {
                    FileInputStream var7 = null;

                    try {
                        var7 = new FileInputStream(var6);
                        switch (var2.ordinal()) {
                            case 1:
                                var3 = breakk.this.This((InputStream) var7);
                                break;
                            case 2:
                                var4 = breakk.this.thing((InputStream) var7);
                        }
                    } catch (IOException var31) {
                        var31.printStackTrace();
                    } finally {
                        if (var7 != null) {
                            try {
                                var7.close();
                            } catch (IOException var30) {
                                var30.printStackTrace();
                            }
                        }

                    }
                }
        }

        breakk.doo var35 = new breakk.doo();
        var35.thing = var4;
        var35.This = var3;
        return var35;
    }

    private String This(InputStream var1) {
        StringBuilder var2 = null;

        try {
            byte[] var3 = new byte[8096];
            boolean var4 = true;
            var2 = new StringBuilder();

            int var6;
            while ((var6 = var1.read(var3)) > 0) {
                var2.append(new String(var3, 0, var6));
            }
        } catch (IOException var5) {
            var2 = null;
            var5.printStackTrace();
        }

        return var2 != null ? var2.toString() : null;
    }

    private byte[] thing(InputStream var1) {
        Object var2 = null;

        byte[] var5;
        try {
            var5 = new byte[var1.available()];
            var1.read(var5);
        } catch (IOException var4) {
            var5 = null;
            var4.printStackTrace();
        }

        return var5;
    }

    boolean This(Canvas var1, int var2, int var3, int var4, int var5, int var6, int[] var7, int[] var8, int[] var9, RectF var10) {
        if (!breakk.this.Though) {
            return false;
        } else {
            int var11 = (int) (breakk.this.From / breakk.this.acknowledge);
            int var12 = var11 % breakk.this.I;
            breakk.this.This(var1, var12, true, var2, var3, var4, var5, var6, var7, var8, var9, var10);
            return true;
        }
    }

    void This(Canvas var1, int var2, boolean var3, int var4, int var5, int var6, int var7, int var8, int[] var9, int[] var10, int[] var11, RectF var12) {
        if (breakk.this.Though) {
            ArrayList var13 = (ArrayList) breakk.this.be.get(var2);
            Bitmap var14 = Bitmap.createBitmap(var5, var6, Config.ARGB_8888);
            Canvas var15 = new Canvas(var14);
            double var16 = 1.0D;
            double var18 = 390.0D;
            var16 = (double) var12.width() / var18;
            boolean var20 = null != var9;

            for (int var21 = var13.size() - 1; var21 >= 0; --var21) {
                bytee var22 = (bytee) var13.get(var21);
                Rect var23 = null;
                int var24;
                int var25;
                int var26;
                int var27;
                if (var20) {
                    if (var22.mine == 3) {
                        var24 = (int) ((double) var22.of * var16);
                        var25 = (int) ((double) var22.thing * var16);
                        var26 = var11[1] - var24 / 2;
                        var27 = var11[0] - var25 / 2;
                        var23 = new Rect(var27, var26, var27 + var25, var26 + var24);
                    } else if (var22.mine == 4) {
                        var24 = (int) ((double) var22.of * var16);
                        var25 = (int) ((double) var22.thing * var16);
                        var26 = (var9[0] + var10[0]) / 2 - var25 / 2;
                        var27 = var11[1] - (var11[1] - Math.min(var9[1], var10[1])) / 2 - var24 / 2;
                        var23 = new Rect(var26, var27, var26 + var25, var27 + var24);
                    }
                }

                if (var22.mine == 5) {
                    var24 = (int) ((double) var22.of * var16);
                    var25 = (int) ((double) var22.thing * var16);
                    var26 = (int) (var12.left + var12.width() / 2.0F);
                    var27 = var26 - var25 / 2;
                    int var28 = (int) (var12.top - (float) var24);
                    var23 = new Rect(var27, var28, var27 + var25, var28 + var24);
                } else if (var22.mine == 6) {
                    var24 = (int) ((double) var22.of * var16);
                    var25 = (int) ((double) var22.thing * var16);
                    var26 = (int) (var12.left + var12.width() / 2.0F - (float) (var25 / 2));
                    var27 = (int) var12.bottom;
                    var23 = new Rect(var26, var27, var26 + var25, var27 + var24);
                } else if (var22.mine == 0) {
                    var24 = (int) ((double) var22.of * var16);
                    var25 = (int) ((double) var22.thing * var16);
                    var26 = (int) (var12.left + var12.width() / 2.0F - (float) (var25 / 2));
                    var27 = (int) (var12.top + var12.height() / 2.0F - (float) (var24 / 2));
                    var23 = new Rect(var26, var27, var26 + var25, var27 + var24);
                } else if (var22.From == 1) {
                    var24 = (int) ((double) var5 * var22.The[0]);
                    var25 = (int) ((double) var6 * var22.The[1]);
                    var23 = new Rect(var24, var25, var24 + var22.thing, var25 + var22.of);
                }

                if (null != var23 && null != var22.I && !var22.I.isRecycled()) {
                    Matrix var30 = new Matrix();
                    var30.setRectToRect(new RectF(0.0F, 0.0F, (float) var22.I.getWidth(), (float) var22.I.getHeight()), new RectF(var23), ScaleToFit.END);
                    if (var22.From == 2 && var20) {
                        var30.postRotate((float) var4, (float) ((var9[0] + var9[0] + var10[0]) / 3), (float) ((var9[1] + var9[1] + var10[1]) / 3));
                    }

                    breakk.this.madness.setTextSize(40.0F);
                    breakk.this.madness.setStyle(Style.STROKE);
                    var15.drawBitmap(var22.I, var30, breakk.this.madness);
                }
            }

            var15.save();
            Matrix var29 = new Matrix();
            var29.setRectToRect(new RectF(0.0F, 0.0F, (float) var5, (float) var6), new RectF(0.0F, 0.0F, (float) var5, (float) var6), ScaleToFit.CENTER);
            var1.drawBitmap(var14, var29, breakk.this.madness);
        }
    }

    private class doo {
        String This;
        byte[] thing;

        private doo() {
        }
    }

    private static enum forr {
        This,
        thing;

        private forr() {
        }
    }

    private static enum iff {
        This,
        thing,
        of;

        private iff() {
        }
    }
}
