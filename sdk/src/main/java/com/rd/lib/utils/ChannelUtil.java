package com.rd.lib.utils;

import android.content.Context;

public class ChannelUtil {
    public ChannelUtil() {
    }

    public static String getChannelId(Context var0, String var1) {
        return (new doo(var0.getPackageResourcePath())).This(var1);
    }
}
