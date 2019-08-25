package com.rd.veuisdk.fragment.dooo;

import android.content.Context;

import com.rd.lib.utils.CoreUtils;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.model.importt;

import java.util.ArrayList;

public class intt {
    private Context thing;
    public ArrayList<importt> This = new ArrayList();

    public intt(Context var1) {
        this.This(var1);
    }

    private void This(Context var1) {
        this.thing = var1;
        this.This.clear();
        byte var2 = 0;
        int var3 = var2 + 1;
        this.This(var2, drawable.camare_filter_0, string.none);
        this.This(var3++, drawable.lookup1, string.lookup1);
        this.This(var3++, drawable.lookup2, string.lookup2);
        this.This(var3++, drawable.lookup3, string.lookup3);
        this.This(var3++, drawable.lookup4, string.lookup4);
        this.This(var3++, drawable.lookup5, string.lookup5);
        this.This(var3++, drawable.lookup6, string.lookup6);
        this.This(var3++, drawable.lookup7, string.lookup7);
        this.This(var3++, drawable.lookup8, string.lookup8);
        this.This(var3++, drawable.lookup9, string.lookup9);
        this.This(var3++, drawable.lookup10, string.lookup10);
    }

    private void This(int var1, int var2, int var3) {
        String var4 = null;
        if (var1 > 0) {
            String var5 = "lookup" + var1;
            var4 = com.rd.veuisdk.utils.importt.thing(var5, "png");
            CoreUtils.assetRes2File(this.thing.getAssets(), "filter/lookup/" + var5 + ".png", var4);
        }

        importt var6 = new importt(var1, var2, this.thing.getString(var3));
        var6.of(var4);
        this.This.add(var6);
    }

    public ArrayList<importt> This() {
        return this.This;
    }
}
