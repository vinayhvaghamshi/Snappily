package com.snappily;

public class CameraCallBack {

    public static OnBottomReachedListener onBottomReachedListener;
//    private OnBottomReachedListener onBottomReachedListener;


    public interface OnBottomReachedListener {
        void onBottomReached(int position);
    }

    public static void setOnBottomReachedListener(OnBottomReachedListener onBottomReachedListener) {
        CameraCallBack.onBottomReachedListener = onBottomReachedListener;
    }
}
