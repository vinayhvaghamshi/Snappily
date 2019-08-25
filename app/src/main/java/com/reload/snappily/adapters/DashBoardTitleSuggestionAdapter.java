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

import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.reload.snappily.MainActivity;
import com.reload.snappily.R;
import com.reload.snappily.configs.AppConfig;
import com.reload.snappily.fragments.BestWishesFragment;
import com.reload.snappily.layouts.AllTypeOfViews;
import com.reload.snappily.models.AppMessageSuggestion;

import org.jetbrains.annotations.NotNull;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class DashBoardTitleSuggestionAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static DashBoardTitleSuggestionAdapter ourInstance;
    private final MainActivity ourContext;
    private final String justName;
    private final BestWishesFragment bestWishesFragment;

    @NonNull
    public static DashBoardTitleSuggestionAdapter getInstance(@NotNull MainActivity ourContext, @NotNull String justName, @NotNull BestWishesFragment bestWishesFragment) {
        if (ourInstance == null) {
            synchronized (DashBoardTitleSuggestionAdapter.class) {
                ourInstance = new DashBoardTitleSuggestionAdapter(ourContext, justName,bestWishesFragment);
            }
        }
        return ourInstance;
    }

    private DashBoardTitleSuggestionAdapter(MainActivity ourContext, String justName,BestWishesFragment bestWishesFragment) {
        this.ourContext = ourContext;
        this.justName = justName;
        this.bestWishesFragment = bestWishesFragment;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        switch (viewType) {
            case AppConfig.suggestion_title_for_dash_board_type_text:
                return new AllTypeOfViews.TextForSuggestionDashBoardHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_suggestion_dash_board_title_text, parent, false));

            default:
                return new AllTypeOfViews.TextForSuggestionDashBoardHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_suggestion_dash_board_title_text, parent, false));
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        final AppMessageSuggestion appMessageSuggestion = AppConfig.appMessageSuggestions.get(position);
        switch (appMessageSuggestion.getType()) {
            case AppConfig.suggestion_title_for_dash_board_type_text:
                ((AllTypeOfViews.TextForSuggestionDashBoardHolder) viewHolder).onBindView(AppConfig.appMessageSuggestions,appMessageSuggestion, position,this,bestWishesFragment);
                break;

            default:
                ((AllTypeOfViews.TextForSuggestionDashBoardHolder) viewHolder).onBindView(AppConfig.appMessageSuggestions, appMessageSuggestion, position, this, bestWishesFragment);
                break;
        }
    }

    @Override
    public int getItemViewType(int position) {
        final AppMessageSuggestion appMessageSuggestion = AppConfig.appMessageSuggestions.get(position);
        switch (appMessageSuggestion.getType()) {
            case AppConfig.suggestion_title_for_dash_board_type_text:
                return AppConfig.suggestion_title_for_dash_board_type_text;

            default:
                return AppConfig.suggestion_title_for_dash_board_type_text;
        }
    }

    @Override
    public int getItemCount() {
        return AppConfig.appMessageSuggestions.size();
    }
}




/*
public class DashBoardTitleSuggestionAdapter {
    private static Query queryChatMessageSuggestion = FirebaseDatabase.getInstance().getReference().child("DashBoardSuggestion").orderByChild("orderBy");

    public static RecyclerView.Adapter newAdapter() {
        FirebaseRecyclerOptions<AppMessageSuggestion> options = new FirebaseRecyclerOptions.Builder<AppMessageSuggestion>()
                .setQuery(queryChatMessageSuggestion, AppMessageSuggestion.class)
                .setLifecycleOwner(MainActivity.ourContext)
                .build();

        return new FirebaseRecyclerAdapter<AppMessageSuggestion, RecyclerView.ViewHolder>(options) {
            @NonNull
            @Override
            public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
                switch (viewType) {
                    case AppConfig.suggestion_title_for_dash_board_type_text:
                        return new AllTypeOfViews.TextForSuggestionDashBoardHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_suggestion_live_chat_message_text, parent, false));

                    default:
                        return new AllTypeOfViews.TextForSuggestionDashBoardHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_suggestion_live_chat_message_text, parent, false));
                }
            }

            @Override
            protected void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position, @NonNull AppMessageSuggestion appMessageSuggestion) {
                switch (appMessageSuggestion.type) {
                    case AppConfig.suggestion_title_for_dash_board_type_text:
                        ((AllTypeOfViews.TextForSuggestionDashBoardHolder) viewHolder).onBindView(appMessageSuggestion, position);
                        break;

                    default:
                        ((AllTypeOfViews.TextForSuggestionDashBoardHolder) viewHolder).onBindView(appMessageSuggestion, position);
                        break;
                }
            }

            @Override
            public int getItemViewType(int position) {
                AppMessageSuggestion appMessageSuggestion = getItem(position);
                switch (appMessageSuggestion.type) {
                    case AppConfig.suggestion_title_for_dash_board_type_text:
                        return AppConfig.suggestion_title_for_dash_board_type_text;

                    default:
                        return AppConfig.suggestion_title_for_dash_board_type_text;
                }
            }
        };
    }
}*/
