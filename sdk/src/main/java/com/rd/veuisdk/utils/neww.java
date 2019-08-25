package com.rd.veuisdk.utils;

import android.content.res.AssetManager;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class neww {
    public static String This(AssetManager var0, String var1) {
        try {
            InputStreamReader var2 = new InputStreamReader(var0.open(var1));
            BufferedReader var3 = new BufferedReader(var2);
            String var4 = "";
            StringBuffer var5 = new StringBuffer();

            while ((var4 = var3.readLine()) != null) {
                var5.append(var4);
            }

            return var5.toString();
        } catch (Exception var6) {
            return "";
        }
    }
}
