package com.reload.snappily.adapters;

/*
 * Created by Administer on 06 January 2019.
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

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.reload.snappily.MainActivity;
import com.reload.snappily.R;
import com.reload.snappily.configs.AppConfig;
import com.reload.snappily.layouts.AllTypeOfViews;
import com.reload.snappily.models.NewOnTimePost;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class MainPostNewOnTimePostAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static MainPostNewOnTimePostAdapter ourInstance;
    private MainActivity ourContext;
    private RecyclerView uRecyclerViewBestWishesPostWhatsAppStories;
    public ArrayList<NewOnTimePost> newOnTimePosts;
    public int whatsAppStoriesSize;

    @NonNull
    public static MainPostNewOnTimePostAdapter getInstance(@NotNull MainActivity ourContext) {
        return new MainPostNewOnTimePostAdapter(ourContext);
    }

    private MainPostNewOnTimePostAdapter(MainActivity ourContext) {
        this.ourContext = ourContext;
    }

    public MainPostNewOnTimePostAdapter(@NotNull MainActivity ourContext, @NotNull ArrayList<NewOnTimePost> newOnTimePosts) {
        this.ourContext = ourContext;
        this.newOnTimePosts = newOnTimePosts;
    }

    public MainPostNewOnTimePostAdapter(MainActivity ourContext, RecyclerView uRecyclerViewBestWishesPostWhatsAppStories) {
        this.ourContext = ourContext;
        this.uRecyclerViewBestWishesPostWhatsAppStories = uRecyclerViewBestWishesPostWhatsAppStories;
    }


    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        switch (viewType) {
            case AppConfig.post_board_new_on_time_video:
                return new AllTypeOfViews.NewOnTimePostVideoHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_post_board_new_on_time_video, parent, false));
            default:
                return new AllTypeOfViews.NewOnTimePostNoLayoutHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_post_board_no_layout, parent, false));
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        final NewOnTimePost newOnTimePost = newOnTimePosts.get(position);
        switch (newOnTimePost.type) {
            case AppConfig.post_board_new_on_time_video:
                ((AllTypeOfViews.NewOnTimePostVideoHolder) viewHolder).onBindView(newOnTimePosts, newOnTimePost, position);
                break;
            default:
                ((AllTypeOfViews.NewOnTimePostNoLayoutHolder) viewHolder).onBindView(newOnTimePost, position);
                break;
        }
    }

    @Override
    public int getItemCount() {
        return newOnTimePosts.size();
    }

    @Override
    public int getItemViewType(int position) {
        final NewOnTimePost newOnTimePost = newOnTimePosts.get(position);
        switch (newOnTimePost.type) {
            case AppConfig.post_board_new_on_time_video:
                return AppConfig.post_board_new_on_time_video;
            default:
                return newOnTimePost.type;
        }
    }
}
