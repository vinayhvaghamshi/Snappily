package com.snappily.utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import android.widget.Toast;

import com.rd.veuisdk.R;

import com.snappily.configs.AppConfig;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.Date;

public class FileUtils {

    private String hashTag = FileUtils.class.getSimpleName();

    public String getRealPathFromURI(Context activity, Uri uri) {
        String[] projection = {MediaStore.Images.Media.DATA};
        @SuppressLint("Recycle")
        Cursor cursor = activity.getContentResolver().query(uri, projection, null, null, null);
        assert cursor != null;
        int column_index = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATA);
        cursor.moveToFirst();
        return cursor.getString(column_index);
    }

    public File getRootDirForWhatsApp(Context context) {
        File filepath = Environment.getExternalStorageDirectory();
        return new File(filepath.getAbsolutePath() + "/WhatsApp/");
    }

    public File createRootDirForApp(Context context) {
        File filepath = Environment.getExternalStorageDirectory();
        File StorageDir = new File(filepath.getAbsolutePath() + "/" + context.getString(R.string.app_name) + "/Media/");
//        dir.mkdirs();
        if (!StorageDir.exists()) {
            if (!StorageDir.mkdirs()) {
                return null;
            }
        }
        return StorageDir;
    }

    public String getRootDirForApp(Context context) {
        return createRootDirForApp(context).getAbsolutePath() + File.separator;
    }

    public static boolean checkFileIsExists(String media_url) {
        File StorageDir = new File(media_url);
        return StorageDir.exists();
    }

    public File getRootDirForImages(Context context) {
        File StorageDir = new File(createRootDirForApp(context) + "/" + AppConfig.file_image_directory + "/");
        if (!StorageDir.exists()) {
            if (!StorageDir.mkdirs()) {
                return null;
            }
        }
        return StorageDir;
    }

    public File getRootDirForVideo(Context context) {
        File StorageDir = new File(createRootDirForApp(context) + "/" + AppConfig.file_video_directory + "/");
        if (!StorageDir.exists()) {
            if (!StorageDir.mkdirs()) {
                return null;
            }
        }
        return StorageDir;
    }

    public File getRootDirForMyCreation(Context context) {
        File StorageDir = new File(createRootDirForApp(context) + "/" + AppConfig.file_my_creation + "/");
        if (!StorageDir.exists()) {
            if (!StorageDir.mkdirs()) {
                return null;
            }
        }
        return StorageDir;
    }


    public File getRealPathOfFile(String action, String fileName, Context context) {
        if (AppConfig.post_board_download_action_image.equals(action)) {
            if (createRootDirForApp(context).canWrite()) {
                return new File(getRootDirForImages(context), newFileName(action, fileName + ""));
            } else {
                return new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), context.getString(R.string.app_name) + DateUtils.getyyyyMMddHHmmssDateFormat().format(new Date()) + AppConfig.file_image_extension_type);
            }
        } else if (AppConfig.post_board_download_action_video.equals(action)) {
            if (createRootDirForApp(context).canWrite()) {
                return new File(getRootDirForVideo(context), newFileName(action, fileName + ""));
            } else {
                return new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), context.getString(R.string.app_name) + DateUtils.getyyyyMMddHHmmssDateFormat().format(new Date()) + AppConfig.file_video_extension_type);
            }
        } else if (AppConfig.post_board_download_action_my_creation.equals(action)) {
            if (createRootDirForApp(context).canWrite()) {
                return new File(getRootDirForMyCreation(context), fileName);
            } else {
                return new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), context.getString(R.string.app_name) + DateUtils.getyyyyMMddHHmmssDateFormat().format(new Date()) + AppConfig.file_video_extension_type);
            }
        } else {
            return new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), context.getString(R.string.app_name) + DateUtils.getyyyyMMddHHmmssDateFormat().format(new Date()));
        }
    }

    private String newFileName(String action, String fileName) {
        if (fileName.equals("")) {

        }

        if (AppConfig.post_board_download_action_image.equals(action)) {
            return AppConfig.file_image_intro_type + DateUtils.getyyyyMMddHHmmssDateFormat().format(new Date()) + AppConfig.file_image_extension_type;
        } else if (AppConfig.post_board_download_action_video.equals(action)) {
            return AppConfig.file_video_intro_type + DateUtils.getyyyyMMddHHmmssDateFormat().format(new Date()) + AppConfig.file_video_extension_type;
        } else {
            return "";
        }
    }

    public boolean copyFileFromSourceToDestination(Activity activity,File sourceFileName, File destinationFileName, boolean isDeleteSourceFile) {
        try {
            if (sourceFileName.exists()) {
                FileChannel src = new FileInputStream(sourceFileName).getChannel();
                FileChannel dst = new FileOutputStream(destinationFileName).getChannel();
                dst.transferFrom(src, 0, src.size());
                src.close();
                dst.close();
                if (isDeleteSourceFile) {
                    if (sourceFileName.exists()) {
                        sourceFileName.delete();
                    }
                }
                return true;
            } else {
                Toast.makeText(activity,activity.getResources().getString(R.string.try_again_later), Toast.LENGTH_LONG).show();
                return false;
            }
        } catch (FileNotFoundException ex) {
            Log.d(hashTag, ex.getMessage() + " AND " + ex.getMessage());
            return false;
        } catch (IOException ex) {
            Log.d(hashTag, ex.getMessage() + " AND " + ex.getMessage());
            return false;
        } catch (Exception ex) {
            Log.d(hashTag, ex.getMessage() + " AND " + ex.getMessage());
            return false;
        }
    }
}
/*  @SuppressLint("NewApi")
    public static String getRootDirForApp(Context activity) {
        return Objects.requireNonNull(createRootDirForApp(activity)).getAbsolutePath() + File.separator;
    }*/

//    fun getRealPathFromURI(contentUri: Uri): String {
//        val projection = arrayOf(MediaStore.Images.Media.DATA)
//
//        //This method was deprecated in API level 11
//        //Cursor cursor = managedQuery(contentUri, proj, null, null, null);
//
//        val cursor = activity.getContentResolver().query(contentUri, projection, null, null, null)
////        val cursorLoader = CursorLoader(activity, contentUri, proj, null, null, null)
////        val cursor = cursorLoader.loadInBackground()
//
//        val column_index = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATA)
//        cursor.moveToFirst()
//        return cursor.getString(column_index)
//    }
