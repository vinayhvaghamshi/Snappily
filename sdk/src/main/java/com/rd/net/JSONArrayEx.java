package com.rd.net;

import org.json.JSONArray;
import org.json.JSONException;

public final class JSONArrayEx extends JSONArray {
    public JSONArrayEx(String var1) throws JSONException {
        super(checkJsonStringStart(var1));
    }

    public static String checkJsonStringStart(String var0) {
        int var1;
        for(var1 = 0; var1 < var0.length() && var0.charAt(var1) != '{' && var0.charAt(var1) != '['; ++var1) {
        }

        if (var1 > 0) {
            var0 = var0.substring(var1);
        }

        return var0;
    }
}
