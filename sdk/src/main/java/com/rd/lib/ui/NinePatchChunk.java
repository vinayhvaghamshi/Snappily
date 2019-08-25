package com.rd.lib.ui;

import android.graphics.Rect;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class NinePatchChunk {
    public static final int NO_COLOR = 1;
    public static final int TRANSPARENT_COLOR = 0;
    public final Rect mPaddings = new Rect();
    public int[] mDivX;
    public int[] mDivY;
    public int[] mColor;

    public NinePatchChunk() {
    }

    private static void This(int[] var0, ByteBuffer var1) {
        int var2 = 0;

        for(int var3 = var0.length; var2 < var3; ++var2) {
            var0[var2] = var1.getInt();
        }

    }

    private static void This(int var0) {
        if (var0 == 0 || (var0 & 1) != 0) {
            throw new RuntimeException("invalid nine-patch: " + var0);
        }
    }

    public static NinePatchChunk deserialize(byte[] var0) {
        ByteBuffer var1 = ByteBuffer.wrap(var0).order(ByteOrder.nativeOrder());
        if (var1.get() == 0) {
            return null;
        } else {
            NinePatchChunk var2 = new NinePatchChunk();
            var2.mDivX = new int[var1.get()];
            var2.mDivY = new int[var1.get()];
            var2.mColor = new int[var1.get()];
            This(var2.mDivX.length);
            This(var2.mDivY.length);
            var1.getInt();
            var1.getInt();
            var2.mPaddings.left = var1.getInt();
            var2.mPaddings.right = var1.getInt();
            var2.mPaddings.top = var1.getInt();
            var2.mPaddings.bottom = var1.getInt();
            var1.getInt();
            This(var2.mDivX, var1);
            This(var2.mDivY, var1);
            This(var2.mColor, var1);
            return var2;
        }
    }
}
