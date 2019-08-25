package com.rd.lib.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.TextView;
import com.rd.http.MD5;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class StringUtils {
    private static final Pattern This = Pattern.compile("\\w+([-+.]\\w+)*@\\w+([-.]\\w+)*\\.\\w+([-.]\\w+)*");

    private StringUtils() {
    }

    public static boolean isEmail(String var0) {
        return var0 != null && var0.trim().length() != 0 ? This.matcher(var0).matches() : false;
    }

    public static boolean IsPhone(String var0) {
        String var1 = "^[1]\\d{10}$";
        Pattern var2 = Pattern.compile(var1);
        Matcher var3 = var2.matcher(var0);
        return var3.find();
    }

    public static boolean IsEmpty(TextView var0) {
        return TextUtils.isEmpty(var0.getText()) || "".equals(var0.getText().toString().trim());
    }

    public static String ToString(TextView var0) {
        return var0.getText().toString().trim();
    }

    public static String jiaMIPhone(String var0) {
        return IsPhone(var0) ? var0.substring(0, 3) + "****" + var0.substring(7, 11) : var0;
    }

    public static String getPwd(EditText var0) {
        return var0.getText().toString();
    }

    public static boolean IsPwd(String var0) {
        return var0.length() < 21 && var0.length() > 5;
    }

    public static String getPhone(Context var0) {
        @SuppressLint("WrongConstant") TelephonyManager var1 = (TelephonyManager)var0.getSystemService("phone");
        @SuppressLint({"HardwareIds", "MissingPermission"}) String var2 = var1.getLine1Number();
        if (null == var2) {
            return "";
        } else {
            int var3 = var2.length();
            return var3 > 11 ? var2.substring(var3 - 11, var3) : var2;
        }
    }

    public static boolean isNumeric(String var0) {
        Pattern var1 = Pattern.compile("[0-9]*");
        return var1.matcher(var0).matches();
    }

    public static String AuthorFormat(String var0) {
        return This(var0, 12);
    }

    public static String AuthorLocal(String var0) {
        return This(var0, 9);
    }

    static String This(String var0, int var1) {
        int var2 = calculateWeiboLength(var0);
        return var2 > var1 ? var0.substring(0, var1 - 3) + "..." : var0;
    }

    public static String summaryFormat(String var0) {
        return This(var0, 20);
    }

    public static int calculateWeiboLength(String var0) {
        double var1 = 0.0D;

        for(int var3 = 0; var3 < var0.length(); ++var3) {
            char var4 = var0.charAt(var3);
            if (var4 > 0 && var4 < 127) {
                var1 += 0.5D;
            } else {
                ++var1;
            }
        }

        return (int)Math.round(var1);
    }

    public static String getSign(String var0) {
        return MD5.getMD5("f9" + MD5.getMD5(MD5.getMD5("c6" + var0).toLowerCase() + "3d").toLowerCase()).toLowerCase();
    }
}
