package com.reload.snappily.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.reload.snappily.MainActivity;
import com.reload.snappily.R;
import com.reload.snappily.configs.AppConfig;
import com.reload.snappily.layouts.AllTypeOfViews;
import com.reload.snappily.models.AppPosts;
import com.reload.snappily.models.BestWishesPost;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class MorePostAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    public static MorePostAdapter ourInstance;
    private final MainActivity ourContext;
    private final String justName;

    public ArrayList<BestWishesPost.Result> appPosts;

    @NonNull
    public static MorePostAdapter getInstance(@NotNull MainActivity ourContext, @NotNull String justName) {
        if (ourInstance == null) {
            synchronized (MorePostAdapter.class) {
                ourInstance = new MorePostAdapter(ourContext, justName);
            }
        }
        return ourInstance;
    }

    private MorePostAdapter(MainActivity ourContext, String justName) {
        this.ourContext = ourContext;
        this.justName = justName;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        switch (viewType) {
            case AppConfig.more_post_only_type_video:
                return new AllTypeOfViews.MorePostOnlyVideoHeader(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_more_post_only_video_more, parent, false));

           /* case AppConfig.more_post_only_video_more:
                return new AllTypeOfViews.MorePostOnlyVideoMoreHeader(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_more_post_only_video_more, parent, false));
*/
            default:
                return new AllTypeOfViews.MorePostOnlyVideoHeader(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_more_post_only_video_more, parent, false));
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        final BestWishesPost.Result appPost = appPosts.get(position);
        switch (appPost.type) {
            case AppConfig.more_post_only_type_video:
                ((AllTypeOfViews.MorePostOnlyVideoHeader) holder).onBindView(this, appPosts, appPost, position);
                break;

           /* case AppConfig.more_post_only_video_more:
                ((AllTypeOfViews.MorePostOnlyVideoMoreHeader) holder).onBindView(this, appPosts, appPost, position);
                break;
*/
            default:
                ((AllTypeOfViews.MorePostOnlyVideoHeader) holder).onBindView(this, appPosts, appPost, position);
        }
    }


    @Override
    public int getItemViewType(int position) {
        final BestWishesPost.Result appPost = appPosts.get(position);
        switch (appPost.type) {
            case AppConfig.more_post_only_type_video:
                return AppConfig.more_post_only_type_video;

           /* case AppConfig.more_post_only_video_more:
                return AppConfig.more_post_only_video_more;
*/
            default:
                return AppConfig.more_post_only_type_video;
        }
    }

    @Override
    public int getItemCount() {
        return appPosts.size();
    }
}