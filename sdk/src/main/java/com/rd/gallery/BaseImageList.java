package com.rd.gallery;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import android.util.LruCache;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public abstract class BaseImageList implements IImageList {
    private final LruCache<Integer, BaseImage> This = new LruCache(512);
    protected static final String[] PROJECTION_BUCKET = new String[]{"bucket_id", "bucket_display_name"};
    protected static final String BUCKET_GROUP_BY = ") GROUP BY 1,(2";
    protected static final String BUCKET_ORDER_BY = "MAX(datetaken) DESC";
    protected ContentResolver mContentResolver;
    protected int mSort;
    protected Uri mBaseUri;
    protected Cursor mCursor;
    protected String mBucketId;
    protected boolean mCursorDeactivated = false;
    private static final Pattern thing = Pattern.compile("(.*)/\\d+");

    public BaseImageList(ContentResolver var1, Uri var2, int var3, String var4, boolean var5) {
        this.mSort = var3;
        this.mBaseUri = var2;
        this.mBucketId = var4;
        this.mContentResolver = var1;
        if (!var5) {
            this.mCursor = this.createCursor();
            if (this.mCursor == null) {
                Log.w("BaseImageList", "createCursor returns null.");
            }

            this.This.evictAll();
        }

    }

    public void close() {
        try {
            this.invalidateCursor();
        } catch (IllegalStateException var2) {
            Log.e("BaseImageList", "Caught exception while deactivating cursor.", var2);
        }

        this.mContentResolver = null;
        if (this.mCursor != null) {
            this.mCursor.close();
            this.mCursor = null;
        }

    }

    public Uri contentUri(long var1) {
        try {
            long var3 = ContentUris.parseId(this.mBaseUri);
            if (var3 != var1) {
                Log.e("BaseImageList", "id mismatch");
            }

            return this.mBaseUri;
        } catch (NumberFormatException var5) {
            return ContentUris.withAppendedId(this.mBaseUri, var1);
        }
    }

    public int getCount() {
        Cursor var1 = this.This();
        if (var1 != null && !var1.isClosed()) {
            synchronized(this) {
                return var1.getCount();
            }
        } else {
            return 0;
        }
    }

    public boolean isEmpty() {
        return this.getCount() == 0;
    }

    private Cursor This() {
        synchronized(this) {
            if (this.mCursor == null) {
                return null;
            } else {
                if (this.mCursorDeactivated) {
                    this.mCursor.requery();
                    this.mCursorDeactivated = false;
                }

                return this.mCursor;
            }
        }
    }

    public IImage getImageAt(int var1) {
        BaseImage var2 = (BaseImage)this.This.get(var1);
        if (var2 == null) {
            Cursor var3 = this.This();
            if (var3 == null || var3.isClosed()) {
                return null;
            }

            synchronized(this) {
                var2 = var3.moveToPosition(var1) ? this.loadImageFromCursor(var3) : null;
                if (var2 != null) {
                    this.This.put(var1, var2);
                }
            }
        }

        return var2;
    }

    public boolean removeImage(IImage var1) {
        if (this.mContentResolver.delete(var1.fullSizeImageUri(), (String)null, (String[])null) > 0) {
            ((BaseImage)var1).onRemove();
            this.invalidateCursor();
            this.invalidateCache();
            return true;
        } else {
            return false;
        }
    }

    public boolean removeImageAt(int var1) {
        return this.removeImage(this.getImageAt(var1));
    }

    protected abstract Cursor createCursor();

    protected abstract BaseImage loadImageFromCursor(Cursor var1);

    protected abstract long getImageId(Cursor var1);

    protected void invalidateCursor() {
        if (this.mCursor != null) {
            this.mCursor.deactivate();
            this.mCursorDeactivated = true;
        }
    }

    protected void invalidateCache() {
        this.This.evictAll();
    }

    private static String This(Uri var0) {
        String var1 = var0.getPath();
        Matcher var2 = thing.matcher(var1);
        return var2.matches() ? var2.group(1) : var1;
    }

    private boolean thing(Uri var1) {
        Uri var2 = this.mBaseUri;
        return Util.equals(var2.getScheme(), var1.getScheme()) && Util.equals(var2.getHost(), var1.getHost()) && Util.equals(var2.getAuthority(), var1.getAuthority()) && Util.equals(var2.getPath(), This(var1));
    }

    public IImage getImageForUri(Uri var1) {
        if (!this.thing(var1)) {
            return null;
        } else {
            long var2;
            try {
                var2 = ContentUris.parseId(var1);
            } catch (NumberFormatException var10) {
                Log.i("BaseImageList", "fail to get id in: " + var1, var10);
                return null;
            }

            Cursor var4 = this.This();
            if (var4 == null) {
                return null;
            } else {
                synchronized(this) {
                    var4.moveToPosition(-1);

                    for(int var6 = 0; var4.moveToNext(); ++var6) {
                        if (this.getImageId(var4) == var2) {
                            BaseImage var7 = (BaseImage)this.This.get(var6);
                            if (var7 == null) {
                                var7 = this.loadImageFromCursor(var4);
                                if (null != var7) {
                                    this.This.put(var6, var7);
                                }
                            }

                            return var7;
                        }
                    }

                    return null;
                }
            }
        }
    }

    public int getImageIndex(IImage var1) {
        return ((BaseImage)var1).mIndex;
    }

    protected String sortOrder() {
        String var1 = this.mSort == 1 ? " ASC" : " DESC";
        String var2 = "case ifnull(datetaken,0) when 0 then date_modified*1000 else datetaken end";
        return var2 + var1 + ", _id" + var1;
    }
}
