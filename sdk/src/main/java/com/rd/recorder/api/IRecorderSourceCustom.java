package com.rd.recorder.api;

import android.opengl.GLSurfaceView;

public interface IRecorderSourceCustom {
    boolean initialize(GLSurfaceView var1, int var2, int var3);

    boolean videoEncodeAndTransmitBegin();

    boolean videoEncodeAndTransmitEnd();

    boolean audioEncodeAndTransmit(byte[] var1);

    boolean audioMixEncodeAndTransmit(int var1, byte[] var2, float var3, int var4, int var5);

    void recycle();
}
