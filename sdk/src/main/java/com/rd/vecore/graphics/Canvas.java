package com.rd.vecore.graphics;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Bitmap.Config;
import android.os.Build.VERSION;
import com.rd.vecore.graphics.Pools.SynchronizedPool;
import com.rd.vecore.graphics.PorterDuff.Mode;
import com.rd.vecore.graphics.Region.Op;
import com.rd.xpk.editor.modal.MGroup;

public final class Canvas {
    private static final SynchronizedPool<Canvas> of = new SynchronizedPool(25);
    RenderNode This;
    private int darkness;
    private int I;
    private int acknowledge;
    private static boolean mine;
    public static boolean sCompatibilityRestore = false;
    private long mNativePtr;
    private DrawFilter From;
    protected int thing = 0;
    private final Canvas.doo The;
    public static final int MATRIX_SAVE_FLAG = 1;
    public static final int CLIP_SAVE_FLAG = 2;
    public static final int HAS_ALPHA_LAYER_SAVE_FLAG = 4;
    public static final int FULL_COLOR_LAYER_SAVE_FLAG = 8;
    public static final int CLIP_TO_LAYER_SAVE_FLAG = 16;
    public static final int ALL_SAVE_FLAG = 31;

    static Canvas This(RenderNode var0) {
        if (var0 == null) {
            throw new IllegalArgumentException("node cannot be null");
        } else {
            Canvas var1 = (Canvas)of.acquire();
            if (var1 == null) {
                var1 = new Canvas();
            }

            var1.This = var0;
            return var1;
        }
    }

    public void recycle() {
        this.This = null;
        of.release(this);
    }

    long This() {
        return nFinishRecording(this.mNativePtr);
    }

    public boolean isRecordingFor(Object var1) {
        return var1 == this.This;
    }

    private static native boolean nIsAvailable();

    public static void nativeInit() {
        try {
            mine = nIsAvailable();
        } catch (UnsatisfiedLinkError var1) {
        }

    }

    public static boolean isAvailable() {
        return mine;
    }

    private Canvas() {
        long var1 = nCreateDisplayListCanvas();
        if (var1 == 0L) {
            throw new IllegalStateException();
        } else {
            this.mNativePtr = var1;
            this.The = new Canvas.doo(this.mNativePtr);
            this.acknowledge = 0;
        }
    }

    private static native long nCreateDisplayListCanvas();

    public boolean isHardwareAccelerated() {
        return true;
    }

    public boolean isOpaque() {
        return false;
    }

    public int getWidth() {
        return this.darkness;
    }

    public int getHeight() {
        return this.I;
    }

    public int getMaximumBitmapWidth() {
        return nGetMaximumTextureWidth();
    }

    public int getMaximumBitmapHeight() {
        return nGetMaximumTextureHeight();
    }

    private static native int nGetMaximumTextureWidth();

    private static native int nGetMaximumTextureHeight();

    public void setViewport(int var1, int var2) {
        this.darkness = var1;
        this.I = var2;
        nSetViewport(this.mNativePtr, var1, var2);
    }

    private static native void nSetViewport(long var0, int var2, int var3);

    public void setHighContrastText(boolean var1) {
        nSetHighContrastText(this.mNativePtr, var1);
    }

    private static native void nSetHighContrastText(long var0, boolean var2);

    public void insertReorderBarrier() {
        nInsertReorderBarrier(this.mNativePtr, true);
    }

    public void insertInorderBarrier() {
        nInsertReorderBarrier(this.mNativePtr, false);
    }

    private static native void nInsertReorderBarrier(long var0, boolean var2);

    public void onPreDraw(Rect var1) {
        if (var1 != null) {
            nPrepareDirty(this.mNativePtr, var1.left, var1.top, var1.right, var1.bottom);
        } else {
            nPrepare(this.mNativePtr);
        }

    }

    private static native void nPrepare(long var0);

    private static native void nPrepareDirty(long var0, int var2, int var3, int var4, int var5);

    public void onPostDraw() {
        nFinish(this.mNativePtr);
    }

    private static native void nFinish(long var0);

    public void callDrawGLFunction2(long var1) {
        nCallDrawGLFunction(this.mNativePtr, var1);
    }

    private static native void nCallDrawGLFunction(long var0, long var2);

    protected static native long nFinishRecording(long var0);

    private static native void nDrawRenderNode(long var0, long var2);

    public void drawMGroupLayer(MGroup var1, int var2, int var3, Paint var4) {
        long var5 = var4 == null ? 0L : var4.This();
        nDrawGroupLayer(this.mNativePtr, var1, var2, var3, var5);
    }

    private static native void nDrawGroupLayer(long var0, Object var2, int var3, int var4, long var5);

    public void drawCircle(CanvasProperty<Float> var1, CanvasProperty<Float> var2, CanvasProperty<Float> var3, CanvasProperty<Paint> var4) {
        nDrawCircle(this.mNativePtr, var1.This(), var2.This(), var3.This(), var4.This());
    }

    public void drawRoundRect(CanvasProperty<Float> var1, CanvasProperty<Float> var2, CanvasProperty<Float> var3, CanvasProperty<Float> var4, CanvasProperty<Float> var5, CanvasProperty<Float> var6, CanvasProperty<Paint> var7) {
        nDrawRoundRect(this.mNativePtr, var1.This(), var2.This(), var3.This(), var4.This(), var5.This(), var6.This(), var7.This());
    }

    private static native void nDrawPatch(long var0, Bitmap var2, long var3, float var5, float var6, float var7, float var8, long var9);

    private static native void nDrawCircle(long var0, long var2, long var4, long var6, long var8);

    private static native void nDrawRoundRect(long var0, long var2, long var4, long var6, long var8, long var10, long var12, long var14);

    public void drawPath(Path var1, Paint var2) {
        if (var1.This) {
            if (var1.thing != null) {
                nDrawRects(this.mNativePtr, var1.thing.nativePtr, var2.This());
            }
        } else {
            native_drawPath(this.mNativePtr, var1.This(), var2.This());
        }

    }

    private static native void nDrawRects(long var0, long var2, long var4);

    public int save() {
        return native_save(this.mNativePtr, 3);
    }

    public int save(int var1) {
        return native_save(this.mNativePtr, var1);
    }

    public int saveLayer(RectF var1, Paint var2, int var3) {
        if (var1 == null) {
            var1 = new RectF(this.getClipBounds());
        }

        return this.saveLayer(var1.left, var1.top, var1.right, var1.bottom, var2, var3);
    }

    public int saveLayer(RectF var1, Paint var2) {
        return this.saveLayer(var1, var2, 31);
    }

    public int saveLayer(float var1, float var2, float var3, float var4, Paint var5, int var6) {
        return native_saveLayer(this.mNativePtr, var1, var2, var3, var4, var5 != null ? var5.This() : 0L, var6);
    }

    public int saveLayer(float var1, float var2, float var3, float var4, Paint var5) {
        return this.saveLayer(var1, var2, var3, var4, var5, 31);
    }

    public int saveLayerAlpha(RectF var1, int var2, int var3) {
        if (var1 == null) {
            var1 = new RectF(this.getClipBounds());
        }

        return this.saveLayerAlpha(var1.left, var1.top, var1.right, var1.bottom, var2, var3);
    }

    public int saveLayerAlpha(RectF var1, int var2) {
        return this.saveLayerAlpha(var1, var2, 31);
    }

    public int saveLayerAlpha(float var1, float var2, float var3, float var4, int var5, int var6) {
        var5 = Math.min(255, Math.max(0, var5));
        return native_saveLayerAlpha(this.mNativePtr, var1, var2, var3, var4, var5, var6);
    }

    public int saveLayerAlpha(float var1, float var2, float var3, float var4, int var5) {
        return this.saveLayerAlpha(var1, var2, var3, var4, var5, 31);
    }

    public void restore() {
        boolean var1 = !sCompatibilityRestore || !this.isHardwareAccelerated();
        native_restore(this.mNativePtr, var1);
    }

    public int getSaveCount() {
        return native_getSaveCount(this.mNativePtr);
    }

    public void restoreToCount(int var1) {
        boolean var2 = !sCompatibilityRestore || !this.isHardwareAccelerated();
        native_restoreToCount(this.mNativePtr, var1, var2);
    }

    public void translate(float var1, float var2) {
        native_translate(this.mNativePtr, var1, var2);
    }

    public void scale(float var1, float var2) {
        native_scale(this.mNativePtr, var1, var2);
    }

    public final void scale(float var1, float var2, float var3, float var4) {
        this.translate(var3, var4);
        this.scale(var1, var2);
        this.translate(-var3, -var4);
    }

    public void rotate(float var1) {
        native_rotate(this.mNativePtr, var1);
    }

    public final void rotate(float var1, float var2, float var3) {
        this.translate(var2, var3);
        this.rotate(var1);
        this.translate(-var2, -var3);
    }

    public void skew(float var1, float var2) {
        native_skew(this.mNativePtr, var1, var2);
    }

    public void concat(Matrix var1) {
        if (var1 != null) {
            native_concat(this.mNativePtr, var1.nativePtr);
        }

    }

    public void setMatrix(Matrix var1) {
        native_setMatrix(this.mNativePtr, var1 == null ? 0L : var1.nativePtr);
    }

    /** @deprecated */
    @Deprecated
    public void getMatrix(Matrix var1) {
        native_getCTM(this.mNativePtr, var1.nativePtr);
    }

    /** @deprecated */
    @Deprecated
    public final Matrix getMatrix() {
        Matrix var1 = new Matrix();
        this.getMatrix(var1);
        return var1;
    }

    public boolean clipRect(RectF var1, Op var2) {
        return native_clipRect(this.mNativePtr, var1.left, var1.top, var1.right, var1.bottom, var2.nativeInt);
    }

    public boolean clipRect(Rect var1, Op var2) {
        return native_clipRect(this.mNativePtr, (float)var1.left, (float)var1.top, (float)var1.right, (float)var1.bottom, var2.nativeInt);
    }

    public boolean clipRect(RectF var1) {
        return native_clipRect(this.mNativePtr, var1.left, var1.top, var1.right, var1.bottom, Op.INTERSECT.nativeInt);
    }

    public boolean clipRect(Rect var1) {
        return native_clipRect(this.mNativePtr, (float)var1.left, (float)var1.top, (float)var1.right, (float)var1.bottom, Op.INTERSECT.nativeInt);
    }

    public boolean clipRect(float var1, float var2, float var3, float var4, Op var5) {
        return native_clipRect(this.mNativePtr, var1, var2, var3, var4, var5.nativeInt);
    }

    public boolean clipRect(float var1, float var2, float var3, float var4) {
        return native_clipRect(this.mNativePtr, var1, var2, var3, var4, Op.INTERSECT.nativeInt);
    }

    public boolean clipRect(int var1, int var2, int var3, int var4) {
        return native_clipRect(this.mNativePtr, (float)var1, (float)var2, (float)var3, (float)var4, Op.INTERSECT.nativeInt);
    }

    public boolean clipPath(Path var1, Op var2) {
        return native_clipPath(this.mNativePtr, var1.This(), var2.nativeInt);
    }

    public boolean clipPath(Path var1) {
        return this.clipPath(var1, Op.INTERSECT);
    }

    /** @deprecated */
    public boolean clipRegion(Region var1, Op var2) {
        return native_clipRegion(this.mNativePtr, var1.This(), var2.nativeInt);
    }

    /** @deprecated */
    public boolean clipRegion(Region var1) {
        return this.clipRegion(var1, Op.INTERSECT);
    }

    public DrawFilter getDrawFilter() {
        return this.From;
    }

    public void setDrawFilter(DrawFilter var1) {
        long var2 = 0L;
        if (var1 != null) {
            var2 = var1.nativePtr;
        }

        this.From = var1;
        nativeSetDrawFilter(this.mNativePtr, var2);
    }

    public boolean quickReject(RectF var1, Canvas.EdgeType var2) {
        return native_quickReject(this.mNativePtr, var1.left, var1.top, var1.right, var1.bottom);
    }

    public boolean quickReject(Path var1, Canvas.EdgeType var2) {
        return native_quickReject(this.mNativePtr, var1.This());
    }

    public boolean quickReject(float var1, float var2, float var3, float var4, Canvas.EdgeType var5) {
        return native_quickReject(this.mNativePtr, var1, var2, var3, var4);
    }

    public boolean getClipBounds(Rect var1) {
        return native_getClipBounds(this.mNativePtr, var1);
    }

    public final Rect getClipBounds() {
        Rect var1 = new Rect();
        this.getClipBounds(var1);
        return var1;
    }

    public void drawRGB(int var1, int var2, int var3) {
        this.drawColor(Color.rgb(var1, var2, var3));
    }

    public void drawARGB(int var1, int var2, int var3, int var4) {
        this.drawColor(Color.argb(var1, var2, var3, var4));
    }

    public void drawColor(int var1) {
        native_drawColor(this.mNativePtr, var1, Mode.SRC_OVER.nativeInt);
    }

    public void drawColor(int var1, Mode var2) {
        native_drawColor(this.mNativePtr, var1, var2.nativeInt);
    }

    public void drawPaint(Paint var1) {
        native_drawPaint(this.mNativePtr, var1.This());
    }

    public void drawPoints(float[] var1, int var2, int var3, Paint var4) {
        native_drawPoints(this.mNativePtr, var1, var2, var3, var4.This());
    }

    public void drawPoints(float[] var1, Paint var2) {
        this.drawPoints(var1, 0, var1.length, var2);
    }

    public void drawPoint(float var1, float var2, Paint var3) {
        native_drawPoint(this.mNativePtr, var1, var2, var3.This());
    }

    public void drawLine(float var1, float var2, float var3, float var4, Paint var5) {
        native_drawLine(this.mNativePtr, var1, var2, var3, var4, var5.This());
    }

    public void drawLines(float[] var1, int var2, int var3, Paint var4) {
        native_drawLines(this.mNativePtr, var1, var2, var3, var4.This());
    }

    public void drawLines(float[] var1, Paint var2) {
        this.drawLines(var1, 0, var1.length, var2);
    }

    public void drawRect(RectF var1, Paint var2) {
        native_drawRect(this.mNativePtr, var1.left, var1.top, var1.right, var1.bottom, var2.This());
    }

    public void drawRect(Rect var1, Paint var2) {
        this.drawRect((float)var1.left, (float)var1.top, (float)var1.right, (float)var1.bottom, var2);
    }

    public void drawRect(float var1, float var2, float var3, float var4, Paint var5) {
        native_drawRect(this.mNativePtr, var1, var2, var3, var4, var5.This());
    }

    public void drawOval(RectF var1, Paint var2) {
        if (var1 == null) {
            throw new NullPointerException();
        } else {
            this.drawOval(var1.left, var1.top, var1.right, var1.bottom, var2);
        }
    }

    public void drawOval(float var1, float var2, float var3, float var4, Paint var5) {
        native_drawOval(this.mNativePtr, var1, var2, var3, var4, var5.This());
    }

    public void drawCircle(float var1, float var2, float var3, Paint var4) {
        native_drawCircle(this.mNativePtr, var1, var2, var3, var4.This());
    }

    public void drawArc(RectF var1, float var2, float var3, boolean var4, Paint var5) {
        this.drawArc(var1.left, var1.top, var1.right, var1.bottom, var2, var3, var4, var5);
    }

    public void drawArc(float var1, float var2, float var3, float var4, float var5, float var6, boolean var7, Paint var8) {
        native_drawArc(this.mNativePtr, var1, var2, var3, var4, var5, var6, var7, var8.This());
    }

    public void drawRoundRect(RectF var1, float var2, float var3, Paint var4) {
        this.drawRoundRect(var1.left, var1.top, var1.right, var1.bottom, var2, var3, var4);
    }

    public void drawRoundRect(float var1, float var2, float var3, float var4, float var5, float var6, Paint var7) {
        native_drawRoundRect(this.mNativePtr, var1, var2, var3, var4, var5, var6, var7.This());
    }

    protected static void This(Bitmap var0) {
        if (var0.isRecycled()) {
            throw new RuntimeException("Canvas: trying to use a recycled bitmap " + var0);
        } else if (VERSION.SDK_INT >= 17 && !var0.isPremultiplied() && var0.getConfig() == Config.ARGB_8888 && var0.hasAlpha()) {
            throw new RuntimeException("Canvas: trying to use a non-premultiplied bitmap " + var0);
        }
    }

    public void drawBitmap(Bitmap var1, float var2, float var3, Paint var4) {
        This(var1);
        this.native_drawBitmap(this.mNativePtr, var1, var2, var3, var4 != null ? var4.This() : 0L, this.acknowledge, this.thing, var1.getDensity());
    }

    public void drawBitmap(Bitmap var1, Rect var2, RectF var3, Paint var4) {
        if (var3 == null) {
            throw new NullPointerException();
        } else {
            This(var1);
            long var5 = var4 == null ? 0L : var4.This();
            float var7;
            float var8;
            float var9;
            float var10;
            if (var2 == null) {
                var8 = 0.0F;
                var7 = 0.0F;
                var9 = (float)var1.getWidth();
                var10 = (float)var1.getHeight();
            } else {
                var7 = (float)var2.left;
                var9 = (float)var2.right;
                var8 = (float)var2.top;
                var10 = (float)var2.bottom;
            }

            this.native_drawBitmap(this.mNativePtr, var1, var7, var8, var9, var10, var3.left, var3.top, var3.right, var3.bottom, var5, this.thing, var1.getDensity());
        }
    }

    public void drawBitmap(Bitmap var1, Rect var2, Rect var3, Paint var4) {
        if (var3 == null) {
            throw new NullPointerException();
        } else {
            This(var1);
            long var5 = var4 == null ? 0L : var4.This();
            int var7;
            int var8;
            int var9;
            int var10;
            if (var2 == null) {
                var8 = 0;
                var7 = 0;
                var9 = var1.getWidth();
                var10 = var1.getHeight();
            } else {
                var7 = var2.left;
                var9 = var2.right;
                var8 = var2.top;
                var10 = var2.bottom;
            }

            this.native_drawBitmap(this.mNativePtr, var1, (float)var7, (float)var8, (float)var9, (float)var10, (float)var3.left, (float)var3.top, (float)var3.right, (float)var3.bottom, var5, this.thing, var1.getDensity());
        }
    }

    public void drawBitmap(Bitmap var1, Matrix var2, Paint var3) {
        nativeDrawBitmapMatrix(this.mNativePtr, var1, var2.This(), var3 != null ? var3.This() : 0L);
    }

    protected static void This(int var0, int var1, int var2) {
        if ((var1 | var2) < 0 || var1 + var2 > var0) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public void drawBitmapMesh(Bitmap var1, int var2, int var3, float[] var4, int var5, int[] var6, int var7, Paint var8) {
        if ((var2 | var3 | var5 | var7) < 0) {
            throw new ArrayIndexOutOfBoundsException();
        } else if (var2 != 0 && var3 != 0) {
            int var9 = (var2 + 1) * (var3 + 1);
            This(var4.length, var5, var9 * 2);
            if (var6 != null) {
                This(var6.length, var7, var9);
            }

            nativeDrawBitmapMesh(this.mNativePtr, var1, var2, var3, var4, var5, var6, var7, var8 != null ? var8.This() : 0L);
        }
    }

    public void drawVertices(Canvas.VertexMode var1, int var2, float[] var3, int var4, float[] var5, int var6, int[] var7, int var8, short[] var9, int var10, int var11, Paint var12) {
        This(var3.length, var4, var2);
        if (!this.isHardwareAccelerated()) {
            if (var5 != null) {
                This(var5.length, var6, var2);
            }

            if (var7 != null) {
                This(var7.length, var8, var2 / 2);
            }

            if (var9 != null) {
                This(var9.length, var10, var11);
            }

            nativeDrawVertices(this.mNativePtr, var1.nativeInt, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12.This());
        }
    }

    public void drawText(char[] var1, int var2, int var3, float var4, float var5, Paint var6) {
        if ((var2 | var3 | var2 + var3 | var1.length - var2 - var3) < 0) {
            throw new IndexOutOfBoundsException();
        }
    }

    public void drawText(String var1, float var2, float var3, Paint var4) {
    }

    public void drawText(String var1, int var2, int var3, float var4, float var5, Paint var6) {
        if ((var2 | var3 | var3 - var2 | var1.length() - var3) < 0) {
            throw new IndexOutOfBoundsException();
        }
    }

    public void drawText(CharSequence var1, int var2, int var3, float var4, float var5, Paint var6) {
        if ((var2 | var3 | var3 - var2 | var1.length() - var3) < 0) {
            throw new IndexOutOfBoundsException();
        }
    }

    public void drawTextRun(char[] var1, int var2, int var3, int var4, int var5, float var6, float var7, boolean var8, Paint var9) {
        if (var1 == null) {
            throw new NullPointerException("text is null");
        } else if (var9 == null) {
            throw new NullPointerException("paint is null");
        } else if ((var2 | var3 | var4 | var5 | var2 - var4 | var4 + var5 - (var2 + var3) | var1.length - (var4 + var5)) < 0) {
            throw new IndexOutOfBoundsException();
        }
    }

    public void drawTextRun(CharSequence var1, int var2, int var3, int var4, int var5, float var6, float var7, boolean var8, Paint var9) {
        if (var1 == null) {
            throw new NullPointerException("text is null");
        } else if (var9 == null) {
            throw new NullPointerException("paint is null");
        } else if ((var2 | var3 | var4 | var5 | var2 - var4 | var3 - var2 | var5 - var3 | var1.length() - var5) < 0) {
            throw new IndexOutOfBoundsException();
        }
    }

    /** @deprecated */
    @Deprecated
    public void drawPosText(char[] var1, int var2, int var3, float[] var4, Paint var5) {
        if (var2 >= 0 && var2 + var3 <= var1.length && var3 * 2 <= var4.length) {
            for(int var6 = 0; var6 < var3; ++var6) {
                this.drawText((char[])var1, var2 + var6, 1, var4[var6 * 2], var4[var6 * 2 + 1], var5);
            }

        } else {
            throw new IndexOutOfBoundsException();
        }
    }

    /** @deprecated */
    @Deprecated
    public void drawPosText(String var1, float[] var2, Paint var3) {
        this.drawPosText(var1.toCharArray(), 0, var1.length(), var2, var3);
    }

    public void drawTextOnPath(char[] var1, int var2, int var3, Path var4, float var5, float var6, Paint var7) {
        if (var2 < 0 || var2 + var3 > var1.length) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public void drawTextOnPath(String var1, Path var2, float var3, float var4, Paint var5) {
        if (var1.length() > 0) {
        }

    }

    public void release() {
        this.The.dispose();
    }

    public static native void freeCaches();

    public static native void freeTextLayoutCaches();

    private static native long initRaster(Bitmap var0);

    private static native void native_setBitmap(long var0, Bitmap var2);

    private static native boolean native_isOpaque(long var0);

    private static native int native_getWidth(long var0);

    private static native int native_getHeight(long var0);

    private static native int native_save(long var0, int var2);

    private static native int native_saveLayer(long var0, float var2, float var3, float var4, float var5, long var6, int var8);

    private static native int native_saveLayerAlpha(long var0, float var2, float var3, float var4, float var5, int var6, int var7);

    private static native void native_restore(long var0, boolean var2);

    private static native void native_restoreToCount(long var0, int var2, boolean var3);

    private static native int native_getSaveCount(long var0);

    private static native void native_translate(long var0, float var2, float var3);

    private static native void native_scale(long var0, float var2, float var3);

    private static native void native_rotate(long var0, float var2);

    private static native void native_skew(long var0, float var2, float var3);

    private static native void native_concat(long var0, long var2);

    private static native void native_setMatrix(long var0, long var2);

    private static native boolean native_clipRect(long var0, float var2, float var3, float var4, float var5, int var6);

    private static native boolean native_clipPath(long var0, long var2, int var4);

    private static native boolean native_clipRegion(long var0, long var2, int var4);

    private static native void nativeSetDrawFilter(long var0, long var2);

    private static native boolean native_getClipBounds(long var0, Rect var2);

    private static native void native_getCTM(long var0, long var2);

    private static native boolean native_quickReject(long var0, long var2);

    private static native boolean native_quickReject(long var0, float var2, float var3, float var4, float var5);

    private static native void native_drawColor(long var0, int var2, int var3);

    private static native void native_drawPaint(long var0, long var2);

    private static native void native_drawPoint(long var0, float var2, float var3, long var4);

    private static native void native_drawPoints(long var0, float[] var2, int var3, int var4, long var5);

    private static native void native_drawLine(long var0, float var2, float var3, float var4, float var5, long var6);

    private static native void native_drawLines(long var0, float[] var2, int var3, int var4, long var5);

    private static native void native_drawRect(long var0, float var2, float var3, float var4, float var5, long var6);

    private static native void native_drawOval(long var0, float var2, float var3, float var4, float var5, long var6);

    private static native void native_drawCircle(long var0, float var2, float var3, float var4, long var5);

    private static native void native_drawArc(long var0, float var2, float var3, float var4, float var5, float var6, float var7, boolean var8, long var9);

    private static native void native_drawRoundRect(long var0, float var2, float var3, float var4, float var5, float var6, float var7, long var8);

    private static native void native_drawPath(long var0, long var2, long var4);

    private native void native_drawBitmap(long var1, Bitmap var3, float var4, float var5, long var6, int var8, int var9, int var10);

    private native void native_drawBitmap(long var1, Bitmap var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11, long var12, int var14, int var15);

    private static native void nativeDrawBitmapMatrix(long var0, Bitmap var2, long var3, long var5);

    private static native void nativeDrawBitmapMesh(long var0, Bitmap var2, int var3, int var4, float[] var5, int var6, int[] var7, int var8, long var9);

    private static native void nativeDrawVertices(long var0, int var2, int var3, float[] var4, int var5, float[] var6, int var7, int[] var8, int var9, short[] var10, int var11, int var12, long var13);

    private static native void native_drawText(long var0, char[] var2, int var3, int var4, float var5, float var6, int var7, long var8, long var10);

    private static native void native_drawText(long var0, String var2, int var3, int var4, float var5, float var6, int var7, long var8, long var10);

    private static native void native_drawTextRun(long var0, String var2, int var3, int var4, int var5, int var6, float var7, float var8, boolean var9, long var10, long var12);

    private static native void native_drawTextRun(long var0, char[] var2, int var3, int var4, int var5, int var6, float var7, float var8, boolean var9, long var10, long var12);

    private static native void native_drawTextOnPath(long var0, char[] var2, int var3, int var4, long var5, float var7, float var8, int var9, long var10, long var12);

    private static native void native_drawTextOnPath(long var0, String var2, long var3, float var5, float var6, int var7, long var8, long var10);

    private static native void finalizer(long var0);

    public static enum VertexMode {
        TRIANGLES(0),
        TRIANGLE_STRIP(1),
        TRIANGLE_FAN(2);

        public final int nativeInt;

        private VertexMode(int var3) {
            this.nativeInt = var3;
        }
    }

    public static enum EdgeType {
        BW(0),
        AA(1);

        public final int nativeInt;

        private EdgeType(int var3) {
            this.nativeInt = var3;
        }
    }

    private static final class doo {
        private long This;

        public doo(long var1) {
            this.This = var1;
        }

        protected void finalize() throws Throwable {
            try {
                this.dispose();
            } finally {
                super.finalize();
            }

        }

        public void dispose() {
            if (this.This != 0L) {
                Canvas.finalizer(this.This);
                this.This = 0L;
            }

        }
    }
}
