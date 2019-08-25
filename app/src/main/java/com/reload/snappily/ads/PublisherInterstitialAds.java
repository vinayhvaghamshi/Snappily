package com.reload.snappily.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.InterstitialAd;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.doubleclick.PublisherAdRequest;
import com.google.android.gms.ads.doubleclick.PublisherInterstitialAd;
import com.reload.snappily.R;

public class PublisherInterstitialAds {
    @SuppressLint("StaticFieldLeak")
    public static PublisherInterstitialAds ourInstance;
    private final Context context;
    private PublisherInterstitialAd interstitialAd;
    private String hashTag = InterstitialAds.class.getSimpleName();

    public static PublisherInterstitialAds getInstance(Context context) {
        if (ourInstance == null) {
            ourInstance = new PublisherInterstitialAds(context);
        }
        return ourInstance;
    }

    private PublisherInterstitialAds(Context context) {
        this.context = context;
        init();
    }

    public void showInterstitialAd() {
        // Show the ad if it's ready. Otherwise toast and restart the game.
        if (interstitialAd != null && interstitialAd.isLoaded()) {
            interstitialAd.show();
        } else {
            Log.d(hashTag, "Ads - Ad did not load");
            if (!interstitialAd.isLoaded()) {
                PublisherAdRequest adRequest = new PublisherAdRequest.Builder().build();
                interstitialAd.loadAd(adRequest);
            }
        }
    }

    private void init() {
        // Create the InterstitialAd and set the adUnitId.
        interstitialAd = new PublisherInterstitialAd(context);
        // Defined in res/values/strings.xml
        interstitialAd.setAdUnitId(context.getResources().getString(R.string.interstitial_ads_load_background_unit_id));

        if (!interstitialAd.isLoaded()) {
            PublisherAdRequest adRequest = new PublisherAdRequest.Builder().build();
            interstitialAd.loadAd(adRequest);
        }

        interstitialAd.setAdListener(new AdListener() {
            @Override
            public void onAdClosed() {
                Log.d(hashTag, "onAdClosed - startGame");
            }

            @Override
            public void onAdLoaded() {
                Log.d(hashTag, "onAdLoaded - adIsLoading");
            }

            @Override
            public void onAdFailedToLoad(int errorCode) {
                Log.d(hashTag, "onAdFailedToLoad - adIsLoading");
            }
        });
    }
}