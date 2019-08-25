package com.rd.net;

import android.text.TextUtils;
import android.util.Log;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

public class RdUrlClient {
    public RdUrlClient() {
    }

    public static String post(String var0, String var1) {
        boolean var2 = true;
        HttpsURLConnection var3 = null;
        String var4 = null;

        try {
            TrustManager[] var5 = new TrustManager[]{new X509TrustManager() {
                public void checkClientTrusted(X509Certificate[] var1, String var2) throws CertificateException {
                }

                public void checkServerTrusted(X509Certificate[] var1, String var2) throws CertificateException {
                }

                public X509Certificate[] getAcceptedIssuers() {
                    return new X509Certificate[0];
                }
            }};
            SSLContext var6 = SSLContext.getInstance("SSL");
            var6.init((KeyManager[])null, var5, new SecureRandom());
            SSLSocketFactory var7 = var6.getSocketFactory();
            if (!TextUtils.isEmpty(var1)) {
                var3 = (HttpsURLConnection)(new URL(var0 + "?" + var1)).openConnection();
            } else {
                var3 = (HttpsURLConnection)(new URL(var0)).openConnection();
            }

            if (null != var3) {
                var3.setSSLSocketFactory(var7);
                var3.setDoInput(true);
                var3.setUseCaches(false);
                var3.setRequestProperty("Content-type", "application/x-java-serialized-object");
                var3.setRequestMethod(var2 ? "POST" : "GET");
                var3.setRequestProperty("connection", "Keep-Alive");
                var3.setRequestProperty("Charsert", "UTF-8");
                var3.setChunkedStreamingMode(0);
                var3.setConnectTimeout(10000);
                var3.setReadTimeout(10000);
                var3.connect();
                int var8 = var3.getResponseCode();
                if (var8 >= 200 && var8 < 400) {
                    InputStream var9 = var3.getInputStream();
                    if (null != var9) {
                        StringBuffer var10 = new StringBuffer();
                        char[] var11 = new char[4096];
                        InputStreamReader var12 = new InputStreamReader(var9);
                        boolean var13 = false;

                        int var19;
                        while((var19 = var12.read(var11)) != -1) {
                            var10.append(var11, 0, var19);
                        }

                        var12.close();
                        var9.close();
                        var4 = var10.toString();
                    }
                } else {
                    Log.e("RdUrlClient", "responseCode:" + var8);
                }
            }
        } catch (Exception var17) {
            var17.printStackTrace();
        } finally {
            if (null != var3) {
                var3.disconnect();
                var3 = null;
            }

        }

        return var4;
    }
}
