package com.rd.net;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

public final class JSONObjectEx extends JSONObject {
    public JSONObjectEx(String var1) throws JSONException {
        super(checkJsonStringStart(var1));
    }

    public static String checkJsonStringStart(String var0) {
        int var1 = 0;
        if (TextUtils.isEmpty(var0)) {
            return var0;
        } else {
            while(var1 < var0.length() && var0.charAt(var1) != '{' && var0.charAt(var1) != '[') {
                ++var1;
            }

            if (var1 > 0) {
                var0 = var0.substring(var1);
            }

            return var0;
        }
    }
}
