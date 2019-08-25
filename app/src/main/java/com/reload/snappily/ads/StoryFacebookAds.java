package com.reload.snappily.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;

import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.AdListener;
import com.facebook.ads.AdSize;
import com.facebook.ads.AdView;
import com.reload.snappily.R;

public class StoryFacebookAds extends RelativeLayout {
    private AdView rectangleAdView;
    private String hashTag = StoryFacebookAds.class.getSimpleName();

    public StoryFacebookAds(Context context) {
        super(context);
        init(context);
    }

    public StoryFacebookAds(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public StoryFacebookAds(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    @SuppressLint("NewApi")
    public StoryFacebookAds(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        init(context);
    }

    private void init(final Context context) {
        ViewGroup.LayoutParams params = new LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        this.setLayoutParams(params);
        this.setBackgroundColor(context.getResources().getColor(R.color.colorBlack));
        this.setGravity(Gravity.CENTER);

        ProgressBar uProgressBarStoryFacebookAds = new ProgressBar(context);
        uProgressBarStoryFacebookAds.setLayoutParams(new LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        this.addView(uProgressBarStoryFacebookAds);
        uProgressBarStoryFacebookAds.setVisibility(ProgressBar.VISIBLE);

        if (rectangleAdView != null) {
            rectangleAdView.destroy();
            rectangleAdView = null;
        }

        // Create a banner's ad view with a unique placement ID (generate your own on the Facebook
        // app settings). Use different ID for each ad placement in your app.
        rectangleAdView = new AdView(context, "YOUR_PLACEMENT_ID",
                AdSize.RECTANGLE_HEIGHT_250);

        // Reposition the ad and add it to the view hierarchy.
//        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.adView);
//        frameLayout.addView(mAdView);
        this.addView(rectangleAdView);

        // Set a listener to get notified on changes or when the user interact with the ad.
        rectangleAdView.setAdListener(new AdListener() {
            @Override
            public void onError(Ad ad, AdError error) {
                Log.d(hashTag, error.getErrorMessage() + " AND " + error.toString());
            }

            @Override
            public void onAdLoaded(Ad ad) {
                uProgressBarStoryFacebookAds.setVisibility(ProgressBar.GONE);
                Log.d(hashTag, ad.getPlacementId() + " AND " + ad.toString());
            }

            @Override
            public void onAdClicked(Ad ad) {
                Log.d(hashTag, ad.getPlacementId() + " AND " + ad.toString());
            }

            @Override
            public void onLoggingImpression(Ad ad) {
                uProgressBarStoryFacebookAds.setVisibility(ProgressBar.GONE);
                Log.d(hashTag, "onLoggingImpression");
            }
        });

        // Initiate a request to load an ad.
        rectangleAdView.loadAd();
    }
}
