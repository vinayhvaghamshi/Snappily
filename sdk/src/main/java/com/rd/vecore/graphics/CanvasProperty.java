package com.rd.vecore.graphics;

import com.rd.vecore.graphics.util.VirtualRefBasePtr;

public final class CanvasProperty<T> {
    private VirtualRefBasePtr This;

    public static CanvasProperty<Float> createFloat(float var0) {
        return new CanvasProperty(nCreateFloat(var0));
    }

    public static CanvasProperty<Paint> createPaint(Paint var0) {
        return new CanvasProperty(nCreatePaint(var0.This()));
    }

    private CanvasProperty(long var1) {
        this.This = new VirtualRefBasePtr(var1);
    }

    long This() {
        return this.This.get();
    }

    private static native long nCreateFloat(float var0);

    private static native long nCreatePaint(long var0);
}
