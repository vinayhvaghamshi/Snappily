package com.snappily;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.exception.InvalidStateException;
import com.rd.veuisdk.R;
import com.rd.veuisdk.VideoEditActivity;
import com.rd.veuisdk.VideoView;
import com.rd.veuisdk.manager.VideoMetadataRetriever;
import com.snappily.call_backs.ResetCameraCallBacks;
import com.snappily.call_backs.StoreVideoToLocalCallBacks;
import com.snappily.configs.AppConfig;
import com.snappily.models.AppDownload;
import com.snappily.services.FileShareWithinNativeDialogBox;
import com.videoplayer.Jzvd;
import com.videoplayer.JzvdStd;

import java.io.File;
import java.util.Date;
import java.util.Formatter;
import java.util.Locale;


public class VideoPlayerActivity extends AppCompatActivity {

    public static final String ACTION_PATH = "ACTION_PATH";
    private ImageView uImgVideoPlayerShare;
    private String path;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_player);
        path = getIntent().getStringExtra(ACTION_PATH);
        JzvdStd uJzvdStdVideoPlayer = (JzvdStd) findViewById(R.id.uJzvdStdVideoPlayer);

        TextView uTxtVideoPlayerName = (TextView) findViewById(R.id.uTxtVideoPlayerName);
        uTxtVideoPlayerName.setText(new File(path).getName());

        ImageView uImgVideoPlayerBack = (ImageView) findViewById(R.id.uImgVideoPlayerBack);
        uImgVideoPlayerBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });

        uImgVideoPlayerShare = (ImageView) findViewById(R.id.uImgVideoPlayerShare);
        uImgVideoPlayerShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onShareCreatedVideo();
            }
        });

        uJzvdStdVideoPlayer.setUp(path, "", Jzvd.SCREEN_WINDOW_NORMAL);

//        uJzvdStdVideoPlayer.thumbImageView.setScaleType(ImageView.ScaleType.FIT_XY);

        Glide.with(VideoPlayerActivity.this)
                .load(path)
                .into(uJzvdStdVideoPlayer.thumbImageView);

        AppDownload appDownload = new AppDownload();
        appDownload.publisher_name = "My Creation";
        appDownload.publisher_for_what = "Saved by me.!";
        appDownload.data = new File(path).toString();
        appDownload.message = "";
        appDownload.media_mime_type = "media_mime_type";
        appDownload.media_mime_type_int = 333;

        MediaMetadataRetriever metaRetriever = new MediaMetadataRetriever();
        metaRetriever.setDataSource(new File(path).toString());
        appDownload.height = Integer.parseInt(metaRetriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_HEIGHT));
        appDownload.width = Integer.parseInt(metaRetriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_WIDTH));

        appDownload.status = 1;
        appDownload.media_url = new File(path).toString();
        appDownload.time_stamp = new Date().toString();
        appDownload.type = 1113;
        if (StoreVideoToLocalCallBacks.onStoreVideoToLocalCallBacksListener != null) {
            StoreVideoToLocalCallBacks.onStoreVideoToLocalCallBacksListener.onStoreVideoToLocalCallBacks(appDownload);
        }
    }

    private void onShareCreatedVideo() {
        uImgVideoPlayerShare.startAnimation(AnimationUtils.loadAnimation(this, R.anim.anim_for_all_click));
        new FileShareWithinNativeDialogBox().ShareWithinCreatedVideoFromSnappily(this, new File(path).getName(), path);
    }

    @Override
    public void onBackPressed() {
        if (ResetCameraCallBacks.onResetCameraListener != null) {
            ResetCameraCallBacks.onResetCameraListener.onResetCamera(10);
        }

        super.onBackPressed();
        this.setResult(AppConfig.back_press_of_video_player_activity);
        Jzvd.goOnPlayOnPause();
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Jzvd.goOnPlayOnPause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        Jzvd.goOnPlayOnPause();
    }

    @Override
    protected void onPause() {
        super.onPause();
        Jzvd.goOnPlayOnPause();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Jzvd.releaseAllVideos();
    }
}
