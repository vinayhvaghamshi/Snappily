package com.faceunity.wrapper;

public class faceunity {
    private static boolean isDebug = false;
    private static final String TAG = "faceunity-wrapper";
    public static final int FU_FORMAT_RGBA_TEXTURE = 1;
    public static final int FU_FORMAT_NV21_BUFFER = 2;
    public static final int FU_FORMAT_GL_CURRENT_FRAMEBUFFER = 3;
    static int[] ret_wh = new int[2];
    static int[] ret_tex = new int[1];
    public static final int FU_ADM_FLAG_EXTERNAL_OES_TEXTURE = 1;
    public static final int FU_ADM_FLAG_ENABLE_READBACK = 2;
    public static final int FU_ADM_FLAG_NV21_TEXTURE = 4;
    public static final int FU_ADM_FLAG_I420_TEXTURE = 8;
    public static final int FU_ADM_FLAG_I420_BUFFER = 16;
    public static final int FU_ADM_FLAG_FLIP_X = 32;
    public static final int FU_ADM_FLAG_FLIP_Y = 64;

    public faceunity() {
    }

    public static native int fuSetup(byte[] var0, byte[] var1, byte[] var2);

    public static native int fuCreateItemFromPackage(byte[] var0);

    public static native void fuDestroyItem(int var0);

    public static native void fuDestroyAllItems();

    public static native int fuRenderNV21ImageToTexture(byte[] var0, int var1, int var2, int var3, int[] var4);

    public static native int fuRenderI420ImageToTexture(byte[] var0, int var1, int var2, int var3, int[] var4);

    public static native void fuDone();

    public static native void fuOnDeviceLost();

    public static native void fuOnCameraChange();

    public static native int fuItemSetParam(int var0, String var1, double var2);

    public static native int fuItemSetParam(int var0, String var1, double[] var2);

    public static native int fuItemSetParam(int var0, String var1, String var2);

    public static native int fuIsTracking();

    public static native double fuItemGetParam(int var0, String var1);

    public static native String fuItemGetParamString(int var0, String var1);

    public static native int fuSetMaxFaces(int var0);

    public static native int fuRenderToNV21Image(byte[] var0, int var1, int var2, int var3, int[] var4);

    public static native int fuRenderToNV21Image(byte[] var0, int var1, int var2, int var3, int[] var4, int var5);

    public static native int fuRenderToNV21Image(byte[] var0, int var1, int var2, int var3, int[] var4, int var5, int var6, int var7, byte[] var8);

    public static native int fuRenderToI420Image(byte[] var0, int var1, int var2, int var3, int[] var4);

    public static native int fuRenderToI420Image(byte[] var0, int var1, int var2, int var3, int[] var4, int var5);

    public static native int fuRenderToI420Image(byte[] var0, int var1, int var2, int var3, int[] var4, int var5, int var6, int var7, byte[] var8);

    public static native int fuDualInputToTexture(byte[] var0, int var1, int var2, int var3, int var4, int var5, int[] var6);

    public static native int fuDualInputToTextureMasked(byte[] var0, int var1, int var2, int var3, int var4, int var5, int[] var6, int[] var7);

    public static native int fuDualInputToTexture(byte[] var0, int var1, int var2, int var3, int var4, int var5, int[] var6, int var7, int var8, byte[] var9);

    public static native void fuCreateEGLContext();

    public static native void fuReleaseEGLContext();

    public static native void fuDisableBoostWithEGLImage();

    public static native int fuGetFaceInfo(int var0, String var1, float[] var2);

    public static native int fuBeautifyImage(int var0, int var1, int var2, int var3, int var4, int[] var5);

    public static native void fuTrackFace(byte[] var0, int var1, int var2, int var3);

    public static native int fuAvatarToTexture(float[] var0, float[] var1, float[] var2, float[] var3, int var4, int var5, int var6, int var7, int[] var8, int var9);

    public static native int fuAvatarBindItems(int var0, int[] var1, int[] var2);

    public static native String fuGetVersion();

    static {
        System.loadLibrary("nama");
    }

    public static class FUImage {
        public int w;
        public int h;
        public int tex;
        public byte[] nv21_data;

        public FUImage() {
        }
    }
}
