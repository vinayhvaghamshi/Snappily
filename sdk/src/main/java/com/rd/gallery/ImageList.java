package com.rd.gallery;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore.Images.Media;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.LinkedHashMap;

public class ImageList extends BaseImageList implements IImageList {
    private static final String[] thing = new String[]{"image/jpeg", "image/png", "image/gif"};
    private static final String of;
    static final String[] This;
    protected static final int INDEX_LATITUDE = 8;
    protected static final int INDEX_LONGITUDE = 9;

    public HashMap<String, String> getBucketIds() {
        return this.This(false);
    }

    public HashMap<String, String> getDCIMBucketIds() {
        return this.This(true);
    }

    private HashMap<String, String> This(boolean var1) {
        Uri var2 = this.mBaseUri;
        String var3 = this.whereClause(var1) + ") GROUP BY 1,(2";
        Cursor var4 = Media.query(this.mContentResolver, var2, PROJECTION_BUCKET, var3, this.whereClauseArgs(), "MAX(datetaken) DESC");

        try {
            LinkedHashMap var5 = new LinkedHashMap();

            while(null != var4 && var4.moveToNext()) {
                var5.put(var4.getString(0), var4.getString(1));
            }

            LinkedHashMap var6 = var5;
            return var6;
        } finally {
            if (null != var4) {
                var4.close();
                var4 = null;
            }

        }
    }

    public ImageList(ContentResolver var1, Uri var2, int var3, String var4, boolean var5) {
        super(var1, var2, var3, var4, var5);
    }

    protected String whereClause(boolean var1) {
        return this.mBucketId == null ? (var1 ? of : "(mime_type in (?, ?, ?))") : "(mime_type in (?, ?, ?)) AND bucket_id = ?";
    }

    protected String[] whereClauseArgs() {
        if (this.mBucketId != null) {
            int var1 = thing.length;
            String[] var2 = new String[var1 + 1];
            System.arraycopy(thing, 0, var2, 0, var1);
            var2[var1] = this.mBucketId;
            return var2;
        } else {
            return thing;
        }
    }

    protected Cursor createCursor() {
        Cursor var1 = Media.query(this.mContentResolver, this.mBaseUri, This, this.whereClause(false), this.whereClauseArgs(), this.sortOrder());
        return var1;
    }

    protected long getImageId(Cursor var1) {
        return var1.getLong(0);
    }

    protected BaseImage loadImageFromCursor(Cursor var1) {
        long var2 = var1.getLong(0);
        String var4 = var1.getString(1);
        long var5 = var1.getLong(2);
        if (var5 == 0L) {
            var5 = var1.getLong(7) * 1000L;
        }

        int var7 = var1.getInt(4);
        String var8 = var1.getString(5);
        String var9 = var1.getString(6);
        if (var8 == null || var8.length() == 0) {
            var8 = var4;
        }

        return new Image(this, this.mContentResolver, var2, var1.getPosition(), this.contentUri(var2), var4, var9, var5, var8, var7, var1.getDouble(8), var1.getDouble(9));
    }

    static {
        of = "(mime_type in (?, ?, ?)) AND (_data like '" + ImageManager.generateDCIM() + "%' OR  " + "_data" + " like '" + ImageManager.generatePhotos() + "%' OR  " + "_data" + " like '%" + (TextUtils.isEmpty(Environment.DIRECTORY_DCIM) ? "DCIM" : Environment.DIRECTORY_DCIM) + "%')";
        This = new String[]{"_id", "_data", "datetaken", "mini_thumb_magic", "orientation", "title", "mime_type", "date_modified", "latitude", "longitude"};
    }
}
