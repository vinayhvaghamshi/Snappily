package com.rd.vecore.graphics;

import android.graphics.Rect;
import android.view.View;

public final class RenderNode {
    public static final int FLAG_CLIP_CHILDREN = 1;
    public static final int STATUS_DONE = 0;
    public static final int STATUS_DRAW = 1;
    public static final int STATUS_INVOKE = 2;
    public static final int STATUS_DREW = 4;
    private boolean This;
    private long mNativePtr;
    private final View thing;

    private RenderNode(String var1, View var2) {
        this.mNativePtr = nCreate(var1);
        this.thing = var2;
    }

    private RenderNode(long var1) {
        this.mNativePtr = var1;
        this.thing = null;
    }

    public static RenderNode create(String var0, View var1) {
        return new RenderNode(var0, var1);
    }

    public static RenderNode adopt(long var0) {
        return new RenderNode(var0);
    }

    public Canvas start(int var1, int var2) {
        Canvas var3 = Canvas.This(this);
        var3.setViewport(var1, var2);
        var3.onPreDraw((Rect)null);
        return var3;
    }

    public void end(Canvas var1) {
        var1.onPostDraw();
        long var2 = var1.This();
        nSetDisplayListData(this.mNativePtr, var2);
        var1.recycle();
        this.This = true;
    }

    public void destroyDisplayListData() {
        if (this.This) {
            nSetDisplayListData(this.mNativePtr, 0L);
            this.This = false;
        }
    }

    public boolean isValid() {
        return this.This;
    }

    public boolean hasIdentityMatrix() {
        return nHasIdentityMatrix(this.mNativePtr);
    }

    public void getMatrix(Matrix var1) {
        nGetTransformMatrix(this.mNativePtr, var1.nativePtr);
    }

    public void getInverseMatrix(Matrix var1) {
        nGetInverseTransformMatrix(this.mNativePtr, var1.nativePtr);
    }

    public boolean setLayerType(int var1) {
        return nSetLayerType(this.mNativePtr, var1);
    }

    public boolean setLayerPaint(Paint var1) {
        return nSetLayerPaint(this.mNativePtr, var1 != null ? var1.This() : 0L);
    }

    public boolean setClipBounds(Rect var1) {
        return var1 == null ? nSetClipBoundsEmpty(this.mNativePtr) : nSetClipBounds(this.mNativePtr, var1.left, var1.top, var1.right, var1.bottom);
    }

    public boolean setClipToBounds(boolean var1) {
        return nSetClipToBounds(this.mNativePtr, var1);
    }

    public boolean setProjectBackwards(boolean var1) {
        return nSetProjectBackwards(this.mNativePtr, var1);
    }

    public boolean setProjectionReceiver(boolean var1) {
        return nSetProjectionReceiver(this.mNativePtr, var1);
    }

    public boolean setOutline(Outline var1) {
        if (var1 == null) {
            return nSetOutlineNone(this.mNativePtr);
        } else if (var1.isEmpty()) {
            return nSetOutlineEmpty(this.mNativePtr);
        } else if (var1.thing != null) {
            return nSetOutlineRoundRect(this.mNativePtr, var1.thing.left, var1.thing.top, var1.thing.right, var1.thing.bottom, var1.of, var1.mAlpha);
        } else if (var1.This != null) {
            return nSetOutlineConvexPath(this.mNativePtr, var1.This.nativePtr, var1.mAlpha);
        } else {
            throw new IllegalArgumentException("Unrecognized outline?");
        }
    }

    public boolean hasShadow() {
        return nHasShadow(this.mNativePtr);
    }

    public boolean setClipToOutline(boolean var1) {
        return nSetClipToOutline(this.mNativePtr, var1);
    }

    public boolean getClipToOutline() {
        return nGetClipToOutline(this.mNativePtr);
    }

    public boolean setRevealClip(boolean var1, float var2, float var3, float var4) {
        return nSetRevealClip(this.mNativePtr, var1, var2, var3, var4);
    }

    public boolean setStaticMatrix(Matrix var1) {
        return nSetStaticMatrix(this.mNativePtr, var1.nativePtr);
    }

    public boolean setAnimationMatrix(Matrix var1) {
        return nSetAnimationMatrix(this.mNativePtr, var1 != null ? var1.nativePtr : 0L);
    }

    public boolean setAlpha(float var1) {
        return nSetAlpha(this.mNativePtr, var1);
    }

    public float getAlpha() {
        return nGetAlpha(this.mNativePtr);
    }

    public boolean setHasOverlappingRendering(boolean var1) {
        return nSetHasOverlappingRendering(this.mNativePtr, var1);
    }

    public boolean hasOverlappingRendering() {
        return nHasOverlappingRendering(this.mNativePtr);
    }

    public boolean setElevation(float var1) {
        return nSetElevation(this.mNativePtr, var1);
    }

    public float getElevation() {
        return nGetElevation(this.mNativePtr);
    }

    public boolean setTranslationX(float var1) {
        return nSetTranslationX(this.mNativePtr, var1);
    }

    public float getTranslationX() {
        return nGetTranslationX(this.mNativePtr);
    }

    public boolean setTranslationY(float var1) {
        return nSetTranslationY(this.mNativePtr, var1);
    }

    public float getTranslationY() {
        return nGetTranslationY(this.mNativePtr);
    }

    public boolean setTranslationZ(float var1) {
        return nSetTranslationZ(this.mNativePtr, var1);
    }

    public float getTranslationZ() {
        return nGetTranslationZ(this.mNativePtr);
    }

    public boolean setRotation(float var1) {
        return nSetRotation(this.mNativePtr, var1);
    }

    public float getRotation() {
        return nGetRotation(this.mNativePtr);
    }

    public boolean setRotationX(float var1) {
        return nSetRotationX(this.mNativePtr, var1);
    }

    public float getRotationX() {
        return nGetRotationX(this.mNativePtr);
    }

    public boolean setRotationY(float var1) {
        return nSetRotationY(this.mNativePtr, var1);
    }

    public float getRotationY() {
        return nGetRotationY(this.mNativePtr);
    }

    public boolean setScaleX(float var1) {
        return nSetScaleX(this.mNativePtr, var1);
    }

    public float getScaleX() {
        return nGetScaleX(this.mNativePtr);
    }

    public boolean setScaleY(float var1) {
        return nSetScaleY(this.mNativePtr, var1);
    }

    public float getScaleY() {
        return nGetScaleY(this.mNativePtr);
    }

    public boolean setPivotX(float var1) {
        return nSetPivotX(this.mNativePtr, var1);
    }

    public float getPivotX() {
        return nGetPivotX(this.mNativePtr);
    }

    public boolean setPivotY(float var1) {
        return nSetPivotY(this.mNativePtr, var1);
    }

    public float getPivotY() {
        return nGetPivotY(this.mNativePtr);
    }

    public boolean isPivotExplicitlySet() {
        return nIsPivotExplicitlySet(this.mNativePtr);
    }

    public boolean setCameraDistance(float var1) {
        return nSetCameraDistance(this.mNativePtr, var1);
    }

    public float getCameraDistance() {
        return nGetCameraDistance(this.mNativePtr);
    }

    public boolean setLeft(int var1) {
        return nSetLeft(this.mNativePtr, var1);
    }

    public boolean setTop(int var1) {
        return nSetTop(this.mNativePtr, var1);
    }

    public boolean setRight(int var1) {
        return nSetRight(this.mNativePtr, var1);
    }

    public boolean setBottom(int var1) {
        return nSetBottom(this.mNativePtr, var1);
    }

    public boolean setLeftTopRightBottom(int var1, int var2, int var3, int var4) {
        return nSetLeftTopRightBottom(this.mNativePtr, var1, var2, var3, var4);
    }

    public boolean offsetLeftAndRight(int var1) {
        return nOffsetLeftAndRight(this.mNativePtr, var1);
    }

    public boolean offsetTopAndBottom(int var1) {
        return nOffsetTopAndBottom(this.mNativePtr, var1);
    }

    public void output() {
        nOutput(this.mNativePtr);
    }

    public int getDebugSize() {
        return nGetDebugSize(this.mNativePtr);
    }

    public void endAllAnimators() {
        nEndAllAnimators(this.mNativePtr);
    }

    private static native long nCreate(String var0);

    private static native void nDestroyRenderNode(long var0);

    private static native void nSetDisplayListData(long var0, long var2);

    private static native void nGetTransformMatrix(long var0, long var2);

    private static native void nGetInverseTransformMatrix(long var0, long var2);

    private static native boolean nHasIdentityMatrix(long var0);

    private static native boolean nOffsetTopAndBottom(long var0, int var2);

    private static native boolean nOffsetLeftAndRight(long var0, int var2);

    private static native boolean nSetLeftTopRightBottom(long var0, int var2, int var3, int var4, int var5);

    private static native boolean nSetBottom(long var0, int var2);

    private static native boolean nSetRight(long var0, int var2);

    private static native boolean nSetTop(long var0, int var2);

    private static native boolean nSetLeft(long var0, int var2);

    private static native boolean nSetCameraDistance(long var0, float var2);

    private static native boolean nSetPivotY(long var0, float var2);

    private static native boolean nSetPivotX(long var0, float var2);

    private static native boolean nSetLayerType(long var0, int var2);

    private static native boolean nSetLayerPaint(long var0, long var2);

    private static native boolean nSetClipToBounds(long var0, boolean var2);

    private static native boolean nSetClipBounds(long var0, int var2, int var3, int var4, int var5);

    private static native boolean nSetClipBoundsEmpty(long var0);

    private static native boolean nSetProjectBackwards(long var0, boolean var2);

    private static native boolean nSetProjectionReceiver(long var0, boolean var2);

    private static native boolean nSetOutlineRoundRect(long var0, int var2, int var3, int var4, int var5, float var6, float var7);

    private static native boolean nSetOutlineConvexPath(long var0, long var2, float var4);

    private static native boolean nSetOutlineEmpty(long var0);

    private static native boolean nSetOutlineNone(long var0);

    private static native boolean nHasShadow(long var0);

    private static native boolean nSetClipToOutline(long var0, boolean var2);

    private static native boolean nSetRevealClip(long var0, boolean var2, float var3, float var4, float var5);

    private static native boolean nSetAlpha(long var0, float var2);

    private static native boolean nSetHasOverlappingRendering(long var0, boolean var2);

    private static native boolean nSetElevation(long var0, float var2);

    private static native boolean nSetTranslationX(long var0, float var2);

    private static native boolean nSetTranslationY(long var0, float var2);

    private static native boolean nSetTranslationZ(long var0, float var2);

    private static native boolean nSetRotation(long var0, float var2);

    private static native boolean nSetRotationX(long var0, float var2);

    private static native boolean nSetRotationY(long var0, float var2);

    private static native boolean nSetScaleX(long var0, float var2);

    private static native boolean nSetScaleY(long var0, float var2);

    private static native boolean nSetStaticMatrix(long var0, long var2);

    private static native boolean nSetAnimationMatrix(long var0, long var2);

    private static native boolean nHasOverlappingRendering(long var0);

    private static native boolean nGetClipToOutline(long var0);

    private static native float nGetAlpha(long var0);

    private static native float nGetCameraDistance(long var0);

    private static native float nGetScaleX(long var0);

    private static native float nGetScaleY(long var0);

    private static native float nGetElevation(long var0);

    private static native float nGetTranslationX(long var0);

    private static native float nGetTranslationY(long var0);

    private static native float nGetTranslationZ(long var0);

    private static native float nGetRotation(long var0);

    private static native float nGetRotationX(long var0);

    private static native float nGetRotationY(long var0);

    private static native boolean nIsPivotExplicitlySet(long var0);

    private static native float nGetPivotX(long var0);

    private static native float nGetPivotY(long var0);

    private static native void nOutput(long var0);

    private static native int nGetDebugSize(long var0);

    private static native void nAddAnimator(long var0, long var2);

    private static native void nEndAllAnimators(long var0);

    public void destroy() {
        if (this.mNativePtr != 0L) {
            nDestroyRenderNode(this.mNativePtr);
            this.mNativePtr = 0L;
        }

    }

    protected void finalize() throws Throwable {
        try {
            this.destroy();
        } finally {
            super.finalize();
        }

    }
}
