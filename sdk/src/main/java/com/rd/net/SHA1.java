package com.rd.net;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public final class SHA1 {
    private SHA1() {
    }

    public static String toSHA1(String var0) {
        try {
            MessageDigest var1 = MessageDigest.getInstance("SHA-1");
            var1.update(var0.getBytes());
            byte[] var2 = var1.digest();
            StringBuffer var3 = new StringBuffer();

            for(int var4 = 0; var4 < var2.length; ++var4) {
                String var5 = Integer.toHexString(var2[var4] & 255);
                if (var5.length() < 2) {
                    var3.append(0);
                }

                var3.append(var5);
            }

            return var3.toString();
        } catch (NoSuchAlgorithmException var6) {
            var6.printStackTrace();
            return "";
        }
    }
}
