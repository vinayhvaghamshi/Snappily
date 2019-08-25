package com.rd.http;

import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.parser.Feature;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import org.json.JSONException;
import org.json.JSONObject;

public class FastJsonHttpResponseHandler<E> extends AsyncHttpResponseHandler {
    protected static final int SUCCESS_JSON_MESSAGE = 100;
    private int This;
    private String thing;

    public FastJsonHttpResponseHandler() {
        super((Looper)null);
    }

    public FastJsonHttpResponseHandler(Looper var1) {
        super(var1);
    }

    public void onSuccess(E var1) {
    }

    /** @deprecated */
    @Deprecated
    public void onSuccess(String var1) {
    }

    /** @deprecated */
    @Deprecated
    public void onSuccess(int var1, String var2) {
    }

    /** @deprecated */
    @Deprecated
    public void onFailure(Throwable var1, String var2) {
    }

    private void This(E var1, String var2) {
        this.This(this.This, this.thing, var1);
    }

    private void This(int var1, String var2, E var3) {
        this.onSuccess(var3);
    }

    protected void sendSuccessMessage(int var1, String var2) {
        try {
            Object var3 = this.parseResponse(var2);
            this.sendMessage(this.obtainMessage(100, new Object[]{var3, var2}));
        } catch (Exception var4) {
            this.sendFailureMessage(var4, var2);
        }

    }

    protected E parseResponse(String var1) throws JSONException {
        Object var2 = null;
        var1 = var1.trim();
        if (var1.startsWith("{") || var1.startsWith("[")) {
            long var3 = SystemClock.uptimeMillis();

            Object var6;
            try {
                JSONObject var5 = new JSONObject(var1);
                this.This = var5.getInt("code");
                this.thing = var5.getString("message");
                if (this.This != 200) {
                    return (E)var2;
                }

                var6 = this.This(var5.optString("data"));
            } finally {
                Log.d("ResponseHandler", "parseResponse called,used time:" + (SystemClock.uptimeMillis() - var3));
            }

            return (E)var6;
        } else {
            return (E)var2;
        }
    }

    protected void handleMessage(Message var1) {
        switch(var1.what) {
            case 100:
                Object[] var2 = (Object[])((Object[])var1.obj);
                this.This((E)var2[0], (String)var2[1]);
                break;
            default:
                super.handleMessage(var1);
        }

    }

    private E This(String var1) {
        ParameterizedType var2 = (ParameterizedType)this.getClass().getGenericSuperclass();
        Type var3 = var2.getActualTypeArguments()[0];
        if (var3.toString().contains(Object.class.getName())) {
            return null;
        } else {
            Object var4 = JSON.parseObject(var1, var3, new Feature[0]);
            return (E)var4;
        }
    }

    private void This(Throwable var1, E var2, String var3) {
        this.onFailure(var1, var3);
    }

    protected void handleFailureMessage(Throwable var1, String var2) {
        try {
            if (var2 != null) {
                Object var3 = this.parseResponse(var2);
                this.This(var1, (E)var3, var2);
            } else {
                this.This(var1, (E)(Object)null, "");
            }
        } catch (Exception var4) {
            this.This(var1, (E)(Object)null, var2);
        }

    }
}
