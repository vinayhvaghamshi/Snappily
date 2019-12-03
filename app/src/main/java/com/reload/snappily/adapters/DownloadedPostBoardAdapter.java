package com.reload.snappily.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.reload.snappily.MainActivity;
import com.reload.snappily.R;
import com.reload.snappily.configs.AppConfig;
import com.reload.snappily.databases.DataProvider;
import com.reload.snappily.layouts.AllTypeOfViews;
import com.snappily.models.AppDownload;

import java.util.ArrayList;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class DownloadedPostBoardAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static DownloadedPostBoardAdapter ourInstance;
    private final MainActivity ourContext;
    private final String justName;
    private final ArrayList<AppDownload> ListOfDownloads;

    public static DownloadedPostBoardAdapter getInstance(MainActivity ourContext, String justName) {
        /*if (ourInstance == null) {
            synchronized (DownloadedPostBoardAdapter.class) {
                if (ourInstance == null) {
                    ourInstance = new DownloadedPostBoardAdapter(ourContext, justName);
                }
            }
        }
        return ourInstance;*/

        return new DownloadedPostBoardAdapter(ourContext, justName);
    }

    private DownloadedPostBoardAdapter(MainActivity ourContext, String justName) {
        this.ourContext = ourContext;
        this.justName = justName;
        this.ListOfDownloads = DataProvider.Companion.getListOfDownloads();
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        switch (viewType) {
            case AppConfig.post_board_downloaded_text:
                return new AllTypeOfViews.DownloadOnlyTextHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_download_only_text, parent, false));

            case AppConfig.post_board_downloaded_image:
                return new AllTypeOfViews.DownloadTextWithImageHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_download_text_with_image, parent, false));

            case AppConfig.post_board_downloaded_video:
                return new AllTypeOfViews.DownloadTextWithVideoHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_download_text_with_video, parent, false));

            case AppConfig.post_board_downloaded_extra_bottom:
                return new AllTypeOfViews.DownloadExtraBottomHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_download_extra_bottom, parent, false));

            case AppConfig.post_board_downloaded_not_downloaded_any:
                return new AllTypeOfViews.DownloadNotDownloadedAnyHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_download_not_downloaded_any, parent, false));

            default:
                return new AllTypeOfViews.DownloadOnlyAdsHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_download_only_ads, parent, false));
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        AppDownload appDownload = ListOfDownloads.get(position);
        switch (appDownload.type) {
            case AppConfig.post_board_downloaded_text:
                ((AllTypeOfViews.DownloadOnlyTextHolder) holder).onBindView(appDownload, position);
                break;

            case AppConfig.post_board_downloaded_image:
                ((AllTypeOfViews.DownloadTextWithImageHolder) holder).onBindView(appDownload, position);
                break;

            case AppConfig.post_board_downloaded_video:
                ((AllTypeOfViews.DownloadTextWithVideoHolder) holder).onBindView(appDownload, position);
                break;

            case AppConfig.post_board_downloaded_extra_bottom:
                ((AllTypeOfViews.DownloadExtraBottomHolder) holder).onBindView(appDownload, position);
                break;

            case AppConfig.post_board_downloaded_not_downloaded_any:
                ((AllTypeOfViews.DownloadNotDownloadedAnyHolder) holder).onBindView(appDownload, position);
                break;

            default:
                ((AllTypeOfViews.DownloadOnlyAdsHolder) holder).onBindView(appDownload, position);
                break;
        }
    }

    @Override
    public int getItemViewType(int position) {
        AppDownload appDownload = ListOfDownloads.get(position);
        switch (appDownload.type) {
            case AppConfig.post_board_downloaded_text:
                return AppConfig.post_board_downloaded_text;

            case AppConfig.post_board_downloaded_image:
                return AppConfig.post_board_downloaded_image;

            case AppConfig.post_board_downloaded_video:
                return AppConfig.post_board_downloaded_video;

            case AppConfig.post_board_downloaded_extra_bottom:
                return AppConfig.post_board_downloaded_extra_bottom;

            case AppConfig.post_board_downloaded_not_downloaded_any:
                return AppConfig.post_board_downloaded_not_downloaded_any;

            default:
                return AppConfig.post_board_downloaded_ads;
        }
    }

    @Override
    public int getItemCount() {
        return ListOfDownloads.size();
    }

    public void NotifyDataSetChanged() {
        MainActivity.ourContext.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                notifyDataSetChanged();
            }
        });
    }
}
