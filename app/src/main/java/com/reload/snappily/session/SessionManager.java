package com.reload.snappily.session;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;

import com.reload.snappily.R;
import com.reload.snappily.configs.AppConfig;

import java.util.HashMap;

public class SessionManager {
    private static SessionManager ourInstance;
    private final SharedPreferences mSharedPref;
    private final SharedPreferences.Editor mEditor;

    public static SessionManager getInstance(Context context) {
        if (ourInstance == null) {
            ourInstance = new SessionManager(context);
        }
        return ourInstance;
    }

    @SuppressLint("CommitPrefEdits")
    private SessionManager(Context context) {
        mSharedPref = context.getSharedPreferences(context.getResources().getString(R.string.app_name), Context.MODE_PRIVATE);
        mEditor = mSharedPref.edit();
    }

    public void createLoginSession(long _id, String display_name, String phone_number, String email_id, String user_uid, String photo_url) {
        mEditor.putBoolean(AppConfig.IS_LOGIN, true);
        mEditor.putLong(AppConfig.KEY_ID, _id);
        mEditor.putString(AppConfig.KEY_DISPLAY_NAME, display_name);
        mEditor.putString(AppConfig.KEY_NUMBER, phone_number);
        mEditor.putString(AppConfig.KEY_EMAIL, email_id);
        mEditor.putString(AppConfig.KEY_USER_UID, user_uid);
        mEditor.putString(AppConfig.KEY_PHOTO_URL, photo_url);
        mEditor.commit();
    }

    public void createSessionForWhatsAppScan(Boolean whatsAppScanStatus) {
        mEditor.putBoolean(AppConfig.whats_app_scan, whatsAppScanStatus);
        mEditor.commit();
    }

    public HashMap<String, Boolean> getSessionForMediaScan() {
        HashMap<String, Boolean> user = new HashMap<String, Boolean>();
        user.put(AppConfig.whats_app_scan, mSharedPref.getBoolean(AppConfig.whats_app_scan, false));
        return user;
    }

    public long getUserId() {
        return  mSharedPref.getLong(AppConfig.KEY_ID, 0);
    }

    public String getProfilePhotoUrl() {
        return  mSharedPref.getString(AppConfig.KEY_PHOTO_URL, "");
    }

    public HashMap<String, String> getUserDetails() {
        HashMap<String, String> user = new HashMap<String, String>();
        user.put(AppConfig.KEY_ID, String.valueOf(mSharedPref.getLong(AppConfig.KEY_ID, 0)));
        user.put(AppConfig.KEY_DISPLAY_NAME, mSharedPref.getString(AppConfig.KEY_DISPLAY_NAME, null));
        user.put(AppConfig.KEY_NUMBER, mSharedPref.getString(AppConfig.KEY_NUMBER, null));
        user.put(AppConfig.KEY_EMAIL, mSharedPref.getString(AppConfig.KEY_EMAIL, null));
        user.put(AppConfig.KEY_USER_UID, mSharedPref.getString(AppConfig.KEY_USER_UID, null));
        user.put(AppConfig.KEY_PHOTO_URL, mSharedPref.getString(AppConfig.KEY_PHOTO_URL, null));
        return user;
    }

    public void logoutUser() {
        mEditor.clear();
        mEditor.commit();
    }

    public boolean isLoggedIn() {
        return mSharedPref.getBoolean(AppConfig.IS_LOGIN, false);
    }
}
