package com.reload.snappily.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.reload.snappily.GalleryWishesFullScreenOnlyVideoActivity;
import com.reload.snappily.MainActivity;
import com.reload.snappily.R;
import com.reload.snappily.configs.AppConfig;
import com.reload.snappily.layouts.AllTypeOfViews;
import com.reload.snappily.models.GalleryWishesPost;

import java.util.ArrayList;

public class GalleryWishesFullScreenOnlyVideoAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private final GalleryWishesFullScreenOnlyVideoActivity ourContext;
    private final ArrayList<GalleryWishesPost.Result> appGalleryWishesFullScreenPosts;

    public static GalleryWishesFullScreenOnlyVideoAdapter getInstance(GalleryWishesFullScreenOnlyVideoActivity ourContext, ArrayList<GalleryWishesPost.Result> appGalleryWishesFullScreenPosts, String justName) {
        return new GalleryWishesFullScreenOnlyVideoAdapter(ourContext, appGalleryWishesFullScreenPosts, justName);
    }

    private GalleryWishesFullScreenOnlyVideoAdapter(GalleryWishesFullScreenOnlyVideoActivity ourContext, ArrayList<GalleryWishesPost.Result> appGalleryWishesFullScreenPosts, String justName) {
        this.ourContext = ourContext;
        this.appGalleryWishesFullScreenPosts = appGalleryWishesFullScreenPosts;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        switch (viewType) {
            case AppConfig.gallery_post_description_with_single_video:
                return new AllTypeOfViews.GalleryWishesFullScreenSingleVideoPostHolder(LayoutInflater.from(GalleryWishesFullScreenOnlyVideoActivity.ourContext).inflate(R.layout.layout_gallery_wishes_full_screen_single_video, parent, false));

            case AppConfig.gallery_post_description_with_single_mv:
                return new AllTypeOfViews.GalleryWishesFullScreenSingleMVPostHolder(LayoutInflater.from(GalleryWishesFullScreenOnlyVideoActivity.ourContext).inflate(R.layout.layout_gallery_wishes_full_screen_single_mv, parent, false));

            case AppConfig.gallery_post_description_with_single_native_ads_native_facebook:
                return new AllTypeOfViews.GalleryWishesFullScreenSingleNativeAdsFacebookPostHolder(LayoutInflater.from(GalleryWishesFullScreenOnlyVideoActivity.ourContext).inflate(R.layout.layout_gallery_wishes_full_screen_single_native_ads_facebook, parent, false));

            default:
                return new AllTypeOfViews.DescriptionWithNoLayoutPostGalleryHolder(LayoutInflater.from(GalleryWishesFullScreenOnlyVideoActivity.ourContext).inflate(R.layout.layout_gallery_post_no_layout, parent, false));
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        GalleryWishesPost.Result result = appGalleryWishesFullScreenPosts.get(position);
        switch (result.type) {
            case AppConfig.gallery_post_description_with_single_video:
                ((AllTypeOfViews.GalleryWishesFullScreenSingleVideoPostHolder) viewHolder).onBindView(this, appGalleryWishesFullScreenPosts, result, position);
                break;

            case AppConfig.gallery_post_description_with_single_mv:
                ((AllTypeOfViews.GalleryWishesFullScreenSingleMVPostHolder) viewHolder).onBindView(this, appGalleryWishesFullScreenPosts, result, position);
                break;

            case AppConfig.gallery_post_description_with_single_native_ads_native_facebook:
                ((AllTypeOfViews.GalleryWishesFullScreenSingleNativeAdsFacebookPostHolder) viewHolder).onBindView(this, appGalleryWishesFullScreenPosts, result, position);
                break;

            default:
                ((AllTypeOfViews.DescriptionWithNoLayoutPostGalleryHolder) viewHolder).onBindView(position);
                break;
        }
    }

    @Override
    public int getItemViewType(int position) {
        GalleryWishesPost.Result result = appGalleryWishesFullScreenPosts.get(position);
        switch (result.type) {
            case AppConfig.gallery_post_description_with_single_video:
                return AppConfig.gallery_post_description_with_single_video;

            case AppConfig.gallery_post_description_with_single_mv:
                return AppConfig.gallery_post_description_with_single_mv;

            case AppConfig.gallery_post_description_with_single_native_ads_native_facebook:
                return AppConfig.gallery_post_description_with_single_native_ads_native_facebook;

            default:
                return AppConfig.gallery_post_description_with_no_layout;
        }
    }

    @Override
    public int getItemCount() {
        return appGalleryWishesFullScreenPosts.size();
    }
}
