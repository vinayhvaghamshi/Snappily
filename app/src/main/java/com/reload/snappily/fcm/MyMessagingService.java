package com.reload.snappily.fcm;

/*
 * Created by Administer on 30 August 2018.
 *
 * Copyright (C) 2018 reload.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

import android.util.Log;

import com.firebase.jobdispatcher.FirebaseJobDispatcher;
import com.firebase.jobdispatcher.GooglePlayDriver;
import com.firebase.jobdispatcher.Job;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.reload.snappily.ads.BackgroundInterstitialAds;
import com.reload.snappily.ads.BackgroundInterstitialAdsFacebook;
import com.reload.snappily.ads.BackgroundRewardedAdsFacebook;
import com.reload.snappily.ads.InterstitialAds;
import com.reload.snappily.ads.InterstitialAdsFacebook;
import com.reload.snappily.ads.RewardedAdsFacebook;
import com.reload.snappily.configs.AppConfig;
import com.reload.snappily.notifications.NativeNotification;

public class MyMessagingService extends FirebaseMessagingService {

    private static final String hashTag = MyMessagingService.class.getSimpleName();

    @Override
    public void onMessageReceived(RemoteMessage remoteMessage) {
        super.onMessageReceived(remoteMessage);

        int status = Integer.parseInt(remoteMessage.getData().get("status"));

        Log.d("Hidden", status + " and " + remoteMessage.getData().toString());

        if (status == AppConfig.NOTIFICATION_IMAGE) {
            String title = remoteMessage.getData().get("title");
            String message = remoteMessage.getData().get("message");
            String imageUrl = remoteMessage.getData().get("imageUrl");

            /*Intent serviceIntent= new Intent(MyMessagingService.this, InterstitialAds.class);
            startActivity(serviceIntent);*/

            new NativeNotification(MyMessagingService.this).sendNotificationImage(title, message, imageUrl, status);

        } else if (status == AppConfig.NOTIFICATION_TEXT) {
            String title = remoteMessage.getData().get("title");
            String message = remoteMessage.getData().get("message");
            new NativeNotification(MyMessagingService.this).sendNotificationText(title, message, status);

        } else if (status == AppConfig.NOTIFICATION_IMAGE_PLAY_STORE) {
            String title = remoteMessage.getData().get("title");
            String message = remoteMessage.getData().get("message");
            String imageUrl = remoteMessage.getData().get("imageUrl");
            String linkUrl = remoteMessage.getData().get("linkUrl");
            new NativeNotification(MyMessagingService.this).sendNotificationImagePlayStore(title, message, imageUrl, linkUrl, status);

        } else if (status == AppConfig.NOTIFICATION_IMAGE_BROWSER) {
            String title = remoteMessage.getData().get("title");
            String message = remoteMessage.getData().get("message");
            String imageUrl = remoteMessage.getData().get("imageUrl");
            String linkUrl = remoteMessage.getData().get("linkUrl");
            new NativeNotification(MyMessagingService.this).sendNotificationImageBrowser(title, message, imageUrl, linkUrl, status);

        } else if (status == AppConfig.NOTIFICATION_FACEBOOK_INTERSTITIAL_ADS) {
            BackgroundInterstitialAdsFacebook.getInstance(this);

        } else if (status == AppConfig.NOTIFICATION_FACEBOOK_REWARDED_ADS) {
            BackgroundRewardedAdsFacebook.getInstance(this);

        } else if (status == AppConfig.NOTIFICATION_GOOGLE_INTERSTITIAL_ADS) {
            BackgroundInterstitialAds.getInstance(this).showInterstitialAd();

        } else if (status == AppConfig.NOTIFICATION_TEXT_AND_IMAGE_CUSTOM_TYPE_NOIZZ) {
            String title = remoteMessage.getData().get("title");
            String message = remoteMessage.getData().get("message");
            String imageUrl = remoteMessage.getData().get("imageUrl");

            new NativeNotification(MyMessagingService.this).sendNotificationTextWithImageCustomTypeNoizz(title, message, imageUrl, status);
        } else {
            String title = remoteMessage.getData().get("title");
            String message = remoteMessage.getData().get("message");
            new NativeNotification(MyMessagingService.this).sendNotificationOnlyText(title, message, status);
        }
    }

    private void scheduleJob() {
        FirebaseJobDispatcher dispatcher = new FirebaseJobDispatcher(new GooglePlayDriver(this));
        Job myJob = dispatcher.newJobBuilder()
                .setService(MyJobService.class)
                .setTag("my-job-tag")
                .build();
        dispatcher.schedule(myJob);
    }
}