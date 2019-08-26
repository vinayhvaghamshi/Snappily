package com.reload.snappily.configs;

import android.app.Application;
import android.content.Context;
import androidx.annotation.Nullable;
import androidx.multidex.MultiDex;
import androidx.emoji.text.EmojiCompat;
import androidx.emoji.text.FontRequestEmojiCompatConfig;
import androidx.emoji.bundled.BundledEmojiCompatConfig;
import androidx.core.provider.FontRequest;

import android.os.Environment;
import android.util.Log;

import com.facebook.ads.AudienceNetworkAds;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.rd.veuisdk.MyCrashHandler;
import com.rd.veuisdk.SdkEntry;
import com.rd.veuisdk.manager.ChangeLanguageHelper;
import com.reload.snappily.R;
import com.reload.snappily.core_of_snappily.FaceHandler;
import com.reload.snappily.core_of_snappily.SdkHandler;

import java.io.File;

public class App extends Application {
    /**
     * 已获取的AppKey
     */
    public static final String APP_KEY = "6ecb39f1c12f1a35";
    /**
     * 已获取的AppSecret
     */
    public static final String APP_SECRET = "22a44768806a23466dd52ecf954ed6b2zmk13GigSUSRG3IAjF/l+iFN/zGEpOWX7xesBVlJi5B43hDG3I5HRQIwz9qrg9Y4rK8ONDXvQ3AMBzacINmi0+Am9vle32m5hQC8gQmifGI=";

    private String mStrCustomPath;

    private static final String TAG = App.class.getSimpleName();

    /**
     * Change this to {@code false} when you want to use the downloadable Emoji font.
     */
    private static final boolean USE_BUNDLED_EMOJI = true;

    @Override
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        MultiDex.install(this);
    }

    @Override
    public void onCreate() {
        super.onCreate();
//        startService(new Intent(this, MchatAppService.class));

        final EmojiCompat.Config config;
        if (USE_BUNDLED_EMOJI) {
            // Use the bundled font for EmojiCompat
            config = new BundledEmojiCompatConfig(getApplicationContext());
        } else {
            // Use a downloadable font for EmojiCompat
            final FontRequest fontRequest = new FontRequest(
                    "com.google.android.gms.fonts",
                    "com.google.android.gms",
                    "Noto Color Emoji Compat",
                    R.array.com_google_android_gms_fonts_certs);
            config = new FontRequestEmojiCompatConfig(getApplicationContext(), fontRequest)
                    .setReplaceAll(true)
                    .registerInitCallback(new EmojiCompat.InitCallback() {
                        @Override
                        public void onInitialized() {
                            Log.i(TAG, "EmojiCompat initialized");
                        }

                        @Override
                        public void onFailed(@Nullable Throwable throwable) {
                            Log.e(TAG, "EmojiCompat initialization failed", throwable);
                        }
                    });
        }
        config.setReplaceAll(true);
        EmojiCompat.init(config);
//        MultiDex.install(this);

        initializeSdk();
        ChangeLanguageHelper.init(this);
        AudienceNetworkAds.initialize(this);
//        FacebookSdk.sdkInitialize(this);
        Fresco.initialize(this);
    }

    public void initializeSdk() {
        // 这里确定是否启用日志，在调试阶段可开启该选项，方便定位问题。
        SdkEntry.enableDebugLog(true);
        // 自定义根目录，如果为空则默认为/sdcard/Android/data/com.rd.ve.demo/files/rdve
        mStrCustomPath = getExternalFilesDirEx(this, "rdve").getAbsolutePath();

        // sdk初始
        SdkEntry.initialize(App.this, mStrCustomPath, APP_KEY, new SdkHandler().getCallBack());

//        SdkEntry.initialize(App.this, mStrCustomPath, APP_KEY, APP_SECRET,  new SdkHandler().getCallBack());

        // 自定义Crash handler,实际项目可不加入
        MyCrashHandler.getInstance().init(this);
        FaceHandler.initialize(this);
//        ApiConfig.getInstance("http://192.168.15.231:8080/");
    }

    private File getExternalFilesDirEx(Context context, String type) {
        if (Environment.MEDIA_MOUNTED.equals(Environment.getExternalStorageState())) {
            File ef = context.getExternalFilesDir(type);
            if (ef != null && ef.isDirectory()) {
                return ef;
            }
        }
        return new File(Environment.getExternalStorageDirectory(), type);
    }
}
