package com.rd.http;

import android.util.Log;

import java.io.IOException;
import java.util.ArrayList;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Response;

class doo implements Runnable {
    private AsyncHttpResponseHandler This;
    private RdUriRequest thing;
    private ArrayList<NameValuePair> of;
    private OkHttpClient darkness;
    private Call I;

    public doo(OkHttpClient var1, ArrayList<NameValuePair> var2, RdUriRequest var3, AsyncHttpResponseHandler var4) {
        this.darkness = var1;
        this.of = var2;
        this.thing = var3;
        this.This = var4;
    }

    public void run() {
        if (this.This != null) {
            this.This.sendStartMessage();
        }

        this.thing();
    }

    public void This() {
        if (null != this.I) {
            this.I.cancel();
        }

    }

    private void thing() {
        Log.d("Vineay","Music");

        try {
            RdRequstHttp.doMake(this.I, this.darkness, this.of, this.thing, new Callback() {
                @Override
                public void onFailure(Call call, IOException e) {

                }

                @Override
                public void onResponse(Call call, Response response) throws IOException {

                }
            });
        } catch (Exception var2) {
            this.This.sendFailureMessage(var2, "请求失败");
            this.This.sendFinishMessage();
            this.thing.recycle();
        }

    }
}
