package com.rd.veuisdk.utils;

import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
//import android.util.//LogUtil

import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.producers.BaseNetworkFetcher;
import com.facebook.imagepipeline.producers.BaseProducerContextCallbacks;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.FetchState;
import com.facebook.imagepipeline.producers.ProducerContext;
import com.facebook.imagepipeline.producers.NetworkFetcher.Callback;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.Request.Builder;

class doublee extends BaseNetworkFetcher<doublee.doo> {
    private OkHttpClient This;
    private Executor thing;

    public doublee(OkHttpClient var1) {
        this.This = var1;
        this.thing = var1.dispatcher().executorService();
    }

    @Override
    public doo createFetchState(Consumer<EncodedImage> consumer, ProducerContext producerContext) {
        return new doublee.doo(consumer, producerContext);
    }

    @Override
    public void fetch(doo fetchState, Callback callback) {
        This(fetchState, callback);
    }

    public doublee.doo This(Consumer<EncodedImage> var1, ProducerContext var2) {
        return new doublee.doo(var1, var2);
    }

    public void This(final doublee.doo var1, final Callback var2) {
        var1.This = SystemClock.elapsedRealtime();
        Uri var3 = var1.getUri();
        Request var4 = (new Builder()).cacheControl((new okhttp3.CacheControl.Builder()).noStore().build()).url(var3.toString()).get().build();
        final Call var5 = this.This.newCall(var4);
        var1.getContext().addCallbacks(new BaseProducerContextCallbacks() {
            public void onCancellationRequested() {
                if (Looper.myLooper() != Looper.getMainLooper()) {
                    var5.cancel();
                } else {
                    var5.cancel();
                }

            }
        });
        var5.enqueue(new okhttp3.Callback() {
            public void onFailure(Call var1x, IOException var2x) {
                doublee.this.This(var1x, var2x, var2);
            }

            public void onResponse(Call var1x, Response var2x) throws IOException {
                var1.thing = SystemClock.elapsedRealtime();
                ResponseBody var3 = var2x.body();

                try {
                    long var4 = var3.contentLength();
                    if (var4 < 0L) {
                        var4 = 0L;
                    }

                    var2.onResponse(var3.byteStream(), (int) var4);
                } catch (Exception var14) {
                    doublee.this.This(var1x, var14, var2);
                } finally {
                    try {
                        var3.close();
                    } catch (Exception var13) {
                        //LogUtile("MyOkHttpNetworkFetcher", "onResponse: Exception when closing response body" + var13);
                    }

                }

            }
        });
    }

    public void This(doublee.doo var1, int var2) {
        var1.of = SystemClock.elapsedRealtime();
    }

    public Map<String, String> thing(doublee.doo var1, int var2) {
        HashMap var3 = new HashMap(4);
        var3.put("queue_time", Long.toString(var1.thing - var1.This));
        var3.put("fetch_time", Long.toString(var1.of - var1.thing));
        var3.put("total_time", Long.toString(var1.of - var1.This));
        var3.put("image_size", Integer.toString(var2));
        return var3;
    }

    private void This(Call var1, Exception var2, Callback var3) {
        if (var1.isCanceled()) {
            var3.onCancellation();
        } else {
            var3.onFailure(var2);
        }

    }

    public static class doo extends FetchState {
        public long This;
        public long thing;
        public long of;

        public doo(Consumer<EncodedImage> var1, ProducerContext var2) {
            super(var1, var2);
        }
    }
}
