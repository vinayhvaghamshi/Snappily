package com.reload.snappily.services;

import android.annotation.SuppressLint;
import android.app.IntentService;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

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

/**
 * An {@link IntentService} subclass for handling asynchronous task requests in
 * a service on a separate handler thread.
 * <p>
 * helper methods.
 */
public class FileDownloaderWithinNativeNotificationIntentService extends IntentService {

    private static final String name_baseUrl = "baseUrl";
    private static final String name_imageSortUrl = "imageSortUrl";
    private static final String name_mediaMimeType = "mediaMimeType";
    private static final String name_title = "title";
    private String hashTag = FileDownloaderWithinNativeNotificationIntentService.class.getSimpleName();

    private NotificationManager notificationManager;
    private NotificationCompat.Builder notificationBuilder;
    private static AppDownload appDownload;

    public FileDownloaderWithinNativeNotificationIntentService() {
        super("GetFromNotificationHandler");
    }

    public static void startDownloadIntentService(Context context, String actionShouldBe, String baseUrl, String imageSortUrl, String mediaMimeType) {
        if (new Permissions().RequestWriteExternalStoragePermission()) {
            Intent intent = new Intent(context, FileDownloaderWithinNativeNotificationIntentService.class);
            intent.setAction(actionShouldBe);
            intent.putExtra(name_baseUrl, baseUrl);
            intent.putExtra(name_imageSortUrl, imageSortUrl);
            intent.putExtra(name_mediaMimeType, mediaMimeType);
            context.startService(intent);
        }
    }

    public static void startDownloadIntentService(AppDownload appDownload, String actionShouldBe, String baseUrl, String imageSortUrl, String mediaMimeType, String title, MainActivity context) {
        if (new Permissions().RequestWriteExternalStoragePermission()) {
            if (actionShouldBe.equals(AppConfig.post_board_download_action_image)) {
                Toast.makeText(MainActivity.ourContext, "Story image has started for downloading", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(MainActivity.ourContext, "30s video being downloaded", Toast.LENGTH_LONG).show();
            }
            FileDownloaderWithinNativeNotificationIntentService.appDownload = appDownload;
            Intent intent = new Intent(context, FileDownloaderWithinNativeNotificationIntentService.class);
            intent.setAction(actionShouldBe);
            intent.putExtra(name_baseUrl, baseUrl);
            intent.putExtra(name_imageSortUrl, imageSortUrl);
            intent.putExtra(name_mediaMimeType, mediaMimeType);
            intent.putExtra(name_title, title);
            context.startService(intent);
        } else {
            Log.d("Downloader:- ", "Fail of App Permissions...");
        }
    }

    public static void startDownloadIntentServiceForBestWishes(Context context, AppDownload appDownload, String actionShouldBe, String baseUrl, String imageSortUrl, String mediaMimeType, String title) {
        if (new Permissions().RequestWriteExternalStoragePermission()) {
            FileDownloaderWithinNativeNotificationIntentService.appDownload = appDownload;
            Intent intent = new Intent(context, FileDownloaderWithinNativeNotificationIntentService.class);
            intent.setAction(actionShouldBe);
            intent.putExtra(name_baseUrl, baseUrl);
            intent.putExtra(name_imageSortUrl, imageSortUrl);
            intent.putExtra(name_mediaMimeType, mediaMimeType);
            intent.putExtra(name_title, title);
            context.startService(intent);
        } else {
            Log.d("Downloader:- ", "Fail of App Permissions...");
        }
    }

    public static void startDownloadIntentServiceForGalleryWishes(Context context, AppDownload appDownload, String actionShouldBe, String baseUrl, String imageSortUrl, String mediaMimeType, String title) {
        if (new Permissions().RequestWriteExternalStoragePermission()) {
            FileDownloaderWithinNativeNotificationIntentService.appDownload = appDownload;
            Intent intent = new Intent(context, FileDownloaderWithinNativeNotificationIntentService.class);
            intent.setAction(actionShouldBe);
            intent.putExtra(name_baseUrl, baseUrl);
            intent.putExtra(name_imageSortUrl, imageSortUrl);
            intent.putExtra(name_mediaMimeType, mediaMimeType);
            intent.putExtra(name_title, title);
            context.startService(intent);
        } else {
            Log.d("Downloader:- ", "Fail of App Permissions...");
        }
    }

    @Override
    protected void onHandleIntent(Intent intent) {
        if (intent != null) {
            final String action = intent.getAction();
            notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                NotificationChannel notificationChannel = new NotificationChannel("id", "an", NotificationManager.IMPORTANCE_LOW);

                notificationChannel.setDescription("no sound");
                notificationChannel.setSound(null, null);
                notificationChannel.enableLights(false);
                notificationChannel.setLightColor(Color.BLUE);
                notificationChannel.enableVibration(false);
                notificationManager.createNotificationChannel(notificationChannel);
            }

            if (AppConfig.post_board_download_action_image.equals(action)) {
                notificationBuilder = new NotificationCompat.Builder(this, "id")
                        .setSmallIcon(android.R.drawable.stat_sys_download)
                        .setContentTitle(intent.getStringExtra(name_title))
                        .setContentText("Downloading...")
                        .setDefaults(0)
                        .setAutoCancel(true);
                notificationManager.notify(0, notificationBuilder.build());

                startForeground(0, notificationBuilder.build());

                initRetrofitForDownloading(action, intent.getStringExtra(name_baseUrl), intent.getStringExtra(name_imageSortUrl), intent.getStringExtra(name_mediaMimeType), intent.getStringExtra(name_title));

            } else if (AppConfig.post_board_download_action_video.equals(action)) {
                notificationBuilder = new NotificationCompat.Builder(this, "id")
                        .setSmallIcon(android.R.drawable.stat_sys_download)
                        .setContentTitle(intent.getStringExtra(name_title))
                        .setContentText("Downloading...")
                        .setDefaults(0)
                        .setAutoCancel(true);
                notificationManager.notify(0, notificationBuilder.build());

                startForeground(0, notificationBuilder.build());

                initRetrofitForDownloading(action, intent.getStringExtra(name_baseUrl), intent.getStringExtra(name_imageSortUrl), intent.getStringExtra(name_mediaMimeType), intent.getStringExtra(name_title));

            }
        }
    }

    private void initRetrofitForDownloading(String action, String Intent_baseUrl, String Intent_imageSortUrl, String name_mediaMimeType, String name_title) {
        try {
            new RetrofitConnection(Intent_baseUrl).getImageFromServer(Intent_imageSortUrl).enqueue(new Callback<ResponseBody>() {
                @SuppressLint("StaticFieldLeak")
                @Override
                public void onResponse(@NonNull Call<ResponseBody> call, @NonNull Response<ResponseBody> response) {
                    if (response.isSuccessful()) {
                        new AsyncTask<Void, Void, Void>() {
                            @Override
                            protected Void doInBackground(Void... voids) {
                                boolean writtenToDisk = writeResponseBodyToDisk(action, name_title, name_mediaMimeType, response.body());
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

    private boolean writeResponseBodyToDisk(String action, String name_title, String name_mediaMimeType, ResponseBody body) {
        try {
            InputStream inputStream = null;
            OutputStream outputStream = null;
            try {
                int count;
                byte data[] = new byte[1024 * 4];
                long fileSize = body.contentLength();
                inputStream = new BufferedInputStream(body.byteStream(), 1024 * 8);
                File destinationFile = new FileUtils().getRealPathOfFile(action, name_mediaMimeType, this);
                outputStream = new FileOutputStream(destinationFile);
                long total = 0;
                boolean downloadComplete = false;

                while ((count = inputStream.read(data)) != -1) {
                    total += count;
                    int progress = (int) ((double) (total * 100) / (double) fileSize);

                    onUpdateNotificationProgress(action, progress);
                    outputStream.write(data, 0, count);
                    downloadComplete = true;
                }

                onCompletedNotificationProgress(action, name_title, destinationFile, downloadComplete);
                outputStream.flush();

                ImageUtils.getScanGallery(this, destinationFile);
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

    private void onCompletedNotificationProgress(String action, String name_title, File destinationFile, boolean downloadComplete) {
        sendProgressUpdateToMainActivity(destinationFile.toString(), downloadComplete);

        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        intent.setAction(action);
        intent.putExtra("mediaUrl", destinationFile.toString());
        PendingIntent pendingIntent = PendingIntent.getActivity(this, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT);

        SDKUtils.onVideoExport(this, destinationFile.toString());

        Uri sound = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);

        if (AppConfig.post_board_download_action_image.equals(action)) {
            notificationManager.cancel(0);
            notificationBuilder
                    .setSound(sound)
                    .setSmallIcon(R.mipmap.ic_notification)
                    .setLargeIcon(BitmapFactory.decodeResource(this.getResources(), R.mipmap.ic_notification))
                    .setContentTitle(name_title + "")
                    .setDefaults(Notification.DEFAULT_ALL)
                    .setPriority(NotificationCompat.PRIORITY_HIGH)
                    .setFullScreenIntent(null, true)
                    .setContentText("\thas been downloaded")
                    .setStyle(new NotificationCompat.BigPictureStyle().bigPicture(BitmapFactory.decodeFile(destinationFile.getPath())))
                    .setAutoCancel(true)
                    .setContentIntent(pendingIntent)
                    .setProgress(0, 0, false);
            notificationManager.notify(0, notificationBuilder.build());
        } else if (AppConfig.post_board_download_action_video.equals(action)) {
            notificationManager.cancel(0);
            notificationBuilder
                    .setSound(sound)
                    .setSmallIcon(R.mipmap.ic_notification)
                    .setLargeIcon(BitmapFactory.decodeResource(this.getResources(), R.mipmap.ic_notification))
                    .setContentTitle(name_title + "")
                    .setDefaults(Notification.DEFAULT_ALL)
                    .setPriority(NotificationCompat.PRIORITY_HIGH)
                    .setFullScreenIntent(null, true)
                    .setContentText("\thas been downloaded")
                    .setAutoCancel(true)
                    .setContentIntent(pendingIntent)
                    .setProgress(0, 0, false);
            notificationManager.notify(0, notificationBuilder.build());
        }
    }

    private void sendProgressUpdateToMainActivity(String destinationFile, boolean downloadComplete) {
        try {
            appDownload.media_url = destinationFile;
            appDownload.time_stamp = new Date().toString();
            DataProvider.Companion.getInstance().addToDatabaseNewDownload(appDownload);
            SDKUtils.onVideoExport(MainActivity.ourContext, destinationFile);
        } catch (Exception ex) {
            new Handler(Looper.getMainLooper()).post(new Runnable() {
                @Override
                public void run() {
//                    Toast.makeText(FileDownloaderWithinNativeNotificationIntentService.this, "Ops, There was a technical problem with downloading", Toast.LENGTH_LONG).show();
                }
            });
        } finally {
            Intent intent = new Intent(AppConfig.post_board_download_action_intent);
            intent.putExtra("downloadComplete", downloadComplete);
            LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
        }
    }

    private void onUpdateNotificationProgress(String action, int progress) {
        notificationBuilder.setProgress(100, progress, false);
        notificationBuilder.setContentText("Downloaded: " + progress + "%");
        notificationManager.notify(0, notificationBuilder.build());
    }
}
