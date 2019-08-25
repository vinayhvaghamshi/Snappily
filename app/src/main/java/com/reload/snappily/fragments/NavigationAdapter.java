package com.reload.snappily.fragments;

/*
 * Created by Administer on 12 January 2019.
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

import java.util.ArrayList;

public class NavigationAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static NavigationAdapter ourInstance;
    private final ArrayList<AppNavigation> appNavigation;
    private final MainActivity mainActivity;

    public static NavigationAdapter getInstance(ArrayList<AppNavigation> appNavigation, MainActivity mainActivity) {
        if (ourInstance == null) {
            ourInstance = new NavigationAdapter(appNavigation, mainActivity);
        }
        return ourInstance;
    }

    private NavigationAdapter(ArrayList<AppNavigation> appNavigation, MainActivity mainActivity) {
        this.appNavigation = appNavigation;
        this.mainActivity = mainActivity;
        appNavigation.get(1).forUpdateType = 1;
        notifyDataSetChanged();
    }

    @Override
    public int getItemCount() {
        return appNavigation.size();
    }

    @Override
    public int getItemViewType(int position) {
        final AppNavigation mTempModel = appNavigation.get(position);
        switch (mTempModel.type) {
            case AppConfig.navigation_type_header:
                return AppConfig.navigation_type_header;

            case AppConfig.navigation_type_main_content:
                return AppConfig.navigation_type_main_content;

            case AppConfig.navigation_type_divider:
                return AppConfig.navigation_type_divider;

            case AppConfig.navigation_type_small_main_content:
                return AppConfig.navigation_type_small_main_content;

            case AppConfig.navigation_type_footer:
                return AppConfig.navigation_type_footer;

            default:
                return AppConfig.navigation_type_main_content;
        }
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        switch (viewType) {
            case AppConfig.navigation_type_header:
                return new AllTypeOfViews.navigationHeaderHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_navigation_header, parent, false));

            case AppConfig.navigation_type_main_content:
                return new AllTypeOfViews.navigationMainContentHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_navigation_main_content, parent, false));

            case AppConfig.navigation_type_divider:
                return new AllTypeOfViews.navigationDividerHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_navigation_divider, parent, false));

            case AppConfig.navigation_type_small_main_content:
                return new AllTypeOfViews.navigationSmallMainContentHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_navigation_small_main_content, parent, false));

            case AppConfig.navigation_type_footer:
                return new AllTypeOfViews.navigationFooterContentHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_navigation_footer, parent, false));

            default:
                return new AllTypeOfViews.navigationMainContentHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_navigation_main_content, parent, false));
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        final AppNavigation mTempModel = appNavigation.get(position);
        switch (viewHolder.getItemViewType()) {
            case AppConfig.navigation_type_header:
                ((AllTypeOfViews.navigationHeaderHolder) viewHolder).onBindView(mTempModel, position);
                break;

            case AppConfig.navigation_type_main_content:
                ((AllTypeOfViews.navigationMainContentHolder) viewHolder).onBindView(appNavigation, mTempModel, position);
                break;

            case AppConfig.navigation_type_divider:
                ((AllTypeOfViews.navigationDividerHolder) viewHolder).onBindView(mTempModel, position);
                break;

            case AppConfig.navigation_type_small_main_content:
                ((AllTypeOfViews.navigationSmallMainContentHolder) viewHolder).onBindView(mTempModel, position);
                break;

            case AppConfig.navigation_type_footer:
                ((AllTypeOfViews.navigationFooterContentHolder) viewHolder).onBindView(appNavigation, mTempModel, position);
                break;

            default:
                ((AllTypeOfViews.navigationMainContentHolder) viewHolder).onBindView(appNavigation, mTempModel, position);
                break;
        }
    }
}
