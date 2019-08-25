package com.rd.veuisdk.utils;

import android.content.Context;

import com.facebook.imagepipeline.core.ImagePipelineConfig;
import com.facebook.imagepipeline.core.ImagePipelineConfig.Builder;

import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.concurrent.TimeUnit;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

import okhttp3.OkHttpClient;

public class whilee {
    public static Builder This(Context var0, OkHttpClient var1) {
        return ImagePipelineConfig.newBuilder(var0).setNetworkFetcher(new doublee(var1));
    }

    public static OkHttpClient This() {
        TrustManager[] var0 = new TrustManager[]{new X509TrustManager() {
            public void checkClientTrusted(X509Certificate[] var1, String var2) throws CertificateException {
            }

            public void checkServerTrusted(X509Certificate[] var1, String var2) throws CertificateException {
            }

            public X509Certificate[] getAcceptedIssuers() {
                return new X509Certificate[0];
            }
        }};
        OkHttpClient var1 = null;

        try {
            SSLContext var2 = SSLContext.getInstance("SSL");
            var2.init((KeyManager[]) null, var0, new SecureRandom());
            SSLSocketFactory var3 = var2.getSocketFactory();
            var1 = (new OkHttpClient()).newBuilder().connectTimeout(20L, TimeUnit.SECONDS).readTimeout(20L, TimeUnit.SECONDS).writeTimeout(20L, TimeUnit.SECONDS).sslSocketFactory(var3).hostnameVerifier(new HostnameVerifier() {
                public boolean verify(String var1, SSLSession var2) {
                    return true;
                }
            }).build();
        } catch (KeyManagementException var4) {
            var4.printStackTrace();
        } catch (NoSuchAlgorithmException var5) {
            var5.printStackTrace();
        }

        return var1;
    }
}
