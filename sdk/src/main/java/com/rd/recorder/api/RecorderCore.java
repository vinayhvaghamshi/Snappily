package com.rd.recorder.api;

import android.content.Context;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Log;
import android.widget.RelativeLayout;

import com.rd.recorder.ICameraZoomHandler;
import com.rd.recorder.OSDBuilder;
import com.rd.recorder.iff;

import java.util.ArrayList;
import java.util.List;

public final class RecorderCore {
    public static final int RECORDER_SOURCE_TYPE_CAMERA = 0;
    public static final int RECORDER_SOURCE_TYPE_CUSTOM = 2;
    public static final int BASE_FILTER_ID_NORMAL = 0;
    public static final int BASE_FILTER_ID_GRAY = 1;
    public static final int BASE_FILTER_ID_SEPIA = 2;
    public static final int BASE_FILTER_ID_COLD = 3;
    public static final int BASE_FILTER_ID_WARM = 4;
    public static final int CUSTOM_ACV_FILTER_ID_START = 111;
    public static final int BASE_FILTER_ID_BEAUTIFY = 65538;

    public RecorderCore() {
    }

    public static boolean initialize(Context var0, String var3, String var4) {
        return iff.would().This(var0, var4, var3, true);
    }

    public static boolean initialize(Context var0, String APP_KEY, String APP_SECRET, String var3, String var4) {
        return iff.would().This(var0, APP_KEY, APP_SECRET, var4, var3);
    }

    public static void setDebugable(boolean var0) {
        iff.would().This(var0);
    }

    public static void setEncoderConfig(RecorderConfig var0) {
        iff.would().This(var0);
    }

    public static void onPrepare(RelativeLayout var0, IRecorderCallBack var1) {
        iff.would().This(var0, var1);
    }

    public static void recycleCameraView() {
        iff.would().thing();
    }

    public static boolean switchCamera() {
        return iff.would().darkness();
    }

    public static void cameraAutoFocus() {
        iff.would().Hamlet();
    }

    public static void enableBeautify(boolean var0) {
        iff.would().thing(var0);
    }

    public static boolean isBeautifyEnabled() {
        return iff.would().acknowledge();
    }

    public static boolean isSupportBeautify() {
        return iff.would().mine();
    }

    public static void setCameraZoomHandler(ICameraZoomHandler var0) {
        iff.would().This(var0);
    }

    public static boolean isFaceFront() {
        return iff.would().From();
    }

    public static boolean getFlashMode() {
        return iff.would().The();
    }

    public static boolean setFlashMode(boolean var0) {
        return iff.would().of(var0);
    }

    public static List<String> getSupportedColorEffects() {
        return iff.would().Tempest();
    }

    public static void setColorEffect(String var0) {
        iff.would().This(var0);
    }

    public static void setLookFilter(String var0) {
        iff.would().thing(var0);
    }

    public static void setColorEffect(String var0, String var1, double var2) {
        int var4 = 0;
        int var5 = 0;

        try {
            var4 = Integer.parseInt(var0);
        } catch (Exception var8) {
        }

        try {
            var5 = Integer.parseInt(var1);
        } catch (Exception var7) {
        }

        iff.would().This(var4, var5, var2);
    }

    public static String registerColorEffect(Context var0, String var1) {
        return iff.would().This(var0, var1);
    }

    public static void setLookupFilter(String var0, String var1, double var2) {
        iff.would().This(var0, var1, var2);
    }

    public static boolean unregisterColorEffect(String var0) {
        return iff.would().From(var0);
    }

    public static boolean unregisterAllColorEffect() {
        return iff.would().and();
    }

    public static void setMute(boolean var0) {
        iff.would().darkness(var0);
    }

    public static boolean isMute() {
        return iff.would().yet();
    }

    public static boolean isRecording() {
        return iff.would().method();
    }

    public static boolean isPreparing() {
        return iff.would().in();
    }

    public static boolean isPausing() {
        return iff.would().What();
    }

    public static boolean startRecord(String var0) {
        return startRecord(var0, "", 1.0D);
    }

    public static boolean startRecord(String var0, String var1, double var2) {
        boolean var4 = TextUtils.isEmpty(var1);
        if (var2 != 1.0D && var4) {
            Log.e("RecorderCore", "Audio path is empty.");
            return false;
        } else if (!var4 && !var1.endsWith("mp4") && !var1.endsWith("m4a")) {
            Log.e("RecorderCore", "Audio format not support.");
            return false;
        } else {
            iff.would().This(var0, (String) null, (String) null, var1, var2);
            return true;
        }
    }

    public static void stopRecord() {
        iff.would().name();
    }

    public static int onPauseRecord() {
        return iff.would().thiss();
    }

    public static int onContinueRecord() {
        return iff.would().be();
    }

    public static void unRegisterReceiver() {
        iff.would().II();
    }

    /**
     * @deprecated
     */
    @Deprecated
    public static void onExit(Context var0) {
        iff.would().ii();
    }

    public static void onDestory() {
        iff.would().ii();
    }

    public static void UnnableOrientation() {
        iff.would().mine(false);
    }

    public static void setOrientation(int var0) {
        iff.would().This(var0);
    }

    public static void setPreviewCallBack(IRecorderPreivewCallBack var0) {
        iff.would().This(var0);
    }

    public static void setTextureCallBack(IRecorderTextureCallBack var0) {
        iff.would().This(var0);
    }

    public static void enableFaceU(boolean var0) {
        iff.would().acknowledge(var0);
    }

    public static boolean isSupportFaceU() {
        return iff.would().That();
    }

    public static void screenshot(boolean var0, String var1, int var2, int var3, int var4) {
        iff.would().This(var0, var1, var2, var3, var4);
    }

    public static void registerOSDBuilder(Class<?> var0) {
        iff.would().This(var0);
    }

    public static void registerOSD(OSDBuilder var0) {
        iff.would().This(var0);
    }

    public static boolean isOsded() {
        return iff.would().V();
    }

    public static boolean isRegistedOsd() {
        return iff.would().i();
    }

    public static int apiRDVideoEncypt(String var0) {
        return iff.would().acknowledge(var0);
    }

    public static int apiIsRDEncyptVideo(String var0) {
        return iff.would().mine(var0);
    }

    public static void enableMixAudio(boolean var0) {
        iff.would().I(var0);
    }

    public static boolean isEnableMixAudio() {
        return iff.would().we();
    }

    public static void setMixFactor(int var0) {
        iff.would().thing(var0);
    }

    public static int getMixFactor() {
        return iff.would().call();
    }

    public static void setCameraTarget(RectF var0) {
        iff.would().This(var0);
    }

    public static void setCameraTargetOff(float var0) {
        iff.would().This(var0);
    }

    public static int getMinExposureCompensation() {
        return iff.would().any();
    }

    public static int getMaxExposureCompensation() {
        return iff.would().other();
    }

    public static boolean setExposureCompensation(int var0) {
        return iff.would().of(var0);
    }

    public static int getExposureCompensation() {
        return iff.would().word();
    }

    public static boolean setShowList(ArrayList<RectF> var0) {
        return iff.would().This(var0);
    }

    public static boolean enableMixEncode(boolean var0) {
        return iff.would().From(var0);
    }

    public static IRecorderSourceCustom setCustomSourceAndPrepare(Context var0) {
        return iff.would().thing(var0);
    }

    public static ICameraPreviewer createCameraPreviewer() {
        return iff.would().smell();
    }

    public static void setAudioFilter(AudioFilter var0) {
        if (null != var0) {
            iff.would().This(var0);
        }

    }

    public static boolean setAudioNsLevel(int var0) {
        return var0 >= 0 && var0 <= getAudioNsMaxLevel() && iff.would().darkness(var0);
    }

    public static int getAudioNsMaxLevel() {
        return 3;
    }

    public static void setMaskPath(String var0) {
        iff.would().The(var0);
    }
}
