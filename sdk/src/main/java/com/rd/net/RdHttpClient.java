package com.rd.net;

import android.app.Activity;
import android.content.Context;
import android.util.Log;

import com.rd.http.AsyncHttpClient;
import com.rd.http.AsyncHttpResponseHandler;
import com.rd.http.FastJsonHttpResponseHandler;
import com.rd.http.NameValuePair;
import com.rd.http.RdRequstHttp;
import com.rd.http.RdUriRequest;
import com.rd.veuisdk.newww.AppConfig;

import java.io.File;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.Request.Builder;

import org.json.JSONException;
import org.json.JSONObject;

public class RdHttpClient {
    protected static final String TAG = "com.rd.net.RdHttpClient";
    protected static AsyncHttpClient mHttpClient;
    protected static OkHttpClient mSyncHttpClient;
    private static ArrayList<NameValuePair> This = new ArrayList();
    private static String thing;
    private static String of;

    protected RdHttpClient() {
    }

    private static synchronized AsyncHttpClient This() {
        if (null == mHttpClient) {
            mHttpClient = new AsyncHttpClient();
        }

        if (null == This) {
            This = new ArrayList();
        }

        return mHttpClient;
    }

    protected static synchronized OkHttpClient getSyncKXHttpClient() {
        if (null == This) {
            This = new ArrayList();
        }

        TrustManager[] var0 = new TrustManager[]{new X509TrustManager() {
            public void checkClientTrusted(X509Certificate[] var1, String var2) throws CertificateException {
            }

            public void checkServerTrusted(X509Certificate[] var1, String var2) throws CertificateException {
            }

            public X509Certificate[] getAcceptedIssuers() {
                return new X509Certificate[0];
            }
        }};

        try {
            SSLContext var1 = SSLContext.getInstance("SSL");
            var1.init((KeyManager[]) null, var0, new SecureRandom());
            SSLSocketFactory var2 = var1.getSocketFactory();
            if (null == mSyncHttpClient) {
                mSyncHttpClient = (new OkHttpClient()).newBuilder().connectTimeout(20L, TimeUnit.SECONDS).readTimeout(20L, TimeUnit.SECONDS).writeTimeout(20L, TimeUnit.SECONDS).sslSocketFactory(var2).hostnameVerifier(new HostnameVerifier() {
                    public boolean verify(String var1, SSLSession var2) {
                        return true;
                    }
                }).build();
            }
        } catch (KeyManagementException var3) {
            var3.printStackTrace();
        } catch (NoSuchAlgorithmException var4) {
            var4.printStackTrace();
        }

        return mSyncHttpClient;
    }

    private static void This(ArrayList<NameValuePair> var0) {
        This.clear();
        This.addAll(var0);
        This().setHeader(var0);
    }

    public static void init(NameValuePair... var0) {
        ArrayList var1 = new ArrayList();
        if (null != var0 && var0.length > 0) {
            for (int var2 = 0; var2 < var0.length; ++var2) {
                var1.add(var0[var2]);
            }
        }

        This(var1);
    }

    public static void init(String var0, String var1) {
        thing = var0;
        of = var1;
        This(thing());
    }

    private static ArrayList<NameValuePair> thing() {
        if (null != This && This.size() > 0) {
            return This;
        } else {
            String var0 = Long.toString(System.currentTimeMillis());
            String var1 = "1234566";
            String var2 = of + var1 + var0;
            String var3 = SHA1.toSHA1(var2);
            ArrayList var4 = new ArrayList();
            var4.add(new NameValuePair("Appkey", thing));
            var4.add(new NameValuePair("Nonce", var1));
            var4.add(new NameValuePair("Timestamp", var0));
            var4.add(new NameValuePair("Signature", var3));
            return var4;
        }
    }

    private static Builder of() {
        ArrayList var0 = thing();
        Builder var1 = new Builder();
        if (var0 != null) {
            int var2 = var0.size();

            for (int var3 = 0; var3 < var2; ++var3) {
                NameValuePair var4 = (NameValuePair) var0.get(var3);
                var1.addHeader(var4.getKey(), var4.getValue());
            }
        }

        return var1;
    }

    public static String get(String var0, NameValuePair... var1) {
        try {
            OkHttpClient var2 = getSyncKXHttpClient();
            Request var3 = of().url(This(var0, var1)).build();
            Call var4 = var2.newCall(var3);
            Response var5 = var4.execute();
            if (var5.isSuccessful()) {
                ResponseBody var6 = var5.body();
                return null != var6 ? var6.string() : "";
            } else {
                return "返回值异常ResponseCode!=200";
            }
        } catch (Exception var7) {
            var7.printStackTrace();
            return "返回值异常ResponseCode:-200";
        }
    }

    private static String This(String var0, NameValuePair... var1) {
        StringBuffer var2 = new StringBuffer();
        if (var1 != null && var1.length > 0) {
            var2.append(var0 + "?");
            boolean var3 = true;
            NameValuePair[] var4 = var1;
            int var5 = var1.length;

            for (int var6 = 0; var6 < var5; ++var6) {
                NameValuePair var7 = var4[var6];
                if (!var3) {
                    var2.append("&" + var7.getKey() + "=" + var7.getValue());
                } else {
                    var3 = false;
                    var2.append(var7.getKey() + "=" + var7.getValue());
                }
            }
        } else {
            var2.append(var0);
        }

        return var2.toString();
    }

    public static void get(String var0, final AsyncHttpResponseHandler var1, NameValuePair... var2) {
        try {
            OkHttpClient var3 = getSyncKXHttpClient();
            Request var4 = of().url(This(var0, var2)).build();
            Call var5 = var3.newCall(var4);
            if (null != var1) {
                var1.onStart();
            }

            var5.enqueue(new Callback() {
                @Override
                public void onFailure(Call call, IOException e) {

                }

                @Override
                public void onResponse(Call call, Response response) throws IOException {

                }
            });
        } catch (Exception var6) {
            var6.printStackTrace();
        }

    }

    public static String post(String var0, NameValuePair... var1) {
        return post(var0, false, var1);
    }

    public static String post(String var0, boolean var1, NameValuePair... var2) {
        RdUriRequest var3 = new RdUriRequest(var0, var2);
        ArrayList var4 = thing();

        try {
            String returnValue = RdRequstHttp.doMake((Call) null, getSyncKXHttpClient(), var4, var3, (Callback) null);
            AppConfig.setGetZimu_SubTitle_Url(var3.getUrl() + "", returnValue + "");

            return returnValue;
        } catch (Exception var6) {
            var6.printStackTrace();
            var1 = false;
            return "";
        }
    }

    public static String PostJson(String var0, NameValuePair... var1) {
        try {
            String returnValue = RdRequstHttp.doMake((Call) null, getSyncKXHttpClient(), thing(), new RdUriRequest(var0, This(var1)), (Callback) null);
            AppConfig.setGetZimu_SubTitle_Url(var0 + "", returnValue + "");

            return returnValue;
        } catch (Exception var3) {
            var3.printStackTrace();
            return "";
        }
    }

   /* public static String post(String var0, String var1) {
        try {
            return RdRequstHttp.doMake((Call) null, getSyncKXHttpClient(), thing(), new RdUriRequest(var0, var1), (Callback) null);
        } catch (Exception var3) {
            var3.printStackTrace();
            return "";
        }
    }*/

    public static void asyncPost(String var0, FastJsonHttpResponseHandler<?> var1, NameValuePair... var2) {
        asyncPost((Context) null, (String) var0, (AsyncHttpResponseHandler) var1, var2);
    }

    public static void asyncPost(Context var0, String var1, AsyncHttpResponseHandler var2, NameValuePair... var3) {
        This().AsyncPost(var0, var1, var2, thing(), var3);
    }

    public static void asyncPost(String var0, HttpResHandler var1, ArrayList<NameValuePair> var2) {
        This().AsyncPost((Context) null, var0, var1, thing(), var2);
    }

    private static String This(NameValuePair... var0) {
        JSONObject var1 = new JSONObject();

        try {
            if (null != var0 && var0.length > 0) {
                NameValuePair[] var2 = var0;
                int var3 = var0.length;

                for (int var4 = 0; var4 < var3; ++var4) {
                    NameValuePair var5 = var2[var4];
                    var1.put(var5.getKey(), var5.getValue());
                }
            }
        } catch (JSONException var6) {
            var6.printStackTrace();
        }

        return var1.toString();
    }

    public static void asyncPostJson(String var0, AsyncHttpResponseHandler var1, NameValuePair... var2) {
        This().AsyncPostJson((Context) null, var0, thing(), var1, This(var2));
    }

    public static void cancelAsyncPost(Activity var0) {
        This().cancelRequests(var0, true);
    }

    public static void asyncPost(String var0, AsyncHttpResponseHandler var1, NameValuePair... var2) {
        This().AsyncPost((Context) null, var0, var1, thing(), var2);
    }

    public static void asyncPost(String var0, AsyncHttpResponseHandler var1, HashMap<String, String> var2) {
        This().AsyncPost((Context) null, var0, var1, thing(), var2);
    }

    public static void asyncPost(String var0, AsyncHttpResponseHandler var1, ArrayList<NameValuePair> var2, NameValuePair... var3) {
        This().AsyncPost((Context) null, var0, var1, null == var2 ? thing() : var2, var3);
    }

    public static boolean checkUrlByGetMethod(String var0) {
        try {
            Call var1 = getSyncKXHttpClient().newCall((new Builder()).url(var0).build());
            Response var2 = var1.execute();
            if (null != var2 && var2.isSuccessful()) {
                ResponseBody var3 = var2.body();
                long var4 = var3.contentLength();
                var3.close();
                return var4 > 0L;
            }
        } catch (IOException var6) {
            var6.printStackTrace();
        }

        return false;
    }

    public static void ShutDown() {
        This().shutdown();
        if (null != This) {
            This.clear();
        }

    }

    public static String postFile(RdHttpClient.IUploadProgress var0, String var1, List<NameValuePair> var2) {
        Object var3 = null;
        return postFile(var0, var1, var2, (NameValuePair[]) var3);
    }

    private static Builder This(String var0) {
        Builder var1 = (new Builder()).url(var0);
        var1.addHeader("Connection", "Keep-Alive");
        var1.addHeader("Charset", "UTF-8");
        ArrayList var2 = thing();
        if (var2 != null) {
            int var3 = var2.size();

            for (int var4 = 0; var4 < var3; ++var4) {
                NameValuePair var5 = (NameValuePair) var2.get(var4);
                var1.addHeader(var5.getKey(), var5.getValue());
            }
        }

        return var1;
    }

    public static String postFile(RdHttpClient.IUploadProgress var0, String var1, List<NameValuePair> var2, NameValuePair... var3) {
        String var4 = "";

        try {
            Builder var5 = This(var1);
            if (var5 == null) {
                return var4;
            }

            okhttp3.MultipartBody.Builder var6 = new okhttp3.MultipartBody.Builder();
            var6.setType(MultipartBody.FORM);

            int var7;
            for (var7 = 0; var7 < var3.length; ++var7) {
                NameValuePair var8 = var3[var7];
                var6.addFormDataPart(var8.getKey(), var8.getValue());
            }

            var7 = var2.size();

            for (int var15 = 0; var15 < var7; ++var15) {
                NameValuePair var9 = (NameValuePair) var2.get(var15);
                File var10 = new File(var9.getValue());
                var6.addFormDataPart(var9.getKey(), var10.getName(), RequestBody.create((MediaType) null, var10));
            }

            MultipartBody var16 = var6.build();
            Request var17 = (new Builder()).url(var1).post(var16).build();
            Call var14 = (new OkHttpClient()).newBuilder().connectTimeout(50L, TimeUnit.SECONDS).readTimeout(50L, TimeUnit.SECONDS).writeTimeout(20L, TimeUnit.SECONDS).build().newCall(var17);
            Response var11 = var14.execute();
            if (null == var11 || !var11.isSuccessful()) {
                return "上传失败";
            }

            ResponseBody var12 = var11.body();
            if (null != var12) {
                return var12.string();
            }
        } catch (Exception var13) {
            var13.printStackTrace();
        }

        return var4;
    }

    public interface IUploadProgress {
        void onProgress(int var1);
    }
}
