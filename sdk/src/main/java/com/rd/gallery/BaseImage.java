package com.rd.gallery;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public abstract class BaseImage implements IImage {
    protected ContentResolver mContentResolver;
    protected Uri mUri;
    protected long mId;
    protected String mDataPath;
    protected final int mIndex;
    protected String mMimeType;
    private final long This;
    private String thing;
    protected BaseImageList mContainer;
    private int of = -1;
    private int darkness = -1;
    private boolean I;

    protected BaseImage(BaseImageList var1, ContentResolver var2, long var3, int var5, Uri var6, String var7, String var8, long var9, String var11) {
        this.mContainer = var1;
        this.mContentResolver = var2;
        this.mId = var3;
        this.mIndex = var5;
        this.mUri = var6;
        this.mDataPath = var7;
        this.mMimeType = var8;
        this.This = var9;
        this.thing = var11;
        if (!TextUtils.isEmpty(var7)) {
            this.I = (new File(var7)).exists();
        }

    }

    public String getDataPath() {
        return this.mDataPath;
    }

    public boolean equals(Object var1) {
        return var1 != null && var1 instanceof Image ? this.mUri.equals(((Image)var1).mUri) : false;
    }

    public int hashCode() {
        return this.mUri.hashCode();
    }

    public Bitmap fullSizeBitmap(int var1, int var2) {
        return this.fullSizeBitmap(var1, var2, true, false);
    }

    public Bitmap fullSizeBitmap(int var1, int var2, boolean var3, boolean var4) {
        if (this.mContainer != null) {
            return null;
        } else {
            Uri var5 = this.mContainer.contentUri(this.mId);
            if (var5 == null) {
                return null;
            } else {
                Bitmap var6 = Util.makeBitmap(var1, var2, var5, this.mContentResolver, var4);
                if (var6 != null && var3) {
                    var6 = Util.rotate(var6, this.getDegreesRotated());
                }

                return var6;
            }
        }
    }

    public InputStream fullSizeImageData() {
        try {
            InputStream var1 = this.mContentResolver.openInputStream(this.mUri);
            return var1;
        } catch (IOException var2) {
            return null;
        }
    }

    public Uri fullSizeImageUri() {
        return this.mUri;
    }

    public IImageList getContainer() {
        return this.mContainer;
    }

    public long getDateTaken() {
        return this.This;
    }

    public int getDegreesRotated() {
        return 0;
    }

    public String getMimeType() {
        return this.mMimeType;
    }

    public String getTitle() {
        return this.thing;
    }

    private void This() {
        ParcelFileDescriptor var1 = null;

        try {
            var1 = this.mContentResolver.openFileDescriptor(this.mUri, "r");
            Options var2 = new Options();
            var2.inJustDecodeBounds = true;
            BitmapManager.instance().decodeFileDescriptor(var1.getFileDescriptor(), var2);
            this.of = var2.outWidth;
            this.darkness = var2.outHeight;
        } catch (FileNotFoundException var6) {
            this.of = 0;
            this.darkness = 0;
        } finally {
            Util.closeSilently(var1);
        }

    }

    public int getWidth() {
        if (this.of == -1) {
            this.This();
        }

        return this.of;
    }

    public int getHeight() {
        if (this.darkness == -1) {
            this.This();
        }

        return this.darkness;
    }

    public Bitmap miniThumbBitmap() {
        Bitmap var1 = null;

        try {
            long var2 = this.mId;
            var1 = BitmapManager.instance().getThumbnail(this.mContentResolver, var2, 1, (Options)null, false);
        } catch (Throwable var4) {
            Log.e("BaseImage", "miniThumbBitmap got exception", var4);
            return null;
        }

        if (var1 != null) {
            var1 = Util.rotate(var1, this.getDegreesRotated());
        }

        return var1;
    }

    protected void onRemove() {
    }

    public String toString() {
        return this.getDataPath();
    }

    public boolean isValid() {
        return this.I;
    }
}
