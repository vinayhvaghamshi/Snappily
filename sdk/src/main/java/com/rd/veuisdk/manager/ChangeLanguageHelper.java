package com.rd.veuisdk.manager;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.LocaleList;
import android.os.Build.VERSION;
import android.util.DisplayMetrics;
import com.rd.lib.utils.CoreUtils;
import java.util.Locale;

public class ChangeLanguageHelper {
    public static final int LANGUAGE_SYSTEM = 0;
    public static final int LANGUAGE_CHINESE = 1;
    public static final int LANGUAGE_ENGLISH = 2;
    private static SharedPreferences This;
    private static LocaleList thing = null;
    private static int of;

    public ChangeLanguageHelper() {
    }

    public static void init(Context var0) {
        This = var0.getSharedPreferences("rdLanguageConfig", 0);
        of = -1;
    }

    public static int getAppLanguage(Context var0) {
        if (null == This) {
            init(var0);
        }

        return This.getInt("custom_language_pref_key", 0);
    }

    public static int getCurrentLanguage() {
        return of;
    }

    @TargetApi(24)
    public static void changeAppLanguage(Context var0, int var1) {
        of = var1;
        This.edit().putInt("custom_language_pref_key", var1).commit();
        if (!CoreUtils.hasN()) {
            Resources var2 = var0.getResources();
            Configuration var3 = var2.getConfiguration();
            Locale var4 = This(var1);
            var3.setLocale(var4);
            DisplayMetrics var5 = var2.getDisplayMetrics();
            var2.updateConfiguration(var3, var5);
        }

    }

    @TargetApi(24)
    private static Locale This(int var0) {
        Locale var1 = null;
        if (var0 == 1) {
            var1 = Locale.CHINESE;
        } else if (var0 == 2) {
            var1 = Locale.ENGLISH;
        } else if (CoreUtils.hasN()) {
            var1 = null != thing && thing.size() >= 1 ? thing.get(0) : Locale.getDefault();
        } else {
            var1 = Locale.getDefault();
        }

        return var1;
    }

    public static Context attachBaseContext(Context var0, int var1) {
        return VERSION.SDK_INT >= 24 ? This(var0, var1) : var0;
    }

    @TargetApi(24)
    private static Context This(Context var0, int var1) {
        Resources var2 = var0.getResources();
        Locale var3 = This(var1);
        Configuration var4 = var2.getConfiguration();
        var4.setLocale(var3);
        var4.setLocales(new LocaleList(new Locale[]{var3}));
        return var0.createConfigurationContext(var4);
    }

    static {
        if (VERSION.SDK_INT >= 24) {
            thing = LocaleList.getDefault();
        }

        of = -1;
    }
}
