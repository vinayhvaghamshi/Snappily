package com.rd.net;

import android.os.Looper;
import com.rd.http.JsonHttpResponseHandler;
import org.json.JSONException;
import org.json.JSONTokener;

public class JsonHttpResHandler extends JsonHttpResponseHandler {
    public JsonHttpResHandler() {
        super(Looper.getMainLooper());
    }

    protected Object parseResponse(String var1) throws JSONException {
        Object var2 = null;
        var1 = JSONObjectEx.checkJsonStringStart(var1.trim());
        if (var1.startsWith("{") || var1.startsWith("[")) {
            var2 = (new JSONTokener(var1)).nextValue();
        }

        if (var2 == null) {
            var2 = var1;
        }

        return var2;
    }
}
