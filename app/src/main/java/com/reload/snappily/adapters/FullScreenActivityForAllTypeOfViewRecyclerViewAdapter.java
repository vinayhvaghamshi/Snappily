package com.reload.snappily.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.reload.snappily.FullScreenActivityForStoryAllTypeOfView;
import com.reload.snappily.R;
import com.reload.snappily.configs.AppConfig;
import com.reload.snappily.layouts.AllTypeOfViews;
import com.reload.snappily.models.AppFullScreenTypeOfView;

import java.util.ArrayList;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class FullScreenActivityForAllTypeOfViewRecyclerViewAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static FullScreenActivityForAllTypeOfViewRecyclerViewAdapter ourInstance;
    public int position;
    private FullScreenActivityForStoryAllTypeOfView mContext;
    private ArrayList<AppFullScreenTypeOfView> appFullScreenTypeOfViews;

    public static FullScreenActivityForAllTypeOfViewRecyclerViewAdapter getInstance(FullScreenActivityForStoryAllTypeOfView mContext, ArrayList<AppFullScreenTypeOfView> appFullScreenTypeOfViews) {
        if (ourInstance == null) {
            ourInstance = new FullScreenActivityForAllTypeOfViewRecyclerViewAdapter(mContext, appFullScreenTypeOfViews);
        }
        return ourInstance;
    }

    private FullScreenActivityForAllTypeOfViewRecyclerViewAdapter(FullScreenActivityForStoryAllTypeOfView mContext, ArrayList<AppFullScreenTypeOfView> appFullScreenTypeOfViews) {
        this.mContext = mContext;
        this.appFullScreenTypeOfViews = appFullScreenTypeOfViews;
    }


    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        switch (viewType) {
            case AppConfig.full_screen_story_for_picture:
                return new AllTypeOfViews.FullScreenStoryForPictureHolder(parent, LayoutInflater.from(FullScreenActivityForStoryAllTypeOfView.ourContext).inflate(R.layout.layout_full_screen_story_for_picture, parent, false));

            case AppConfig.full_screen_story_for_video:
                return new AllTypeOfViews.FullScreenStoryForVideoHolder(parent,LayoutInflater.from(FullScreenActivityForStoryAllTypeOfView.ourContext).inflate(R.layout.layout_full_screen_story_for_video, parent, false));

            case AppConfig.story_for_interstitial_ad_google:
                return new AllTypeOfViews.FullScreenStoryForInterstitialAdsGoogleHolder(LayoutInflater.from(FullScreenActivityForStoryAllTypeOfView.ourContext).inflate(R.layout.layout_full_screen_story_for_interstitial_ad_google, parent, false));

            case AppConfig.story_for_interstitial_ad_facebook:
                return new AllTypeOfViews.FullScreenStoryForInterstitialAdsFacebookHolder(LayoutInflater.from(FullScreenActivityForStoryAllTypeOfView.ourContext).inflate(R.layout.layout_full_screen_story_for_interstitial_ad_facebook, parent, false));

            case AppConfig.story_for_medium_rectangle_ads_google:
                return new AllTypeOfViews.FullScreenStoryForMediumRectangleAdsFacebookHolder(LayoutInflater.from(FullScreenActivityForStoryAllTypeOfView.ourContext).inflate(R.layout.layout_full_screen_story_for_medium_rectangle_ads_google, parent, false));

            case AppConfig.story_for_wide_skyscraper_ads_google:
                return new AllTypeOfViews.FullScreenStoryForMediumRectangleAdsFacebookHolder(LayoutInflater.from(FullScreenActivityForStoryAllTypeOfView.ourContext).inflate(R.layout.layout_full_screen_story_for_wide_skyscraper_ads_google, parent, false));

            default:
                return new AllTypeOfViews.FullScreenStoryForDefaultAdsHolder(LayoutInflater.from(FullScreenActivityForStoryAllTypeOfView.ourContext).inflate(R.layout.layout_full_screen_default_ads, parent, false));
        }
    }


    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        AppFullScreenTypeOfView object = appFullScreenTypeOfViews.get(position);
        switch (object.type) {
            case AppConfig.full_screen_story_for_picture:
                ((AllTypeOfViews.FullScreenStoryForPictureHolder) holder).onBindView(this, object, position);
                break;

            case AppConfig.full_screen_story_for_video:
                ((AllTypeOfViews.FullScreenStoryForVideoHolder) holder).onBindView(this, object, position);
                break;

            case AppConfig.story_for_interstitial_ad_google:
                ((AllTypeOfViews.FullScreenStoryForInterstitialAdsGoogleHolder) holder).onBindView(this, object, position);
                break;

            case AppConfig.story_for_interstitial_ad_facebook:
                ((AllTypeOfViews.FullScreenStoryForInterstitialAdsFacebookHolder) holder).onBindView(this, object, position);
                break;

            case AppConfig.story_for_medium_rectangle_ads_google:
                ((AllTypeOfViews.FullScreenStoryForMediumRectangleAdsFacebookHolder) holder).onBindView(this, object, position);
                break;

            case AppConfig.story_for_wide_skyscraper_ads_google:
                ((AllTypeOfViews.FullScreenStoryForMediumRectangleAdsFacebookHolder) holder).onBindView(this, object, position);
                break;

            default:
                ((AllTypeOfViews.FullScreenStoryForDefaultAdsHolder) holder).onBindView(this, object, position);
        }
    }


    @Override
    public int getItemViewType(int position) {
        AppFullScreenTypeOfView object = appFullScreenTypeOfViews.get(position);
        switch (object.type) {
            case AppConfig.full_screen_story_for_picture:
                return AppConfig.full_screen_story_for_picture;

            case AppConfig.full_screen_story_for_video:
                return AppConfig.full_screen_story_for_video;

            case AppConfig.story_for_interstitial_ad_google:
                return AppConfig.story_for_interstitial_ad_google;

            case AppConfig.story_for_interstitial_ad_facebook:
                return AppConfig.story_for_interstitial_ad_facebook;

            case AppConfig.story_for_medium_rectangle_ads_google:
                return AppConfig.story_for_medium_rectangle_ads_google;

            case AppConfig.story_for_wide_skyscraper_ads_google:
                return AppConfig.story_for_wide_skyscraper_ads_google;

            default:
                return AppConfig.story_for_default_ads;
        }
    }

    @Override
    public int getItemCount() {
        return appFullScreenTypeOfViews.size();
    }
}
