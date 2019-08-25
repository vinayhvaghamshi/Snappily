package com.rd.vecore;

import com.rd.vecore.RdVECoreHelper.DownloadListener;
import com.rd.vecore.RdVECoreHelper.M3U8Downloader;
import java.lang.ref.WeakReference;

class M3U8DownloaderImpl implements M3U8Downloader {
    private DownloadListener This;
    private long m_lNativeContext = nativeInit(new WeakReference(this));

    public void setOnDownloadListener(DownloadListener var1) {
        this.This = var1;
    }

    public boolean OpenM3U8(String var1) {
        return OpenM3U8(this.m_lNativeContext, var1);
    }

    public void CloseM3U8() {
        CloseM3U8(this.m_lNativeContext);
    }

    public boolean IsOpened() {
        return IsOpened(this.m_lNativeContext);
    }

    public boolean PlaylistEof() {
        return PlaylistEof(this.m_lNativeContext);
    }

    public double Duration(int var1) {
        return Duration(this.m_lNativeContext, var1);
    }

    public boolean StartDownload(String var1, double var2, double var4) {
        return StartDownload(this.m_lNativeContext, var1, var2, var4);
    }

    public void StopDownload() {
        StopDownload(this.m_lNativeContext);
    }

    public M3U8DownloaderImpl() {
    }

    protected void finalize() throws Throwable {
        try {
            if (this.m_lNativeContext != 0L) {
                nativeFinalize(this.m_lNativeContext);
                this.m_lNativeContext = 0L;
            }
        } finally {
            super.finalize();
        }

    }

    public static void notifyFromNative(Object var0, int var1) {
        WeakReference var2 = (WeakReference)var0;
        if (var2 != null && var2.get() != null && ((M3U8DownloaderImpl)var2.get()).This != null) {
            ((M3U8DownloaderImpl)var2.get()).This.onDownload(var1);
        }

    }

    private static native long nativeInit(Object var0);

    private static native void nativeFinalize(long var0);

    private static native boolean OpenM3U8(long var0, String var2);

    private static native void CloseM3U8(long var0);

    private static native boolean IsOpened(long var0);

    private static native boolean PlaylistEof(long var0);

    private static native double Duration(long var0, int var2);

    private static native boolean StartDownload(long var0, String var2, double var3, double var5);

    private static native void StopDownload(long var0);
}
