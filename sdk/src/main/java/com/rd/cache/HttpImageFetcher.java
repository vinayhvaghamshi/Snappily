package com.rd.cache;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build.VERSION;
import android.util.Log;
import com.rd.cache.DiskLruCache.Editor;
import com.rd.cache.DiskLruCache.Snapshot;
import com.rd.lib.utils.HttpUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;

public class HttpImageFetcher extends ImageResizer {
    private DiskLruCache This;
    private File thing;
    private boolean of = true;
    private final Object darkness = new Object();

    public HttpImageFetcher(Context var1, int var2, int var3) {
        super(var1, var2, var3);
        this.This(var1);
    }

    public HttpImageFetcher(Context var1, int var2) {
        super(var1, var2);
        this.This(var1);
    }

    private void This(Context var1) {
        this.thing(var1);
        this.thing = ImageCache.getDiskCacheDir(var1, "http");
        this.defaultExcutor = AsyncTask.DUAL_THREAD_EXECUTOR;
    }

    protected void initDiskCacheInternal() {
        super.initDiskCacheInternal();
        this.This();
    }

    private void This() {
        if (!this.thing.exists()) {
            this.thing.mkdirs();
        }

        synchronized(this.darkness) {
            if (ImageCache.getUsableSpace(this.thing) > 10485760L) {
                try {
                    this.This = DiskLruCache.open(this.thing, 1, 1, 10485760L);
                    Log.d("ImageFetcher", "HTTP cache initialized");
                } catch (IOException var4) {
                    this.This = null;
                }
            }

            this.of = false;
            this.darkness.notifyAll();
        }
    }

    protected void clearCacheInternal() {
        super.clearCacheInternal();
        synchronized(this.darkness) {
            if (this.This != null && !this.This.isClosed()) {
                try {
                    this.This.delete();
                    Log.d("ImageFetcher", "HTTP cache cleared");
                } catch (IOException var4) {
                    Log.e("ImageFetcher", "clearCacheInternal - " + var4);
                }

                this.This = null;
                this.of = true;
                this.This();
            }

        }
    }

    protected void flushCacheInternal() {
        super.flushCacheInternal();
        synchronized(this.darkness) {
            if (this.This != null) {
                try {
                    this.This.flush();
                    Log.d("ImageFetcher", "HTTP cache flushed");
                } catch (IOException var4) {
                    Log.e("ImageFetcher", "flush - " + var4);
                }
            }

        }
    }

    protected void closeCacheInternal() {
        super.closeCacheInternal();
        synchronized(this.darkness) {
            if (this.This != null) {
                try {
                    if (!this.This.isClosed()) {
                        this.This.close();
                        this.This = null;
                        Log.d("ImageFetcher", "HTTP cache closed");
                    }
                } catch (IOException var4) {
                    Log.e("ImageFetcher", "closeCacheInternal - " + var4);
                }
            }

        }
    }

    private void thing(Context var1) {
        @SuppressLint("WrongConstant") ConnectivityManager var2 = (ConnectivityManager)var1.getSystemService("connectivity");
        NetworkInfo var3 = var2.getActiveNetworkInfo();
        if (var3 == null || !var3.isConnectedOrConnecting()) {
            Log.e("ImageFetcher", "checkConnection - no connection found");
        }

    }

    private Bitmap This(String var1) {
        Log.d("ImageFetcher", "processBitmap - " + var1);
        String var2 = ImageCache.hashKeyForDisk(var1);
        FileDescriptor var3 = null;
        FileInputStream var4 = null;
        synchronized(this.darkness) {
            while(this.of) {
                try {
                    this.darkness.wait();
                } catch (InterruptedException var25) {
                }
            }

            if (this.This != null) {
                try {
                    Snapshot var5 = this.This.get(var2);
                    if (var5 == null) {
                        Log.d("ImageFetcher", "processBitmap, not found in http cache, downloading...");
                        Editor var7 = this.This.edit(var2);
                        if (var7 != null) {
                            if (this.downloadUrlToStream(var1, var7.newOutputStream(0))) {
                                var7.commit();
                            } else {
                                var7.abort();
                            }
                        }

                        var5 = this.This.get(var2);
                    }

                    if (var5 != null) {
                        var4 = (FileInputStream)var5.getInputStream(0);
                        var3 = var4.getFD();
                    }
                } catch (IOException var23) {
                    Log.e("ImageFetcher", "processBitmap - " + var23);
                } catch (IllegalStateException var24) {
                    Log.e("ImageFetcher", "processBitmap - " + var24);
                } finally {
                    if (var3 == null && var4 != null) {
                        try {
                            var4.close();
                        } catch (IOException var21) {
                        }
                    }

                }
            }
        }

        Bitmap var6 = null;
        if (var3 != null) {
            var6 = decodeSampledBitmapFromDescriptor(var3, this.mImageWidth, this.mImageHeight, this.getImageCache());
        }

        if (var4 != null) {
            try {
                var4.close();
            } catch (IOException var22) {
            }
        }

        return var6;
    }

    protected Bitmap processBitmap(Object var1) {
        return this.This(String.valueOf(var1));
    }

    public boolean downloadUrlToStream(String var1, OutputStream var2) {
        disableConnectionReuseIfNecessary();
        HttpURLConnection var3 = null;
        BufferedOutputStream var4 = null;
        BufferedInputStream var5 = null;

        try {
            var3 = HttpUtils.getHttpUrlConnection(var1);
            var3.setConnectTimeout(2000);
            var3.setReadTimeout(3000);
            var5 = new BufferedInputStream(var3.getInputStream(), 8192);
            var4 = new BufferedOutputStream(var2, 8192);

            int var6;
            while((var6 = var5.read()) != -1) {
                var4.write(var6);
            }

            boolean var7 = true;
            return var7;
        } catch (IOException var17) {
            Log.e("ImageFetcher", "Error in downloadBitmap - " + var17);
        } finally {
            if (var3 != null) {
                var3.disconnect();
            }

            try {
                if (var4 != null) {
                    var4.close();
                }

                if (var5 != null) {
                    var5.close();
                }
            } catch (IOException var16) {
            }

        }

        return false;
    }

    public static void disableConnectionReuseIfNecessary() {
        if (VERSION.SDK_INT < 8) {
            System.setProperty("http.keepAlive", "false");
        }

    }
}
