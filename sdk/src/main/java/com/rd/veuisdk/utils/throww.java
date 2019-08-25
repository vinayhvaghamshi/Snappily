package com.rd.veuisdk.utils;

import com.rd.http.NameValuePair;
import com.rd.net.RdHttpClient;

public class throww {
    public static String This(String var0) {
        return RdHttpClient.post("http://kx.56show.com/kuaixiu/index.php/openapi/music/musicdowncount", new NameValuePair[]{new NameValuePair("product", String.valueOf(1)), new NameValuePair("idstr", var0)});
    }
}
