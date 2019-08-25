package com.snappily.call_backs;

import com.snappily.CameraCallBack;

public class DownloadCallBacks {
    public static DownloadCallBacks.OnDownloadedListener onDownloadedListener;
//    private OnBottomReachedListener onBottomReachedListener;


    public interface OnDownloadedListener {
        void onDownloaded(int position);
    }

    public static void setOnDownloadedListener(DownloadCallBacks.OnDownloadedListener onDownloadedListener) {
        DownloadCallBacks.onDownloadedListener = onDownloadedListener;
    }
}
