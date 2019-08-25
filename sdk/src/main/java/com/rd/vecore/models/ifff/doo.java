package com.rd.vecore.models.ifff;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.Bitmap.Config;
import android.graphics.PorterDuff.Mode;
import android.text.DynamicLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.Layout.Alignment;
import com.rd.lib.utils.FileUtils;
import com.rd.vecore.models.BlendEffectObject;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class doo {
public static int This = 480;
public static int thing = 480;
private static doo darkness;
public final Matrix of = new Matrix();
private static String I = "vecore.MVUtil";

private doo() {
        }

public static doo This() {
        if (null == darkness) {
        darkness = new doo();
        }

        return darkness;
        }

public boolean This(neww var1, List<BlendEffectObject> var2) {
        if (var2 == null) {
        return false;
        } else {
        Iterator var3 = var2.iterator();

        while(var3.hasNext()) {
        BlendEffectObject var4 = (BlendEffectObject)var3.next();
        forr var5 = new forr();
        var5.This(var4.getEffectObjectType().name());
        var5.This((int)(var4.getStartTime() * 1000.0F));
        var5.thing((int)(var4.getEndTime() * 1000.0F));
        var5.This(var4.isRepeat());
        var5.I(var4.getFilterType());
        var5.thing(var4.getMediaPath());
        var5.of(var4.getMaskMediaPath());
        var1.mine().add(var5);
        }

        return true;
        }
        }

public boolean This(neww var1, String var2) throws JSONException {
        return this.This(var1, (casee)null, (String)var2);
        }

public boolean This(neww var1, casee var2, String var3) throws JSONException {
        String var4 = FileUtils.readTxtFile((new File(var3, "config.json")).getAbsolutePath());
        if (TextUtils.isEmpty(var4)) {
        return false;
        } else {
        JSONObject var5 = new JSONObject(var4);
        int var6 = var5.optInt("ver", 0);
        if (var6 >= 1) {
        var1.This(var5.getString("name"));
        this.of(var1, var5.optJSONObject("ae"));
        this.This(var1, var5.optJSONObject("piantou"), true);
        this.This(var1, var5.optJSONObject("middle"), var6);
        this.This(var1, var5.optJSONObject("end"), false);
        this.This(var1, var5.optJSONObject("music"));
        this.thing(var1, var5.optString("sound"));
        } else {
        var1.This(var5.getString("theme"));
        this.darkness(var1, var5.optJSONObject("lt"));
        this.darkness(var1, var5.optJSONObject("aet"));
        this.This(var1, var5.optJSONObject("piantou"), true);
        this.This(var1, var5.optJSONObject("mid"), var6);
        this.This(var1, var5.optJSONObject("end"), false);
        this.thing(var1, var5.optJSONObject("music"));
        this.thing(var1, var5.optString("sound"));
        }

        if (null != var2) {
        var2.thing(var1.thing());
        }

        return true;
        }
        }

private void This(neww var1, JSONObject var2) throws JSONException {
        if (null != var2) {
        tryy var3 = new tryy();
        var3.This((int)(var2.optDouble("begintime") * 1000.0D));
        var3.thing((int)(var2.optDouble("duration") * 1000.0D));
        var3.This((new File(var1.of(), var2.getString("fileName"))).getAbsolutePath());
        var1.Tempest().add(var3);
        }

        }

/** @deprecated */
@Deprecated
private void thing(neww var1, JSONObject var2) throws JSONException {
        if (null != var2) {
        tryy var3 = new tryy();
        var3.This((int)(var2.optDouble("begintime") * 1000.0D));
        var3.thing((int)(var2.optDouble("duration") * 1000.0D));
        var3.This((new File(var1.of(), var2.getString("src"))).getAbsolutePath());
        var1.Tempest().add(var3);
        }

        }

private void of(neww var1, JSONObject var2) {
        if (var2 != null) {
        String var3 = var2.optString("data");
        if (!TextUtils.isEmpty(var3)) {
        var1.of((new File(var1.of(), var3)).getAbsolutePath());
        }

        JSONArray var4 = var2.optJSONArray("bgArray");
        if (null == var4) {
        var4 = var2.optJSONArray("aeNoneEdit");
        }

        if (var4 != null) {
        ArrayList var5 = new ArrayList();

        for(int var6 = 0; var6 < var4.length(); ++var6) {
        var5.add((new File(var1.of(), var4.optString(var6))).getAbsolutePath());
        }

        var1.This(var5);
        }

        }
        }

/** @deprecated */
@Deprecated
private void darkness(neww var1, JSONObject var2) {
        if (var2 != null) {
        String var3 = var2.optString("data");
        if (!TextUtils.isEmpty(var3)) {
        var1.of((new File(var1.of(), var3)).getAbsolutePath());
        }

        JSONArray var4 = var2.optJSONArray("bgArry");
        if (var4 != null) {
        ArrayList var5 = new ArrayList();

        for(int var6 = 0; var6 < var4.length(); ++var6) {
        var5.add((new File(var1.of(), var4.optString(var6))).getAbsolutePath());
        }

        var1.This(var5);
        }

        }
        }

private void thing(neww var1, String var2) throws JSONException {
        if (null != var2) {
        tryy var3 = new tryy();
        var3.This(0);
        var3.thing(-1);
        var3.This((new File(var1.of(), var2)).getAbsolutePath());
        var1.Tempest().add(var3);
        }

        }

private void This(neww var1, JSONObject var2, boolean var3) throws JSONException {
        if (null != var2) {
        int var4 = 0;
        JSONArray var5 = var2.optJSONArray("video");
        if (null != var5) {
        int var6 = var5.length();

        for(int var9 = 0; var9 < var6; ++var9) {
        JSONObject var7 = var5.getJSONObject(var9);
        intt var8 = new intt();
        var8.This((int)(var7.getDouble("begintime") * 1000.0D));
        var8.thing((int)(var7.getDouble("duration") * 1000.0D));
        var4 += var8.thing();
        var8.This((new File(var1.of(), var7.getString("src"))).getAbsolutePath());
        var8.thing((new File(var1.of(), var7.getString("music"))).getAbsolutePath());
        var8.This(var3);
        var1.acknowledge().add(var8);
        }
        }

        var5 = var2.optJSONArray("titles");
        if (null != var5 && var5.length() > 0) {
        bytee var10 = new bytee();
        var10.thing((int)(var2.getDouble("duration") * 1000.0D));
        var10.This(var3 ? 0 : 2);
        this.This(var1, var5, var10);
        var1.The().add(var10);
        var4 += var10.thing();
        }

        if (var3) {
        var1.This(var4);
        } else {
        var1.thing(var4);
        }

        }
        }

private void This(neww var1, JSONObject var2, int var3) throws JSONException {
        if (null != var2) {
        JSONArray var4 = var2.optJSONArray("backgrounds");

        String var8;
        for(int var5 = 0; var4 != null && var5 < var4.length(); ++var5) {
        JSONObject var6 = var4.getJSONObject(var5);
        intt var7 = new intt();
        var7.This((int)(var6.optDouble("begintime") * 1000.0D));
        var7.thing((int)(var6.optDouble("duration") * 1000.0D));
        var7.This(false);
        var7.thing(true);
        var7.of(var6.optInt("clip"));
        var8 = var6.optString("music");
        if (!TextUtils.isEmpty(var8)) {
        File var9 = new File(var1.of(), var8);
        var7.thing(var9.getAbsolutePath());
        }

        String var17 = var6.optString("src");
        if (!TextUtils.isEmpty(var17)) {
        File var10 = new File(var1.of(), var17);
        var7.This(var10.getAbsolutePath());
        }

        var1.acknowledge().add(var7);
        }

        JSONArray var12 = var2.optJSONArray("animations");

        for(int var13 = 0; var12 != null && var13 < var12.length(); ++var13) {
        iff var15 = iff.This(var12.optJSONObject(var13));
        if (null != var15) {
        var1.From().add(var15);
        }
        }

        JSONArray var14 = var2.optJSONArray("effects");
        if (null != var14) {
        this.This(var1, var14, var3);
        }

        JSONObject var16 = var2.optJSONObject("acv");
        if (var16 != null) {
        var8 = var16.getString("filter");
        if (!TextUtils.isEmpty(var8)) {
        try {
        if ("acv".equalsIgnoreCase(var8)) {
        forr var18 = new forr();
        var18.This(var8);
        var18.This((int)(var16.getDouble("begintime") * 1000.0D));
        var18.thing((int)(var16.getDouble("duration") * 1000.0D));
        var18.thing((new File(var1.of(), var16.getString("src"))).getAbsolutePath());
        var1.mine().add(var18);
        }
        } catch (Exception var11) {
        }
        }
        }
        }

        }

private void This(neww var1, JSONArray var2, int var3) throws JSONException {
        for(int var4 = 0; var2 != null && var4 < var2.length(); ++var4) {
        JSONObject var5 = var2.getJSONObject(var4);
        String var6 = var5.getString("filter");
        if (!TextUtils.isEmpty(var6)) {
        try {
        forr var7 = new forr();
        var7.This(var6);
        var7.This((int)(var5.getDouble("begintime") * 1000.0D));
        var7.thing((int)(var5.getDouble("duration") * 1000.0D));
        var7.This(var5.optInt("repeat") == 1);
        var7.I(var5.optString("filterType"));
        String var8;
        File var9;
        if (var3 >= 1) {
        var8 = var5.optString("fileName");
        if (!TextUtils.isEmpty(var8)) {
        var9 = new File(var1.of(), var8);
        var7.thing(var9.getAbsolutePath());
        }
        } else {
        var8 = var5.optString("path");
        if (!TextUtils.isEmpty(var8)) {
        var9 = new File(var1.of(), var8);
        var7.thing(var9.getAbsolutePath());
        }

        String var12 = var5.optString("src");
        if (!TextUtils.isEmpty(var12)) {
        File var10 = new File(var1.of(), var12);
        var7.of(var10.getAbsolutePath());
        }
        }

        if ("png".equalsIgnoreCase(var6)) {
        var7.I(var5.getInt("images"));
        var7.darkness(var5.getString("imageName"));
        var7.of(var5.optInt("lastRepeat", -1));
        var7.darkness(var5.optInt("repeattoimage", -1));
        } else if ("screen".equalsIgnoreCase(var6)) {
        var7.I(var5.optInt("images"));
        var7.darkness(var5.optString("imageName"));
        }

        var1.mine().add(var7);
        } catch (JSONException var11) {
        var11.printStackTrace();
        }
        }
        }

        }

private void This(neww var1, JSONArray var2, bytee var3) throws JSONException {
        for(int var4 = 0; var4 < var2.length(); ++var4) {
        com.rd.vecore.models.ifff.bytee.forr var5 = new com.rd.vecore.models.ifff.bytee.forr();
        JSONObject var6 = var2.getJSONObject(var4);
        var5.This(var6.getString("title"));
        var5.This(var6.getString("fontname"), var6.getInt("fontsize"));
        var5.This((int)(var6.getDouble("begintime") * 1000.0D));
        var5.thing((int)(var6.getDouble("duration") * 1000.0D));
        var5.This(var6.getInt("x"), var6.getInt("y"), var6.getInt("w"), var6.getInt("h"), false);
        this.This(new File(var1.of()), var5);
        JSONArray var7 = var6.optJSONArray("animations");
        if (var7 != null && var7.length() > 0) {
        ArrayList var8 = new ArrayList();

        for(int var9 = 0; var9 < var7.length(); ++var9) {
        JSONObject var10 = var7.getJSONObject(var9);
        com.rd.vecore.models.ifff.bytee.doo var11 = new com.rd.vecore.models.ifff.bytee.doo();
        var11.This((int)(var10.optDouble("begintime") * 1000.0D));
        var11.thing((int)(var10.getDouble("time") * 1000.0D));
        JSONObject var13 = var10.getJSONObject("start");
        com.rd.vecore.models.ifff.bytee.iff var12;
        if (var13 != null) {
        var12 = new com.rd.vecore.models.ifff.bytee.iff();
        this.This(var12, var13, var5.acknowledge(), var5.mine());
        var11.This(var12);
        }

        var13 = var10.getJSONObject("end");
        if (var13 != null) {
        var12 = new com.rd.vecore.models.ifff.bytee.iff();
        this.This(var12, var13, var5.acknowledge(), var5.mine());
        var11.thing(var12);
        }

        var8.add(var11);
        }

        var5.This(var8);
        }

        var3.This(var5);
        }

        }

private void This(File var1, com.rd.vecore.models.ifff.bytee.forr var2) {
        String var3 = String.format("title_%d_%d_%d.png", var2.This().hashCode(), var2.darkness(), var2.I());
        File var4 = new File(var1.toString(), var3);
        var2.thing(var4.getAbsolutePath());
        if (var4.exists()) {
        var4.delete();
        }

        int var5 = var2.acknowledge();
        TextPaint var6 = new TextPaint(1);
        var6.setColor(-1);
        var6.setTextSize((float)var2.of());
        String[] var7 = var2.This().split("\n");

        for(int var8 = 0; var8 < var7.length; ++var8) {
        var5 = Math.max(Math.round(var6.measureText(var7[var8])), var5);
        }

        DynamicLayout var18 = new DynamicLayout(var2.This(), var6, var5, Alignment.ALIGN_CENTER, 1.0F, 0.0F, false);
        Bitmap var9 = Bitmap.createBitmap(var5, var18.getHeight(), Config.ARGB_8888);
        Canvas var10 = new Canvas(var9);
        var10.drawColor(0, Mode.CLEAR);
        var18.draw(var10);
        var2.This(var2.darkness(), var2.I(), var5, var18.getHeight(), false);
        if (var2.From() != null && var2.From().size() > 0) {
        Iterator var11 = var2.From().iterator();

        while(var11.hasNext()) {
        com.rd.vecore.models.ifff.bytee.doo var12 = (com.rd.vecore.models.ifff.bytee.doo)var11.next();
        var12.This(var5, var18.getHeight());
        }
        }

        try {
        FileOutputStream var19 = new FileOutputStream(var4);
        var9.compress(CompressFormat.PNG, 0, var19);
        var19.close();
        } catch (Exception var16) {
        var16.printStackTrace();
        } finally {
        var9.recycle();
        var9 = null;
        }

        }

private void This(com.rd.vecore.models.ifff.bytee.iff var1, JSONObject var2, int var3, int var4) throws JSONException {
        var1.From = var2.getInt("scale");
        var1.mine = var2.getInt("alpha");
        var1.This = var2.getInt("x");
        var1.thing = var2.getInt("y");
        var1.I = var2.getInt("w");
        var1.acknowledge = var2.getInt("h");
        var1.of = Math.max(var2.getInt("w"), var3);
        var1.darkness = Math.max(var2.getInt("h"), var4);
        }
        }
