package com.rd.veuisdk.utils;

import android.content.Context;
import android.content.res.Resources;

import com.rd.veuisdk.R.dimen;

public class staticc {
    public static int This = 160;
    public static int thing = 90;
    private static staticc of;

    public static staticc This(Context var0) {
        if (null == of) {
            of = new staticc(var0);
        }

        return of;
    }

    private staticc(Context var1) {
        Resources var2 = var1.getResources();
        thing = var2.getDimensionPixelSize(dimen.thumbnail_height);
        This = var2.getDimensionPixelSize(dimen.thumbnail_width);
    }
}
