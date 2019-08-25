package com.reload.snappily.adapters;

/*
 * Created by Administer on 17 January 2019.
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
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.reload.snappily.MainActivity;
import com.reload.snappily.R;
import com.reload.snappily.configs.AppConfig;
import com.reload.snappily.layouts.AllTypeOfViews;
import com.reload.snappily.layouts.MultiplePictureMessage;
import com.reload.snappily.models.AppMessages;

import java.util.ArrayList;

public class LiveChatMultiplePictureAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    public static LiveChatMultiplePictureAdapter ourInstance;
    private ArrayList<AppMessages.OtherMediaUrlForMessage> otherMediaUrlForMessages;

    /*@NonNull
    public static LiveChatMultiplePictureAdapter getInstance(@NotNull MainActivity ourContext, @NotNull String contactsName) {
        if (ourInstance == null) {
            ourInstance = new LiveChatMultiplePictureAdapter(ourContext, contactsName);
        }
        return ourInstance;
    }*/

    public LiveChatMultiplePictureAdapter(ArrayList<MultiplePictureMessage> multiplePictureMessages, MainActivity ourContext) {
        ArrayList<MultiplePictureMessage> multiplePictureMessages1 = multiplePictureMessages;
    }

    public LiveChatMultiplePictureAdapter(ArrayList<AppMessages.OtherMediaUrlForMessage> otherMediaUrlForMessages, MainActivity ourContext, String temp) {
        this.otherMediaUrlForMessages = otherMediaUrlForMessages;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        switch (viewType) {
            case AppConfig.message_for_multiple_picture_western_item_image:
                return new AllTypeOfViews.MessageForMultiplePictureHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_live_chat_message_multiple_picture_item, parent, false));

            case AppConfig.message_for_multiple_picture:
                return new AllTypeOfViews.MessageForMultiplePictureHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_live_chat_message_multiple_picture_item, parent, false));

            case AppConfig.message_for_multiple_picture_western_item_ads:
                return new AllTypeOfViews.AdsForMultiplePictureHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_live_chat_message_multiple_picture_western_item_ads, parent, false));

            default:
                return new AllTypeOfViews.AdsForMultiplePictureHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_live_chat_message_multiple_picture_western_item_ads, parent, false));
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        final AppMessages.OtherMediaUrlForMessage otherMediaUrlForMessage = otherMediaUrlForMessages.get(position);
        switch (otherMediaUrlForMessage.type) {

            case AppConfig.message_for_multiple_picture_western_item_image:
                ((AllTypeOfViews.MessageForMultiplePictureHolder) viewHolder).onBindView(otherMediaUrlForMessage, position);
                break;

            case AppConfig.message_for_multiple_picture:
                ((AllTypeOfViews.MessageForMultiplePictureHolder) viewHolder).onBindView(otherMediaUrlForMessage, position);
                break;

            case AppConfig.message_for_multiple_picture_western_item_ads:
                ((AllTypeOfViews.AdsForMultiplePictureHolder) viewHolder).onBindView(otherMediaUrlForMessage, position);
                break;

            default:
                ((AllTypeOfViews.AdsForMultiplePictureHolder) viewHolder).onBindView(otherMediaUrlForMessage, position);
                break;
        }
    }

    @Override
    public int getItemViewType(int position) {
        final AppMessages.OtherMediaUrlForMessage otherMediaUrlForMessage = otherMediaUrlForMessages.get(position);
        switch (otherMediaUrlForMessage.type) {
            case AppConfig.message_for_multiple_picture_western_item_image:
                return AppConfig.message_for_multiple_picture_western_item_image;

            case AppConfig.message_for_multiple_picture:
                return AppConfig.message_for_multiple_picture;

            case AppConfig.message_for_multiple_picture_western_item_ads:
                return AppConfig.message_for_multiple_picture_western_item_ads;

            default:
                return AppConfig.message_for_multiple_picture_western_item_ads;
        }
    }

    @Override
    public int getItemCount() {
        return otherMediaUrlForMessages.size();
    }
}