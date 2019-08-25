package com.rd.gallery;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.BitmapFactory.Options;
import android.provider.MediaStore.Images.Thumbnails;
import android.util.Log;

import java.io.FileDescriptor;
import java.util.WeakHashMap;

public class BitmapManager {
    private final WeakHashMap<Thread, BitmapManager.iff> This = new WeakHashMap();
    private static BitmapManager thing = null;

    private BitmapManager() {
    }

    private synchronized BitmapManager.iff

    thing(Thread var1) {
        BitmapManager.iff var2 = (BitmapManager.iff) this.This.get(var1);
        if (var2 == null) {
            var2 = new BitmapManager.iff();
            this.This.put(var1, var2);
        }

        return var2;
    }

    private synchronized void This(Thread var1, Options var2) {
        this.thing(var1).thing = var2;
    }

    synchronized void This(Thread var1) {
        BitmapManager.iff var2 = (BitmapManager.iff) this.This.get(var1);
        var2.thing = null;
    }

    public synchronized boolean canThreadDecoding(Thread var1) {
        BitmapManager.iff var2 = (BitmapManager.iff) this.This.get(var1);
        if (var2 == null) {
            return true;
        } else {
            boolean var3 = var2.This != BitmapManager.doo.a;
            return var3;
        }
    }

    public synchronized void allowThreadDecoding(Thread var1) {
        this.thing(var1).This = BitmapManager.doo.b;
    }

    public synchronized void cancelThreadDecoding(Thread var1, ContentResolver var2) {
        BitmapManager.iff var3 = this.thing(var1);
        var3.This = BitmapManager.doo.a;
        if (var3.thing != null) {
            var3.thing.requestCancelDecode();
        }

        this.notifyAll();

        try {
            synchronized (var3) {
                while (var3.of) {
                    Thumbnails.cancelThumbnailRequest(var2, -1L, var1.getId());
                    android.provider.MediaStore.Video.Thumbnails.cancelThumbnailRequest(var2, -1L, var1.getId());
                    var3.wait(200L);
                }
            }
        } catch (InterruptedException var7) {
        }

    }

    public Bitmap getThumbnail(ContentResolver var1, long var2, int var4, Options var5, boolean var6) {
        Thread var7 = Thread.currentThread();
        BitmapManager.iff var8 = this.thing(var7);
        if (!this.canThreadDecoding(var7)) {
            Log.d("BitmapManager", "Thread " + var7 + " is not allowed to decode.");
            return null;
        } else {
            boolean var21 = false;

            Bitmap var9;
            label112:
            {
                try {
                    var21 = true;
                    synchronized (var8) {
                        var8.of = true;
                    }

                    if (var6) {
                        var9 = android.provider.MediaStore.Video.Thumbnails.getThumbnail(var1, var2, var7.getId(), var4, var5);
                        var21 = false;
                        break label112;
                    }

                    var9 = Thumbnails.getThumbnail(var1, var2, var7.getId(), var4, var5);
                    var21 = false;
                } finally {
                    if (var21) {
                        synchronized (var8) {
                            var8.of = false;
                            var8.notifyAll();
                        }
                    }
                }

                synchronized (var8) {
                    var8.of = false;
                    var8.notifyAll();
                    return var9;
                }
            }

            synchronized (var8) {
                var8.of = false;
                var8.notifyAll();
                return var9;
            }
        }
    }

    public static synchronized BitmapManager instance() {
        if (thing == null) {
            thing = new BitmapManager();
        }

        return thing;
    }

    public Bitmap decodeFileDescriptor(FileDescriptor var1, Options var2) {
        if (var2.mCancel) {
            return null;
        } else {
            Thread var3 = Thread.currentThread();
            if (!this.canThreadDecoding(var3)) {
                Log.d("BitmapManager", "Thread " + var3 + " is not allowed to decode.");
                return null;
            } else {
                this.This(var3, var2);
                Bitmap var4 = BitmapFactory.decodeFileDescriptor(var1, (Rect) null, var2);
                this.This(var3);
                return var4;
            }
        }
    }

    private static class iff {
        public BitmapManager.doo This;
        public Options thing;
        public boolean of;

        private iff() {
            this.This = BitmapManager.doo.b;
        }

        public String toString() {
            String var1;
            if (this.This == BitmapManager.doo.a) {
                var1 = "Cancel";
            } else if (this.This == BitmapManager.doo.b) {
                var1 = "Allow";
            } else {
                var1 = "?";
            }

            var1 = "thread state = " + var1 + ", options = " + this.thing;
            return var1;
        }
    }

    private static enum doo {
        a,
        b;

        private doo() {
        }
    }
}
