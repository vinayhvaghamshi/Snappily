package com.rd.veuisdk.callback;

import android.content.Context;

public interface ISdkCallBack {
    /** @deprecated */
    @Deprecated
    void onGetVideoPath(Context var1, int var2, String var3);

    void onGetVideoTrimTime(Context var1, int var2, float var3, float var4);

    void onGetVideoTrim(Context var1, int var2);

    void onGetPhoto(Context var1);

    void onGetVideo(Context var1);
}
