package com.snappily.call_backs;

import com.snappily.models.AppDownload;

public class StoreVideoToLocalCallBacks {
    public static StoreVideoToLocalCallBacks.OnStoreVideoToLocalCallBacksListener onStoreVideoToLocalCallBacksListener;
//    private OnBottomReachedListener onBottomReachedListener;


    public interface OnStoreVideoToLocalCallBacksListener {
        void onStoreVideoToLocalCallBacks(AppDownload download);
    }

    public static void setOnStoreVideoToLocalCallBacksListener(StoreVideoToLocalCallBacks.OnStoreVideoToLocalCallBacksListener onStoreVideoToLocalCallBacksListener) {
        StoreVideoToLocalCallBacks.onStoreVideoToLocalCallBacksListener = onStoreVideoToLocalCallBacksListener;
    }
}
