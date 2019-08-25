package com.rd.recorder;

import android.hardware.Camera;
import android.hardware.Camera.Face;
import android.hardware.Camera.FaceDetectionListener;
import android.os.Handler;
import android.os.Message;

class constt implements FaceDetectionListener {
    private Handler This;

    public constt(Handler var1) {
        this.This = var1;
    }

    public void onFaceDetection(Face[] var1, Camera var2) {
        Message var3 = this.This.obtainMessage();
        var3.what = 501;
        var3.obj = var1;
        var3.sendToTarget();
    }
}
