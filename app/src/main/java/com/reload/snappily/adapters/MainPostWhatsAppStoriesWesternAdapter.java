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
import com.reload.snappily.models.Stories;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class MainPostWhatsAppStoriesWesternAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static MainPostWhatsAppStoriesWesternAdapter ourInstance;
    private MainActivity ourContext;
    private RecyclerView uRecyclerViewBestWishesPostWhatsAppStories;
    public ArrayList<Stories> stories;
    public int whatsAppStoriesSize;

    @NonNull
    public static MainPostWhatsAppStoriesWesternAdapter getInstance(@NotNull MainActivity ourContext) {
        return new MainPostWhatsAppStoriesWesternAdapter(ourContext);
    }

    private MainPostWhatsAppStoriesWesternAdapter(MainActivity ourContext) {
        this.ourContext = ourContext;
    }

    public MainPostWhatsAppStoriesWesternAdapter(@NotNull MainActivity ourContext, @NotNull ArrayList<Stories> stories) {
        this.ourContext = ourContext;
        this.stories = stories;
    }

    public MainPostWhatsAppStoriesWesternAdapter(MainActivity ourContext, RecyclerView uRecyclerViewBestWishesPostWhatsAppStories) {
        this.ourContext = ourContext;
        this.uRecyclerViewBestWishesPostWhatsAppStories = uRecyclerViewBestWishesPostWhatsAppStories;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        switch (viewType) {
            case AppConfig.best_wishes_story_for_picture:
                return new AllTypeOfViews.storyForBestWishesWesternPictureHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_best_wishes_stories_western_for_picture, parent, false),uRecyclerViewBestWishesPostWhatsAppStories);

            case AppConfig.best_wishes_story_for_video:
                return new AllTypeOfViews.storyForBestWishesWesternVideoHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_best_wishes_stories_western_for_video, parent, false),uRecyclerViewBestWishesPostWhatsAppStories);

            default:
                return new AllTypeOfViews.adsForGalleryHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_live_chat_message_ads, parent, false));
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        final Stories story = stories.get(position);
        switch (story.type) {
            case AppConfig.best_wishes_story_for_picture:
                ((AllTypeOfViews.storyForBestWishesWesternPictureHolder) viewHolder).onBindView(stories, story, position);
                break;

            case AppConfig.best_wishes_story_for_video:
                ((AllTypeOfViews.storyForBestWishesWesternVideoHolder) viewHolder).onBindView(stories, story, position);
                break;

            default:
                ((AllTypeOfViews.adsForGalleryHolder) viewHolder).onBindView(story, position);
                break;
        }
    }

    @Override
    public int getItemCount() {
        return stories.size();
    }

    @Override
    public int getItemViewType(int position) {
        final Stories story = stories.get(position);
        switch (story.type) {
            case AppConfig.best_wishes_story_for_picture:
                return AppConfig.best_wishes_story_for_picture;

            case AppConfig.best_wishes_story_for_video:
                return AppConfig.best_wishes_story_for_video;

            default:
                return story.type;
        }
    }
}
