package com.rd.cache;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.BitmapFactory.Options;
import android.graphics.drawable.BitmapDrawable;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import android.util.SparseArray;
import com.rd.cache.DiskLruCache.Editor;
import com.rd.cache.DiskLruCache.Snapshot;
import com.rd.lib.ui.RecyclingBitmapDrawable;
import com.rd.lib.utils.CoreUtils;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.SoftReference;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import java.util.Iterator;

@TargetApi(12)
public class ImageCache {
    private static final CompressFormat This;
    private static SparseArray<ImageCache> thing;
    private DiskLruCache of;
    private LruCache<String, BitmapDrawable> darkness;
    private ImageCache.ImageCacheParams I;
    private final Object acknowledge = new Object();
    private boolean mine = true;
    private int From;
    private HashSet<SoftReference<Bitmap>> The;

    private ImageCache(ImageCache.ImageCacheParams var1) {
        this.This(var1);
    }

    public static ImageCache getInstance(Activity var0, ImageCache.ImageCacheParams var1) {
        ImageCache var2 = null;
        if (null != var0) {
            var2 = (ImageCache)thing.get(var0.hashCode());
        }

        if (var2 == null) {
            var2 = new ImageCache(var1);
            var2.From = var0 != null ? var0.hashCode() : var2.hashCode();
            thing.append(var2.From, var2);
        }

        return var2;
    }

    public static ImageCache getInstance(Context var0, ImageCache.ImageCacheParams var1) {
        ImageCache var2 = null;
        if (null != var0) {
            var2 = (ImageCache)thing.get(var0.hashCode());
        }

        if (var2 == null) {
            var2 = new ImageCache(var1);
            var2.From = var0 != null ? var0.hashCode() : var2.hashCode();
            thing.append(var2.From, var2);
        }

        return var2;
    }

    public static void closeAll() {
        for(; thing.size() > 0; thing.removeAt(0)) {
            ImageCache var0 = (ImageCache)thing.valueAt(0);
            if (var0 != null) {
                var0.close();
                var0 = null;
            }
        }

    }

    private void This(ImageCache.ImageCacheParams var1) {
        this.I = var1;
        if (this.I.memoryCacheEnabled) {
            if (CoreUtils.hasHoneycomb()) {
                this.The = new HashSet();
            }

            this.darkness = new LruCache<String, BitmapDrawable>(this.I.memCacheSize) {
                protected void This(boolean var1, String var2, BitmapDrawable var3, BitmapDrawable var4) {
                    if (RecyclingBitmapDrawable.class.isInstance(var3)) {
                        ((RecyclingBitmapDrawable)var3).setIsCached(false);
                    } else if (CoreUtils.hasHoneycomb()) {
                        synchronized(ImageCache.this.The) {
                            ImageCache.this.The.add(new SoftReference(var3.getBitmap()));
                        }
                    }

                }

                protected int This(String var1, BitmapDrawable var2) {
                    int var3 = ImageCache.getBitmapSize(var2) / 1024;
                    return var3 == 0 ? 1 : var3;
                }
            };
        }

        if (var1.initDiskCacheOnCreate) {
            this.initDiskCache();
        }

    }

    public void initDiskCache() {
        synchronized(this.acknowledge) {
            if (this.of == null || this.of.isClosed()) {
                File var2 = this.I.diskCacheDir;
                if (this.I.diskCacheEnabled && var2 != null) {
                    if (!var2.exists()) {
                        var2.mkdirs();
                    }

                    if (getUsableSpace(var2) > (long)this.I.diskCacheSize) {
                        try {
                            this.of = DiskLruCache.open(var2, 1, 1, (long)this.I.diskCacheSize);
                        } catch (IOException var5) {
                            this.I.diskCacheDir = null;
                            Log.e("ImageCache", "initDiskCache - " + var5);
                        }
                    }
                }
            }

            this.mine = false;
            this.acknowledge.notifyAll();
        }
    }

    public void addBitmapToCache(String var1, BitmapDrawable var2) {
        if (var1 != null && var2 != null) {
            if (this.darkness != null) {
                if (RecyclingBitmapDrawable.class.isInstance(var2)) {
                    ((RecyclingBitmapDrawable)var2).setIsCached(true);
                }

                if (null != var2) {
                    this.darkness.put(var1, var2);
                }
            }

            synchronized(this.acknowledge) {
                if (this.of != null) {
                    String var4 = hashKeyForDisk(var1);
                    OutputStream var5 = null;

                    try {
                        Snapshot var6 = this.of.get(var4);
                        if (var6 == null) {
                            Editor var7 = this.of.edit(var4);
                            if (var7 != null) {
                                var5 = var7.newOutputStream(0);
                                var2.getBitmap().compress(this.I.compressFormat, this.I.compressQuality, var5);
                                var7.commit();
                                var5.close();
                            }
                        } else {
                            var6.getInputStream(0).close();
                        }
                    } catch (IOException var20) {
                        Log.e("ImageCache", "addBitmapToCache - " + var20);
                    } catch (Exception var21) {
                        Log.e("ImageCache", "addBitmapToCache - " + var21);
                    } finally {
                        try {
                            if (var5 != null) {
                                var5.close();
                            }
                        } catch (IOException var19) {
                        }

                    }
                }

            }
        }
    }

    public BitmapDrawable getBitmapFromMemCache(String var1) {
        BitmapDrawable var2 = null;
        if (this.darkness != null) {
            var2 = (BitmapDrawable)this.darkness.get(var1);
        }

        return var2;
    }

    public Bitmap getBitmapFromDiskCache(String var1) {
        String var2 = hashKeyForDisk(var1);
        Bitmap var3 = null;
        synchronized(this.acknowledge) {
            while(this.mine) {
                try {
                    this.acknowledge.wait();
                } catch (InterruptedException var21) {
                }
            }

            if (this.of != null) {
                InputStream var5 = null;

                try {
                    Snapshot var6 = this.of.get(var2);
                    if (var6 != null) {
                        var5 = var6.getInputStream(0);
                        if (var5 != null) {
                            FileDescriptor var7 = ((FileInputStream)var5).getFD();
                            var3 = ImageResizer.decodeSampledBitmapFromDescriptor(var7, 2147483647, 2147483647, this);
                        }
                    }
                } catch (IOException var19) {
                    Log.e("ImageCache", "getBitmapFromDiskCache - " + var19);
                } finally {
                    try {
                        if (var5 != null) {
                            var5.close();
                        }
                    } catch (IOException var18) {
                    }

                }
            }

            return var3;
        }
    }

    protected Bitmap getBitmapFromReusableSet(Options var1) {
        Bitmap var2 = null;
        synchronized(this.The) {
            if (this.The != null && !this.The.isEmpty()) {
                Iterator var4 = this.The.iterator();

                while(true) {
                    while(var4.hasNext()) {
                        Bitmap var5 = (Bitmap)((SoftReference)var4.next()).get();
                        if (null != var5 && var5.isMutable()) {
                            if (This(var5, var1)) {
                                var2 = var5;
                                var4.remove();
                                return var2;
                            }
                        } else {
                            var4.remove();
                        }
                    }

                    return var2;
                }
            } else {
                return var2;
            }
        }
    }

    public void clearCache() {
        if (this.darkness != null) {
            this.darkness.evictAll();
        }

        synchronized(this.acknowledge) {
            this.mine = true;
            if (this.of != null && !this.of.isClosed()) {
                try {
                    this.of.delete();
                } catch (IOException var4) {
                    Log.e("ImageCache", "clearCache - " + var4);
                }

                this.of = null;
                this.initDiskCache();
            }

        }
    }

    public void flush() {
        synchronized(this.acknowledge) {
            if (this.of != null) {
                try {
                    this.of.flush();
                } catch (IOException var4) {
                    Log.e("ImageCache", "flush - " + var4);
                }
            }

        }
    }

    public void close() {
        if (this.darkness != null) {
            this.darkness.evictAll();
        }

        synchronized(this.acknowledge) {
            if (this.of != null) {
                try {
                    if (!this.of.isClosed()) {
                        this.of.close();
                        this.of = null;
                    }
                } catch (IOException var4) {
                    Log.e("ImageCache", "close - " + var4);
                }
            }

            thing.remove(this.From);
        }
    }

    private static boolean This(Bitmap var0, Options var1) {
        int var2 = var1.outWidth / var1.inSampleSize;
        int var3 = var1.outHeight / var1.inSampleSize;
        return var0.getWidth() == var2 && var0.getHeight() == var3;
    }

    public static File getDiskCacheDir(Context var0, String var1) {
        String var2 = var0.getCacheDir().getPath();
        if (("mounted".equals(Environment.getExternalStorageState()) || !isExternalStorageRemovable()) && getUsableSpace(new File(getExternalCacheDir(var0).getPath())) / 1024L / 1024L > 100L) {
            var2 = getExternalCacheDir(var0).getPath();
        }

        return TextUtils.isEmpty(var1) ? new File(var2, "temp") : new File(var2 + File.separator + var1);
    }

    public static String hashKeyForDisk(String var0) {
        String var1;
        try {
            MessageDigest var2 = MessageDigest.getInstance("MD5");
            var2.update(var0.getBytes());
            var1 = This(var2.digest());
        } catch (NoSuchAlgorithmException var3) {
            var1 = String.valueOf(var0.hashCode());
        }

        return var1;
    }

    private static String This(byte[] var0) {
        StringBuilder var1 = new StringBuilder();

        for(int var2 = 0; var2 < var0.length; ++var2) {
            String var3 = Integer.toHexString(255 & var0[var2]);
            if (var3.length() == 1) {
                var1.append('0');
            }

            var1.append(var3);
        }

        return var1.toString();
    }

    @TargetApi(12)
    public static int getBitmapSize(BitmapDrawable var0) {
        Bitmap var1 = var0.getBitmap();
        return CoreUtils.hasHoneycombMR1() ? var1.getByteCount() : var1.getRowBytes() * var1.getHeight();
    }

    @TargetApi(9)
    public static boolean isExternalStorageRemovable() {
        return CoreUtils.hasGingerbread() ? Environment.isExternalStorageRemovable() : true;
    }

    @TargetApi(8)
    public static File getExternalCacheDir(Context var0) {
        if (CoreUtils.hasFroyo()) {
            File var1 = var0.getExternalCacheDir();
            if (var1 != null) {
                return var1;
            }
        }

        String var2 = "/Android/data/" + var0.getPackageName() + "/cache/";
        return new File(Environment.getExternalStorageDirectory().getPath() + var2);
    }

    @TargetApi(9)
    public static long getUsableSpace(File var0) {
        if (CoreUtils.hasGingerbread()) {
            return var0.getUsableSpace();
        } else {
            StatFs var1 = new StatFs(var0.getPath());
            return (long)var1.getBlockSize() * (long)var1.getAvailableBlocks();
        }
    }

    public String getImageCacheFilePath(String var1) {
        if (!TextUtils.isEmpty(var1)) {
            String var2 = hashKeyForDisk(var1);
            return (new File(this.I.diskCacheDir, var2 + "." + 0)).getAbsolutePath();
        } else {
            return null;
        }
    }

    public void clear() {
        if (this.darkness != null) {
            this.darkness.evictAll();
        }

    }

    static {
        This = CompressFormat.JPEG;
        thing = new SparseArray();
    }

    public static class ImageCacheParams {
        public int memCacheSize = 5120;
        public int diskCacheSize = 10485760;
        public File diskCacheDir;
        public CompressFormat compressFormat;
        public int compressQuality;
        public boolean memoryCacheEnabled;
        public boolean diskCacheEnabled;
        public boolean initDiskCacheOnCreate;

        public void setFormat(CompressFormat var1) {
            this.compressFormat = var1;
        }

        public ImageCacheParams(Context var1, String var2) {
            this.compressFormat = ImageCache.This;
            this.compressQuality = 80;
            this.memoryCacheEnabled = true;
            this.diskCacheEnabled = true;
            this.initDiskCacheOnCreate = false;
            this.diskCacheDir = ImageCache.getDiskCacheDir(var1, var2);
        }

        public void setMemCacheSizePercent(float var1) {
            if (var1 >= 0.05F && var1 <= 0.8F) {
                this.memCacheSize = Math.round(var1 * (float)Runtime.getRuntime().maxMemory() / 1024.0F);
            } else {
                throw new IllegalArgumentException("setMemCacheSizePercent - percent must be between 0.05 and 0.8 (inclusive)");
            }
        }
    }
}
