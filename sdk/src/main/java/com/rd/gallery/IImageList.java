package com.rd.gallery;

import android.net.Uri;
import java.util.HashMap;

public interface IImageList {
    HashMap<String, String> getBucketIds();

    HashMap<String, String> getDCIMBucketIds();

    int getCount();

    boolean isEmpty();

    IImage getImageAt(int var1);

    IImage getImageForUri(Uri var1);

    boolean removeImage(IImage var1);

    boolean removeImageAt(int var1);

    int getImageIndex(IImage var1);

    void close();
}
