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
import com.facebook.ads.RewardData;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.S2SRewardedVideoAdListener;
import com.reload.snappily.R;

import java.util.EnumSet;

public class BackgroundRewardedAdsFacebook {
    @SuppressLint("StaticFieldLeak")
    public static BackgroundRewardedAdsFacebook ourInstance;
    private final Context context;
    private InterstitialAd interstitialAd;
    private RewardedVideoAd rewardedVideoAd;

    public static BackgroundRewardedAdsFacebook getInstance(Context context) {
        if (ourInstance == null) {
            ourInstance = new BackgroundRewardedAdsFacebook(context);
        }
        return ourInstance;
    }

    private BackgroundRewardedAdsFacebook(Context context) {
        this.context = context;
        init();
    }

    private void init() {
        AdSettings.setMultiprocessSupportMode(AdSettings.MultiprocessSupportMode.MULTIPROCESS_SUPPORT_MODE_OFF);

        if (rewardedVideoAd != null) {
            rewardedVideoAd.destroy();
            rewardedVideoAd = null;
        }
        rewardedVideoAd = new RewardedVideoAd(context, context.getResources().getString(R.string.interstitial_ads_facebook_load_background_unit_id_Rewarded_3_1));
        rewardedVideoAd.loadAd(true);
        rewardedVideoAd.setRewardData(new RewardData("YOUR_USER_ID", "YOUR_REWARD"));
        rewardedVideoAd.setAdListener(new S2SRewardedVideoAdListener() {
            @Override
            public void onRewardServerFailed() {

            }

            @Override
            public void onRewardServerSuccess() {

            }

            @Override
            public void onRewardedVideoCompleted() {

            }

            @Override
            public void onLoggingImpression(Ad ad) {

            }

            @Override
            public void onRewardedVideoClosed() {

            }

            @Override
            public void onError(Ad ad, AdError adError) {

            }

            @Override
            public void onAdLoaded(Ad ad) {
                if (rewardedVideoAd == null || !rewardedVideoAd.isAdLoaded()) {
                    Log.d("Hidden", "Ad not loaded. Click load to request an ad.");
                } else {
                    rewardedVideoAd.show();
                }
            }

            @Override
            public void onAdClicked(Ad ad) {

            }
        });
    }
}
