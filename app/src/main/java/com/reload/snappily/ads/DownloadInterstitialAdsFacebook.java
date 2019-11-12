package com.reload.snappily.ads;

import android.annotation.SuppressLint;
import android.content.Context;

import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.AdSettings;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdListener;
import com.google.android.exoplayer2.offline.Download;
import com.reload.snappily.R;

import java.util.EnumSet;

public class DownloadInterstitialAdsFacebook {
    @SuppressLint("StaticFieldLeak")
    public static DownloadInterstitialAdsFacebook ourInstance;
    private final Context context;
    private InterstitialAd interstitialAd;

    public static DownloadInterstitialAdsFacebook getInstance(Context context) {
        if (ourInstance == null) {
            ourInstance = new DownloadInterstitialAdsFacebook(context);
        }
        return ourInstance;
    }

    private DownloadInterstitialAdsFacebook(Context context) {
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

            }

            @Override
            public void onInterstitialDismissed(Ad ad) {
                interstitialAd.destroy();
                interstitialAd = null;
            }

            @Override
            public void onError(Ad ad, AdError adError) {
                DownloadInterstitialAds.getInstance(context).showInterstitialAd();
            }

            @Override
            public void onAdLoaded(Ad ad) {
                if (ad == interstitialAd) {
                    interstitialAd.show();
                }
            }

            @Override
            public void onAdClicked(Ad ad) {

            }

            @Override
            public void onLoggingImpression(Ad ad) {

            }
        });
    }
}
