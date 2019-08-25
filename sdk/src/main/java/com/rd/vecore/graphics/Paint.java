package com.rd.vecore.graphics;

public class Paint {
    private long mNativePtr;
    private long mNativeShader;
    private ColorFilter I;
    private MaskFilter acknowledge;
    private PathEffect mine;
    private Shader From;
    private Xfermode The;
    private boolean Tempest;
    private float V;
    private float i;
    static final Paint.Style[] This;
    static final Paint.Cap[] thing;
    static final Paint.Join[] of;
    static final Paint.Align[] darkness;
    public static final int ANTI_ALIAS_FLAG = 1;
    public static final int FILTER_BITMAP_FLAG = 2;
    public static final int DITHER_FLAG = 4;
    public static final int EMBEDDED_BITMAP_TEXT_FLAG = 1024;
    public static final int AUTO_HINTING_TEXT_FLAG = 2048;
    public static final int VERTICAL_TEXT_FLAG = 4096;
    public static final int HINTING_OFF = 0;
    public static final int HINTING_ON = 1;
    public static final int BIDI_LTR = 0;
    public static final int BIDI_RTL = 1;
    public static final int BIDI_DEFAULT_LTR = 2;
    public static final int BIDI_DEFAULT_RTL = 3;
    public static final int BIDI_FORCE_LTR = 4;
    public static final int BIDI_FORCE_RTL = 5;
    public static final int DIRECTION_LTR = 0;
    public static final int DIRECTION_RTL = 1;
    public static final int CURSOR_AFTER = 0;
    public static final int CURSOR_AT_OR_AFTER = 1;
    public static final int CURSOR_BEFORE = 2;
    public static final int CURSOR_AT_OR_BEFORE = 3;
    public static final int CURSOR_AT = 4;

    public Paint() {
        this(0);
    }

    public Paint(int var1) {
        this.mNativeShader = 0L;
        this.mNativePtr = native_init();
        this.setFlags(var1 | 1024);
        this.V = this.i = 1.0F;
    }

    public Paint(Paint var1) {
        this.mNativeShader = 0L;
        this.mNativePtr = native_initWithPaint(var1.This());
        this.This(var1);
    }

    public void reset() {
        native_reset(this.mNativePtr);
        this.setFlags(1024);
        this.I = null;
        this.acknowledge = null;
        this.mine = null;
        this.From = null;
        this.mNativeShader = 0L;
        this.The = null;
        this.Tempest = false;
        this.V = 1.0F;
        this.i = 1.0F;
    }

    public void set(Paint var1) {
        if (this != var1) {
            native_set(this.mNativePtr, var1.mNativePtr);
            this.This(var1);
        }

    }

    private void This(Paint var1) {
        this.I = var1.I;
        this.acknowledge = var1.acknowledge;
        this.mine = var1.mine;
        this.From = var1.From;
        this.mNativeShader = var1.mNativeShader;
        this.The = var1.The;
        this.Tempest = var1.Tempest;
        this.V = var1.V;
        this.i = var1.i;
    }

    public void setCompatibilityScaling(float var1) {
        if ((double)var1 == 1.0D) {
            this.Tempest = false;
            this.V = this.i = 1.0F;
        } else {
            this.Tempest = true;
            this.V = var1;
            this.i = 1.0F / var1;
        }

    }

    long This() {
        long var1 = this.From == null ? 0L : this.From.This();
        if (var1 != this.mNativeShader) {
            this.mNativeShader = var1;
            native_setShader(this.mNativePtr, this.mNativeShader);
        }

        return this.mNativePtr;
    }

    public native int getFlags();

    public native void setFlags(int var1);

    public native int getHinting();

    public native void setHinting(int var1);

    public final boolean isAntiAlias() {
        return (this.getFlags() & 1) != 0;
    }

    public native void setAntiAlias(boolean var1);

    public final boolean isDither() {
        return (this.getFlags() & 4) != 0;
    }

    public native void setDither(boolean var1);

    public final boolean isFilterBitmap() {
        return (this.getFlags() & 2) != 0;
    }

    public native void setFilterBitmap(boolean var1);

    public Paint.Style getStyle() {
        return This[native_getStyle(this.mNativePtr)];
    }

    public void setStyle(Paint.Style var1) {
        native_setStyle(this.mNativePtr, var1.nativeInt);
    }

    public native int getColor();

    public native void setColor(int var1);

    public native int getAlpha();

    public native void setAlpha(int var1);

    public void setARGB(int var1, int var2, int var3, int var4) {
        this.setColor(var1 << 24 | var2 << 16 | var3 << 8 | var4);
    }

    public native float getStrokeWidth();

    public native void setStrokeWidth(float var1);

    public native float getStrokeMiter();

    public native void setStrokeMiter(float var1);

    public Paint.Cap getStrokeCap() {
        return thing[native_getStrokeCap(this.mNativePtr)];
    }

    public void setStrokeCap(Paint.Cap var1) {
        native_setStrokeCap(this.mNativePtr, var1.nativeInt);
    }

    public Paint.Join getStrokeJoin() {
        return of[native_getStrokeJoin(this.mNativePtr)];
    }

    public void setStrokeJoin(Paint.Join var1) {
        native_setStrokeJoin(this.mNativePtr, var1.nativeInt);
    }

    public boolean getFillPath(Path var1, Path var2) {
        return native_getFillPath(this.mNativePtr, var1.This(), var2.This());
    }

    public Shader getShader() {
        return this.From;
    }

    public Shader setShader(Shader var1) {
        this.From = var1;
        return var1;
    }

    public ColorFilter getColorFilter() {
        return this.I;
    }

    public ColorFilter setColorFilter(ColorFilter var1) {
        long var2 = 0L;
        if (var1 != null) {
            var2 = var1.nativePtr;
        }

        native_setColorFilter(this.mNativePtr, var2);
        this.I = var1;
        return var1;
    }

    public Xfermode getXfermode() {
        return this.The;
    }

    public Xfermode setXfermode(Xfermode var1) {
        long var2 = 0L;
        if (var1 != null) {
            var2 = var1.nativePtr;
        }

        native_setXfermode(this.mNativePtr, var2);
        this.The = var1;
        return var1;
    }

    public PathEffect getPathEffect() {
        return this.mine;
    }

    public PathEffect setPathEffect(PathEffect var1) {
        long var2 = 0L;
        if (var1 != null) {
            var2 = var1.nativePtr;
        }

        native_setPathEffect(this.mNativePtr, var2);
        this.mine = var1;
        return var1;
    }

    public MaskFilter getMaskFilter() {
        return this.acknowledge;
    }

    public MaskFilter setMaskFilter(MaskFilter var1) {
        long var2 = 0L;
        if (var1 != null) {
            var2 = var1.nativePtr;
        }

        native_setMaskFilter(this.mNativePtr, var2);
        this.acknowledge = var1;
        return var1;
    }

    public void setShadowLayer(float var1, float var2, float var3, int var4) {
        native_setShadowLayer(this.mNativePtr, var1, var2, var3, var4);
    }

    public void clearShadowLayer() {
        this.setShadowLayer(0.0F, 0.0F, 0.0F, 0);
    }

    public boolean hasShadowLayer() {
        return native_hasShadowLayer(this.mNativePtr);
    }

    protected void finalize() throws Throwable {
        try {
            finalizer(this.mNativePtr);
        } finally {
            super.finalize();
        }

    }

    private static native long native_init();

    private static native long native_initWithPaint(long var0);

    private static native void native_reset(long var0);

    private static native void native_set(long var0, long var2);

    private static native int native_getStyle(long var0);

    private static native void native_setStyle(long var0, int var2);

    private static native int native_getStrokeCap(long var0);

    private static native void native_setStrokeCap(long var0, int var2);

    private static native int native_getStrokeJoin(long var0);

    private static native void native_setStrokeJoin(long var0, int var2);

    private static native boolean native_getFillPath(long var0, long var2, long var4);

    private static native long native_setShader(long var0, long var2);

    private static native long native_setColorFilter(long var0, long var2);

    private static native long native_setXfermode(long var0, long var2);

    private static native long native_setPathEffect(long var0, long var2);

    private static native long native_setMaskFilter(long var0, long var2);

    private static native long native_setRasterizer(long var0, long var2);

    private static native void finalizer(long var0);

    private static native void native_setShadowLayer(long var0, float var2, float var3, float var4, int var5);

    private static native boolean native_hasShadowLayer(long var0);

    static {
        This = new Paint.Style[]{Paint.Style.FILL, Paint.Style.STROKE, Paint.Style.FILL_AND_STROKE};
        thing = new Paint.Cap[]{Paint.Cap.BUTT, Paint.Cap.ROUND, Paint.Cap.SQUARE};
        of = new Paint.Join[]{Paint.Join.MITER, Paint.Join.ROUND, Paint.Join.BEVEL};
        darkness = new Paint.Align[]{Paint.Align.LEFT, Paint.Align.CENTER, Paint.Align.RIGHT};
    }

    public static enum Align {
        LEFT(0),
        CENTER(1),
        RIGHT(2);

        final int nativeInt;

        private Align(int var3) {
            this.nativeInt = var3;
        }
    }

    public static enum Join {
        MITER(0),
        ROUND(1),
        BEVEL(2);

        final int nativeInt;

        private Join(int var3) {
            this.nativeInt = var3;
        }
    }

    public static enum Cap {
        BUTT(0),
        ROUND(1),
        SQUARE(2);

        final int nativeInt;

        private Cap(int var3) {
            this.nativeInt = var3;
        }
    }

    public static enum Style {
        FILL(0),
        STROKE(1),
        FILL_AND_STROKE(2);

        final int nativeInt;

        private Style(int var3) {
            this.nativeInt = var3;
        }
    }
}
