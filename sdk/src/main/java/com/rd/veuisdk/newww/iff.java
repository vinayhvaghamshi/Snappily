package com.rd.veuisdk.newww;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;

import com.rd.http.NameValuePair;
import com.rd.net.RdHttpClient;
import com.rd.veuisdk.ifff.elsee;
import com.rd.veuisdk.model.floatt;
import com.rd.veuisdk.utils.casee;

import java.io.File;
import java.util.ArrayList;

public class iff {
    public static final int This = "text_sample".hashCode();
    private static iff thing;
    private static ArrayList<floatt> of = new ArrayList();
    private static ArrayList<floatt> darkness = new ArrayList();

    public floatt This(int var1) {
        try {
            if (darkness.size() != 0) {
                return this.This(darkness, var1);
            }

            if (of.size() != 0) {
                return this.This(of, var1);
            }
        } catch (Exception var3) {
            var3.printStackTrace();
        }

        floatt var2 = new floatt(true, true);
        var2.i = This;
        return casee.This(var2);
    }

    public String This() {
        try {
            NameValuePair[] as = new NameValuePair[]{new NameValuePair("os", Integer.toString(2))};
            return RdHttpClient.post(AppConfig.getZimu_SubTitle_Url,as);
        } catch (Exception var2) {
            var2.printStackTrace();
            return null;
        }
    }

    private floatt This(ArrayList<floatt> var1, int var2) {
        floatt var3 = null;
        floatt var4 = (floatt) var1.get(0);
        int var5 = var1.size();

        for (int var6 = 0; var6 < var5; ++var6) {
            var3 = (floatt) var1.get(var6);
            if (var3.i == var2) {
                var4 = var3;
                break;
            }
        }

        return var4;
    }

    public ArrayList<floatt> thing() {
        return of;
    }

    public ArrayList<floatt> of() {
        return darkness;
    }

    public void This(floatt var1) {
        of.add(var1);
    }

    public static iff darkness() {
        if (null == thing) {
            thing = new iff();
        }

        return thing;
    }

    private iff() {
    }

    public void I() {
        of.clear();
    }

    public ArrayList<floatt> This(Context var1, boolean var2) {
        this.thing(var1, var2);
        return darkness;
    }

    public void thing(Context var1, boolean var2) {
        darkness.clear();
        ArrayList var3 = elsee.This().This(var2);

        for (int var4 = 0; var4 < var3.size(); ++var4) {
            floatt var5 = (floatt) var3.get(var4);
            if (!TextUtils.isEmpty(var5.I)) {
                File var6 = new File(var5.I);
                casee.thing(var6, var5);
            }

            darkness.add(var5);
        }

        var3.clear();
    }

    public void acknowledge() {
        darkness.clear();
        of.clear();
    }
}
