package com.reload.snappily.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.reload.snappily.MainActivity;
import com.reload.snappily.R;

public class GalleryPostSingleMediumRectangleGoogleAds extends RelativeLayout {

    private String hashTag = GalleryPostSingleMediumRectangleGoogleAds.class.getSimpleName();
    private AdRequest adRequest;

    public GalleryPostSingleMediumRectangleGoogleAds(Context context) {
        super(context);
        init(context);
    }

    public GalleryPostSingleMediumRectangleGoogleAds(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public GalleryPostSingleMediumRectangleGoogleAds(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    @SuppressLint("NewApi")
    public GalleryPostSingleMediumRectangleGoogleAds(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    @SuppressLint("NewApi")
    private void init(final Context context) {
        ViewGroup.LayoutParams params = new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        GalleryPostSingleMediumRectangleGoogleAds.this.setLayoutParams(params);

        LayoutInflater inflater = LayoutInflater.from(context);
        @SuppressLint("InflateParams")
        View view = inflater.inflate(R.layout.layout_ads_small, null);
        GalleryPostSingleMediumRectangleGoogleAds.this.addView(view);

        /*new Thread() {
            private AdRequest adRequest;

            @Override
            public void run() {*/
                final AdView mAdView = new AdView(context);
                mAdView.setAdSize(AdSize.MEDIUM_RECTANGLE);

                mAdView.setAdUnitId(context.getResources().getString(R.string.ads_unit_id_of_story_google_ads));

                ProgressBar uProgressBarStoryFacebookAds = (ProgressBar) view.findViewById(R.id.progressBar);
                uProgressBarStoryFacebookAds.setVisibility(ProgressBar.VISIBLE);

                FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.adView);

                MainActivity.ourContext.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        frameLayout.addView(mAdView);

                        MobileAds.initialize(context, context.getResources().getString(R.string.adMob_app_id));

                        adRequest = new AdRequest.Builder().build();
                        mAdView.loadAd(adRequest);
                    }
                });

                mAdView.setAdListener(new AdListener() {
                    @Override
                    public void onAdClosed() {
                        super.onAdClosed();
                        mAdView.setVisibility(AdView.VISIBLE);
                        /*MainActivity.ourContext.runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                mAdView.loadAd(adRequest);
                            }
                        });*/
                    }

                    @Override
                    public void onAdFailedToLoad(int i) {
                        super.onAdFailedToLoad(i);
                        mAdView.setVisibility(AdView.VISIBLE);
                        /*MainActivity.ourContext.runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                mAdView.loadAd(adRequest);
                            }
                        });*/
                    }

                    @Override
                    public void onAdLeftApplication() {
                        super.onAdLeftApplication();
                        /*MainActivity.ourContext.runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                mAdView.loadAd(adRequest);
                            }
                        });*/
                    }

                    @Override
                    public void onAdOpened() {
                        super.onAdOpened();
                        /*MainActivity.ourContext.runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                mAdView.loadAd(adRequest);
                            }
                        });*/
                    }

                    @Override
                    public void onAdLoaded() {
                        super.onAdLoaded();
                        mAdView.setVisibility(AdView.VISIBLE);
//                        uProgressBarStoryFacebookAds.setVisibility(ProgressBar.GONE);
                        /*MainActivity.ourContext.runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                mAdView.loadAd(adRequest);
                            }
                        });*/
                    }

                    @Override
                    public void onAdClicked() {
                        super.onAdClicked();
                        MainActivity.ourContext.runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                mAdView.loadAd(adRequest);
                            }
                        });
                    }

                    @Override
                    public void onAdImpression() {
                        super.onAdImpression();
                        /*MainActivity.ourContext.runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                mAdView.loadAd(adRequest);
                            }
                        });*/
                    }
                });
            /*}
        }.start();*/
    }
}
    /*final com.google.android.gms.ads.doubleclick.PublisherAdView publisherAdView = new com.google.android.gms.ads.doubleclick.PublisherAdView(context);
                publisherAdView.setAdUnitId(context.getResources().getString(R.string.ads_unit_id_of_story_google_ads));
                        publisherAdView.setAdSizes(AdSize.FLUID);
                        PublisherAdRequest publisherAdRequest = new PublisherAdRequest.Builder().build();

                        ViewGroup.LayoutParams params = new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
                        publisherAdView.setLayoutParams(params);

                        MainActivity.ourContext.runOnUiThread(new Runnable() {
@Override
public void run() {
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.adView);

        publisherAdView.loadAd(publisherAdRequest);

        ViewGroup.LayoutParams layoutParams = publisherAdView.getLayoutParams();
final float scale = getResources().getDisplayMetrics().density;
        layoutParams.width = (int) (200 * scale + 0.5f);
        publisherAdView.setLayoutParams(layoutParams);
        frameLayout.addView(publisherAdView);
        }
        });*/