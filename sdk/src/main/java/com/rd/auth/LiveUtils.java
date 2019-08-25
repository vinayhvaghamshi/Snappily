package com.rd.auth;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Build;
import android.os.Build.VERSION;
import android.text.TextUtils;
import com.rd.http.AsyncHttpResponseHandler;
import com.rd.http.NameValuePair;
import com.rd.net.RdHttpClient;
import com.rd.net.RdHttpClient.IUploadProgress;
import java.util.ArrayList;
import java.util.HashMap;

public class LiveUtils {
    private static String This = "未知";

    public LiveUtils() {
    }

    public static void initApp(Context var0, String var1, String var2) {
        RdHttpClient.init(var1, var2);
        initDeviceinfo(var0);
    }

    public static void getUserinfo(AsyncHttpResponseHandler var0, String var1) {
        HashMap var2 = new HashMap();
        var2.put("uid", var1);
        RdHttpClient.asyncPost("http://dianbook.17rd.com/api/live/getuserinfo", var0, var2);
    }

    public static void getuploadpath(AsyncHttpResponseHandler var0, String var1) {
        RdHttpClient.asyncPostJson("http://dianbook.17rd.com/api/live/getuploadpath", var0, new NameValuePair[]{new NameValuePair("liveid", var1)});
    }

    public static String getuploadpath(String var0) {
        return RdHttpClient.PostJson("http://dianbook.17rd.com/api/live/getuploadpath", new NameValuePair[]{new NameValuePair("liveid", var0)});
    }

    public static String postFile(String var0, String var1, String var2) {
        ArrayList var3 = new ArrayList();
        var3.add(new NameValuePair("upfile", var1));
        return RdHttpClient.postFile((IUploadProgress)null, var0, var3, new NameValuePair[]{new NameValuePair("liveid", var2)});
    }

    public static void getinfo(AsyncHttpResponseHandler var0, String var1) {
        HashMap var2 = new HashMap();
        var2.put("liveid", var1);
        RdHttpClient.asyncPost("http://dianbook.17rd.com/api/live/getinfo", var0, var2);
    }

    private static void This(String var0, int var1) {
        RdHttpClient.asyncPostJson("http://dianbook.17rd.com/api/live/setliveid", (AsyncHttpResponseHandler)null, new NameValuePair[]{new NameValuePair("liveid", var0), new NameValuePair("status", Integer.toString(var1))});
    }

    public static void setReconnection(String var0) {
        if (!TextUtils.isEmpty(var0)) {
            This(var0, 2);
        }

    }

    public static void setLiveEnd(String var0) {
        if (!TextUtils.isEmpty(var0)) {
            This(var0, 4);
        }

    }

    public static void setLivePausing(String var0) {
        if (!TextUtils.isEmpty(var0)) {
            This(var0, 3);
        }

    }

    public static String getDeviceInfo() {
        return This;
    }

    public static void initDeviceinfo(Context var0) {
        Build var1 = new Build();
        StringBuilder var2 = new StringBuilder(100);
        var2.append("Model=" + Build.MODEL);
        if (null != var0) {
            PackageManager var3 = var0.getPackageManager();

            try {
                PackageInfo var4 = var3.getPackageInfo(var0.getPackageName(), 0);
                var2.append("&VN=" + var4.versionName);
                var2.append("&VC=" + var4.versionCode);
                var2.append("&OS=" + VERSION.RELEASE);
                var2.append("&PRODUCT=" + Build.PRODUCT);
            } catch (NameNotFoundException var6) {
                var6.printStackTrace();
            }
        }

        This = var2.toString();
    }

//    public static void getliveuser(AsyncHttpResponseHandler var0) {
//        RdHttpClient.asyncPost("http://dianbook.17rd.com/api/live/getliveuser", var0, new NameValuePair[0]);
//    }
}
