package com.reload.snappily.services;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.util.Log;

import androidx.annotation.NonNull;

import com.reload.snappily.MainActivity;
import com.reload.snappily.R;
import com.reload.snappily.configs.AppConfig;
import com.reload.snappily.connections.RetrofitConnection;
import com.reload.snappily.databases.DataProvider;
import com.snappily.core_of_snappily.SDKUtils;
import com.snappily.models.AppDownload;
import com.snappily.utils.FileUtils;
import com.snappily.utils.ImageUtils;

import org.jetbrains.annotations.NotNull;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Date;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FileShareWithinNativeDialogBox {
    private String hashTag = FileShareWithinNativeDialogBox.class.getSimpleName();

    public void ShareApp(Activity mContext) {
        Intent sharingIntent = new Intent(Intent.ACTION_SEND);
//        sharingIntent.setType("image/jpg");
        sharingIntent.setType("text/plain");
        sharingIntent.putExtra(Intent.EXTRA_TITLE, mContext.getApplicationInfo().name);
//        sharingIntent.putExtra(Intent.EXTRA_STREAM, Uri.fromFile(image));
        sharingIntent.putExtra(Intent.EXTRA_SUBJECT, mContext.getApplicationInfo().name);
        sharingIntent.putExtra(Intent.EXTRA_STREAM, Uri.fromFile(new File("/storage/emulated/0/A MchatApp/Media/IMG-20180808171545.jpg")));
        sharingIntent.putExtra(Intent.EXTRA_TEXT, "Test app");

        mContext.startActivity(Intent.createChooser(sharingIntent, "Share with"));
    }

    public void InitRetrofitForDownloadingAndAfterShareTheFile(String action, String Intent_baseUrl, String Intent_imageSortUrl, String Intent_mediaMimeType, String message, Context context) {
        try {
            new RetrofitConnection(Intent_baseUrl).getImageFromServer(Intent_imageSortUrl).enqueue(new Callback<ResponseBody>() {
                @SuppressLint("StaticFieldLeak")
                @Override
                public void onResponse(@NonNull Call<ResponseBody> call, @NonNull Response<ResponseBody> response) {
                    if (response.isSuccessful()) {
                        new AsyncTask<Void, Void, Void>() {
                            @Override
                            protected Void doInBackground(Void... voids) {
                                boolean writtenToDisk = writeResponseBodyToDisk(action, Intent_mediaMimeType, message, response.body());
                                return null;
                            }
                        }.execute();
                    }
                }

                @Override
                public void onFailure(@NotNull Call<ResponseBody> call, @NotNull Throwable t) {
                    Log.d(hashTag, call.toString() + "");
                    Log.d(hashTag, t.getMessage() + " and " + t.toString());
                }
            });
        } catch (Exception ex) {
            Log.d(hashTag, ex.getMessage() + " AND " + ex.toString());
        }
    }

    private boolean writeResponseBodyToDisk(String action, String Intent_mediaMimeType, String message, ResponseBody body) {
        try {
            InputStream inputStream = null;
            OutputStream outputStream = null;
            try {
                int count;
                byte data[] = new byte[1024 * 4];
                long fileSize = body.contentLength();
                inputStream = new BufferedInputStream(body.byteStream(), 1024 * 8);
                File destinationFile = new FileUtils().getRealPathOfFile(action, Intent_mediaMimeType, MainActivity.ourContext);
                outputStream = new FileOutputStream(destinationFile);
                long total = 0;
                boolean downloadComplete = false;

                while ((count = inputStream.read(data)) != -1) {
                    total += count;
                    int progress = (int) ((double) (total * 100) / (double) fileSize);

//                    onUpdateNotificationProgress(action, progress);
                    outputStream.write(data, 0, count);
                    downloadComplete = true;
                }

                onCompletedAndReadyToShareTheFile(action, destinationFile, message, downloadComplete);
                outputStream.flush();

                ImageUtils.getScanGallery(MainActivity.ourContext, destinationFile);
                return true;
            } catch (IOException e) {
                return false;
            } finally {
                if (inputStream != null) {
                    inputStream.close();
                }
                if (outputStream != null) {
                    outputStream.close();
                }
            }
        } catch (IOException e) {
            return false;
        }
    }

    private void onCompletedAndReadyToShareTheFile(String action, File destinationFile, String message, boolean downloadComplete) {
        if (downloadComplete) {
            try {
                if (AppConfig.post_board_download_action_image.equals(action)) {
                    Intent sharingIntent = new Intent(Intent.ACTION_SEND);
                    sharingIntent.setType("text/plain");
                    sharingIntent.putExtra(Intent.EXTRA_TITLE, MainActivity.ourContext.getString(R.string.share_extra_title));
                    sharingIntent.putExtra(Intent.EXTRA_SUBJECT, MainActivity.ourContext.getString(R.string.share_extra_subject));
                    sharingIntent.putExtra(Intent.EXTRA_STREAM, Uri.fromFile(destinationFile));
                    sharingIntent.putExtra(Intent.EXTRA_TEXT, message);
                    MainActivity.ourContext.startActivity(Intent.createChooser(sharingIntent, "Share with"));
                } else if (AppConfig.post_board_download_action_video.equals(action)) {
                    Intent sharingIntent = new Intent(Intent.ACTION_SEND);
                    sharingIntent.setType("text/plain");
                    sharingIntent.putExtra(Intent.EXTRA_TITLE, MainActivity.ourContext.getString(R.string.share_extra_title));
                    sharingIntent.putExtra(Intent.EXTRA_SUBJECT, MainActivity.ourContext.getString(R.string.share_extra_subject));
                    sharingIntent.putExtra(Intent.EXTRA_STREAM, Uri.fromFile(destinationFile));
                    sharingIntent.putExtra(Intent.EXTRA_TEXT, message);
                    MainActivity.ourContext.startActivity(Intent.createChooser(sharingIntent, "Share with"));
                }
            } catch (Exception ignored) {

            }
        }
        SDKUtils.onVideoExport(MainActivity.ourContext, destinationFile.toString());
    }

    public void ShareWithinTextMessageOnly(String message, Context context) {
        Intent sharingIntent = new Intent(Intent.ACTION_SEND);
        sharingIntent.setType("text/plain");
        sharingIntent.putExtra(Intent.EXTRA_TITLE, MainActivity.ourContext.getString(R.string.share_extra_title));
        sharingIntent.putExtra(Intent.EXTRA_SUBJECT, MainActivity.ourContext.getString(R.string.share_extra_subject));
        sharingIntent.putExtra(Intent.EXTRA_TEXT, message);
        MainActivity.ourContext.startActivity(Intent.createChooser(sharingIntent, "Share with"));
    }

    public void ShareWithinTextMessageOnly(AppDownload appDownload, String message, MainActivity ourContext) {
        StrictMode.VmPolicy.Builder builder = new StrictMode.VmPolicy.Builder();
        StrictMode.setVmPolicy(builder.build());

        if (appDownload != null) {
            appDownload.time_stamp = new Date().toString();
            DataProvider.Companion.getInstance().addToDatabaseNewDownload(appDownload);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() {
                @Override
                public void run() {
//                        Toast.makeText(FileDownloaderWithinNativeNotificationIntentService.this, "Ops, There was a technical problem with downloading", Toast.LENGTH_LONG).show();
                }
            });
        }

        Intent sharingIntent = new Intent(Intent.ACTION_SEND);
        sharingIntent.setType("text/plain");
        sharingIntent.putExtra(Intent.EXTRA_TITLE, MainActivity.ourContext.getString(R.string.share_extra_title));
        sharingIntent.putExtra(Intent.EXTRA_SUBJECT, MainActivity.ourContext.getString(R.string.share_extra_subject));
        sharingIntent.putExtra(Intent.EXTRA_TEXT, message);
        MainActivity.ourContext.startActivity(Intent.createChooser(sharingIntent, "Share with"));
    }

    public void ShareWithinTextAndImageMessageFromDownloaded(AppDownload appDownload, int position, Activity ourContext) {
        StrictMode.VmPolicy.Builder builder = new StrictMode.VmPolicy.Builder();
        StrictMode.setVmPolicy(builder.build());

        Intent sharingIntent = new Intent(Intent.ACTION_SEND);
        sharingIntent.setType("image/*");
        sharingIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        sharingIntent.putExtra(Intent.EXTRA_TITLE, MainActivity.ourContext.getString(R.string.share_extra_title));
        sharingIntent.putExtra(Intent.EXTRA_SUBJECT, MainActivity.ourContext.getString(R.string.share_extra_subject));
        sharingIntent.putExtra(Intent.EXTRA_STREAM, Uri.fromFile(new File(appDownload.media_url)));
        sharingIntent.putExtra(Intent.EXTRA_TEXT, appDownload.message);
        ourContext.startActivity(Intent.createChooser(sharingIntent, "Share with"));
    }

    public void ShareWithinTextAndVideoMessageFromDownloaded(AppDownload appDownload, int position, Activity ourContext) {
        StrictMode.VmPolicy.Builder builder = new StrictMode.VmPolicy.Builder();
        StrictMode.setVmPolicy(builder.build());

        Intent sharingIntent = new Intent(Intent.ACTION_SEND);
        sharingIntent.setType("video/*");
        sharingIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        sharingIntent.putExtra(Intent.EXTRA_TITLE, MainActivity.ourContext.getString(R.string.share_extra_title));
        sharingIntent.putExtra(Intent.EXTRA_SUBJECT, MainActivity.ourContext.getString(R.string.share_extra_subject));
        sharingIntent.putExtra(Intent.EXTRA_STREAM, Uri.fromFile(new File(appDownload.media_url)));
        sharingIntent.putExtra(Intent.EXTRA_TEXT, appDownload.message);
        ourContext.startActivity(Intent.createChooser(sharingIntent, "Share with"));
    }
}
