package com.rd.http;

import java.security.MessageDigest;

public final class MD5 {
    private MD5() {
    }

    public static String getMD5(String var0) {
        String var1 = null;
        char[] var2 = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

        try {
            MessageDigest var3 = MessageDigest.getInstance("MD5");
            var3.update(var0.getBytes());
            byte[] var4 = var3.digest();
            char[] var5 = new char[32];
            int var6 = 0;

            for(int var7 = 0; var7 < 16; ++var7) {
                byte var8 = var4[var7];
                var5[var6++] = var2[var8 >>> 4 & 15];
                var5[var6++] = var2[var8 & 15];
            }

            var1 = (new String(var5)).toUpperCase();
        } catch (Exception var9) {
        }

        return var1;
    }
}
