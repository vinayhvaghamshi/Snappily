package com.rd.gallery;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Bitmap.CompressFormat;
import android.location.Location;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Environment;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.provider.MediaStore;
import android.provider.MediaStore.Images.Media;
import android.util.Log;

import com.rd.lib.utils.CoreStorageUtils;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class ImageManager {
    private static final Uri This;
    public static final Uri VIDEO_STORAGE_URI;
    public static final int INCLUDE_IMAGES = 1;
    public static final int INCLUDE_DRM_IMAGES = 2;
    public static final int INCLUDE_VIDEOS = 4;
    public static final int INCLUDE_DRM_VIDEOS = 8;
    public static final int SORT_ASCENDING = 1;
    public static final int SORT_DESCENDING = 2;
    public static final String CAMERA_IMAGE_BUCKET_NAME;
    public static final String CAMERA_IMAGE_BUCKET_ID;

    public ImageManager() {
    }

    public static String generateDCIM() {
        return (new File(Environment.getExternalStorageDirectory().toString(), Environment.DIRECTORY_DCIM)).toString();
    }

    public static String generatePhotos() {
        return (new File(Environment.getExternalStorageDirectory().toString(), "Photo")).toString();
    }

    public static String generatePictures() {
        return (new File(Environment.getExternalStorageDirectory().toString(), "Picture")).toString();
    }

    public static String generateCameraDirectory() {
        return generateDCIM() + "/Camera";
    }

    @SuppressLint({"DefaultLocale"})
    public static String getBucketId(String var0) {
        return String.valueOf(var0.toLowerCase().hashCode());
    }

    public static void ensureOSXCompatibleFolder() {
        File var0 = new File(Environment.getExternalStorageDirectory().toString() + "/DCIM/100ANDRO");
        if (!var0.exists() && !var0.mkdir()) {
            Log.e("ImageManager", "create NNNAAAAA file: " + var0.getPath() + " failed");
        }

    }

    public static boolean isImageMimeType(String var0) {
        return var0.startsWith("image/");
    }

    public static boolean isImage(IImage var0) {
        return isImageMimeType(var0.getMimeType());
    }

    public static boolean isVideo(IImage var0) {
        return var0 instanceof VideoObject;
    }

    public static Uri addImage(ContentResolver var0, String var1, long var2, Location var4, String var5, String var6, Bitmap var7, byte[] var8, int[] var9) {
        FileOutputStream var10 = null;
        String var11 = var5 + "/" + var6;

        label81:
        {
            File var13;
            try {
                File var12 = new File(var5);
                if (!var12.exists()) {
                    var12.mkdirs();
                }

                var13 = new File(var5, var6);
                var10 = new FileOutputStream(var13);
                if (var7 != null) {
                    var7.compress(CompressFormat.JPEG, 75, var10);
                    var9[0] = 0;
                } else {
                    var10.write(var8);
                    var9[0] = getExifOrientation(var11);
                }
                break label81;
            } catch (FileNotFoundException var18) {
                Log.w("ImageManager", "", var18);
                var13 = null;
            } catch (IOException var19) {
                Log.w("ImageManager", "", var19);
                var13 = null;
                return Uri.fromFile(var13);
            } finally {
                Util.closeSilently(var10);
            }

            return Uri.fromFile(var13);
        }

        ContentValues var21 = new ContentValues(7);
        var21.put("title", var1);
        var21.put("_display_name", var6);
        var21.put("datetaken", var2);
        var21.put("mime_type", "image/jpeg");
        var21.put("orientation", var9[0]);
        var21.put("_data", var11);
        if (var4 != null) {
            var21.put("latitude", var4.getLatitude());
            var21.put("longitude", var4.getLongitude());
        }

        return var0.insert(This, var21);
    }

    public static int getExifOrientation(String var0) {
        short var1 = 0;
        ExifInterface var2 = null;

        try {
            var2 = new ExifInterface(var0);
        } catch (IOException var4) {
            Log.e("ImageManager", "cannot read exif", var4);
        }

        if (var2 != null) {
            int var3 = var2.getAttributeInt("Orientation", -1);
            if (var3 != -1) {
                switch (var3) {
                    case 3:
                        var1 = 180;
                        break;
                    case 6:
                        var1 = 90;
                        break;
                    case 8:
                        var1 = 270;
                }
            }
        }

        return var1;
    }

    public static IImageList makeImageList(ContentResolver var0, ImageManager.ImageListParam var1) {
        ImageManager.DataLocation var2 = var1.mLocation;
        int var3 = var1.mInclusion;
        int var4 = var1.mSort;
        String var5 = var1.mBucketId;
        boolean var6 = var1.mIsEmptyImageList;
        boolean var7 = var1.mGetBuckets;
        boolean var8 = var1.mOnlyFirst;
        if (!var6 && var0 != null) {
            boolean var9 = hasStorage(false);
            ArrayList var10 = new ArrayList();
            if (var9 && var2 != ImageManager.DataLocation.INTERNAL) {
                if ((var3 & 1) != 0) {
                    var10.add(new ImageList(var0, This, var4, var5, var7));
                }

                if ((var3 & 4) != 0) {
                    var10.add(new VideoList(var0, VIDEO_STORAGE_URI, var4, var5, var7));
                }
            }

            if (var2 == ImageManager.DataLocation.INTERNAL || var2 == ImageManager.DataLocation.ALL) {
                if ((var3 & 1) != 0) {
                    var10.add(new ImageList(var0, Media.INTERNAL_CONTENT_URI, var4, var5, var7));
                }

                if ((var3 & 4) != 0) {
                    var10.add(new VideoList(var0, android.provider.MediaStore.Video.Media.INTERNAL_CONTENT_URI, var4, var5, var7));
                }

                if ((var3 & 2) != 0) {
                    var10.add(new DrmImageList(var0, Uri.parse("content://drm/images"), var4, var5, var7));
                }
            }

            if (!var7) {
                Iterator var11 = var10.iterator();

                while (var11.hasNext()) {
                    BaseImageList var12 = (BaseImageList) var11.next();
                    if (var12.isEmpty()) {
                        var12.close();
                        var11.remove();
                    }
                }
            }

            if (var10.size() == 1) {
                BaseImageList var14 = (BaseImageList) var10.get(0);
                return var14;
            } else {
                ImageListUber var13 = new ImageListUber((IImageList[]) var10.toArray(new IImageList[var10.size()]), var4, var8);
                return var13;
            }
        } else {
            return new ImageManager.doo();
        }
    }

    public static IImageList makeImageList(ContentResolver var0, Uri var1, int var2) {
        String var3 = var1 != null ? var1.toString() : "";
        if (var3.startsWith("content://media/external/video")) {
            return makeImageList(var0, ImageManager.DataLocation.EXTERNAL, 4, var2, (String) null);
        } else {
            String var4 = var1.getQueryParameter("bucketId");
            return makeImageList(var0, ImageManager.DataLocation.ALL, 1, var2, var4);
        }
    }

    public static ImageManager.ImageListParam getImageListParam(ImageManager.DataLocation var0, int var1, int var2, String var3) {
        ImageManager.ImageListParam var4 = new ImageManager.ImageListParam();
        var4.mLocation = var0;
        var4.mInclusion = var1;
        var4.mSort = var2;
        var4.mBucketId = var3;
        return var4;
    }

    public static ImageManager.ImageListParam getEmptyImageListParam() {
        ImageManager.ImageListParam var0 = new ImageManager.ImageListParam();
        var0.mIsEmptyImageList = true;
        return var0;
    }

    public static IImageList makeImageList(ContentResolver var0, ImageManager.DataLocation var1, int var2, int var3, String var4) {
        ImageManager.ImageListParam var5 = getImageListParam(var1, var2, var3, var4);
        return makeImageList(var0, var5);
    }

    public static IImageList makeEmptyImageList() {
        return makeImageList((ContentResolver) null, getEmptyImageListParam());
    }

    public static boolean hasStorage() {
        return hasStorage(true);
    }

    public static boolean hasStorage(boolean var0) {
        return CoreStorageUtils.isAvailable(var0);
    }

    private static Cursor This(ContentResolver var0, Uri var1, String[] var2, String var3, String[] var4, String var5) {
        try {
            return var0 == null ? null : var0.query(var1, var2, var3, var4, var5);
        } catch (UnsupportedOperationException var7) {
            return null;
        }
    }

    public static boolean isMediaScannerScanning(ContentResolver var0) {
        boolean var1 = false;
        Cursor var2 = This(var0, MediaStore.getMediaScannerUri(), new String[]{"volume"}, (String) null, (String[]) null, (String) null);
        if (var2 != null) {
            if (var2.getCount() == 1) {
                var2.moveToFirst();
                var1 = "external".equals(var2.getString(0));
            }

            var2.close();
        }

        return var1;
    }

    public static ImageManager.ImageListParam allVideos(boolean var0, boolean var1) {
        return allVideos(var0, 2, var1);
    }

    public static ImageManager.ImageListParam allVideos(boolean var0, int var1, boolean var2) {
        ImageManager.ImageListParam var3;
        if (!var0) {
            var3 = getEmptyImageListParam();
            var3.mIsKXScanVideo = var2;
            return var3;
        } else {
            var3 = getImageListParam(ImageManager.DataLocation.EXTERNAL, 12, var1, (String) null);
            var3.mIsKXScanVideo = var2;
            return var3;
        }
    }

    public static ImageManager.ImageListParam allPhotos(boolean var0) {
        return allPhotos(var0, false);
    }

    public static ImageManager.ImageListParam allPhotos(boolean var0, boolean var1) {
        return allPhotos(var0, 2, var1);
    }

    public static ImageManager.ImageListParam allPhotos(boolean var0, int var1, boolean var2) {
        if (!var0) {
            return getEmptyImageListParam();
        } else {
            ImageManager.ImageListParam var3 = getImageListParam(ImageManager.DataLocation.EXTERNAL, 1, var1, (String) null);
            var3.mGetBuckets = var2;
            return var3;
        }
    }

    public static ImageManager.ImageListParam allMedia(boolean var0, boolean var1) {
        return allMedia(var0, 2, false, var1);
    }

    public static ImageManager.ImageListParam allMedia(boolean var0, boolean var1, boolean var2) {
        return allMedia(var0, 2, var1, var2);
    }

    public static ImageManager.ImageListParam allMedia(boolean var0, int var1, boolean var2, boolean var3) {
        ImageManager.ImageListParam var4;
        if (!var0) {
            var4 = getEmptyImageListParam();
            var4.mIsKXScanVideo = var3;
            return var4;
        } else {
            var4 = getImageListParam(ImageManager.DataLocation.EXTERNAL, 13, var1, (String) null);
            var4.mGetBuckets = var2;
            var4.mIsKXScanVideo = var3;
            return var4;
        }
    }

    static {
        This = Media.EXTERNAL_CONTENT_URI;
        VIDEO_STORAGE_URI = Uri.parse("content://media/external/video/media");
        CAMERA_IMAGE_BUCKET_NAME = generateCameraDirectory();
        CAMERA_IMAGE_BUCKET_ID = getBucketId(CAMERA_IMAGE_BUCKET_NAME);
    }

    private static class doo implements IImageList {
        private doo() {
        }

        public void close() {
        }

        public HashMap<String, String> getBucketIds() {
            return new HashMap();
        }

        public int getCount() {
            return 0;
        }

        public boolean isEmpty() {
            return true;
        }

        public IImage getImageAt(int var1) {
            return null;
        }

        public IImage getImageForUri(Uri var1) {
            return null;
        }

        public boolean removeImage(IImage var1) {
            return false;
        }

        public boolean removeImageAt(int var1) {
            return false;
        }

        public int getImageIndex(IImage var1) {
            throw new UnsupportedOperationException();
        }

        public HashMap<String, String> getDCIMBucketIds() {
            return new HashMap();
        }
    }

    public static enum DataLocation {
        NONE,
        INTERNAL,
        EXTERNAL,
        ALL;

        private DataLocation() {
        }
    }

    @SuppressLint({"DefaultLocale"})
    public static class ImageListParam implements Parcelable {
        public ImageManager.DataLocation mLocation;
        public int mInclusion;
        public int mSort;
        public String mBucketId;
        public boolean mGetBuckets;
        public boolean mOnlyFirst;
        public boolean mIsKXScanVideo;
        public boolean mIsEmptyImageList;
        public static final Creator<ImageManager.ImageListParam> CREATOR = new Creator<ImageManager.ImageListParam>() {
            @Override
            public ImageListParam createFromParcel(Parcel var1) {
                return new ImageManager.ImageListParam(var1);
            }

            @Override
            public ImageListParam[] newArray(int var1) {
                return new ImageManager.ImageListParam[var1];
            }

            public ImageManager.ImageListParam a(Parcel var1) {
                return new ImageManager.ImageListParam(var1);
            }

            public ImageManager.ImageListParam[] a(int var1) {
                return new ImageManager.ImageListParam[var1];
            }
        };

        public ImageListParam() {
        }

        public void writeToParcel(Parcel var1, int var2) {
            var1.writeInt(this.mLocation.ordinal());
            var1.writeInt(this.mInclusion);
            var1.writeInt(this.mSort);
            var1.writeString(this.mBucketId);
            var1.writeInt(this.mIsEmptyImageList ? 1 : 0);
        }

        private ImageListParam(Parcel var1) {
            this.mLocation = ImageManager.DataLocation.values()[var1.readInt()];
            this.mInclusion = var1.readInt();
            this.mSort = var1.readInt();
            this.mBucketId = var1.readString();
            this.mIsEmptyImageList = var1.readInt() != 0;
        }

        public String toString() {
            return String.format("ImageListParam{loc=%s,inc=%d,sort=%d,bucket=%s,empty=%b}", this.mLocation, this.mInclusion, this.mSort, this.mBucketId, this.mIsEmptyImageList);
        }

        public int describeContents() {
            return 0;
        }
    }
}
