package com.reload.snappily.adapters;

/*
 * Created by Administer on 24 December 2018.
 *
 * Copyright (C) 2018 Reload Inc.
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
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.reload.snappily.MainActivity;
import com.reload.snappily.R;
import com.reload.snappily.configs.AppConfig;
import com.reload.snappily.databases.DataProvider;
import com.reload.snappily.layouts.AllTypeOfViews;
import com.reload.snappily.models.AppMessages;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class LiveChatAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static LiveChatAdapter ourInstance;

    private MainActivity ourContext;
    private String contactsName;
    private ArrayList<AppMessages> ListOfMessages;

    private OnBottomReachedListener onBottomReachedListener;

    @NonNull
    public static LiveChatAdapter getInstance(@NotNull MainActivity ourContext, @NotNull String contactsName) {
        if (ourInstance == null) {
            synchronized (LiveChatAdapter.class) {
                if (ourInstance == null) {
                    ourInstance = new LiveChatAdapter(ourContext, contactsName);
                }
            }
        }
        return ourInstance;
    }

    private LiveChatAdapter(MainActivity ourContext, String contactsName) {
        this.ourContext = ourContext;
        this.contactsName = contactsName;
        this.ListOfMessages = DataProvider.Companion.getListOfMessages();
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        switch (viewType) {
            case AppConfig.message_for_ads:
                return new AllTypeOfViews.adsLiveChatMessageHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_live_chat_message_ads, parent, false));

            case AppConfig.message_for_chg_date:
                return new AllTypeOfViews.ChgDateLiveChatMessageHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_live_chat_message_chg_date, parent, false));

            case AppConfig.message_for_picture:
                return new AllTypeOfViews.PictureLiveChatMessageHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_live_chat_message_picture, parent, false));

            case AppConfig.message_for_location:
                return new AllTypeOfViews.LocationLiveChatMessageHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_live_chat_message_location, parent, false));

            case AppConfig.message_for_live_location:
                return new AllTypeOfViews.LiveLocationLiveChatMessageHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_live_chat_message_picture, parent, false));

            case AppConfig.message_for_text_to:
                return new AllTypeOfViews.ToTextLiveChatMessageHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_live_chat_message_text_to, parent, false));

            case AppConfig.message_for_text_from:
                return new AllTypeOfViews.FromTextLiveChatMessageHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_live_chat_message_text_to, parent, false));

            case AppConfig.message_for_multiple_picture_western:
                return new AllTypeOfViews.MultiplePictureWesternLiveChatMessageHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_live_chat_message_multiple_picture, parent, false));

            case AppConfig.message_for_multiple_picture:
                return new AllTypeOfViews.MultiplePictureLiveChatMessageHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_live_chat_message_multiple_picture, parent, false));

            case AppConfig.message_for_video:
                return new AllTypeOfViews.VideoLiveChatMessageHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_live_chat_message_video, parent, false));

            default:
                return new AllTypeOfViews.adsLiveChatMessageHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_live_chat_message_ads, parent, false));
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        final AppMessages appMessages = ListOfMessages.get(position);
        switch (appMessages.type) {
            case AppConfig.message_for_ads:
                ((AllTypeOfViews.adsLiveChatMessageHolder) viewHolder).onBindView(appMessages, position);
                break;

            case AppConfig.message_for_chg_date:
                ((AllTypeOfViews.ChgDateLiveChatMessageHolder) viewHolder).onBindView(appMessages, position);
                break;

            case AppConfig.message_for_picture:
                ((AllTypeOfViews.PictureLiveChatMessageHolder) viewHolder).onBindView(appMessages, position);
                break;

            case AppConfig.message_for_location:
                ((AllTypeOfViews.LocationLiveChatMessageHolder) viewHolder).onBindView(appMessages, position);
                break;

            case AppConfig.message_for_live_location:
                ((AllTypeOfViews.LiveLocationLiveChatMessageHolder) viewHolder).onBindView(appMessages, position);
                break;

            case AppConfig.message_for_text_to:
                ((AllTypeOfViews.ToTextLiveChatMessageHolder) viewHolder).onBindView(appMessages, position);
                break;

            case AppConfig.message_for_text_from:
                ((AllTypeOfViews.FromTextLiveChatMessageHolder) viewHolder).onBindView(appMessages, position);
                break;

            case AppConfig.message_for_multiple_picture_western:
                ((AllTypeOfViews.MultiplePictureWesternLiveChatMessageHolder) viewHolder).onBindView(appMessages, position);
                break;

            case AppConfig.message_for_multiple_picture:
                ((AllTypeOfViews.MultiplePictureLiveChatMessageHolder) viewHolder).onBindView(appMessages, position);
                break;

            case AppConfig.message_for_video:
                ((AllTypeOfViews.VideoLiveChatMessageHolder) viewHolder).onBindView(appMessages, position);
                break;

            default:
                ((AllTypeOfViews.adsLiveChatMessageHolder) viewHolder).onBindView(appMessages, position);
                break;
//            https://in.pinterest.com/pin/611293349399947552/?lp=true
        }
    }

    @Override
    public int getItemCount() {
        return ListOfMessages.size();
    }

    @Override
    public int getItemViewType(int position) {
        final AppMessages appMessages = ListOfMessages.get(position);
        switch (appMessages.type) {
            case AppConfig.message_for_ads:
                return AppConfig.message_for_ads;

            case AppConfig.message_for_chg_date:
                return AppConfig.message_for_chg_date;

            case AppConfig.message_for_picture:
                return AppConfig.message_for_picture;

            case AppConfig.message_for_location:
                return AppConfig.message_for_location;

            case AppConfig.message_for_live_location:
                return AppConfig.message_for_live_location;

            case AppConfig.message_for_text_to:
                return AppConfig.message_for_text_to;

            case AppConfig.message_for_text_from:
                return AppConfig.message_for_text_from;

            case AppConfig.message_for_multiple_picture:
                return AppConfig.message_for_multiple_picture;

            case AppConfig.message_for_multiple_picture_western:
                return AppConfig.message_for_multiple_picture_western;

            case AppConfig.message_for_video:
                return AppConfig.message_for_video;

            default:
                return AppConfig.message_for_ads;
        }
    }

    public interface OnBottomReachedListener {
        void onBottomReached(int position);
    }

    public void setOnBottomReachedListener(OnBottomReachedListener onBottomReachedListener) {
        this.onBottomReachedListener = onBottomReachedListener;
    }

    public void notifyDataSetChangedOnUI() {
        ourContext.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                notifyDataSetChanged();
                onBottomReachedListener.onBottomReached(ListOfMessages.size() - 1);
            }
        });
    }

}
