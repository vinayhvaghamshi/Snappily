package com.rd.gallery;

import android.content.ContentResolver;
import android.graphics.Bitmap;

import java.util.ArrayList;

public class ImageLoader {
    private final ArrayList<ImageLoader.doo> This = new ArrayList();
    private boolean thing;
    private Thread of;
    private ContentResolver darkness;

    public void getBitmap(IImage var1, ImageLoader.LoadedCallback var2, int var3) {
        if (this.of == null) {
            this.This();
        }

        synchronized (this.This) {
            ImageLoader.doo var5 = new ImageLoader.doo(var1, var2, var3);
            this.This.add(var5);
            this.This.notifyAll();
        }
    }

    public boolean cancel(IImage var1) {
        synchronized (this.This) {
            int var3 = this.This(var1);
            if (var3 >= 0) {
                this.This.remove(var3);
                return true;
            } else {
                return false;
            }
        }
    }

    private int This(IImage var1) {
        for (int var2 = 0; var2 < this.This.size(); ++var2) {
            if (((ImageLoader.doo) this.This.get(var2)).This == var1) {
                return var2;
            }
        }

        return -1;
    }

    public int[] clearQueue() {
        synchronized (this.This) {
            int var2 = this.This.size();
            int[] var3 = new int[var2];

            for (int var4 = 0; var4 < var2; ++var4) {
                var3[var4] = ((ImageLoader.doo) this.This.get(var4)).of;
            }

            this.This.clear();
            return var3;
        }
    }

    public ImageLoader(ContentResolver var1) {
        this.darkness = var1;
        this.This();
    }

    private void This() {
        if (this.of == null) {
            this.thing = false;
            Thread var1 = new Thread(new ImageLoader.iff());
            var1.setName("image-loader");
            this.of = var1;
            var1.start();
        }
    }

    public void stop() {
        synchronized (this.This) {
            this.thing = true;
            this.This.notifyAll();
        }

        if (this.of != null) {
            try {
                Thread var1 = this.of;
                BitmapManager.instance().cancelThreadDecoding(var1, this.darkness);
                var1.join();
                this.of = null;
            } catch (InterruptedException var3) {
            }
        }

    }

    private class iff implements Runnable {
        private iff() {
        }

        public void run() {
            while (true) {
                ImageLoader.doo var1 = null;
                synchronized (ImageLoader.this.This) {
                    if (ImageLoader.this.thing) {
                        return;
                    }

                    if (ImageLoader.this.This.isEmpty()) {
                        try {
                            ImageLoader.this.This.wait();
                        } catch (InterruptedException var5) {
                        }
                        continue;
                    }

                    var1 = (ImageLoader.doo) ImageLoader.this.This.remove(0);
                }

                Bitmap var2;
                if (null != var1.This) {
                    var2 = var1.This.miniThumbBitmap();
                } else {
                    var2 = null;
                }

                if (var1.thing != null) {
                    var1.thing.ImageLoaded(var2);
                }
            }
        }
    }

    private static class doo {
        IImage This;
        ImageLoader.LoadedCallback thing;
        int of;

        doo(IImage var1, ImageLoader.LoadedCallback var2, int var3) {
            this.This = var1;
            this.thing = var2;
            this.of = var3;
        }
    }

    public interface LoadedCallback {
        void ImageLoaded(Bitmap var1);
    }
}
