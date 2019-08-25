package com.reload.snappily.adapters;

/*
 * Created by Administer on 10 August 2018.
 *
 * Copyright (C) 2018 reload.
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

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.github.chrisbanes.photoview.PhotoView;
import com.reload.snappily.FullScreenPictureViewActivity;
import com.reload.snappily.MainActivity;
import com.reload.snappily.R;
import com.reload.snappily.configs.AppConfig;
import com.reload.snappily.libs.OnTapListener;
import com.reload.snappily.models.AppDownload;
import com.reload.snappily.models.BestWishesPost;
import com.reload.snappily.services.FileDownloaderWithinNativeNotificationIntentService;

import java.util.ArrayList;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityOptionsCompat;
import androidx.viewpager.widget.PagerAdapter;

public class OtherMultiplePictureWithOldStyleSliderPagerAdapter extends PagerAdapter {

    private final MainActivity ourContext;
    private final ArrayList<BestWishesPost.Result.OtherMediaUrl> other_media_urls;
    private final BestWishesPost.Result appPost;

    public OtherMultiplePictureWithOldStyleSliderPagerAdapter(BestWishesPost.Result appPost, ArrayList<BestWishesPost.Result.OtherMediaUrl> other_media_url, MainActivity ourContext) {
        this.appPost = appPost;
        this.other_media_urls = other_media_url;
        this.ourContext = ourContext;
    }

    @SuppressLint({"NewApi", "ClickableViewAccessibility"})
    @NonNull
    @Override
    public Object instantiateItem(@NonNull ViewGroup container, int position) {
        LayoutInflater layoutInflater = (LayoutInflater) MainActivity.ourContext.getSystemService(Context.LAYOUT_INFLATER_SERVICE);

        final BestWishesPost.Result.OtherMediaUrl object = other_media_urls.get(position);

        View inflate;
        PhotoView uImgOldStyleMultiplePicture;
        CardView uCardViewOldStyleMultiplePicture;

        if (object != null) {
            switch (object.type) {
                case AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_TYPE_ITEM:
                    assert layoutInflater != null;
                    inflate = layoutInflater.inflate(R.layout.layout_post_board_item_text_with_multiple_picture_old_style, container, false);

                    uCardViewOldStyleMultiplePicture = (CardView) inflate.findViewById(R.id.uCardViewOldStyleMultiplePicture);
                    uImgOldStyleMultiplePicture = (PhotoView) inflate.findViewById(R.id.uImgOldStyleMultiplePicture);
                    Glide.with(MainActivity.ourContext)
                            .load(object.media_url)
                            .into(uImgOldStyleMultiplePicture);

                    uImgOldStyleMultiplePicture.setOnClickListener(new OnTapListener() {
                        @Override
                        public void onTapClick(View v) {
                            uCardViewOldStyleMultiplePicture.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));
                            if (Build.VERSION.SDK_INT < 21) {
                                Intent intent = new Intent(MainActivity.ourContext, FullScreenPictureViewActivity.class);
                                intent.putExtra("imageUrl", object.media_url);
                                intent.putExtra("imageBaseUrl", object.media_base_url);
                                intent.putExtra("imageSortUrl", object.media_sort_url);
                                MainActivity.ourContext.startActivity(intent);
                            } else {
                                Intent intent = new Intent(MainActivity.ourContext, FullScreenPictureViewActivity.class);
                                intent.putExtra("imageUrl", object.media_url);
                                intent.putExtra("imageBaseUrl", object.media_base_url);
                                intent.putExtra("imageSortUrl", object.media_sort_url);
                                ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(MainActivity.ourContext, v, MainActivity.ourContext.getString(R.string.transition_test));
                                MainActivity.ourContext.startActivity(intent, options.toBundle());
                            }
                        }
                    });

                    ConstraintLayout uConstraintPostImageDownload = (ConstraintLayout) inflate.findViewById(R.id.uConstraintPostImageDownload);
                    ImageView uConstraintPostImageDownloadImage = (ImageView) inflate.findViewById(R.id.uConstraintPostImageDownloadImage);

                    uConstraintPostImageDownload.setOnClickListener(new OnTapListener() {
                        @Override
                        public void onTapClick(View v) {
                            uConstraintPostImageDownloadImage.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));

                            AppDownload appDownload = new AppDownload();
                            appDownload.publisher_name = appPost.publisher_name;
                            appDownload.publisher_for_what = appPost.publisher_for_what;
                            appDownload.data = appPost.data;
                            appDownload.message = appPost.message;
                            appDownload.media_mime_type = object.media_mime_type;
                            appDownload.media_mime_type_int = object.media_mime_type_int;
                            appDownload.width = 1000;
                            appDownload.height = 800;
                            appDownload.status = appPost.status;
                            appDownload.type = AppConfig.post_board_downloaded_image;

                            FileDownloaderWithinNativeNotificationIntentService.startDownloadIntentService(appDownload, AppConfig.post_board_download_action_image, object.media_base_url, object.media_sort_url, object.media_mime_type, "", MainActivity.ourContext);
                            Toast.makeText(MainActivity.ourContext, "Story image has started for downloading", Toast.LENGTH_SHORT).show();
                        }
                    });

                    container.addView(inflate);
                    return inflate;

                default:
                    assert layoutInflater != null;
                    inflate = layoutInflater.inflate(R.layout.layout_post_board_item_text_with_multiple_picture_old_style, container, false);

                    uCardViewOldStyleMultiplePicture = (CardView) inflate.findViewById(R.id.uCardViewOldStyleMultiplePicture);
                    uImgOldStyleMultiplePicture = (PhotoView) inflate.findViewById(R.id.uImgOldStyleMultiplePicture);
                    Glide.with(MainActivity.ourContext)
                            .load(object.media_url)
                            .into(uImgOldStyleMultiplePicture);

                    uImgOldStyleMultiplePicture.setOnClickListener(new OnTapListener() {
                        @Override
                        public void onTapClick(View v) {
                            uCardViewOldStyleMultiplePicture.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));
                            if (Build.VERSION.SDK_INT < 21) {
                                Intent intent = new Intent(MainActivity.ourContext, FullScreenPictureViewActivity.class);
                                intent.putExtra("imageUrl", object.media_url);
                                intent.putExtra("imageBaseUrl", object.media_base_url);
                                intent.putExtra("imageSortUrl", object.media_sort_url);
                                MainActivity.ourContext.startActivity(intent);
                            } else {
                                Intent intent = new Intent(MainActivity.ourContext, FullScreenPictureViewActivity.class);
                                intent.putExtra("imageUrl", object.media_url);
                                intent.putExtra("imageBaseUrl", object.media_base_url);
                                intent.putExtra("imageSortUrl", object.media_sort_url);
                                ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(MainActivity.ourContext, v, MainActivity.ourContext.getString(R.string.transition_test));
                                MainActivity.ourContext.startActivity(intent, options.toBundle());
                            }
                        }
                    });

                    container.addView(inflate);
                    return inflate;
            }
        } else {
            assert layoutInflater != null;
            inflate = layoutInflater.inflate(R.layout.layout_post_board_item_text_with_multiple_picture_old_style, container, false);

            uCardViewOldStyleMultiplePicture = (CardView) inflate.findViewById(R.id.uCardViewOldStyleMultiplePicture);
            uImgOldStyleMultiplePicture = (PhotoView) inflate.findViewById(R.id.uImgOldStyleMultiplePicture);
            Glide.with(MainActivity.ourContext)
                    .load(object.media_url)
                    .into(uImgOldStyleMultiplePicture);

            uImgOldStyleMultiplePicture.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    uCardViewOldStyleMultiplePicture.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));
                    if (Build.VERSION.SDK_INT < 21) {
                        Intent intent = new Intent(MainActivity.ourContext, FullScreenPictureViewActivity.class);
                        intent.putExtra("imageUrl", object.media_url);
                        intent.putExtra("imageBaseUrl", object.media_base_url);
                        intent.putExtra("imageSortUrl", object.media_sort_url);
                        MainActivity.ourContext.startActivity(intent);
                    } else {
                        Intent intent = new Intent(MainActivity.ourContext, FullScreenPictureViewActivity.class);
                        intent.putExtra("imageUrl", object.media_url);
                        intent.putExtra("imageBaseUrl", object.media_base_url);
                        intent.putExtra("imageSortUrl", object.media_sort_url);
                        ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(MainActivity.ourContext, v, MainActivity.ourContext.getString(R.string.transition_test));
                        MainActivity.ourContext.startActivity(intent, options.toBundle());
                    }
                }
            });

            container.addView(inflate);
            return inflate;
        }
    }

    @Override
    public int getCount() {
        return other_media_urls.size();
    }


    @Override
    public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
        return view == obj;
    }


    @Override
    public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
        View view = (View) object;
        container.removeView(view);
    }
}
