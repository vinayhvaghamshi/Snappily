package com.snappily.core_of_snappily;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;

import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.rd.veuisdk.R;
import com.rd.veuisdk.VideoPreviewActivity;
import com.snappily.VideoPlayerActivity;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

import static android.content.ContentValues.TAG;

public class SDKUtils {
    public static boolean assetRes2File(AssetManager am, String assetFile, String dstFile) {
        if (isValidFile(dstFile)) {
            return false;
        }
        if (TextUtils.isEmpty(dstFile)) {
            return false;
        }
        OutputStream os = null;
        try {
            os = new FileOutputStream(dstFile);
            byte[] pBuffer = new byte[1024];
            int nReadLen;
            if (null == am) {
                return false;
            }
            InputStream is = am.open(assetFile);
            while ((nReadLen = is.read(pBuffer)) != -1) {
                os.write(pBuffer, 0, nReadLen);
            }
            os.flush();
            os.close();
            is.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            new File(dstFile).delete();
            return false;
        } catch (IOException e) {
            e.printStackTrace();
            new File(dstFile).delete();
            return false;
        } finally {
            try {
                if (os != null) {
                    os.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return true;
    }

    public static boolean isValidFile(String checkPath) {
        if (!TextUtils.isEmpty(checkPath)) {
            File file = new File(checkPath);
            return file.exists() && file.length() > 0;
        } else {
            return false;
        }
    }

    public static void onPlayVideo(Context context, String path) {
        Intent intent = new Intent(context, VideoPlayerActivity.class);
        intent.putExtra(VideoPlayerActivity.ACTION_PATH, path);
        context.startActivity(intent);
    }

    public static void onVideoExport(Context context, String videoPath) {
        if (!TextUtils.isEmpty(videoPath)) {
            MediaMetadataRetriever retriever = new MediaMetadataRetriever();
            try {
                retriever.setDataSource(videoPath);

                int nVideoWidth = Integer.parseInt(retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_WIDTH));

                int nVideoHeight = Integer.parseInt(retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_HEIGHT));

                int duration = Integer.parseInt(retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION));

                insertToGallery(context, videoPath, duration, nVideoWidth,
                        nVideoHeight);
            } catch (Exception ignored) {
            } finally {
                retriever.release();
            }
        } else {
            Log.d(TAG, "Error");
        }
    }

    private static void insertToGallery(Context context, String path, int duration, int width, int height) {
        ContentValues videoValues = new ContentValues();
        videoValues.put(MediaStore.Video.Media.TITLE, "New video");
        videoValues.put(MediaStore.Video.Media.MIME_TYPE, "video/mp4");
        videoValues.put(MediaStore.Video.Media.DATA, path);
        videoValues.put(MediaStore.Video.Media.ARTIST, context.getString(R.string.app_name));
        videoValues.put(MediaStore.Video.Media.DATE_TAKEN, String.valueOf(System.currentTimeMillis()));
        videoValues.put(MediaStore.Video.Media.DESCRIPTION, context.getString(R.string.app_name));
        videoValues.put(MediaStore.Video.Media.DURATION, duration);
        videoValues.put(MediaStore.Video.Media.WIDTH, width);
        videoValues.put(MediaStore.Video.Media.HEIGHT, height);
        context.getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, videoValues);
    }

    public static void setCover(SimpleDraweeView draweeView, String pathVideoConver) {
        if (!TextUtils.isEmpty(pathVideoConver)) {
            ImageRequest requestVideoConver;

            String tmp = pathVideoConver;
            if (pathVideoConver.startsWith("/")) {
                tmp = "file://" + pathVideoConver;
            }
            requestVideoConver = ImageRequestBuilder.newBuilderWithSource(Uri.parse(tmp))
                    .setRotationOptions(RotationOptions.autoRotate())
                    .setLocalThumbnailPreviewsEnabled(true)
                    .setImageDecodeOptions(ImageDecodeOptions.newBuilder().build())
                    .build();


            DraweeController placeHolderDraweeControllerVideoConver = Fresco.newDraweeControllerBuilder()
                    .setOldController(draweeView.getController())
                    .setImageRequest(requestVideoConver)
                    .setAutoPlayAnimations(false)
                    .build();
            draweeView.setController(placeHolderDraweeControllerVideoConver);
        } else {
            draweeView.setImageURI((String) null);
        }
    }

    public static String getDate(long time) {
        @SuppressLint("SimpleDateFormat") SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sdf.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        try {
            return sdf.format(time);
        } catch (Exception e) {
            return sdf.format(System.currentTimeMillis());
        }
    }
}
