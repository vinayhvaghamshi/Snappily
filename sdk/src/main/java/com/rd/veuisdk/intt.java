package com.rd.veuisdk;

import android.content.Context;

import com.rd.vecore.utils.ExportUtils;
import com.rd.vecore.utils.ExportUtils.CompressConfig;
import com.rd.vecore.utils.ExportUtils.CompressVideoListener;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.callback.ICompressVideoCallback;
import com.rd.veuisdk.utils.importt;

public class intt {
    private static ICompressVideoCallback This;
    private static String thing = "";

    public static void This(final Context var0, String var1, final ICompressVideoCallback var2) {
        CompressConfig var3 = SdkEntry.getSdkService().darkness().toCompressConfig();
        This = var2;
        thing = var0.getString(string.compress_cancel);
        String var4 = importt.thing(SdkEntry.getSdkService().darkness().savePath);
        ExportUtils.compressVideo(var0, var1, var4, var3, new CompressVideoListener() {
            public void onCompressStart() {
                var2.onCompressStart();
            }

            public void onProgress(int var1, int var2x) {
                var2.onProgress(var1, var2x);
            }

            public void onCompressComplete(String var1) {
                var2.onCompressComplete(var1);
            }

            public void onCompressError(int var1) {
                if (var1 == -1) {
                    var2.onCompressError(var0.getString(string.compress_add_error));
                } else {
                    var2.onCompressError(var0.getString(string.compress_error) + ",error no:" + var1);
                }

            }
        });
    }

    public static void This() {
        ExportUtils.cancelCompress();
        if (This != null) {
            This.onCompressError(thing);
        }

    }
}
