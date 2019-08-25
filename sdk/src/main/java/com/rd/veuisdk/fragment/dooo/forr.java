package com.rd.veuisdk.fragment.dooo;

import android.content.Context;

import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.fragment.casee.iff;

import java.util.ArrayList;
import java.util.Iterator;

public class forr {
    private ArrayList<ArrayList<iff>> This = new ArrayList();
    private Context thing;
    private boolean of;

    public forr(Context var1, boolean var2) {
        this.thing = var1;
        this.of = var2;
        this.This();
    }

    public ArrayList<iff> This(int var1) {
        return (ArrayList) this.This.get(var1);
    }

    private String of(int var1) {
        return this.thing.getString(var1);
    }

    public void thing(int var1) {
        Iterator var2 = this.This.iterator();

        while (var2.hasNext()) {
            ArrayList var3 = (ArrayList) var2.next();
            Iterator var4 = var3.iterator();

            while (var4.hasNext()) {
                iff var5 = ( iff)var4.next();
                var5.This(var5.This() == var1);
            }
        }

    }

    private void This() {
        byte var1 = 5;
        ArrayList var2;
        int var10003;
        String var10004;
        int var9;
        if (!this.of) {
            var2 = new ArrayList();
            var2.add(new iff(drawable.camera_effect_0, this.of(string.filter_1_0), 0));
            var10003 = drawable.camera_effect_5;
            var10004 = this.of(string.filter_1_5);
            var9 = var1 + 1;
            var2.add(new iff(var10003, var10004, var1));
            var2.add(new iff(drawable.camera_effect_6, this.of(string.filter_1_6), var9++));
            var2.add(new iff(drawable.camera_effect_7, this.of(string.filter_1_7), var9++));
            var2.add(new iff(drawable.camera_effect_8, this.of(string.filter_1_8), var9++));
            var2.add(new iff(drawable.camera_effect_9, this.of(string.filter_1_9), var9++));
            var2.add(new iff(drawable.camera_effect_10, this.of(string.filter_1_10), var9++));
            this.This.add(var2);
            ArrayList var3 = new ArrayList();
            var3.add(new iff(drawable.camera_effect_0, this.of(string.filter_1_0), 0));
            var3.add(new iff(drawable.camera_effect_11, this.of(string.filter_1_11), var9++));
            var3.add(new iff(drawable.camera_effect_12, this.of(string.filter_1_12), var9++));
            var3.add(new iff(drawable.camera_effect_13, this.of(string.filter_1_13), var9++));
            var3.add(new iff(drawable.camera_effect_14, this.of(string.filter_1_14), var9++));
            this.This.add(var3);
            ArrayList var4 = new ArrayList();
            var4.add(new iff(drawable.camera_effect_0, this.of(string.filter_1_0), 0));
            var4.add(new iff(drawable.camera_effect_15, this.of(string.filter_1_15), var9++));
            var4.add(new iff(drawable.camera_effect_16, this.of(string.filter_1_16), var9++));
            var4.add(new iff(drawable.camera_effect_17, this.of(string.filter_1_17), var9++));
            var4.add(new iff(drawable.camera_effect_18, this.of(string.filter_1_18), var9++));
            var4.add(new iff(drawable.camera_effect_19, this.of(string.filter_1_19), var9++));
            var4.add(new iff(drawable.camera_effect_20, this.of(string.filter_1_20), var9++));
            var4.add(new iff(drawable.camera_effect_21, this.of(string.filter_1_21), var9++));
            this.This.add(var4);
            ArrayList var5 = new ArrayList();
            var5.add(new iff(drawable.camera_effect_0, this.of(string.filter_1_0), 0));
            var5.add(new iff(drawable.camera_effect_22, this.of(string.filter_1_22), var9++));
            var5.add(new iff(drawable.camera_effect_23, this.of(string.filter_1_23), var9++));
            var5.add(new iff(drawable.camera_effect_24, this.of(string.filter_1_24), var9++));
            var5.add(new iff(drawable.camera_effect_25, this.of(string.filter_1_25), var9++));
            var5.add(new iff(drawable.camera_effect_26, this.of(string.filter_1_26), var9++));
            this.This.add(var5);
            ArrayList var6 = new ArrayList();
            var6.add(new iff(drawable.camera_effect_0, this.of(string.filter_1_0), 0));
            var6.add(new iff(drawable.camera_effect_27, this.of(string.filter_1_27), var9++));
            var6.add(new iff(drawable.camera_effect_28, this.of(string.filter_1_28), var9++));
            var6.add(new iff(drawable.camera_effect_29, this.of(string.filter_1_29), var9++));
            var6.add(new iff(drawable.camera_effect_30, this.of(string.filter_1_30), var9++));
            var6.add(new iff(drawable.camera_effect_31, this.of(string.filter_1_31), var9++));
            var6.add(new iff(drawable.camera_effect_32, this.of(string.filter_1_32), var9++));
            this.This.add(var6);
            ArrayList var7 = new ArrayList();
            var7.add(new iff(drawable.camera_effect_0, this.of(string.filter_1_0), 0));
            var7.add(new iff(drawable.camera_effect_33, this.of(string.filter_1_33), var9++));
            var7.add(new iff(drawable.camera_effect_34, this.of(string.filter_1_34), var9++));
            var7.add(new iff(drawable.camera_effect_35, this.of(string.filter_1_35), var9++));
            var7.add(new iff(drawable.camera_effect_36, this.of(string.filter_1_36), var9++));
            var7.add(new iff(drawable.camera_effect_37, this.of(string.filter_1_37), var9++));
            this.This.add(var7);
            ArrayList var8 = new ArrayList();
            var8.add(new iff(drawable.camera_effect_0, this.of(string.filter_1_0), 0));
            var8.add(new iff(drawable.camera_effect_38, this.of(string.filter_1_38), var9++));
            this.This.add(var8);
        } else {
            var1 = 40;
            var2 = new ArrayList();
            var2.add(new iff(drawable.sp_filter_01, this.of(string.sp_filter_1), 0));
            var10003 = drawable.sp_filter_02;
            var10004 = this.of(string.sp_filter_2);
            var9 = var1 + 1;
            var2.add(new iff(var10003, var10004, var1));
            var2.add(new iff(drawable.sp_filter_03, this.of(string.sp_filter_3), var9++));
            var2.add(new iff(drawable.sp_filter_04, this.of(string.sp_filter_4), var9++));
            var2.add(new iff(drawable.sp_filter_05, this.of(string.sp_filter_5), var9++));
            var2.add(new iff(drawable.sp_filter_06, this.of(string.sp_filter_6), var9++));
            var2.add(new iff(drawable.sp_filter_07, this.of(string.sp_filter_7), var9++));
            var2.add(new iff(drawable.sp_filter_08, this.of(string.sp_filter_8), var9++));
            var2.add(new iff(drawable.sp_filter_09, this.of(string.sp_filter_9), var9++));
            this.This.add(var2);
        }
    }
}
