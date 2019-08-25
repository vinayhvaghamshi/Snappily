package com.reload.snappily.ads;

import android.annotation.SuppressLint;
import android.content.Context;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.InterstitialAd;
import com.google.android.gms.ads.MobileAds;
import com.reload.snappily.R;

public class StoryGoogleInterstitialAds {
    @SuppressLint("StaticFieldLeak")
    public static StoryGoogleInterstitialAds ourInstance;
    private final Context context;
    private InterstitialAd mInterstitialAd;
    private String hashTag = InterstitialAds.class.getSimpleName();

    public static StoryGoogleInterstitialAds getInstance(Context context) {
        if (ourInstance == null) {
            ourInstance = new StoryGoogleInterstitialAds(context);
        }
        return ourInstance;
    }

    private StoryGoogleInterstitialAds(Context context) {
        this.context = context;
        init();
    }

    public void showInterstitialAd() {
        if (mInterstitialAd != null && mInterstitialAd.isLoaded()) {
            mInterstitialAd.show();
            mInterstitialAd.show();
        } else {
            AdRequest adRequest = new AdRequest.Builder().build();
            mInterstitialAd.loadAd(adRequest);
        }
    }

    private void init() {
        MobileAds.initialize(context, context.getResources().getString(R.string.adMob_app_id));
        mInterstitialAd = new InterstitialAd(context);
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
    }
}