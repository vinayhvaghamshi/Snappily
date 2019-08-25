package com.rd.veuisdk.newww;

import android.text.TextUtils;

import com.rd.http.NameValuePair;
import com.rd.net.RdHttpClient;
import com.rd.veuisdk.ifff.charr;
import com.rd.veuisdk.model.floatt;
import com.rd.veuisdk.utils.casee;

import java.io.File;
import java.util.ArrayList;

public class doo {
    public static final int This = "aiwoma".hashCode();
    private String thing = "SpecialUtils";
    private static doo of;
    private static ArrayList<floatt> darkness = new ArrayList();
    private static ArrayList<floatt> I = new ArrayList();

    public floatt This(int var1) {
        floatt var2;
        try {
            var2 = null;
            if (darkness.size() != 0) {
                var2 = this.This(darkness, var1);
            }

            if (null == var2 && I.size() != 0) {
                var2 = this.This(I, var1);
            }

            if (null != var2) {
                return var2;
            }
        } catch (Exception var3) {
            var3.printStackTrace();
        }

        var2 = new floatt(true, false);
        var2.i = This;
        var2.would = com.rd.veuisdk.utils.casee.doo.thing;
        return casee.This(var2);
    }

    private floatt This(ArrayList<floatt> var1, int var2) {
        floatt var3 = null;
        floatt var4 = null;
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

    public ArrayList<floatt> This() {
        return darkness;
    }

    public ArrayList<floatt> thing() {
        return I;
    }

    public void of() {
        darkness.clear();
    }

    public void This(floatt var1) {
        darkness.add(var1);
    }

    public static doo darkness() {
        if (null == of) {
            of = new doo();
        }

        return of;
    }

    public void I() {
        I.clear();
        darkness.clear();
    }

    private doo() {
    }

    public String acknowledge() {
        try {
            String getCaption_Sticker_Url = RdHttpClient.post(AppConfig.getCaption_Sticker_Url, new NameValuePair[]{new NameValuePair("os", Integer.toString(2))});
            AppConfig.setGetCaption_Sticker_Url(AppConfig.getCaption_Sticker_Url + "", getCaption_Sticker_Url.toString() + "");

            return getCaption_Sticker_Url;
        } catch (Exception var2) {
            var2.printStackTrace();
            return null;
        }
    }

    public ArrayList<floatt> This(boolean var1) {
        this.thing(var1);
        return I;
    }

    private void thing(boolean var1) {
        I.clear();
        ArrayList var2 = charr.This().This(var1);

        for (int var3 = 0; var3 < var2.size(); ++var3) {
            floatt var4 = (floatt) var2.get(var3);
            if (!TextUtils.isEmpty(var4.I)) {
                File var5 = new File(var4.I);
                casee.thing(var5, var4);
            }

            var4.would = com.rd.veuisdk.utils.casee.doo.thing;
            I.add(var4);
        }

        var2.clear();
    }
}
