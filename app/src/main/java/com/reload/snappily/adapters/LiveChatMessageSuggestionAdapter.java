package com.reload.snappily.adapters;

/*
 * Created by Administer on 16 January 2019.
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
import android.widget.ImageView;

import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.reload.snappily.MainActivity;
import com.reload.snappily.R;
import com.reload.snappily.configs.AppConfig;
import com.reload.snappily.fragments.AssistantFragment;
import com.reload.snappily.layouts.AllTypeOfViews;
import com.reload.snappily.models.AppMessageSuggestion;

public class LiveChatMessageSuggestionAdapter {
    private static Query queryChatMessageSuggestion = FirebaseDatabase.getInstance().getReference().child("ChatSuggestion").orderByChild("orderBy");

    public static RecyclerView.Adapter<?> newAdapter(AssistantFragment assistantFragment) {
        FirebaseRecyclerOptions<AppMessageSuggestion> options = new FirebaseRecyclerOptions.Builder<AppMessageSuggestion>()
                .setQuery(queryChatMessageSuggestion, AppMessageSuggestion.class)
                .setLifecycleOwner(MainActivity.ourContext)
                .build();

        return new FirebaseRecyclerAdapter<AppMessageSuggestion, RecyclerView.ViewHolder>(options) {
            @NonNull
            @Override
            public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
                switch (viewType) {
                    case AppConfig.suggestion_message_for_chat_type_text:
                        return new AllTypeOfViews.TextForSuggestionMessageHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_suggestion_live_chat_message_text, parent, false));

                    default:
                        return new AllTypeOfViews.TextForSuggestionMessageHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_suggestion_live_chat_message_text, parent, false));
                }
            }

            @Override
            protected void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position, @NonNull AppMessageSuggestion appMessageSuggestion) {
                switch (appMessageSuggestion.getType()) {
                    case AppConfig.suggestion_message_for_chat_type_text:
                        ((AllTypeOfViews.TextForSuggestionMessageHolder) viewHolder).onBindView(assistantFragment,appMessageSuggestion, position);
                        break;

                    default:
                        ((AllTypeOfViews.TextForSuggestionMessageHolder) viewHolder).onBindView(assistantFragment,appMessageSuggestion, position);
                        break;
                }

                AssistantFragment.uImgSuggestionWaiting.setVisibility(ImageView.GONE);
            }

            @Override
            public int getItemViewType(int position) {
                AppMessageSuggestion appMessageSuggestion = getItem(position);
                switch (appMessageSuggestion.getType()) {
                    case AppConfig.suggestion_message_for_chat_type_text:
                        return AppConfig.suggestion_message_for_chat_type_text;

                    default:
                        return AppConfig.suggestion_message_for_chat_type_text;
                }
            }
        };
    }
}



/*
public class LiveChatMessageSuggestionAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    public static LiveChatMessageSuggestionAdapter ourInstance;

    private ArrayList<AppMessageSuggestion> appMessageSuggestions;

    @NonNull
    public static LiveChatMessageSuggestionAdapter getInstance(@NotNull MainActivity ourContext, @NotNull String contactsName) {
        if (ourInstance == null) {
            ourInstance = new LiveChatMessageSuggestionAdapter(ourContext, contactsName);
        }
        return ourInstance;
    }

    public LiveChatMessageSuggestionAdapter(MainActivity ourContext, String contactsName) {
        appMessageSuggestions = new ArrayList<AppMessageSuggestion>();
        appMessageSuggestions.add(new AppMessageSuggestion(1, "Hello my name is here", AppConfig.suggestion_message_for_chat_type_text));
        appMessageSuggestions.add(new AppMessageSuggestion(1, "Heelo heena", AppConfig.suggestion_message_for_chat_type_text));
        appMessageSuggestions.add(new AppMessageSuggestion(1, "Heelo heena", AppConfig.suggestion_message_for_chat_type_text));
        appMessageSuggestions.add(new AppMessageSuggestion(1, "Heelo heena", AppConfig.suggestion_message_for_chat_type_text));
        appMessageSuggestions.add(new AppMessageSuggestion(1, "Heelo heena", AppConfig.suggestion_message_for_chat_type_text));
        appMessageSuggestions.add(new AppMessageSuggestion(1, "Heelo heena", AppConfig.suggestion_message_for_chat_type_text));
        appMessageSuggestions.add(new AppMessageSuggestion(1, "Heelo heena", AppConfig.suggestion_message_for_chat_type_text));
        appMessageSuggestions.add(new AppMessageSuggestion(1, "Heelo heena", AppConfig.suggestion_message_for_chat_type_text));
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        switch (viewType) {
            case AppConfig.suggestion_message_for_chat_type_text:
                return new AllTypeOfViews.TextForSuggestionMessageHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_suggestion_live_chat_message_text, parent, false));

            default:
                return new AllTypeOfViews.TextForSuggestionMessageHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_suggestion_live_chat_message_text, parent, false));
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        final AppMessageSuggestion appMessageSuggestion = appMessageSuggestions.get(position);
        switch (appMessageSuggestion.type) {
            case AppConfig.suggestion_message_for_chat_type_text:
                ((AllTypeOfViews.TextForSuggestionMessageHolder) viewHolder).onBindView(appMessageSuggestion, position);
                break;

            default:
                ((AllTypeOfViews.TextForSuggestionMessageHolder) viewHolder).onBindView(appMessageSuggestion, position);
                break;
        }
    }

    @Override
    public int getItemCount() {
        return appMessageSuggestions.size();
    }

    @Override
    public int getItemViewType(int position) {
        final AppMessageSuggestion appMessageSuggestion = appMessageSuggestions.get(position);
        switch (appMessageSuggestion.type) {
            case AppConfig.suggestion_message_for_chat_type_text:
                return AppConfig.suggestion_message_for_chat_type_text;

            default:
                return AppConfig.suggestion_message_for_chat_type_text;
        }
    }
}*/
