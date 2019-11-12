package com.reload.snappily.call_backs;

public class GalleryFragmentScrollCallBacks {
    public static GalleryFragmentScrollCallBacks.OnScrollListener onScrollListener;

    public interface OnScrollListener {
        void onScroll(int position, boolean expanded, boolean animate, boolean smoothScroll, String message);
    }

    public static void setOnScrollListener(GalleryFragmentScrollCallBacks.OnScrollListener onScrollListener) {
        GalleryFragmentScrollCallBacks.onScrollListener = onScrollListener;
    }
}
