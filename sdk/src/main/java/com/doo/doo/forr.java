package com.doo.doo;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Bitmap.Config;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;

import java.io.IOException;
import java.nio.IntBuffer;

@TargetApi(17)
public class forr {
    protected doo This;
    private EGLSurface thing;
    private int of;
    private int darkness;

    protected forr(doo var1) {
        this.thing = EGL14.EGL_NO_SURFACE;
        this.of = -1;
        this.darkness = -1;
        this.This = var1;
    }

    public void This(int var1, int var2) {
        if (this.thing != EGL14.EGL_NO_SURFACE) {
            throw new IllegalStateException("surface already created");
        } else {
            this.thing = this.This.This(var1, var2);
            this.of = var1;
            this.darkness = var2;
        }
    }

    public int This() {
        return this.of < 0 ? this.This.This(this.thing, 12375) : this.of;
    }

    public int thing() {
        return this.darkness < 0 ? this.This.This(this.thing, 12374) : this.darkness;
    }

    public void of() {
        this.This.This(this.thing);
        this.thing = EGL14.EGL_NO_SURFACE;
        this.of = this.darkness = -1;
    }

    public void darkness() {
        this.This.thing(this.thing);
    }

    public Bitmap I() throws IOException {
        if (!this.This.darkness(this.thing)) {
            throw new RuntimeException("Expected EGL context/surface is not current");
        } else {
            int var1 = this.This();
            int var2 = this.thing();
            int[] var3 = new int[this.of * this.darkness];
            IntBuffer var4 = IntBuffer.allocate(this.of * this.darkness);
            GLES20.glReadPixels(0, 0, var1, var2, 6408, 5121, var4);
            iff.This("glReadPixels");
            int[] var5 = var4.array();

            for (int var6 = 0; var6 < this.darkness; ++var6) {
                for (int var7 = 0; var7 < this.of; ++var7) {
                    var3[(this.darkness - var6 - 1) * this.of + var7] = var5[var6 * this.of + var7];
                }
            }

            Bitmap var15 = null;

            try {
                var15 = Bitmap.createBitmap(var1, var2, Config.ARGB_8888);
                var15.copyPixelsFromBuffer(IntBuffer.wrap(var3));
                Bitmap var16 = Bitmap.createBitmap(var15.getWidth(), var15.getHeight(), var15.getConfig());
                Canvas var8 = new Canvas(var16);
                Paint var9 = new Paint();
                var9.setColor(-16777216);
                var9.setAntiAlias(true);
                Matrix var10 = new Matrix();
                var10.setScale(-1.0F, 1.0F);
                var10.postTranslate((float) var15.getWidth(), 0.0F);
                var8.drawBitmap(var15, var10, var9);
                var15.recycle();
                var15 = var16;
            } finally {
                Object var14 = null;
                var4 = null;
                System.gc();
            }

            return var15;
        }
    }
}
