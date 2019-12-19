package com.reload.snappily.configs;

import android.content.Context;
import android.os.Environment;
import android.util.Log;

import com.rd.lib.utils.CpuInfoReader;
import com.rd.veuisdk.MyCrashHandler;
import com.rd.veuisdk.SdkEntry;
import com.reload.snappily.core_of_snappily.FaceHandler;
import com.reload.snappily.core_of_snappily.SdkHandler;

import java.io.File;

public class AppRegister {
    private static final String APP_KEY = "6ecb39f1c12f1a35";

    public static void initializeSdk(Context context) {
        if (!isARMV8()) {
            // 这里确定是否启用日志，在调试阶段可开启该选项，方便定位问题。
            SdkEntry.enableDebugLog(true);
            // 自定义根目录，如果为空则默认为/sdcard/Android/data/com.rd.ve.demo/files/rdve
            String mStrCustomPath = getExternalFilesDirEx(context, "rdve").getAbsolutePath();

            // sdk初始
            SdkEntry.initialize(context, mStrCustomPath, APP_KEY, new SdkHandler().getCallBack());

//        SdkEntry.initialize(App.this, mStrCustomPath, APP_KEY, APP_SECRET,  new SdkHandler().getCallBack());

            // 自定义Crash handler,实际项目可不加入
            //MyCrashHandler.getInstance().init(context);
            FaceHandler.initialize(context);
//        ApiConfig.getInstance("http://192.168.15.231:8080/");
        } else {
            Log.d("Hidden", "Not supported CPU architecture! - 64bit");
        }
    }

    private static File getExternalFilesDirEx(Context context, String type) {
        if (Environment.MEDIA_MOUNTED.equals(Environment.getExternalStorageState())) {
            File ef = context.getExternalFilesDir(type);
            if (ef != null && ef.isDirectory()) {
                return ef;
            }
        }
        return new File(Environment.getExternalStorageDirectory(), type);
    }

    public static boolean isARMV8() {
//        Log.d("Hidden", "isARMV8 - " + CpuInfoReader.isARMV8() + " and " + " isARMV7 - " + CpuInfoReader.isARMV7() + " and " + " isARMCPU - " + CpuInfoReader.isARMCPU() + " and " + " isX86CPU - " + CpuInfoReader.isX86CPU());
        CpuInfoReader.readCpuAllInfo();
//        return CpuInfoReader.isARMV8();
        return true;
//        return false;
    }
}
