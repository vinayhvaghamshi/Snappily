package com.reload.snappily.adapters;

/*
 * Created by Administer on 08 January 2019.
 *
 * Copyright (C) 2019 Reload Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.reload.snappily.MainActivity;
import com.reload.snappily.R;
import com.reload.snappily.configs.AppConfig;
import com.reload.snappily.fragments.GalleryFragment;
import com.reload.snappily.layouts.AllTypeOfViews;
import com.reload.snappily.models.GalleryWishesPost;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

public class GalleryAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static GalleryAdapter ourInstance;
    private final MainActivity ourContext;
    private final String justName;
    private final FragmentActivity activity;
    private final GalleryFragment fragment;
    private final AtomicBoolean atomicBoolean;

    public ArrayList<GalleryWishesPost.Result> galleryPostArrayList;

    private OnBottomReachedListener onBottomReachedListener;

    @NonNull
    public static GalleryAdapter getInstance(@NotNull MainActivity ourContext, @NotNull FragmentActivity activity, GalleryFragment fragment, @NotNull String justName) {
        /*if (ourInstance == null) {
            synchronized (GalleryAdapter.class) {
                ourInstance = new GalleryAdapter(ourContext, activity, justName);
            }
        }
        return ourInstance;*/
        return new GalleryAdapter(ourContext, activity, fragment, justName);
    }

    private GalleryAdapter(MainActivity ourContext, FragmentActivity activity, GalleryFragment fragment, String justName) {
        this.ourContext = ourContext;
        this.activity = activity;
        this.fragment = fragment;
        this.justName = justName;
        this.atomicBoolean = new AtomicBoolean();
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        switch (viewType) {
            case AppConfig.gallery_post_description_with_single_image:
                return new AllTypeOfViews.DescriptionWithSingleImagePostGalleryHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_gallery_post_single_image, parent, false));

            case AppConfig.gallery_post_description_with_single_video:
                return new AllTypeOfViews.DescriptionWithSingleVideoPostGalleryHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_gallery_post_single_video, parent, false));

            case AppConfig.gallery_post_description_with_single_native_ads_native_facebook:
                return new AllTypeOfViews.DescriptionWithSingleFacebookNativeNativeAdsNativePostGalleryHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_gallery_post_single_native_ads_native_facebook, parent, false));

            case AppConfig.gallery_post_description_with_single_h_scroll_native_ads_native_facebook:
                return new AllTypeOfViews.DescriptionWithSingleFacebookHScrollNativeAdsNativePostGalleryHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_gallery_post_single_h_scroll_native_ads_native_facebook, parent, false));

            case AppConfig.gallery_post_description_with_single_wide_skyscraper_ads_google:
                return new AllTypeOfViews.DescriptionWithSingleFullSizeVerticalAdsGooglePostGalleryHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_gallery_post_single_wide_skyscraper_ads_google, parent, false));

            case AppConfig.gallery_post_description_with_single_medium_rectangle_ads_google:
                return new AllTypeOfViews.DescriptionWithSingleMediumRectangleAdsGooglePostGalleryHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_gallery_post_single_medium_rectangle_ads_google, parent, false));

            case AppConfig.gallery_post_description_with_single_medium_rectangle_ads_facebook:
                return new AllTypeOfViews.DescriptionWithSingleMediumRectangleAdsFacebookPostGalleryHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_gallery_post_single_medium_rectangle_ads_facebook, parent, false));

            case AppConfig.gallery_post_description_with_single_native_ads_native_advanced_google:
                return new AllTypeOfViews.DescriptionWithSingleGoogleNativeAdvancedAdsPostGalleryHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_gallery_post_single_native_ads_native_advanced_google, parent, false));

            case AppConfig.gallery_post_description_with_single_mv:
                return new AllTypeOfViews.DescriptionWithSingleMVPostGalleryHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_gallery_post_single_mv, parent, false));

            default:
                return new AllTypeOfViews.DescriptionWithNoLayoutPostGalleryHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_gallery_post_no_layout, parent, false));
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        final GalleryWishesPost.Result galleryPost = galleryPostArrayList.get(position);
        switch (galleryPost.type) {
            case AppConfig.gallery_post_description_with_single_image:
                ((AllTypeOfViews.DescriptionWithSingleImagePostGalleryHolder) viewHolder).onBindView(activity, galleryPost, position);
                break;

            case AppConfig.gallery_post_description_with_single_video:
                ((AllTypeOfViews.DescriptionWithSingleVideoPostGalleryHolder) viewHolder).onBindView(activity, fragment, atomicBoolean, galleryPostArrayList, galleryPost, position);
                break;

            case AppConfig.gallery_post_description_with_single_native_ads_native_facebook:
                ((AllTypeOfViews.DescriptionWithSingleFacebookNativeNativeAdsNativePostGalleryHolder) viewHolder).onBindView(activity, galleryPostArrayList, galleryPost, position);
                break;

            case AppConfig.gallery_post_description_with_single_h_scroll_native_ads_native_facebook:
                ((AllTypeOfViews.DescriptionWithSingleFacebookHScrollNativeAdsNativePostGalleryHolder) viewHolder).onBindView(activity, galleryPostArrayList, galleryPost, position);
                break;

            case AppConfig.gallery_post_description_with_single_wide_skyscraper_ads_google:
                ((AllTypeOfViews.DescriptionWithSingleFullSizeVerticalAdsGooglePostGalleryHolder) viewHolder).onBindView(activity, galleryPostArrayList, galleryPost, position);
                break;

            case AppConfig.gallery_post_description_with_single_medium_rectangle_ads_google:
                ((AllTypeOfViews.DescriptionWithSingleMediumRectangleAdsGooglePostGalleryHolder) viewHolder).onBindView(activity, galleryPostArrayList, galleryPost, position);
                break;

            case AppConfig.gallery_post_description_with_single_medium_rectangle_ads_facebook:
                ((AllTypeOfViews.DescriptionWithSingleMediumRectangleAdsFacebookPostGalleryHolder) viewHolder).onBindView(activity, galleryPostArrayList, galleryPost, position);
                break;

            case AppConfig.gallery_post_description_with_single_native_ads_native_advanced_google:
                ((AllTypeOfViews.DescriptionWithSingleGoogleNativeAdvancedAdsPostGalleryHolder) viewHolder).onBindView(activity, galleryPostArrayList, galleryPost, position);
                break;

            case AppConfig.gallery_post_description_with_single_mv:
                ((AllTypeOfViews.DescriptionWithSingleMVPostGalleryHolder) viewHolder).onBindView(activity, fragment, atomicBoolean, galleryPostArrayList, galleryPost, position);
                break;

            default:
                ((AllTypeOfViews.DescriptionWithNoLayoutPostGalleryHolder) viewHolder).onBindView(position);
                break;
        }
    }

    @Override
    public int getItemViewType(int position) {
        final GalleryWishesPost.Result galleryPost = galleryPostArrayList.get(position);
        switch (galleryPost.type) {
            case AppConfig.gallery_post_description_with_single_image:
                return AppConfig.gallery_post_description_with_single_image;

            case AppConfig.gallery_post_description_with_single_video:
                return AppConfig.gallery_post_description_with_single_video;

            case AppConfig.gallery_post_description_with_single_native_ads_native_facebook:
                return AppConfig.gallery_post_description_with_single_native_ads_native_facebook;

            case AppConfig.gallery_post_description_with_single_h_scroll_native_ads_native_facebook:
                return AppConfig.gallery_post_description_with_single_h_scroll_native_ads_native_facebook;

            case AppConfig.gallery_post_description_with_single_wide_skyscraper_ads_google:
                return AppConfig.gallery_post_description_with_single_wide_skyscraper_ads_google;

            case AppConfig.gallery_post_description_with_single_medium_rectangle_ads_google:
                return AppConfig.gallery_post_description_with_single_medium_rectangle_ads_google;

            case AppConfig.gallery_post_description_with_single_medium_rectangle_ads_facebook:
                return AppConfig.gallery_post_description_with_single_medium_rectangle_ads_facebook;

            case AppConfig.gallery_post_description_with_single_native_ads_native_advanced_google:
                return AppConfig.gallery_post_description_with_single_native_ads_native_advanced_google;

            case AppConfig.gallery_post_description_with_single_mv:
                return AppConfig.gallery_post_description_with_single_mv;

            default:
                return AppConfig.gallery_post_description_with_no_layout;
        }
    }

    @Override
    public int getItemCount() {
        return galleryPostArrayList.size();
    }

    /*@Override
    public long getItemId(int position) {
        return (long) position;
    }*/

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
