package com.snappily.call_backs;

public class ResetCameraCallBacks {
    public static ResetCameraCallBacks.OnResetCameraListener onResetCameraListener;
//    private OnBottomReachedListener onBottomReachedListener;


    public interface OnResetCameraListener {
        void onResetCamera(int position);
    }

    public static void setOnResetCameraListener(ResetCameraCallBacks.OnResetCameraListener onResetCameraListener) {
        ResetCameraCallBacks.onResetCameraListener = onResetCameraListener;
    }
}
