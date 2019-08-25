package com.rd.gallery;

import android.content.ContentResolver;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Bitmap.Config;
import android.graphics.BitmapFactory.Options;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;

import java.io.Closeable;
import java.io.FileDescriptor;
import java.io.IOException;

public class Util {
    public static final int DIRECTION_LEFT = 0;
    public static final int DIRECTION_RIGHT = 1;
    public static final int DIRECTION_UP = 2;
    public static final int DIRECTION_DOWN = 3;
    private static OnClickListener This;
    public static final boolean RECYCLE_INPUT = true;
    public static final boolean NO_RECYCLE_INPUT = false;

    private Util() {
    }

    public static Bitmap rotate(Bitmap var0, int var1) {
        if (var1 != 0 && var0 != null) {
            Matrix var2 = new Matrix();
            var2.setRotate((float) var1, (float) var0.getWidth() / 2.0F, (float) var0.getHeight() / 2.0F);

            try {
                Bitmap var3 = Bitmap.createBitmap(var0, 0, 0, var0.getWidth(), var0.getHeight(), var2, true);
                if (var0 != var3) {
                    var0.recycle();
                    var0 = var3;
                }
            } catch (OutOfMemoryError var4) {
                var4.printStackTrace();
            }
        }

        return var0;
    }

    public static int computeSampleSize(Options var0, int var1, int var2) {
        int var3 = This(var0, var1, var2);
        int var4;
        if (var3 <= 8) {
            for (var4 = 1; var4 < var3; var4 <<= 1) {
            }
        } else {
            var4 = (var3 + 7) / 8 * 8;
        }

        return var4;
    }

    private static int This(Options var0, int var1, int var2) {
        double var3 = (double) var0.outWidth;
        double var5 = (double) var0.outHeight;
        int var7 = var2 == -1 ? 1 : (int) Math.ceil(Math.sqrt(var3 * var5 / (double) var2));
        int var8 = var1 == -1 ? 128 : (int) Math.min(Math.floor(var3 / (double) var1), Math.floor(var5 / (double) var1));
        if (var8 < var7) {
            return var7;
        } else if (var2 == -1 && var1 == -1) {
            return 1;
        } else {
            return var1 == -1 ? var7 : var8;
        }
    }

    public static Bitmap transform(Matrix var0, Bitmap var1, int var2, int var3, boolean var4, boolean var5) {
        int var6 = var1.getWidth() - var2;
        int var7 = var1.getHeight() - var3;
        int var13;
        int var14;
        if (var4 || var6 >= 0 && var7 >= 0) {
            float var16 = (float) var1.getWidth();
            float var17 = (float) var1.getHeight();
            float var18 = var16 / var17;
            float var19 = (float) var2 / (float) var3;
            float var20;
            if (var18 > var19) {
                var20 = (float) var3 / var17;
                if (var20 >= 0.9F && var20 <= 1.0F) {
                    var0 = null;
                } else {
                    var0.setScale(var20, var20);
                }
            } else {
                var20 = (float) var2 / var16;
                if (var20 >= 0.9F && var20 <= 1.0F) {
                    var0 = null;
                } else {
                    var0.setScale(var20, var20);
                }
            }

            Bitmap var21;
            if (var0 != null) {
                var21 = Bitmap.createBitmap(var1, 0, 0, var1.getWidth(), var1.getHeight(), var0, true);
            } else {
                var21 = var1;
            }

            if (var5 && var21 != var1) {
                var1.recycle();
            }

            var13 = Math.max(0, var21.getWidth() - var2);
            var14 = Math.max(0, var21.getHeight() - var3);
            Bitmap var22 = Bitmap.createBitmap(var21, var13 / 2, var14 / 2, var2, var3);
            if (var22 != var21 && (var5 || var21 != var1)) {
                var21.recycle();
            }

            return var22;
        } else {
            Bitmap var8 = Bitmap.createBitmap(var2, var3, Config.ARGB_8888);
            Canvas var9 = new Canvas(var8);
            int var10 = Math.max(0, var6 / 2);
            int var11 = Math.max(0, var7 / 2);
            Rect var12 = new Rect(var10, var11, var10 + Math.min(var2, var1.getWidth()), var11 + Math.min(var3, var1.getHeight()));
            var13 = (var2 - var12.width()) / 2;
            var14 = (var3 - var12.height()) / 2;
            Rect var15 = new Rect(var13, var14, var2 - var13, var3 - var14);
            var9.drawBitmap(var1, var12, var15, (Paint) null);
            if (var5) {
                var1.recycle();
            }

            return var8;
        }
    }

    public static <T> int indexOf(T[] var0, T var1) {
        for (int var2 = 0; var2 < var0.length; ++var2) {
            if (var0[var2].equals(var1)) {
                return var2;
            }
        }

        return -1;
    }

    public static void closeSilently(Closeable var0) {
        if (var0 != null) {
            try {
                var0.close();
            } catch (Throwable var2) {
            }

        }
    }

    public static void closeSilently(ParcelFileDescriptor var0) {
        if (var0 != null) {
            try {
                var0.close();
            } catch (Throwable var2) {
            }

        }
    }

    public static Bitmap makeBitmap(int var0, int var1, Uri var2, ContentResolver var3, boolean var4) {
        ParcelFileDescriptor var5 = null;

        Bitmap var7;
        try {
            var5 = var3.openFileDescriptor(var2, "r");
            Options var6 = null;
            if (var4) {
                var6 = createNativeAllocOptions();
            }

            var7 = makeBitmap(var0, var1, var2, var3, var5, var6);
            return var7;
        } catch (IOException var11) {
            var7 = null;
        } finally {
            closeSilently(var5);
        }

        return var7;
    }

    public static Bitmap makeBitmap(int var0, int var1, ParcelFileDescriptor var2, boolean var3) {
        Options var4 = null;
        if (var3) {
            var4 = createNativeAllocOptions();
        }

        return makeBitmap(var0, var1, (Uri) null, (ContentResolver) null, var2, var4);
    }

    public static Bitmap makeBitmap(int var0, int var1, Uri var2, ContentResolver var3, ParcelFileDescriptor var4, Options var5) {
        Bitmap var7;
        try {
            if (var4 == null) {
                var4 = This(var2, var3);
            }

            FileDescriptor var6;
            if (var4 == null) {
                var6 = null;
                var7 = null;
                return var7;
            }

            if (var5 == null) {
                var5 = new Options();
            }

            var6 = var4.getFileDescriptor();
            var5.inJustDecodeBounds = true;
            BitmapManager.instance().decodeFileDescriptor(var6, var5);
            if (!var5.mCancel && var5.outWidth != -1 && var5.outHeight != -1) {
                var5.inSampleSize = computeSampleSize(var5, var0, var1);
                var5.inJustDecodeBounds = false;
                var5.inDither = false;
                var5.inPreferredConfig = Config.ARGB_8888;
                var7 = BitmapManager.instance().decodeFileDescriptor(var6, var5);
                return var7;
            }

            var7 = null;
        } catch (OutOfMemoryError var11) {
            Log.e("Util", "Got oom exception ", var11);
            var7 = null;
            return var7;
        } finally {
            closeSilently(var4);
        }

        return var7;
    }

    private static ParcelFileDescriptor This(Uri var0, ContentResolver var1) {
        try {
            return var1.openFileDescriptor(var0, "r");
        } catch (IOException var3) {
            return null;
        }
    }

    public static synchronized OnClickListener getNullOnClickListener() {
        if (This == null) {
            This = new OnClickListener() {
                public void onClick(View var1) {
                }
            };
        }

        return This;
    }

    public static void Assert(boolean var0) {
        if (!var0) {
            throw new AssertionError();
        }
    }

    public static boolean equals(String var0, String var1) {
        return var0 == var1 || var0.equals(var1);
    }

    public static Intent createSetAsIntent(IImage var0) {
        Uri var1 = var0.fullSizeImageUri();
        Intent var2 = new Intent("android.intent.action.ATTACH_DATA");
        var2.setDataAndType(var1, var0.getMimeType());
        var2.putExtra("mimeType", var0.getMimeType());
        return var2;
    }

    public static Options createNativeAllocOptions() {
        return new Options();
    }
}
