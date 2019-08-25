package com.rd.vecore.models.ifff;

import android.graphics.RectF;
import android.text.TextUtils;

import com.rd.xpk.editor.modal.AnimationEffects;
import com.rd.xpk.editor.modal.M;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

class iff {
    final int This;
    final int thing;
    final int of;
    final int darkness;
    final String I;
    final List<iff.doo> acknowledge;

    private iff(int var1, int var2, int var3, int var4, String var5, List<iff.doo> var6) {
        this.This = var1;
        this.thing = var2;
        this.of = var3;
        this.darkness = var4;
        this.I = TextUtils.isEmpty(var5) ? "normal" : var5;
        this.acknowledge = var6;
    }

    public List<M> This(neww var1) {
        if (this.acknowledge.size() <= 0) {
            return null;
        } else {
            ArrayList var2 = new ArrayList();
            int var3 = 0;
            Iterator var4 = var1.mine().iterator();

            while (var4.hasNext()) {
                forr var5 = (forr) var4.next();
                if ("buildin".equalsIgnoreCase(var5.darkness())) {
                    var3 = var5.This();
                    break;
                }
            }

            for (int var8 = 0; var8 < this.acknowledge.size(); ++var8) {
                if (var8 + 1 < this.acknowledge.size() && ((iff.doo) this.acknowledge.get(var8 + 1)).of > 0) {
                    iff.doo var9 = (iff.doo) this.acknowledge.get(var8);
                    iff.doo var6 = (iff.doo) this.acknowledge.get(var8 + 1);
                    AnimationEffects var7 = new AnimationEffects(com.rd.xpk.editor.modal.M.iff.MO_ANIMATION_TYPE_MOVE, this.This + Math.min(var9.of, this.thing), this.This + Math.min(var6.of, this.thing));
                    var7.setShowRectangle(var9.This, var6.This);
                    var7.setClipRectangle(var9.thing, var6.thing);
                    var7.setFilterType(var3);
                    var7.setFadeInOut(var9.Tempest, var6.V);
                    var2.add(var7);
                }
            }

            return var2;
        }
    }

    public static iff This(JSONObject var0) {
        try {
            JSONArray var1 = var0.getJSONArray("tracks");
            int var2 = var0.getInt("w");
            int var3 = var0.getInt("h");
            ArrayList var4 = new ArrayList();

            for (int var5 = 0; var1 != null && var5 < var1.length(); ++var5) {
                iff.doo var6 = iff.doo.This(var2, var3, var1.getJSONObject(var5));
                if (var6 != null) {
                    var4.add(var6);
                }
            }

            return new iff((int) (var0.getDouble("begintime") * 1000.0D), (int) (var0.getDouble("duration") * 1000.0D), var2, var3, var0.getString("type"), var4);
        } catch (JSONException var7) {
            var7.printStackTrace();
            return null;
        }
    }

    private static class doo {
        RectF This;
        RectF thing;
        int of;
        float darkness;
        float I;
        int acknowledge;
        int mine;
        float From;
        float The;
        int Tempest;
        int V;

        private doo() {
        }

        static iff.doo This(int var0, int var1, JSONObject var2) throws JSONException {
            iff.doo var3 = new iff.doo();
            var3.of = (int) (var2.getDouble("tp") * 1000.0D);
            var3.darkness = (float) var2.getDouble("x") - (float) var0 / 2.0F;
            var3.I = (float) var2.getDouble("y") - (float) var1 / 2.0F;
            var3.acknowledge = var2.getInt("cx");
            var3.mine = var2.getInt("cy");
            var3.From = (float) var2.getDouble("sw");
            var3.From = var3.From == 0.0F ? 1.0F : var3.From;
            var3.The = (float) var2.getDouble("sh");
            var3.The = var3.The == 0.0F ? 1.0F : var3.The;
            var3.This = new RectF(var3.darkness, var3.I, var3.darkness + (float) var0, var3.I + (float) var1);
            RectF var10000;
            float var10003;
            RectF var4;
            if (var3.From > 1.0F && var3.The > 1.0F) {
                var4 = new RectF(0.0F, 0.0F, (float) var0, (float) var1);
                var3.thing = new RectF(var4);
                com.rd.vecore.models.ifff.doo.This().of.reset();
                float var10001 = 1.0F / var3.From;
                float var10002 = 1.0F / var3.The;
                var10003 = (float) var3.acknowledge;
                com.rd.vecore.models.ifff.doo.This().of.setScale(var10001, var10002, var10003, (float) var3.mine);
                com.rd.vecore.models.ifff.doo.This().of.mapRect(var3.thing, var4);
                var10000 = var3.thing;
                var10000.left /= (float) var0;
                var10000 = var3.thing;
                var10000.right /= (float) var0;
                var10000 = var3.thing;
                var10000.top /= (float) var1;
                var10000 = var3.thing;
                var10000.bottom /= (float) var1;
            } else if (var3.From != 1.0F || var3.The != 1.0F) {
                var4 = new RectF(var3.This);
                com.rd.vecore.models.ifff.doo.This().of.reset();
                var10003 = (float) var3.acknowledge;
                com.rd.vecore.models.ifff.doo.This().of.setScale(var3.From, var3.The, var10003, (float) var3.mine);
                com.rd.vecore.models.ifff.doo.This().of.mapRect(var3.This, var4);
            }

            var10000 = var3.This;
            var10000.left /= (float) var0;
            var10000 = var3.This;
            var10000.right /= (float) var0;
            var10000 = var3.This;
            var10000.top /= (float) var1;
            var10000 = var3.This;
            var10000.bottom /= (float) var1;
            var3.Tempest = (int) (var2.getDouble("fi") * 1000.0D);
            var3.V = (int) (var2.getDouble("fo") * 1000.0D);
            return var3;
        }
    }
}
