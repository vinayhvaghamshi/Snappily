package com.reload.snappily.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.reload.snappily.MainActivity;
import com.reload.snappily.R;
import com.reload.snappily.configs.AppConfig;
import com.reload.snappily.layouts.AllTypeOfViews;
import com.reload.snappily.models.BestWishesPost;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class MainPostBoardAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    public static MainPostBoardAdapter ourInstance;
    private final MainActivity ourContext;
    private final String justName;

    public ArrayList<BestWishesPost.Result> bestWishesPostResults;

    private OnBottomReachedListener onBottomReachedListener;

    @NonNull
    public static MainPostBoardAdapter getInstance(@NotNull MainActivity ourContext, @NotNull String justName) {
        /*if (ourInstance == null) {
            synchronized (MainPostBoardAdapter.class) {
                ourInstance = new MainPostBoardAdapter(ourContext, justName);
            }
        }
        return ourInstance;*/

        return new MainPostBoardAdapter(ourContext, justName);
    }

    private MainPostBoardAdapter(MainActivity ourContext, String justName) {
        this.ourContext = ourContext;
        this.justName = justName;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        switch (viewType) {
            case AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_WESTERN_TYPE:
                return new AllTypeOfViews.textWithMultipleImageWesternStylePostBoardHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_post_board_text_with_multiple_image_western_style, parent, false));

            case AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_OLD_TYPE:
                return new AllTypeOfViews.textWithMultipleImageOldStylePostBoardHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_post_board_text_with_multiple_image_old_style, parent, false));

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_IMAGE_TYPE:
                return new AllTypeOfViews.textWithSingleImagePostBoardHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_post_board_text_with_single_image, parent, false));

            case AppConfig.POST_BOARD_TEXT_ONLY_TYPE:
                return new AllTypeOfViews.textOnlyPostBoardHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_post_board_text_only, parent, false));

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_VIDEO_TYPE:
                return new AllTypeOfViews.textWithSingleVideoPostBoardHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_post_board_text_with_single_video, parent, false), parent);

            case AppConfig.POST_BOARD_TEXT_WITH_WHATS_APP_STORIES_TYPE:
                return new AllTypeOfViews.textWithWhatsAppStoriesPostBoardHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_post_board_text_with_whats_app_stories, parent, false), parent);

            case AppConfig.POST_BOARD_TEXT_WITH_WHATS_APP_STORIES_WESTERN_TYPE:
                return new AllTypeOfViews.textWithWhatsAppStoriesWesternPostBoardHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_post_board_text_with_whats_app_stories_western, parent, false), parent);

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_NATIVE_ADS_NATIVE_FACEBOOK_TYPE:
                return new AllTypeOfViews.textWithSingleNaiveAdsNativeFacebookPostBoardHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_post_board_text_with_single_native_ads_native_facebook, parent, false));

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_H_SCROLL_NATIVE_ADS_NATIVE_FACEBOOK_TYPE:
                return new AllTypeOfViews.textWithSingleHScrollAdsNativeFacebookPostBoardHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_post_board_text_with_single_h_scroll_ads_native_facebook, parent, false));

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_MEDIUM_RECTANGLE_ADS_GOOGLE_TYPE:
                return new AllTypeOfViews.textWithSingleMediumRectangleAdsGooglePostBoardHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_post_board_text_with_single_medium_rectangle_ads_google, parent, false));

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_MEDIUM_RECTANGLE_ADS_GOOGLE_WITH_BANNER_ADS_FACEBOOK_TYPE:
                return new AllTypeOfViews.textWithSingleMediumRectangleAdsGoogleWithBannerAdsFacebookPostBoardHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_post_board_text_with_single_medium_rectangle_ads_google_with_banner_ads_facebook, parent, false));

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_MEDIUM_RECTANGLE_ADS_FACEBOOK_WITH_BANNER_ADS_FACEBOOK_TYPE:
                return new AllTypeOfViews.textWithSingleMediumRectangleAdsFacebookWithBannerAdsFacebookPostBoardHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_post_board_text_with_single_medium_rectangle_ads_facebook_with_banner_ads_facebook, parent, false));

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_NATIVE_ADS_NATIVE_ADVANCED_GOOGLE_TYPE:
                return new AllTypeOfViews.textWithSingleNaiveAdsNativeGooglePostBoardHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_post_board_text_with_single_native_ads_native_advanced_google, parent, false));

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_TEMPLATE_NATIVE_ADS_NATIVE_FACEBOOK_TYPE:
                return new AllTypeOfViews.textWithSingleTemplateAdsNativeFacebookPostBoardHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_post_board_text_with_single_template_ads_native_facebook, parent, false));

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_NEW_ON_TIME_VIDEO_TYPE:
                return new AllTypeOfViews.textWithNewOnTimeVideoPostBoardHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_post_board_text_with_new_on_time_video, parent, false), parent);

            default:
                return new AllTypeOfViews.noLayoutPostBoardHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_post_board_no_layout, parent, false));
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        final BestWishesPost.Result appPost = bestWishesPostResults.get(position);
        switch (appPost.type) {
            case AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_WESTERN_TYPE:
                ((AllTypeOfViews.textWithMultipleImageWesternStylePostBoardHolder) holder).onBindView(this, bestWishesPostResults, appPost, position);
                break;

            case AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_OLD_TYPE:
                ((AllTypeOfViews.textWithMultipleImageOldStylePostBoardHolder) holder).onBindView(this, bestWishesPostResults, appPost, position);
                break;

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_IMAGE_TYPE:
                ((AllTypeOfViews.textWithSingleImagePostBoardHolder) holder).onBindView(this, bestWishesPostResults, appPost, position);
                break;

            case AppConfig.POST_BOARD_TEXT_ONLY_TYPE:
                ((AllTypeOfViews.textOnlyPostBoardHolder) holder).onBindView(this, bestWishesPostResults, appPost, position);
                break;

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_VIDEO_TYPE:
                ((AllTypeOfViews.textWithSingleVideoPostBoardHolder) holder).onBindView(this, bestWishesPostResults, appPost, position);
                break;

            case AppConfig.POST_BOARD_TEXT_WITH_WHATS_APP_STORIES_TYPE:
                ((AllTypeOfViews.textWithWhatsAppStoriesPostBoardHolder) holder).onBindView(this, bestWishesPostResults, appPost, position);
                break;

            case AppConfig.POST_BOARD_TEXT_WITH_WHATS_APP_STORIES_WESTERN_TYPE:
                ((AllTypeOfViews.textWithWhatsAppStoriesWesternPostBoardHolder) holder).onBindView(this, bestWishesPostResults, appPost, position);
                break;

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_NATIVE_ADS_NATIVE_FACEBOOK_TYPE:
                ((AllTypeOfViews.textWithSingleNaiveAdsNativeFacebookPostBoardHolder) holder).onBindView(this, bestWishesPostResults, appPost, position);
                break;

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_H_SCROLL_NATIVE_ADS_NATIVE_FACEBOOK_TYPE:
                ((AllTypeOfViews.textWithSingleHScrollAdsNativeFacebookPostBoardHolder) holder).onBindView(this, bestWishesPostResults, appPost, position);
                break;

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_MEDIUM_RECTANGLE_ADS_GOOGLE_TYPE:
                ((AllTypeOfViews.textWithSingleMediumRectangleAdsGooglePostBoardHolder) holder).onBindView(this, bestWishesPostResults, appPost, position);
                break;

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_MEDIUM_RECTANGLE_ADS_GOOGLE_WITH_BANNER_ADS_FACEBOOK_TYPE:
                ((AllTypeOfViews.textWithSingleMediumRectangleAdsGoogleWithBannerAdsFacebookPostBoardHolder) holder).onBindView(this, bestWishesPostResults, appPost, position);
                break;

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_MEDIUM_RECTANGLE_ADS_FACEBOOK_WITH_BANNER_ADS_FACEBOOK_TYPE:
                ((AllTypeOfViews.textWithSingleMediumRectangleAdsFacebookWithBannerAdsFacebookPostBoardHolder) holder).onBindView(this, bestWishesPostResults, appPost, position);
                break;

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_NATIVE_ADS_NATIVE_ADVANCED_GOOGLE_TYPE:
                ((AllTypeOfViews.textWithSingleNaiveAdsNativeGooglePostBoardHolder) holder).onBindView(this, bestWishesPostResults, appPost, position);
                break;

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_TEMPLATE_NATIVE_ADS_NATIVE_FACEBOOK_TYPE:
                ((AllTypeOfViews.textWithSingleTemplateAdsNativeFacebookPostBoardHolder) holder).onBindView(this, bestWishesPostResults, appPost, position);
                break;

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_NEW_ON_TIME_VIDEO_TYPE:
                ((AllTypeOfViews.textWithNewOnTimeVideoPostBoardHolder) holder).onBindView(this, bestWishesPostResults, appPost, position);
                break;

            default:
                ((AllTypeOfViews.noLayoutPostBoardHolder) holder).onBindView(this, bestWishesPostResults, appPost, position);
        }
    }

    @Override
    public int getItemViewType(int position) {
        final BestWishesPost.Result appPost = bestWishesPostResults.get(position);
        switch (appPost.type) {
            case AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_WESTERN_TYPE:
                return AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_WESTERN_TYPE;

            case AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_OLD_TYPE:
                return AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_OLD_TYPE;

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_IMAGE_TYPE:
                return AppConfig.POST_BOARD_TEXT_WITH_SINGLE_IMAGE_TYPE;

            case AppConfig.POST_BOARD_TEXT_ONLY_TYPE:
                return AppConfig.POST_BOARD_TEXT_ONLY_TYPE;

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_VIDEO_TYPE:
                return AppConfig.POST_BOARD_TEXT_WITH_SINGLE_VIDEO_TYPE;

            case AppConfig.POST_BOARD_TEXT_WITH_WHATS_APP_STORIES_TYPE:
                return AppConfig.POST_BOARD_TEXT_WITH_WHATS_APP_STORIES_TYPE;

            case AppConfig.POST_BOARD_TEXT_WITH_WHATS_APP_STORIES_WESTERN_TYPE:
                return AppConfig.POST_BOARD_TEXT_WITH_WHATS_APP_STORIES_WESTERN_TYPE;

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_NATIVE_ADS_NATIVE_FACEBOOK_TYPE:
                return AppConfig.POST_BOARD_TEXT_WITH_SINGLE_NATIVE_ADS_NATIVE_FACEBOOK_TYPE;

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_H_SCROLL_NATIVE_ADS_NATIVE_FACEBOOK_TYPE:
                return AppConfig.POST_BOARD_TEXT_WITH_SINGLE_H_SCROLL_NATIVE_ADS_NATIVE_FACEBOOK_TYPE;

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_MEDIUM_RECTANGLE_ADS_GOOGLE_TYPE:
                return AppConfig.POST_BOARD_TEXT_WITH_SINGLE_MEDIUM_RECTANGLE_ADS_GOOGLE_TYPE;

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_MEDIUM_RECTANGLE_ADS_GOOGLE_WITH_BANNER_ADS_FACEBOOK_TYPE:
                return AppConfig.POST_BOARD_TEXT_WITH_SINGLE_MEDIUM_RECTANGLE_ADS_GOOGLE_WITH_BANNER_ADS_FACEBOOK_TYPE;

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_MEDIUM_RECTANGLE_ADS_FACEBOOK_WITH_BANNER_ADS_FACEBOOK_TYPE:
                return AppConfig.POST_BOARD_TEXT_WITH_SINGLE_MEDIUM_RECTANGLE_ADS_FACEBOOK_WITH_BANNER_ADS_FACEBOOK_TYPE;

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_NATIVE_ADS_NATIVE_ADVANCED_GOOGLE_TYPE:
                return AppConfig.POST_BOARD_TEXT_WITH_SINGLE_NATIVE_ADS_NATIVE_ADVANCED_GOOGLE_TYPE;

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_TEMPLATE_NATIVE_ADS_NATIVE_FACEBOOK_TYPE:
                return AppConfig.POST_BOARD_TEXT_WITH_SINGLE_TEMPLATE_NATIVE_ADS_NATIVE_FACEBOOK_TYPE;

            case AppConfig.POST_BOARD_TEXT_WITH_SINGLE_NEW_ON_TIME_VIDEO_TYPE:
                return AppConfig.POST_BOARD_TEXT_WITH_SINGLE_NEW_ON_TIME_VIDEO_TYPE;

            default:
                return AppConfig.POST_BOARD_NO_LAYOUT;
        }
    }

    @Override
    public int getItemCount() {
        return bestWishesPostResults.size();
    }

    public void NotifyDataSetChanged() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                MainActivity.ourContext.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        notifyDataSetChanged();
                    }
                });
            }
        }).start();
    }

    public interface OnBottomReachedListener {
        void onBottomReached(int position);
    }

    public void setOnBottomReachedListener(OnBottomReachedListener onBottomReachedListener) {
        this.onBottomReachedListener = onBottomReachedListener;
    }
}
