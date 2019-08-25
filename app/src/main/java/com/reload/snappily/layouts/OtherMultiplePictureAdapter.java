package com.reload.snappily.layouts;

/*
 * Created by Administer on 06 February 2019.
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

import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.reload.snappily.MainActivity;
import com.reload.snappily.R;
import com.reload.snappily.configs.AppConfig;
import com.reload.snappily.fragments.OtherMediaUrl;
import com.reload.snappily.models.AppPosts;
import com.reload.snappily.models.BestWishesPost;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

class OtherMultiplePictureAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    public static OtherMultiplePictureAdapter ourInstance;

    private final MainActivity ourContext;
    private BestWishesPost.Result appPost;

    public ArrayList<BestWishesPost.Result.OtherMediaUrl> OtherMediaUrls;

    @NonNull
    public static OtherMultiplePictureAdapter getInstance(ArrayList<BestWishesPost.Result.OtherMediaUrl> other_media_url, @NotNull MainActivity ourContext) {
        if (ourInstance == null) {
            ourInstance = new OtherMultiplePictureAdapter(other_media_url, ourContext);
        }
        return ourInstance;
    }

    public OtherMultiplePictureAdapter(BestWishesPost.Result appPost, MainActivity ourContext) {
        this.appPost = appPost;
        this.ourContext = ourContext;

    }

    public OtherMultiplePictureAdapter(ArrayList<BestWishesPost.Result.OtherMediaUrl> OtherMediaUrls, MainActivity ourContext) {
        this.OtherMediaUrls = OtherMediaUrls;
        this.ourContext = ourContext;
    }

    public OtherMultiplePictureAdapter(BestWishesPost.Result appPost, ArrayList<BestWishesPost.Result.OtherMediaUrl> OtherMediaUrls, MainActivity ourContext) {
        this.appPost = appPost;
        this.OtherMediaUrls = OtherMediaUrls;
        this.ourContext = ourContext;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        switch (viewType) {
            case AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_TYPE_ITEM:
                return new AllTypeOfViews.OtherMediaUrlMultiplePictureHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_post_board_item_text_with_multiple_picture_western_style, parent, false));

            default:
                return new AllTypeOfViews.OtherMediaUrlMultiplePictureHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_live_chat_message_multiple_picture_item, parent, false));
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        final BestWishesPost.Result.OtherMediaUrl otherMediaUrl = OtherMediaUrls.get(position);
        switch (otherMediaUrl.type) {
            case AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_TYPE_ITEM:
                ((AllTypeOfViews.OtherMediaUrlMultiplePictureHolder) viewHolder).onBindView(appPost, otherMediaUrl, position, ourContext);
                break;

            default:
                ((AllTypeOfViews.OtherMediaUrlMultiplePictureHolder) viewHolder).onBindView(appPost, otherMediaUrl, position, ourContext);
                break;
        }
    }

    @Override
    public int getItemCount() {
        return OtherMediaUrls.size();
    }

    @Override
    public int getItemViewType(int position) {
        final BestWishesPost.Result.OtherMediaUrl otherMediaUrl = OtherMediaUrls.get(position);
        switch (otherMediaUrl.type) {
            case AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_TYPE_ITEM:
                return AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_TYPE_ITEM;

            default:
                return AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_TYPE_ITEM;
        }
    }
}
