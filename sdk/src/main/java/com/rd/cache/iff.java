package com.rd.cache;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.nio.charset.Charset;

final class iff {
    static final Charset This = Charset.forName("US-ASCII");
    static final Charset thing = Charset.forName("UTF-8");

    static String This(Reader var0) throws IOException {
        try {
            StringWriter var1 = new StringWriter();
            char[] var2 = new char[1024];

            int var3;
            while ((var3 = var0.read(var2)) != -1) {
                var1.write(var2, 0, var3);
            }

            String var4 = var1.toString();
            return var4;
        } finally {
            var0.close();
        }
    }

    static void This(File var0) throws IOException {
        File[] var1 = var0.listFiles();
        if (var1 == null) {
            throw new IOException("not a readable directory: " + var0);
        } else {
            File[] var2 = var1;
            int var3 = var1.length;

            for (int var4 = 0; var4 < var3; ++var4) {
                File var5 = var2[var4];
                if (var5.isDirectory()) {
                    This(var5);
                }

                if (!var5.delete()) {
                    throw new IOException("failed to delete file: " + var5);
                }
            }

        }
    }

    static void This(Closeable var0) {
        if (var0 != null) {
            try {
                var0.close();
            } catch (RuntimeException var2) {
                throw var2;
            } catch (Exception var3) {
            }
        }

    }
}
