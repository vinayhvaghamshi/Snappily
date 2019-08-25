package com.reload.snappily.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.reload.snappily.MainActivity;
import com.reload.snappily.R;
import com.reload.snappily.configs.AppConfig;
import com.reload.snappily.layouts.AllTypeOfViews;
import com.reload.snappily.models.AppPosts;
import com.reload.snappily.models.BestWishesPost;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class MoreVideoDetailsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    public static MoreVideoDetailsAdapter ourInstance;
    private final MainActivity ourContext;
    private final String justName;

    public ArrayList<BestWishesPost.Result> appPosts;

    @NonNull
    public static MoreVideoDetailsAdapter getInstance(@NotNull MainActivity ourContext, @NotNull String justName) {
        if (ourInstance == null) {
            synchronized (MoreVideoDetailsAdapter.class) {
                ourInstance = new MoreVideoDetailsAdapter(ourContext, justName);
            }
        }
        return ourInstance;
    }

    private MoreVideoDetailsAdapter(MainActivity ourContext, String justName) {
        this.ourContext = ourContext;
        this.justName = justName;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        switch (viewType) {
            case AppConfig.more_video_details_header:
                return new AllTypeOfViews.MoreVideoDetailsHeader(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_more_video_details_header, parent, false));

            case AppConfig.more_video_details_title:
                return new AllTypeOfViews.MoreVideoDetailsMainContent(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_post_board_text_with_multiple_image_old_style, parent, false));

            case AppConfig.more_video_details_main_content:
                return new AllTypeOfViews.MoreVideoDetailsMainContent(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_more_video_details_main_content, parent, false));

            default:
                return new AllTypeOfViews.MoreVideoDetailsMainContent(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_more_video_details_main_content, parent, false));
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        final BestWishesPost.Result appPost = appPosts.get(position);
        switch (appPost.type) {
            case AppConfig.more_video_details_header:
                ((AllTypeOfViews.MoreVideoDetailsHeader) holder).onBindView(this,appPosts,appPost, position);
                break;

            case AppConfig.more_video_details_title:
                ((AllTypeOfViews.MoreVideoDetailsMainContent) holder).onBindView(this, appPosts, appPost, position);
                break;

            case AppConfig.more_video_details_main_content:
                ((AllTypeOfViews.MoreVideoDetailsMainContent) holder).onBindView(this,appPosts,appPost, position);
                break;

            default:
                ((AllTypeOfViews.MoreVideoDetailsMainContent) holder).onBindView(this, appPosts, appPost, position);
        }
    }


    @Override
    public int getItemViewType(int position) {
        final BestWishesPost.Result appPost = appPosts.get(position);
        switch (appPost.type) {
            case AppConfig.more_video_details_header:
                return AppConfig.more_video_details_header;

            case AppConfig.more_video_details_title:
                return AppConfig.more_video_details_title;

            case AppConfig.more_video_details_main_content:
                return AppConfig.more_video_details_main_content;

            default:
                return AppConfig.more_video_details_footer;
        }
    }

    @Override
    public int getItemCount() {
        return appPosts.size();
    }
}
