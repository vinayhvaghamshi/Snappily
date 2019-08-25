package com.rd.gallery;

import android.content.ContentResolver;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;

import java.util.HashMap;

public class DrmImageList extends ImageList implements IImageList {
    private static final String[] thing = new String[]{"_id", "_data", "mime_type"};

    public DrmImageList(ContentResolver var1, Uri var2, int var3, String var4, boolean var5) {
        super(var1, var2, var3, var4, var5);
    }

    protected String sortOrder() {
        return "_id ASC";
    }

    protected Cursor createCursor() {
        return this.mContentResolver.query(this.mBaseUri, thing, (String) null, (String[]) null, this.sortOrder());
    }

    public HashMap<String, String> getDCIMBucketIds() {
        return super.getDCIMBucketIds();
    }

    protected BaseImage loadImageFromCursor(Cursor var1) {
        long var2 = var1.getLong(0);
        String var4 = var1.getString(1);
        String var5 = var1.getString(2);
        return new DrmImageList.doo(this, this.mContentResolver, var2, var1.getPosition(), this.contentUri(var2), var4, 0L, var5, 0L, "DrmImage-" + var2, 0, 0.0D, 0.0D);
    }

    private static class doo extends Image {
        protected doo(BaseImageList var1, ContentResolver var2, long var3, int var5, Uri var6, String var7, long var8, String var10, long var11, String var13, int var14, double var15, double var17) {
            super(var1, var2, var3, var5, var6, var7, var10, var11, var13, var14, var15, var17);
        }

        public int getDegreesRotated() {
            return 0;
        }

        public boolean isDrm() {
            return true;
        }

        public boolean isReadonly() {
            return true;
        }

        public Bitmap miniThumbBitmap() {
            return this.fullSizeBitmap(96, 16384);
        }

        public Bitmap thumbBitmap(boolean var1) {
            return this.fullSizeBitmap(320, 196608);
        }
    }
}
