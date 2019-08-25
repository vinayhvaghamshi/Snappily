package com.rd.cache;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.NinePatch;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.graphics.drawable.TransitionDrawable;
import android.media.MediaMetadataRetriever;
import android.util.Log;
import android.widget.ImageView;

import com.bumptech.glide.Glide;
import com.rd.cache.ImageCache.ImageCacheParams;
import com.rd.gallery.IImage;
import com.rd.lib.ui.RecyclingBitmapDrawable;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

public abstract class ImageWorker {
    private ImageCache This;
    private ImageCacheParams thing;
    private Bitmap of;
    private boolean darkness = true;
    private boolean I = false;
    protected boolean mPauseWork = false;
    private final Object acknowledge = new Object();
    protected Resources mResources;
    @SuppressLint({"NewApi"})
    protected Executor defaultExcutor;

    protected ImageWorker(Context var1) {
        this.defaultExcutor = AsyncTask.SERIAL_EXECUTOR;
        this.mResources = var1.getResources();
    }

    public void loadImage(Object var1, ImageView var2) {
//        Log.d("Hidden",var1+" AND "+var2.getId());

        Glide.with(var2.getContext()).load(var1+"").into(var2);

        /*if (var1 != null) {
            if (var1 != null) {
                var1.toString();
            }
            BitmapDrawable var3 = null;
            if (this.This != null) {
                var3 = this.This.getBitmapFromMemCache(String.valueOf(var1));
            }

            if (var3 != null) {
                var2.setImageDrawable(var3);
            } else if (cancelPotentialWork(var1, var2)) {
                intt var4 = new intt(var2);
                if (null != this.of && NinePatch.isNinePatchChunk(this.of.getNinePatchChunk())) {
                    NinePatch var7 = new NinePatch(this.of, this.of.getNinePatchChunk(), (String) null);
                    forr var6 = new forr(this.mResources, var7, var4);
                    var2.setImageDrawable(var6);
                } else {
                    iff var5 = new iff(this.mResources, this.of, var4);
                    var2.setImageDrawable(var5);
                }

                var4.executeOnExecutor(this.defaultExcutor, new Object[]{var1});
            }

        }*/
    }

    @SuppressLint({"NewApi"})
    public Bitmap createAlbumArt(String var1) {
        Bitmap var2 = null;
        MediaMetadataRetriever var3 = new MediaMetadataRetriever();

        try {
            var3.setDataSource(var1);
            byte[] var4 = var3.getEmbeddedPicture();
            if (var4 != null) {
                var2 = BitmapFactory.decodeByteArray(var4, 0, var4.length);
            }
        } catch (Exception var13) {
            var13.printStackTrace();
        } finally {
            try {
                var3.release();
            } catch (Exception var12) {
                var12.printStackTrace();
            }

        }

        return var2;
    }

    public void loadBitmapForAlbumArt(String var1, ImageView var2) {
        if (var1 != null) {
            BitmapDrawable var3 = null;
            if (this.This != null) {
                var3 = this.This.getBitmapFromMemCache(var1);
            }

            if (var3 != null) {
                var2.setImageDrawable(var3);
            } else if (cancelPotentialWork(var1, var2)) {
                ImageWorker.neww var4 = new ImageWorker.neww(var2);
                ImageWorker.doo var5 = new ImageWorker.doo(this.mResources, this.of, var4);
                var2.setImageDrawable(var5);
                var4.executeOnExecutor(this.defaultExcutor, new String[]{var1});
            }

        }
    }

    private static ImageWorker.neww of(ImageView var0) {
        if (var0 != null) {
            Drawable var1 = var0.getDrawable();
            if (var1 instanceof ImageWorker.doo) {
                ImageWorker.doo var2 = (ImageWorker.doo)var1;
                return var2.This();
            }
        }

        return null;
    }

    public void setLoadingImage(Bitmap var1) {
        this.of = var1;
    }

    public void setLoadingImage(int var1) {
        this.of = BitmapFactory.decodeResource(this.mResources, var1);
    }

    public void addImageCache(Activity var1, ImageCacheParams var2) {
        this.thing = var2;
        this.This = ImageCache.getInstance(var1, this.thing);
        (new ImageWorker.CacheAsyncTask()).execute(new Object[]{1});
    }

    public void addImageCache(Context var1, ImageCacheParams var2) {
        this.thing = var2;
        this.This = ImageCache.getInstance(var1, this.thing);
        (new ImageWorker.CacheAsyncTask()).execute(new Object[]{1});
    }

    public void setImageFadeIn(boolean var1) {
        this.darkness = var1;
    }

    public void setExitTasksEarly(boolean var1) {
        this.I = var1;
        this.setPauseWork(false);
    }

    protected abstract Bitmap processBitmap(Object var1);

    protected ImageCache getImageCache() {
        return this.This;
    }

    public static void cancelWork(ImageView var0) {
        ImageWorker.intt var1 = darkness(var0);
        if (var1 != null) {
            var1.cancel(true);
        }

    }

    public static boolean cancelPotentialWork(Object var0, ImageView var1) {
        ImageWorker.intt var2 = darkness(var1);
        if (var2 != null) {
            Object var3 = var2.thing;
            if (var3 != null && var3.equals(var0)) {
                return false;
            }

            var2.cancel(true);
        }

        return true;
    }

    private static ImageWorker.intt darkness(ImageView var0) {
        if (var0 != null) {
            Drawable var1 = var0.getDrawable();
            if (var1 instanceof ImageWorker.iff) {
                ImageWorker.iff var3 = (ImageWorker.iff)var1;
                return var3.This();
            }

            if (var1 instanceof ImageWorker.forr) {
                ImageWorker.forr var2 = (ImageWorker.forr)var1;
                return var2.This();
            }
        }

        return null;
    }

    private void This(ImageView var1, Drawable var2) {
        if (this.darkness) {
            TransitionDrawable var3 = new TransitionDrawable(new Drawable[]{new ColorDrawable(17170445), var2});
            var1.setImageDrawable(var3);
            var3.startTransition(200);
        } else {
            var1.setImageDrawable(var2);
        }

    }

    public void setPauseWork(boolean var1) {
        synchronized(this.acknowledge) {
            this.mPauseWork = var1;
            if (!this.mPauseWork) {
                this.acknowledge.notifyAll();
            }

        }
    }

    protected void initDiskCacheInternal() {
        if (this.This != null) {
            this.This.initDiskCache();
        }

    }

    protected void clearCacheInternal() {
        if (this.This != null) {
            this.This.clearCache();
        }

    }

    protected void flushCacheInternal() {
        if (this.This != null) {
            this.This.flush();
        }

    }

    protected void closeCacheInternal() {
        if (this.This != null) {
            this.This.close();
            this.This = null;
        }

        System.gc();
        System.runFinalization();
    }

    public void flushCache() {
        (new ImageWorker.CacheAsyncTask()).execute(new Object[]{2});
    }

    public void closeCache() {
        if (null != this.of) {
            this.of.recycle();
            this.of = null;
        }

        (new ImageWorker.CacheAsyncTask()).execute(new Object[]{3});
    }

    public void cleanUpCache() {
        this.flushCache();
        this.closeCache();
    }

    protected class CacheAsyncTask extends AsyncTask<Object, Void, Void> {
        protected CacheAsyncTask() {
        }

        protected Void doInBackground(Object... var1) {
            switch((Integer)var1[0]) {
                case 0:
                    ImageWorker.this.clearCacheInternal();
                    break;
                case 1:
                    ImageWorker.this.initDiskCacheInternal();
                    break;
                case 2:
                    ImageWorker.this.flushCacheInternal();
                    break;
                case 3:
                    ImageWorker.this.closeCacheInternal();
            }

            return null;
        }
    }

    private static class forr extends NinePatchDrawable {
        private final WeakReference<ImageWorker.intt> This;

        public forr(Resources var1, NinePatch var2, ImageWorker.intt var3) {
            super(var1, var2);
            this.This = new WeakReference(var3);
        }

        public ImageWorker.intt This() {
            return (ImageWorker.intt)this.This.get();
        }
    }

    private static class iff extends BitmapDrawable {
        private final WeakReference<ImageWorker.intt> This;

        public iff(Resources var1, Bitmap var2, ImageWorker.intt var3) {
            super(var1, var2);
            this.This = new WeakReference(var3);
        }

        public ImageWorker.intt This() {
            return (ImageWorker.intt)this.This.get();
        }
    }

    private class intt extends AsyncTask<Object, Void, BitmapDrawable> {
        private Object thing;
        private final WeakReference<ImageView> of;

        public intt(ImageView var2) {
            this.of = new WeakReference(var2);
        }

        protected BitmapDrawable This(Object... var1) {
            this.thing = var1[0];
            String var2;
            if (this.thing instanceof IImage) {
                var2 = ((IImage)this.thing).getDataPath();
            } else {
                var2 = String.valueOf(this.thing);
            }

            Bitmap var3 = null;
            RecyclingBitmapDrawable var4 = null;
            synchronized(ImageWorker.this.acknowledge) {
                while(ImageWorker.this.mPauseWork && !this.isCancelled()) {
                    try {
                        ImageWorker.this.acknowledge.wait();
                    } catch (InterruptedException var8) {
                    }
                }
            }

            if (ImageWorker.this.This != null && !this.isCancelled() && this.This() != null && !ImageWorker.this.I) {
                var3 = ImageWorker.this.This.getBitmapFromDiskCache(var2);
            }

            if (var3 == null && !this.isCancelled() && this.This() != null && !ImageWorker.this.I) {
                var3 = ImageWorker.this.processBitmap(this.thing);
            }

            if (var3 != null) {
                var4 = new RecyclingBitmapDrawable(ImageWorker.this.mResources, var3);
                if (ImageWorker.this.This != null) {
                    ImageWorker.this.This.addBitmapToCache(var2, var4);
                }
            }

            return var4;
        }

        protected void This(BitmapDrawable var1) {
            if (this.isCancelled() || ImageWorker.this.I) {
                var1 = null;
            }

            ImageView var2 = this.This();
            if (var1 != null && var2 != null) {
                ImageWorker.this.This(var2, var1);
            }

        }

        @SuppressLint({"NewApi"})
        protected void thing(BitmapDrawable var1) {
            super.onCancelled(var1);
            synchronized(ImageWorker.this.acknowledge) {
                ImageWorker.this.acknowledge.notifyAll();
            }
        }

        @Override
        protected BitmapDrawable doInBackground(Object... var1) {
            return null;
        }

        private ImageView This() {
            ImageView var1 = (ImageView)this.of.get();
            ImageWorker.intt var2 = ImageWorker.darkness(var1);
            return this == var2 ? var1 : null;
        }
    }

    private static class doo extends BitmapDrawable {
        private final WeakReference<ImageWorker.neww> This;

        public doo(Resources var1, Bitmap var2, ImageWorker.neww var3) {
            super(var1, var2);
            this.This = new WeakReference(var3);
        }

        public ImageWorker.neww This() {
            return (ImageWorker.neww)this.This.get();
        }
    }

    private class neww extends AsyncTask<String, Void, BitmapDrawable> {
        private final WeakReference<ImageView> thing;
        private String of;

        public neww(ImageView var2) {
            this.thing = new WeakReference(var2);
        }

        protected BitmapDrawable This(String... var1) {
            this.of = var1[0];
            Bitmap var2 = null;
            RecyclingBitmapDrawable var3 = null;
            synchronized(ImageWorker.this.acknowledge) {
                while(ImageWorker.this.mPauseWork && !this.isCancelled()) {
                    try {
                        ImageWorker.this.acknowledge.wait();
                    } catch (InterruptedException var7) {
                    }
                }
            }

            if (ImageWorker.this.This != null && !this.isCancelled() && this.This() != null && !ImageWorker.this.I) {
                var2 = ImageWorker.this.This.getBitmapFromDiskCache(this.of);
            }

            if (var2 == null && !this.isCancelled() && this.This() != null && !ImageWorker.this.I) {
                var2 = ImageWorker.this.createAlbumArt(this.of);
            }

            if (var2 != null) {
                var3 = new RecyclingBitmapDrawable(ImageWorker.this.mResources, var2);
                if (ImageWorker.this.This != null) {
                    ImageWorker.this.This.addBitmapToCache(this.of, var3);
                }
            }

            return var3;
        }

        protected void This(BitmapDrawable var1) {
            if (this.isCancelled() || ImageWorker.this.I) {
                var1 = null;
            }

            ImageView var2 = this.This();
            if (var1 != null && var2 != null) {
                ImageWorker.this.This(var2, var1);
            }

        }

        @SuppressLint({"NewApi"})
        protected void thing(BitmapDrawable var1) {
            super.onCancelled(var1);
            synchronized(ImageWorker.this.acknowledge) {
                ImageWorker.this.acknowledge.notifyAll();
            }
        }

        @Override
        protected BitmapDrawable doInBackground(String... var1) {
            return null;
        }

        private ImageView This() {
            ImageView var1 = (ImageView)this.thing.get();
            ImageWorker.neww var2 = ImageWorker.of(var1);
            return this == var2 ? var1 : null;
        }
    }
}
