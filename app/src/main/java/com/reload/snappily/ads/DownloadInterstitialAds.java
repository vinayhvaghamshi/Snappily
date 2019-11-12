package com.reload.snappily.ads;

/*
 * Created by Administer on 04 August 2018.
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

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.InterstitialAd;
import com.google.android.gms.ads.MobileAds;
import com.reload.snappily.R;

public class DownloadInterstitialAds {
    @SuppressLint("StaticFieldLeak")
    public static DownloadInterstitialAds ourInstance;
    private final Context context;
    private InterstitialAd mInterstitialAd;

    public static DownloadInterstitialAds getInstance(Context context) {
        if (ourInstance == null) {
            ourInstance = new DownloadInterstitialAds(context);
        }
        return ourInstance;
    }

    private DownloadInterstitialAds(Context context) {
        this.context = context;
        init();
    }

    public void showInterstitialAd() {
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            @Override
            public void run() {
                if (mInterstitialAd != null && mInterstitialAd.isLoaded()) {
                    mInterstitialAd.show();
                    mInterstitialAd.show();
                } else {
                    loadInterstitialAd();
                }
            }
        });
    }

    private void init() {
        MobileAds.initialize(context, context.getResources().getString(R.string.adMob_app_id));

        mInterstitialAd = new InterstitialAd(context);
//        mInterstitialAd.setAdUnitId(context.getResources().getString(R.string.interstitial_ad_unit_id));

        mInterstitialAd.setAdUnitId(context.getResources().getString(R.string.interstitial_ads_load_background_unit_id));

        mInterstitialAd.setAdListener(new AdListener() {

            @Override
            public void onAdClosed() {
                super.onAdClosed();
            }

            @Override
            public void onAdFailedToLoad(int i) {
                super.onAdFailedToLoad(i);
            }

            @Override
            public void onAdLeftApplication() {
                init();
                super.onAdLeftApplication();
            }

            @Override
            public void onAdOpened() {
                super.onAdOpened();
            }

            @Override
            public void onAdLoaded() {
                super.onAdLoaded();
                showInterstitialAd();
            }

            @Override
            public void onAdClicked() {
                init();
                super.onAdClicked();
            }

            @Override
            public void onAdImpression() {
                init();
                super.onAdImpression();
            }
        });
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            @Override
            public void run() {
                loadInterstitialAd();
            }
        });
    }

    private void loadInterstitialAd() {
        if (!mInterstitialAd.isLoading() && !mInterstitialAd.isLoaded()) {
            AdRequest adRequest = new AdRequest.Builder().build();
            new Handler(Looper.getMainLooper()).post(new Runnable() {
                @Override
                public void run() {
                    mInterstitialAd.loadAd(adRequest);
                }
            });
        }
    }
}