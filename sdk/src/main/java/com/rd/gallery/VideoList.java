package com.rd.gallery;

import android.annotation.TargetApi;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore.Images.Media;
import android.text.TextUtils;

import com.rd.lib.utils.CoreUtils;

import java.util.HashMap;
import java.util.LinkedHashMap;

@TargetApi(16)
public class VideoList extends BaseImageList {
    public static final String[] VIDEO_PROJECTION = new String[]{"_id", "_data", "datetaken", "title", "mini_thumb_magic", "mime_type", "date_modified", "duration", "artist", "tags", "latitude", "longitude", "bucket_display_name", "resolution", "_size"};
    public static final String[] VIDEO_PROJECTION_JELLY_BEAN = new String[]{"_id", "_data", "datetaken", "title", "mini_thumb_magic", "mime_type", "date_modified", "duration", "artist", "tags", "latitude", "longitude", "bucket_display_name", "resolution", "_size", "width", "height"};

    protected long getImageId(Cursor var1) {
        return var1.getLong(0);
    }

    protected BaseImage loadImageFromCursor(Cursor var1) {
        long var2 = var1.getLong(0);
        return loadImageFromCursor(this, this.mContentResolver, this.contentUri(var2), var1);
    }

    protected static BaseImage loadImageFromCursor(BaseImageList var0, ContentResolver var1, Uri var2, Cursor var3) {
        if (var3.isClosed()) {
            return null;
        } else {
            long var4 = var3.getLong(0);
            String var6 = var3.getString(1);
            long var7 = var3.getLong(2);
            if (var7 == 0L) {
                var7 = var3.getLong(6) * 1000L;
            }

            String var9 = var3.getString(3);
            String var10 = var3.getString(5);
            if (var9 == null || var9.length() == 0) {
                var9 = var6;
            }

            long var11 = var3.getLong(7);
            String var13 = var3.getString(8);
            int var14 = 0;
            int var15 = 0;
            if (CoreUtils.hasJellyBean()) {
                var14 = var3.getInt(15);
                var15 = var3.getInt(16);
            }

            return new VideoObject(var0, var1, var4, var3.getPosition(), var2, var6, var10, var7, var9, var11, var13, var3.getString(9), var3.getDouble(10), var3.getDouble(11), var3.getString(12), var3.getString(13), var3.getLong(14), true, var14, var15);
        }
    }

    public static IVideo loadVideoFromUri(ContentResolver var0, Uri var1) {
        IVideo var2 = null;
        Cursor var3 = Media.query(var0, var1, CoreUtils.hasJellyBean() ? VIDEO_PROJECTION_JELLY_BEAN : VIDEO_PROJECTION);
        if (var3 != null) {
            if (var3.moveToFirst()) {
                var2 = (IVideo) loadImageFromCursor((BaseImageList) null, var0, var1, var3);
            }

            var3.close();
        }

        return var2;
    }

    public VideoList(ContentResolver var1, Uri var2, int var3, String var4, boolean var5) {
        super(var1, var2, var3, var4, var5);
    }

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

            while (var4.moveToNext()) {
                var5.put(var4.getString(0), var4.getString(1));
            }

            LinkedHashMap var6 = var5;
            return var6;
        } finally {
            var4.close();
        }
    }

    protected String whereClause(boolean var1) {
        return this.mBucketId != null ? "bucket_id = '" + this.mBucketId + "'" : (var1 ? "_data like '" + ImageManager.generateDCIM() + "%' OR  " + "_data" + " like '%" + (TextUtils.isEmpty(Environment.DIRECTORY_DCIM) ? "DCIM" : Environment.DIRECTORY_DCIM) + "%'" : "1");
    }

    protected String[] whereClauseArgs() {
        return null;
    }

    protected Cursor createCursor() {
        Cursor var1 = Media.query(this.mContentResolver, this.mBaseUri, CoreUtils.hasJellyBean() ? VIDEO_PROJECTION_JELLY_BEAN : VIDEO_PROJECTION, this.whereClause(false), this.whereClauseArgs(), this.sortOrder());
        return var1;
    }
}
