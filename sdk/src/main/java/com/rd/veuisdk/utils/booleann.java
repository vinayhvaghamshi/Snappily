package com.rd.veuisdk.utils;

import com.facebook.imagepipeline.nativecode.WebpTranscoderImpl;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class booleann {
    public static void This(String var0, String var1) {
        WebpTranscoderImpl var2 = new WebpTranscoderImpl();
        FileInputStream var3 = null;
        FileOutputStream var4 = null;

        try {
            var3 = new FileInputStream(var0);
            var4 = new FileOutputStream(var1);
            var2.transcodeWebpToPng(var3, var4);
        } catch (FileNotFoundException var21) {
            var21.printStackTrace();
        } catch (IOException var22) {
            var22.printStackTrace();
        } finally {
            try {
                if (null != var4) {
                    var4.flush();
                    var4.close();
                }
            } catch (IOException var20) {
                var20.printStackTrace();
            }

            try {
                if (null != var3) {
                    var3.close();
                }
            } catch (IOException var19) {
                var19.printStackTrace();
            }

        }

    }
}
