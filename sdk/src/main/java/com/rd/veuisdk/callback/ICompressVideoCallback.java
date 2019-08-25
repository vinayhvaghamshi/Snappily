package com.rd.veuisdk.callback;

public interface ICompressVideoCallback {
    void onCompressStart();

    void onProgress(int var1, int var2);

    void onCompressComplete(String var1);

    void onCompressError(String var1);
}
