package com.rd.recorder.api;

import android.content.Context;
import android.view.SurfaceView;
import com.rd.recorder.ICameraZoomHandler;
import java.util.List;

public interface ICameraPreviewer {
    void initialize(Context var1, ICameraPreviewer.PreviewerConfig var2, ICameraPreviewer.ICameraPreviewerCallback var3, SurfaceView var4);

    void startPreview();

    void stopPreview();

    void onDestroy();

    boolean switchCamera();

    void cameraAutoFocus();

    ICameraPreviewer enableBeautify(boolean var1);

    boolean isBeautifyEnabled();

    ICameraPreviewer setBeautifyLevel(int var1);

    ICameraPreviewer setCameraZoomHandler(ICameraZoomHandler var1);

    boolean isFacingFront();

    boolean getFlashMode();

    boolean setFlashMode(boolean var1);

    List<String> getSupportedColorEffects();

    ICameraPreviewer setColorEffect(String var1);

    ICameraPreviewer setColorEffect(String var1, String var2, double var3);

    int getMinExposureCompensation();

    int getMaxExposureCompensation();

    boolean setExposureCompensation(int var1);

    int getExposureCompensation();

    ICameraPreviewer setPreviewCallBack(IRecorderPreivewCallBack var1);

    ICameraPreviewer setTextureCallBack(IRecorderTextureCallBack var1);

    public interface ICameraPreviewerCallback {
        void onPrepared(ICameraPreviewer var1, int var2, String var3);

        void onCamera(ICameraPreviewer var1, int var2, String var3);

        void onPreviewFrame(ICameraPreviewer var1, int var2, byte[] var3, int var4, int var5);
    }

    public static class PreviewerConfig {
        public int outputWidth;
        public int outputHeight;
        public boolean isEnableFront;
        public boolean enableAutoFocus;

        public PreviewerConfig(int var1, int var2) {
            this.outputWidth = var1;
            this.outputHeight = var2;
        }

        public ICameraPreviewer.PreviewerConfig setEnableFront(boolean var1) {
            this.isEnableFront = var1;
            return this;
        }

        public ICameraPreviewer.PreviewerConfig setEnableAutoFocus(boolean var1) {
            this.enableAutoFocus = var1;
            return this;
        }
    }
}
