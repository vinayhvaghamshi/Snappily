package com.rd.veuisdk.utils;

import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.BitmapFactory.Options;
import android.text.TextUtils;
//import android.util.//LogUtil
import android.util.SparseArray;

import com.rd.lib.utils.CoreUtils;
import com.rd.net.JSONObjectEx;
import com.rd.veuisdk.model.StickerInfo;
import com.rd.veuisdk.model.WordInfo;
import com.rd.veuisdk.model.floatt;
import com.rd.veuisdk.model.intt;
import com.rd.veuisdk.model.superr;

import java.io.File;
import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class casee {
    private static double This = 640.0D;
    private static double thing = 360.0D;
    private static String of = casee.class.getName();

    private casee() {
    }

    public static void This(double var0, double var2) {
        This = var0;
        thing = var2;
    }

    public static void This(File var0, floatt var1) {
        String var2 = voidd.readTxtFile(var0.getAbsolutePath());
        if (!TextUtils.isEmpty(var2)) {
            try {
                JSONObjectEx var3 = new JSONObjectEx(var2);
                if (var3.optInt("ver", 0) >= 1) {
                    var1.Though = var3.optInt("type", 2);
                    var1.there = var3.getDouble("centerX");
                    var1.is = var3.getDouble("centerY");
                    var1.method = var3.getDouble("width");
                    var1.in = var3.getDouble("height");
                    var1.thiss = false;
                    var1.be = false;
                    var1.madness = false;
                    if (var3.has("shadow")) {
                        var1.madness = var3.getInt("shadow") == 1;
                    }

                    JSONArray var4;
                    Rect var5;
                    float var6;
                    float var7;
                    float var8;
                    float var9;
                    if (var3.has("stretchability")) {
                        var1.thiss = var3.getInt("stretchability") == 1;
                        if (var3.has("singleLine")) {
                            var1.be = var3.getInt("singleLine") == 1;
                        }

                        var4 = var3.optJSONArray("borderPadding");
                        var5 = new Rect();
                        if (null != var4 && var4.length() == 4) {
                            var5.set(var4.getInt(0), var4.getInt(1), var4.getInt(2), var4.getInt(3));
                        }

                        if (var5.left == 0) {
                            var5.left = 1;
                        }

                        if (var5.top == 0) {
                            var5.top = 1;
                        }

                        if (var5.right == 0) {
                            var5.right = 1;
                        }

                        if (var5.bottom == 0) {
                            var5.bottom = 1;
                        }

                        var1.From = (double) var5.left;
                        var1.The = (double) var5.top;
                        var1.Tempest = (double) var5.right;
                        var1.V = (double) var5.bottom;
                        var6 = (float) ((0.0D + var1.From) / var1.method);
                        var7 = (float) ((0.0D + var1.method - var1.Tempest) / var1.method);
                        var8 = (float) ((0.0D + var1.The) / var1.in);
                        var9 = (float) ((0.0D + var1.in - var1.V) / var1.in);

//                        Log.d("Hidden","Okk "+var7);

                        var1.This(new RectF(var6, var8, var7, var9));
                    }

                    if (var1.Though == 0) {
                        var4 = var3.getJSONArray("textPadding");
                        var1.II = var4.getInt(0);
                        var1.ii = var4.getInt(1);
                        if (var1.thiss) {
                            var1.a = var4.getInt(2);
                            var1.name = var4.getInt(3);
                            var1.What = (int) (var1.method - (double) var1.II - (double) var1.a);
                            var1.s = (int) (var1.in - (double) var1.ii - (double) var1.name);
                        } else {
                            var1.What = var3.getInt("textWidth");
                            var1.s = var3.getInt("textHeight");
                        }

                        var1.That = var3.optString("textFont", "");
                        if (!TextUtils.isEmpty(var1.That)) {
                            var4 = var3.optJSONArray("strokeColor");
                            if (null != var4 && var4.length() == 3) {
                                var1.rose = Color.rgb(var4.getInt(0), var4.getInt(1), var4.getInt(2));
                            }

                            var1.By = var3.optInt("strokeWidth", 0);
                        }
                    }

                    var1.t = (float) var3.optInt("angle", 0);
                    String var15 = var3.optString("name");
                    var1.thing = var15;
                    var1.i = var1.thing.hashCode();
                    var1.Hamlet = (int) (var3.optDouble("duration", 1.0D) * 1000.0D);
                    var5 = null;
                    float var11;
                    float var12;
                    JSONArray var22;
                    if (var1.Though == 0) {
                        RectF var17 = new RectF();
                        float var10;
                        int var20;
                        if (var1.thiss) {
                            var7 = (float) (((double) var1.II + 0.0D) / var1.method);
                            var8 = (float) (((double) var1.ii + 0.0D) / var1.in);
                            var9 = (float) ((var1.method - (double) var1.a) / var1.method);
                            var10 = (float) ((var1.in - (double) var1.name) / var1.in);
                            var17.set(var7, var8, var9, var10);
                        } else {
                            int var18 = var1.What / 2;
                            var20 = var1.s / 2;
                            var9 = (float) (((double) (var1.II - var18) + 0.0D) / var1.method);
                            var10 = (float) (((double) (var1.ii - var20) + 0.0D) / var1.in);
                            var11 = (float) (((double) (var1.II + var18) + 0.0D) / var1.method);
                            var12 = (float) (((double) (var1.ii + var20) + 0.0D) / var1.in);
                            var17.set(var9, var10, var11, var12);
                        }

                        String var19 = var3.optString("textContent");
                        var20 = -1;
                        var22 = var3.optJSONArray("textColor");
                        if (null != var22 && var22.length() == 3) {
                            var20 = Color.rgb(var22.getInt(0), var22.getInt(1), var22.getInt(2));
                        }

                        var1.This(var19, var20, var17);
                    }

                    var1.word[0] = (float) var1.there;
                    var1.word[1] = (float) var1.is;
                    var1.call = new RectF();
                    var6 = (float) ((double) var1.word[0] - var1.method / 2.0D / This);
                    var7 = (float) ((double) var1.word[1] - var1.in / 2.0D / thing);

                    var1.call.set(var6, var7, var6 + (float) ((var1.method + 0.0D) / This), var7 + (float) ((var1.in + 0.0D) / thing));

                    String var21 = var0.getParent() + "/" + var15;
                    var1.which.clear();
                    var22 = var3.optJSONArray("frameArray");
                    intt var16;
                    int var23;
                    JSONObject var24;
                    int var26;
                    if (null != var22 && var22.length() > 0) {
                        var23 = var22.length();
                        var24 = null;

                        for (var26 = 0; var26 < var23; ++var26) {
                            var24 = var22.getJSONObject(var26);
                            var16 = new intt();
                            var16.This = (int) (var24.getDouble("time") * 1000.0D);
                            var16.stickerPicture = var21 + var24.getInt("pic") + ".png";
                            var1.which.put(var16.This, var16);
                        }
                    } else {
                        var16 = new intt();
                        var16.This = 0;
                        var16.stickerPicture = var21 + "0.png";
                        var1.which.put(var16.This, var16);
                    }

                    var1.of();
                    var1.we.clear();
                    var22 = var3.optJSONArray("timeArray");
                    if (null != var22 && var22.length() > 0) {
                        var23 = var22.length();
                        var24 = null;

                        for (var26 = 0; var26 < var23; ++var26) {
                            var24 = var22.getJSONObject(var26);
                            var1.we.add(new superr((int) (var24.getDouble("beginTime") * 1000.0D), (int) (var24.getDouble("endTime") * 1000.0D)));
                        }
                    } else {
                        var1.we.add(new superr(0, 100));
                    }

                    Options var25 = new Options();
                    var25.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(((intt) var1.which.valueAt(0)).stickerPicture, var25);
                    var1.yet = (float) (var1.method / (double) ((float) var25.outWidth + 0.0F) * ((This + 0.0D) / 640.0D));
                    if (var1.yet < 1.2F) {
                        var11 = 1.4315789F;
                        var12 = (float) ((double) Math.min(1.0F - var1.word[0], var1.word[0]) * This) - 30.0F;
                        float var13 = (float) ((double) var12 / (var1.method / 2.0D));
                        if (var1.This()) {
                            var1.yet = Math.max(var1.yet + 0.2F, Math.min(var13, var11));
                        }
                    }

                    if (CoreUtils.getMetrics().widthPixels < 720) {
                        var1.yet = Math.min(var1.yet, 0.8F);
                    }

                    if (var3.has("filter")) {
                        var1.any = var3.getString("filter");
                        var1.other = var0.getParent() + "/" + var1.thing + ".png";
                    }

                    var1.mine = true;
                } else {
                    This(var0, var3, var1);
                }
            } catch (JSONException var14) {
                var14.printStackTrace();
                thisss.thing(var14.getMessage() + var1.I);
            }
        }

    }

    /**
     * @deprecated
     */
    @Deprecated
    private static void This(File var0, JSONObject var1, floatt var2) {
        try {
            var2.Though = var1.optInt("type", 2);
            var2.there = var1.getDouble("x");
            var2.is = var1.getDouble("y");
            var2.method = var1.getDouble("w");
            var2.in = var1.getDouble("h");
            var2.thiss = false;
            var2.be = false;
            var2.madness = false;
            if (var1.has("shadow")) {
                var2.madness = var1.getInt("shadow") == 1;
            }

            float var5;
            float var6;
            if (var1.has("lashen")) {
                var2.thiss = var1.getInt("lashen") == 1;
                if (var1.has("onlyone")) {
                    var2.be = var1.getInt("onlyone") == 1;
                }

                var2.From = var1.getDouble("left");
                if (var2.From == 0.0D) {
                    var2.From = 1.0D;
                }

                var2.The = var1.getDouble("top");
                if (var2.The == 0.0D) {
                    var2.The = 1.0D;
                }

                var2.Tempest = var1.getDouble("right");
                if (var2.Tempest == 0.0D) {
                    var2.Tempest = 1.0D;
                }

                var2.V = var1.getDouble("buttom");
                if (var2.V == 0.0D) {
                    var2.V = 1.0D;
                }

                float var3 = (float) ((0.0D + var2.From) / var2.method);
                float var4 = (float) ((0.0D + var2.method - var2.Tempest) / var2.method);
                var5 = (float) ((0.0D + var2.The) / var2.in);
                var6 = (float) ((0.0D + var2.in - var2.V) / var2.in);
                var2.This(new RectF(var3, var5, var4, var6));
            }

            if (var2.Though == 0) {
                var2.II = var1.getInt("tLeft");
                var2.ii = var1.getInt("tTop");
                if (var2.thiss) {
                    var2.a = var1.getInt("tRight");
                    var2.name = var1.getInt("tButtom");
                    var2.What = (int) (var2.method - (double) var2.II - (double) var2.a);
                    var2.s = (int) (var2.in - (double) var2.ii - (double) var2.name);
                } else {
                    var2.What = var1.getInt("tWidth");
                    var2.s = var1.getInt("tHeight");
                }

                var2.That = var1.optString("tFont", "");
                if (!TextUtils.isEmpty(var2.That)) {
                    if (var1.has("strokeR")) {
                        var2.rose = Color.rgb(var1.getInt("strokeR"), var1.getInt("strokeG"), var1.getInt("strokeB"));
                    }

                    var2.By = var1.optInt("strokeWidth", 0);
                }
            }

            var2.t = (float) var1.optDouble("tAngle", 0.0D);
            String var16 = var1.optString("n");
            var2.thing = var16;
            var2.i = var2.thing.hashCode();
            var2.Hamlet = (int) (var1.optDouble("du", 1.0D) * 1000.0D);
            intt var17 = null;
            if (var2.Though == 0) {
                RectF var18 = new RectF();
                float var8;
                float var9;
                int var21;
                if (var2.thiss) {
                    var6 = (float) (((double) var2.II + 0.0D) / var2.method);
                    float var7 = (float) (((double) var2.ii + 0.0D) / var2.in);
                    var8 = (float) ((var2.method - (double) var2.a) / var2.method);
                    var9 = (float) ((var2.in - (double) var2.name) / var2.in);
                    var18.set(var6, var7, var8, var9);
                } else {
                    int var19 = var2.What / 2;
                    var21 = var2.s / 2;
                    var8 = (float) (((double) (var2.II - var19) + 0.0D) / var2.method);
                    var9 = (float) (((double) (var2.ii - var21) + 0.0D) / var2.in);
                    float var10 = (float) (((double) (var2.II + var19) + 0.0D) / var2.method);
                    float var11 = (float) (((double) (var2.ii + var21) + 0.0D) / var2.in);
                    var18.set(var8, var9, var10, var11);
                }

                String var20 = var1.optString("pText");
                var21 = Color.rgb(var1.getInt("tR"), var1.getInt("tG"), var1.getInt("tB"));
                var2.This(var20, var21, var18);
            }

            var2.word[0] = (float) var2.there;
            var2.word[1] = (float) var2.is;
            var2.call = new RectF();
            var5 = (float) ((double) var2.word[0] - var2.method / 2.0D / This);
            var6 = (float) ((double) var2.word[1] - var2.in / 2.0D / thing);
            var2.call.set(var5, var6, var5 + (float) ((var2.method + 0.0D) / This), var6 + (float) ((var2.in + 0.0D) / thing));
            JSONArray var22 = var1.getJSONArray("frameArry");
            var2.which.clear();
            String var23 = var0.getParent() + "/" + var16;
            int var24 = var22.length();
            JSONObject var25 = null;

            int var26;
            for (var26 = 0; var26 < var24; ++var26) {
                var25 = var22.getJSONObject(var26);
                var17 = new intt();
                int var12 = (int) (var25.getDouble("time") * 1000.0D);
                var17.This = var12;
                var17.stickerPicture = var23 + var25.getInt("pic") + ".png";
                var2.which.put(var12, var17);
            }

            var2.of();
            var2.we.clear();
            var22 = var1.getJSONArray("timeArry");
            var24 = var22.length();

            for (var26 = 0; var26 < var24; ++var26) {
                var25 = var22.getJSONObject(var26);
                var2.we.add(new superr((int) (var25.getDouble("beginTime") * 1000.0D), (int) (var25.getDouble("endTime") * 1000.0D)));
            }

            Options var28 = new Options();
            var28.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(((intt) var2.which.valueAt(0)).stickerPicture, var28);
            var2.yet = (float) (var2.method / (double) ((float) var28.outWidth + 0.0F) * ((This + 0.0D) / 640.0D));
            if (var2.yet < 1.2F) {
                float var27 = 1.4315789F;
                float var13 = (float) ((double) Math.min(1.0F - var2.word[0], var2.word[0]) * This) - 30.0F;
                float var14 = (float) ((double) var13 / (var2.method / 2.0D));
                if (var2.This()) {
                    var2.yet = Math.max(var2.yet + 0.2F, Math.min(var14, var27));
                }
            }

            if (CoreUtils.getMetrics().widthPixels < 720) {
                var2.yet = Math.min(var2.yet, 0.8F);
            }

            if (var1.has("filter")) {
                var2.any = var1.getString("filter");
                var2.other = var0.getParent() + "/" + var2.thing + ".png";
            }

            var2.mine = true;
        } catch (JSONException var15) {
            var15.printStackTrace();
        }

    }

    public static boolean thing(File var0, floatt var1) {
        if (!var0.isDirectory() && var0.exists()) {
            return false;
        } else {
            var1.thing = var0.getName();
            var1.i = var1.thing.hashCode();
            File var2 = new File(var0.getAbsolutePath(), "config.json");
            if (var2.exists() && var2.length() > 0L) {
                This(var2, var1);
                return true;
            } else {
                return false;
            }
        }
    }

    public static floatt This(floatt var0) {
        var0.there = (double) ((int) (This / 2.0D));
        var0.is = (double) ((int) (thing / 2.0D));
        float var1 = 0.025F;
        float var2 = 0.083333336F;
        float var3 = 0.975F;
        float var4 = 0.9166667F;
        var0.Though = 0;
        var0.This("", Color.parseColor("#ffffff"), new RectF(var1, var2, var3, var4));
        var0.word[0] = (float) (var0.there / This);
        var0.word[1] = (float) (var0.is / thing);
        return var0;
    }

    public static boolean This(ArrayList<WordInfo> var0, ArrayList<WordInfo> var1) {
        if (var0.size() != var1.size()) {
            return false;
        } else {
            boolean var2 = true;

            for (int var4 = 0; var4 < var0.size(); ++var4) {
                WordInfo var3 = (WordInfo) var0.get(var4);
                if (!var3.equals(var1.get(var4))) {
                    var2 = false;
                    break;
                }
            }

            return var2;
        }
    }

    public static boolean thing(ArrayList<StickerInfo> var0, ArrayList<StickerInfo> var1) {
        if (var0.size() != var1.size()) {
            return false;
        } else {
            boolean var2 = true;

            for (int var4 = 0; var4 < var0.size(); ++var4) {
                StickerInfo var3 = (StickerInfo) var0.get(var4);
                if (!var3.equals(var1.get(var4))) {
                    var2 = false;
                    break;
                }
            }

            return var2;
        }
    }

    public static int This(int var0) {
        int var1 = var0 / 10;
        byte var2 = 10;
        return var2;
    }

    public static intt This(int var0, int var1, SparseArray<intt> var2, ArrayList<superr> var3, boolean var4, int var5) {
        intt var7 = null;
        boolean var8 = false;
        int var17;
        if (null != var2 && (var17 = var2.size()) >= 0) {
            if (var17 == 1) {
                var7 = (intt) var2.valueAt(0);
            } else {
                try {
                    int var9 = var3.size();
                    intt var6;
                    int var10;
                    int var11;
                    int var12;
                    int var13;
                    int var14;
                    int var15;
                    superr var18;
                    if (var9 == 3) {
                        var10 = ((superr) var3.get(0)).of();
                        if (var0 <= var10) {
                            var11 = Math.abs(((intt) var2.valueAt(0)).This - var0);
                            var12 = var10 / var1;

                            for (var13 = 0; var13 < var12; ++var13) {
                                var6 = (intt) var2.valueAt(var13);
                                var14 = Math.abs(var6.This - var0);
                                if (var14 <= var11) {
                                    var11 = var14;
                                    var7 = var6;
                                }
                            }
                        } else if (var4) {
                            var18 = (superr) var3.get(1);
                            var12 = var18.of();
                            var13 = (var0 - var10) % var12 / var1;
                            var7 = (intt) var2.valueAt(var18.This() / var1 + var13);
                        } else {
                            var18 = (superr) var3.get(2);
                            if (var0 < var5 - var18.of()) {
                                superr var19 = (superr) var3.get(1);
                                var13 = var19.of();
                                var14 = (var0 - var10) % var13 / var1;
                                var7 = (intt) var2.valueAt(var19.This() / var1 + var14);
                            } else if (var0 <= var5) {
                                var12 = var5 - var0;
                                var13 = var12 / var1;
                                var14 = var18.thing() / var1 - 1 - var13;
                                var15 = Math.min(var17 - 1, Math.max(0, var14));
                                var7 = (intt) var2.valueAt(var15);
                            } else {
                                var7 = (intt) var2.valueAt(var17 - 1);
                            }
                        }
                    } else if (var9 == 2) {
                        var10 = ((superr) var3.get(0)).of();
                        if (var0 <= var10) {
                            var11 = var10 / var1;
                            var12 = Math.abs(((intt) var2.valueAt(0)).This - var0);

                            for (var13 = 0; var13 < var11; ++var13) {
                                var6 = (intt) var2.valueAt(var13);
                                if (null != var6) {
                                    var14 = Math.abs(var6.This - var0);
                                    if (var14 <= var12) {
                                        var12 = var14;
                                        var7 = var6;
                                    }
                                } else {
                                    var7 = (intt) var2.valueAt(0);
                                }
                            }
                        } else if (var4) {
                            var18 = (superr) var3.get(1);
                            var12 = var18.of();
                            var13 = (var0 - var10) % var12 / var1;
                            var14 = var18.This() / var1 + var13;
                            var15 = Math.max(0, Math.min(var14, var2.size() - 1));
                            var7 = (intt) var2.valueAt(var15);
                        } else {
                            var18 = (superr) var3.get(1);
                            if (var0 < var5) {
                                var12 = var18.of();
                                var13 = (var0 - var10) % var12 / var1;
                                var14 = var18.This() / var1 + var13;
                                var15 = Math.max(0, Math.min(var14, var2.size() - 1));
                                var7 = (intt) var2.valueAt(var15);
                            }
                        }
                    } else {
                        var10 = Math.abs(((intt) var2.valueAt(0)).This - var0);

                        for (var11 = 0; var11 < var17; ++var11) {
                            var6 = (intt) var2.valueAt(var11);
                            var12 = Math.abs(var6.This - var0);
                            if (var12 <= var10) {
                                var10 = var12;
                                var7 = var6;
                            }
                        }
                    }
                } catch (Exception var16) {
                    var16.printStackTrace();
                    var7 = (intt) var2.valueAt(0);
                }
            }
        } else {
            //LogUtile(of, "search: frameArray size <=0");
        }

        return var7;
    }

    public static enum doo {
        This,
        thing;

        private doo() {
        }
    }
}
