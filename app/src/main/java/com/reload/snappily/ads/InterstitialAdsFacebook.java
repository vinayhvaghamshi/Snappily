package com.reload.snappily.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;

import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.AdSettings;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdListener;
import com.reload.snappily.R;

import java.util.EnumSet;

public class InterstitialAdsFacebook {
    @SuppressLint("StaticFieldLeak")
    public static InterstitialAdsFacebook ourInstance;
    private final Context context;
    private InterstitialAd interstitialAd;

    public static InterstitialAdsFacebook getInstance(Context context) {
        if (ourInstance == null) {
            ourInstance = new InterstitialAdsFacebook(context);
        }
        return ourInstance;
    }

    private InterstitialAdsFacebook(Context context) {
        this.context = context;
        init();
    }

    private void init() {
        AdSettings.setMultiprocessSupportMode(AdSettings.MultiprocessSupportMode.MULTIPROCESS_SUPPORT_MODE_OFF);

        interstitialAd = new InterstitialAd(context, context.getResources().getString(R.string.interstitial_ads_facebook_load_background_unit_id_Interstitial_3_1));
        interstitialAd.loadAd(EnumSet.of(CacheFlag.VIDEO));
        interstitialAd.setAdListener(new InterstitialAdListener() {
            @Override
            public void onInterstitialDisplayed(Ad ad) {
                Log.d("Hidden", "Interstitial Displayed");
            }

            @Override
            public void onInterstitialDismissed(Ad ad) {
                interstitialAd.destroy();
                interstitialAd = null;
                Log.d("Hidden", "Interstitial Dismissed");
            }

            @Override
            public void onError(Ad ad, AdError adError) {
                Log.d("Hidden", "Interstitial ad failed to load: " + adError.getErrorMessage());
            }

            @Override
            public void onAdLoaded(Ad ad) {
                if (ad == interstitialAd) {
                    Log.d("Hidden", "AdLoaded");
                    interstitialAd.show();
                }
            }

            @Override
            public void onAdClicked(Ad ad) {
                Log.d("Hidden", "Interstitial Clicked");
            }

            @Override
            public void onLoggingImpression(Ad ad) {
                Log.d("Hidden", "Logging Impression");
            }
        });
    }
}
