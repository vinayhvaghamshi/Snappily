package com.rd.gallery;

import android.graphics.Bitmap;
import android.net.Uri;
import java.io.InputStream;

public interface IImage {
    int THUMBNAIL_TARGET_SIZE = 320;
    int MINI_THUMB_TARGET_SIZE = 96;
    int THUMBNAIL_MAX_NUM_PIXELS = 196608;
    int MINI_THUMB_MAX_NUM_PIXELS = 16384;
    int UNCONSTRAINED = -1;
    boolean ROTATE_AS_NEEDED = true;
    boolean NO_ROTATE = false;
    boolean USE_NATIVE = true;
    boolean NO_NATIVE = false;

    IImageList getContainer();

    Bitmap fullSizeBitmap(int var1, int var2);

    Bitmap fullSizeBitmap(int var1, int var2, boolean var3, boolean var4);

    int getDegreesRotated();

    InputStream fullSizeImageData();

    Uri fullSizeImageUri();

    String getDataPath();

    long getId();

    String getTitle();

    long getDateTaken();

    String getMimeType();

    int getWidth();

    int getHeight();

    boolean isReadonly();

    boolean isDrm();

    Bitmap thumbBitmap(boolean var1);

    Bitmap miniThumbBitmap();

    boolean rotateImageBy(int var1);

    double getLatitudeLocation();

    double getLongitudeLocation();

    boolean isValid();
}
