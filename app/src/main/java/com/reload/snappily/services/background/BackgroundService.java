package com.reload.snappily.services.background;

import android.app.Activity;
import android.app.IntentService;
import android.content.Intent;
import android.util.Log;

import androidx.annotation.Nullable;

import com.reload.snappily.ads.InterstitialAds;
import com.reload.snappily.fcm.MyMessagingService;

public class BackgroundService  extends IntentService {
    public static final String ACTION="ke.co.appslab.androidbackgroundservices.Receivers.ResponseBroadcastReceiver";

    // Must create a default constructor
    public BackgroundService() {
        // Used to name the worker thread, important only for debugging.
        super("backgroundService");
    }

    @Override
    protected void onHandleIntent(@Nullable Intent intent) {
        // This describes what will happen when service is triggered
        Log.d("Hidden","Service running");
        Log.i("backgroundService","Service running");

//        InterstitialAds.getInstance1(BackgroundService.this,"okk").showInterstitialAd();

        //create a broadcast to send the toast message
       /* Intent toastIntent= new Intent(ACTION);
        toastIntent.putExtra("resultCode", Activity.RESULT_OK);
        toastIntent.putExtra("toastMessage","I'M running after ever 15 minutes");
        sendBroadcast(toastIntent);*/

    }
}
