package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;

import com.rd.recorder.api.RecorderCore;
//import com.rd.vecore.utils.Log;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.dooo.intt;
import com.rd.veuisdk.utils.switchh;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class doo {
    private Context This;
    private com.rd.veuisdk.doo.dooo thing;
    private boolean of = false;
    private com.rd.veuisdk.iff darkness;
    private intt I;
    private String acknowledge = "CameraEffectHandler";

    public doo(Context var1, String var2, com.rd.veuisdk.doo.dooo var3) {
        this.thing = var3;
        this.This = var1;
        if (!TextUtils.isEmpty(var2)) {
            this.darkness = new com.rd.veuisdk.iff(this.This, var2, this.thing);
        } else if (this.of) {
            this.I = new intt(this.This);
        } else {
            this.darkness = new com.rd.veuisdk.iff(this.This, (String) null, this.thing);
        }

    }

    public void This() {
    }

    private void This(boolean var1, List<String> var2) {
        ArrayList var3 = new ArrayList();
        Collections.sort(var2, new com.rd.veuisdk.doo.iff(false));
        Resources var4 = this.This.getResources();
        var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_0, var4.getString(string.camera_effect_0), (String) var2.get(0)));

        try {
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_5, var4.getString(string.camera_effect_5), (String) var2.get(5)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_6, var4.getString(string.camera_effect_6), (String) var2.get(6)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_7, var4.getString(string.camera_effect_7), (String) var2.get(7)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_8, var4.getString(string.camera_effect_8), (String) var2.get(8)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_9, var4.getString(string.camera_effect_9), (String) var2.get(9)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_10, var4.getString(string.camera_effect_10), (String) var2.get(10)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_11, var4.getString(string.camera_effect_11), (String) var2.get(11)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_12, var4.getString(string.camera_effect_12), (String) var2.get(12)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_13, var4.getString(string.camera_effect_13), (String) var2.get(13)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_14, var4.getString(string.camera_effect_14), (String) var2.get(14)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_15, var4.getString(string.camera_effect_15), (String) var2.get(15)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_16, var4.getString(string.camera_effect_16), (String) var2.get(16)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_17, var4.getString(string.camera_effect_17), (String) var2.get(17)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_18, var4.getString(string.camera_effect_18), (String) var2.get(18)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_19, var4.getString(string.camera_effect_19), (String) var2.get(19)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_20, var4.getString(string.camera_effect_20), (String) var2.get(20)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_21, var4.getString(string.camera_effect_21), (String) var2.get(21)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_22, var4.getString(string.camera_effect_22), (String) var2.get(22)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_23, var4.getString(string.camera_effect_23), (String) var2.get(23)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_24, var4.getString(string.camera_effect_24), (String) var2.get(24)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_25, var4.getString(string.camera_effect_25), (String) var2.get(25)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_26, var4.getString(string.camera_effect_26), (String) var2.get(26)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_27, var4.getString(string.camera_effect_27), (String) var2.get(27)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_28, var4.getString(string.camera_effect_28), (String) var2.get(28)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_29, var4.getString(string.camera_effect_29), (String) var2.get(29)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_30, var4.getString(string.camera_effect_30), (String) var2.get(30)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_31, var4.getString(string.camera_effect_31), (String) var2.get(31)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_32, var4.getString(string.camera_effect_32), (String) var2.get(32)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_33, var4.getString(string.camera_effect_33), (String) var2.get(33)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_34, var4.getString(string.camera_effect_34), (String) var2.get(34)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_35, var4.getString(string.camera_effect_35), (String) var2.get(35)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_36, var4.getString(string.camera_effect_36), (String) var2.get(36)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_37, var4.getString(string.camera_effect_37), (String) var2.get(37)));
            var3.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_effect_38, var4.getString(string.camera_effect_38), (String) var2.get(38)));
        } catch (Exception var6) {
            var6.printStackTrace();
        }

        this.I.This(var1, var3);
    }

    private void I() {
        this.I.This(new com.rd.veuisdk.dooo.casee.doo() {
            public void This(int var1) {
                if (switchh.of()) {
//                    Log.e(doo.this.acknowledge, doo.this.This.getString(string.livecamera_record_switch_filter_failed));
                } else if (null != doo.this.thing) {
                    doo.this.thing.This(var1, true);
                }

            }
        });
    }

    public void This(boolean var1) {
        if (this.thing()) {
            this.darkness.This(var1);
        } else if (null != this.I) {
            this.I.This(var1);
            this.I.notifyDataSetChanged();
        }

    }

    @SuppressLint("WrongConstant")
    public void This(boolean var1, RecyclerView var2, List<String> var3, int var4) {
        if (this.thing()) {
//            Log.i(this.acknowledge, "initAllEffects: lookup");
            this.darkness.This(var2);
            this.darkness.thing();
            this.darkness.This(var1, var4);
        } else {
            var2.setLayoutManager(new LinearLayoutManager(var2.getContext(), 0, false));
            var2.setItemAnimator(new DefaultItemAnimator());
            var2.setAdapter(this.I);
            if (RecorderCore.isSupportBeautify()) {
                this.This(var1, var3);
                this.I();
            } else {
                ArrayList var5 = new ArrayList();
                var5.add(new com.rd.veuisdk.dooo.intt.doo(drawable.camera_filter_, this.This.getString(string.camare_filter_0), "none"));
                this.I();
                this.I.This(var1, var5);
            }

            this.I.This(var4);
        }

//        Log.i(this.acknowledge, "initAllEffects-------supported filter--finish  test----------");
    }

    public boolean thing() {
        return null != this.darkness;
    }

    public String This(int var1) {
        if (this.thing()) {
            return var1 >= 0 && var1 < this.darkness.of() ? this.darkness.thing(var1) : "none";
        } else {
            if (var1 >= 0 && var1 < this.I.getItemCount()) {
                com.rd.veuisdk.dooo.intt.doo var2 = this.I.thing(var1);
                if (null != var2) {
                    return var2.of;
                }
            }

            return "none";
        }
    }

    public int of() {
        return this.thing() ? this.darkness.of() : this.I.getItemCount();
    }

    public void thing(int var1) {
        if (this.thing()) {
            this.darkness.This(var1);
        } else {
            this.I.This(var1);
        }

    }

    public int darkness() {
        if (this.thing()) {
            return this.darkness.This();
        } else {
            return null != this.I ? this.I.This() : 0;
        }
    }

    public interface dooo {
        void This(int var1, boolean var2);
    }

    class iff implements Comparator<String> {
        private boolean thing;

        public iff(boolean var2) {
            this.thing = var2;
        }

        public int This(String var1, String var2) {
            return this.thing ? Integer.parseInt(var2) - Integer.parseInt(var1) : Integer.parseInt(var1) - Integer.parseInt(var2);
        }

        @Override
        public int compare(String o1, String o2) {
            return 0;
        }
    }
}
