package com.rd.lib.utils;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

public class HttpUtils {
    public HttpUtils() {
    }

    public static HttpURLConnection getHttpUrlConnection(String var0) throws IOException {
        URL var2 = new URL(var0);
        Object var1;
        if (var0.toLowerCase().startsWith("https".toLowerCase())) {
            HttpsURLConnection var3 = (HttpsURLConnection)var2.openConnection();
            SSLSocketFactory var4 = This();
            if (null != var4) {
                var3.setSSLSocketFactory(var4);
            }

            var1 = var3;
        } else {
            var1 = (HttpURLConnection)var2.openConnection();
        }

        return (HttpURLConnection)var1;
    }

    private static SSLSocketFactory This() {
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
            var1.init((KeyManager[])null, var0, new SecureRandom());
            SSLSocketFactory var2 = var1.getSocketFactory();
            return var2;
        } catch (NoSuchAlgorithmException var3) {
            var3.printStackTrace();
        } catch (KeyManagementException var4) {
            var4.printStackTrace();
        }

        return null;
    }
}
