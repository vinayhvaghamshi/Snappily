package com.rd.http;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.OkHttpClient;

public class AsyncHttpClient {
    private ThreadPoolExecutor This;
    private final Map<Context, List<WeakReference<Future<?>>>> thing;
    private OkHttpClient of;
    private final int darkness = 10;
    private final int I = 15;
    private final int acknowledge = 5000;
    private final BlockingQueue<Runnable> mine = new ArrayBlockingQueue(8);
    private final AtomicInteger From = new AtomicInteger();
    private ThreadFactory The = new ThreadFactory() {
        public Thread newThread(Runnable var1) {
            Thread var2 = new Thread(var1, "com.rd.http.AsyncHttpClient thread:" + AsyncHttpClient.this.From.getAndIncrement());
            return var2;
        }
    };
    private ArrayList<NameValuePair> Tempest = new ArrayList();

    public AsyncHttpClient() {
        this.This = new ThreadPoolExecutor(10, 15, 5000L, TimeUnit.SECONDS, this.mine, this.The);
        this.thing = new WeakHashMap();
        this.of = (new OkHttpClient()).newBuilder().connectTimeout(20L, TimeUnit.SECONDS).readTimeout(20L, TimeUnit.SECONDS).writeTimeout(20L, TimeUnit.SECONDS).build();
    }

    public OkHttpClient getRdHttpClient() {
        return this.of;
    }

    public void setHeader(NameValuePair... var1) {
        this.Tempest.clear();
        if (null != var1) {
            NameValuePair[] var2 = var1;
            int var3 = var1.length;

            for(int var4 = 0; var4 < var3; ++var4) {
                NameValuePair var5 = var2[var4];
                this.Tempest.add(var5);
            }
        }

    }

    public void setHeader(ArrayList<NameValuePair> var1) {
        this.Tempest.clear();
        if (null != var1) {
            int var2 = var1.size();

            for(int var3 = 0; var3 < var2; ++var3) {
                NameValuePair var4 = (NameValuePair)var1.get(var3);
                this.Tempest.add(var4);
            }
        }

    }

    public ArrayList<NameValuePair> getHeader() {
        return this.Tempest;
    }

    public void AsyncPost(Context var1, String var2, AsyncHttpResponseHandler var3, ArrayList<NameValuePair> var4, NameValuePair... var5) {
        this.This(var1, var4, new RdUriRequest(var2, var5), var3);
    }

    public void AsyncPost(Context var1, String var2, AsyncHttpResponseHandler var3, ArrayList<NameValuePair> var4, HashMap<String, String> var5) {
        this.This(var1, var4, new RdUriRequest(var2, var5), var3);
    }

    public void AsyncPost(Context var1, String var2, AsyncHttpResponseHandler var3, ArrayList<NameValuePair> var4, ArrayList<NameValuePair> var5) {
        this.This(var1, var4, new RdUriRequest(var2, var5), var3);
    }

    public void sendRequest(Context var1, String var2, ArrayList<NameValuePair> var3, String var4, ArrayList<NameValuePair> var5, AsyncHttpResponseHandler var6) {
        RdUriRequest var7 = new RdUriRequest(var2, var4);
        var7.setFormData(var3);
        this.This(var1, var5, var7, var6);
    }

    public void AsyncPostJson(Context var1, String var2, ArrayList<NameValuePair> var3, AsyncHttpResponseHandler var4, String var5) {
        this.This(var1, var3, new RdUriRequest(var2, var5), var4);
    }

    private void This(Context var1, ArrayList<NameValuePair> var2, RdUriRequest var3, AsyncHttpResponseHandler var4) {
        Future var5 = this.This.submit(new doo(this.of, var2, var3, var4));
        if (var1 != null) {
            List var6 = (List) this.thing.get(var1);
            if (var6 == null) {
                var6 = new LinkedList();
                this.thing.put(var1, var6);
            }

            ((List)var6).add(new WeakReference(var5));
        }

    }

    public void cancelRequests(Context var1, boolean var2) {
        try {
            if (null != var1) {
                List var3 = (List)this.thing.get(var1);
                if (var3 != null) {
                    Iterator var4 = var3.iterator();

                    while(var4.hasNext()) {
                        WeakReference var5 = (WeakReference)var4.next();
                        Future var6 = (Future)var5.get();
                        if (var6 != null) {
                            if (var6 instanceof doo) {
                                doo var7 = (doo)var6;
                                if (null != var7) {
                                    var7.This();
                                    this.This.remove(var7);
                                }
                            }

                            var6.cancel(var2);
                        }
                    }
                }

                this.thing.remove(var1);
            }
        } catch (Exception var8) {
            var8.printStackTrace();
        }

    }

    public void shutdown() {
        Set var1 = this.thing.entrySet();

        try {
            Iterator var2 = var1.iterator();

            while(var2.hasNext()) {
                Entry var3 = (Entry)var2.next();
                List var4 = (List)var3.getValue();
                Iterator var5 = var4.iterator();

                while(var5.hasNext()) {
                    WeakReference var6 = (WeakReference)var5.next();
                    Future var7 = (Future)var6.get();
                    if (var7 != null) {
                        if (var7 instanceof doo) {
                            doo var8 = (doo)var7;
                            if (null != var8) {
                                var8.This();
                                this.This.remove(var8);
                            }
                        }

                        var7.cancel(true);
                    }
                }
            }
        } catch (Exception var9) {
            var9.printStackTrace();
        }

        this.thing.clear();
    }
}
