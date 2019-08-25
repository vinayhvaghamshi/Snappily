package com.rd.downfile.utils;

public interface IDownFileListener {
    void Canceled(long var1);

    void onProgress(long var1, int var3);

    void Finished(long var1, String var3);
}
