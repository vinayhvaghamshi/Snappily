package com.reload.snappily.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.reload.snappily.R;

public class StoryGoogleAds extends RelativeLayout {

    private String hashTag = StoryGoogleAds.class.getSimpleName();

    public StoryGoogleAds(Context context) {
        super(context);
        init(context);
    }

    public StoryGoogleAds(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public StoryGoogleAds(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    @SuppressLint("NewApi")
    public StoryGoogleAds(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    private void init(final Context context) {
        ViewGroup.LayoutParams params = new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        this.setLayoutParams(params);

        /*ProgressBar uProgressBarStoryFacebookAds = new ProgressBar(context);
        uProgressBarStoryFacebookAds.setLayoutParams(new LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        this.addView(uProgressBarStoryFacebookAds);
        uProgressBarStoryFacebookAds.setVisibility(ProgressBar.VISIBLE);*/

        LayoutInflater inflater = LayoutInflater.from(context);
        @SuppressLint("InflateParams")
        View view = inflater.inflate(R.layout.layout_ads_small, null);
        this.addView(view);

        final AdView mAdView = new AdView(context);
        mAdView.setAdSize(AdSize.WIDE_SKYSCRAPER);

        mAdView.setAdUnitId(context.getResources().getString(R.string.ads_unit_id_of_story_google_ads));

        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.adView);
        frameLayout.addView(mAdView);
        //        AdRequest adRequest = new AdRequest.Builder().build();
        //        mAdView.loadAd(adRequest);

        //        final AdView mAdView = (AdView) view.findViewById(R.id.adView);

        //        mAdView.setAdSize(AdSize.BANNER);

        //        Log.d("getAdsID", getSmallBannerAdsID(context) + "");
        //        mAdView.setAdUnitId(getSmallBannerAdsID(context));

        MobileAds.initialize(context, context.getResources().getString(R.string.adMob_app_id));

        final AdRequest adRequest = new AdRequest.Builder().build();
        mAdView.loadAd(adRequest);
        mAdView.setAdListener(new AdListener() {

            @Override
            public void onAdClosed() {
                super.onAdClosed();
                mAdView.setVisibility(AdView.VISIBLE);
                mAdView.loadAd(adRequest);
            }

            @Override
            public void onAdFailedToLoad(int i) {
                super.onAdFailedToLoad(i);
                mAdView.setVisibility(AdView.VISIBLE);
                mAdView.loadAd(adRequest);
            }

            @Override
            public void onAdLeftApplication() {
                mAdView.loadAd(adRequest);
                super.onAdLeftApplication();
            }

            @Override
            public void onAdOpened() {
                super.onAdOpened();
            }

            @Override
            public void onAdLoaded() {
                super.onAdLoaded();
                mAdView.setVisibility(AdView.VISIBLE);
            }

            /*@Override
            public void onAdClicked() {
                mAdView.loadAd(adRequest);
                super.onAdClicked();
            }

            @Override
            public void onAdImpression() {
                mAdView.loadAd(adRequest);
                super.onAdImpression();
            }*/
        });
    }
}