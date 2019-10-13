package com.snappily;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ExoPlayerFactory;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.extractor.DefaultExtractorsFactory;
import com.google.android.exoplayer2.source.ExtractorMediaSource;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.DefaultDataSourceFactory;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.util.Util;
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

import java.io.File;
import java.util.Date;
import java.util.Formatter;
import java.util.Locale;


public class VideoPlayerActivity extends AppCompatActivity {

    public static final String ACTION_PATH = "ACTION_PATH";
    private ImageView uImgVideoPlayerShare;
    private SimpleExoPlayer exoPlayer;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);

        setContentView(R.layout.activity_video_player);
        final String path = getIntent().getStringExtra(ACTION_PATH);

        PlayerView playerView = (PlayerView) findViewById(R.id.playerView);
        ImageView imageView = (ImageView) findViewById(R.id.imageView);
        Glide.with(VideoPlayerActivity.this)
                .load(path)
                .into(imageView);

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
                onShareCreatedVideo(path);
            }
        });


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

        setUpExoPlayer(playerView, imageView, path);
    }

    private void setUpExoPlayer(PlayerView playerView, final ImageView imageView, String path) {
        exoPlayer = ExoPlayerFactory.newSimpleInstance(this);

        DataSpec dataSpec = new DataSpec(Uri.fromFile(new File(path)));
        final FileDataSource fileDataSource = new FileDataSource();

        try {
            fileDataSource.open(dataSpec);
        } catch (FileDataSource.FileDataSourceException e) {
            e.printStackTrace();
        }

        DataSource.Factory factory = new DataSource.Factory() {
            @Override
            public DataSource createDataSource() {
                return fileDataSource;
            }
        };

        MediaSource audioSource = new ExtractorMediaSource(fileDataSource.getUri(), factory, new DefaultExtractorsFactory(), null, null);
        playerView.setPlayer(exoPlayer);
        exoPlayer.prepare(audioSource);
        exoPlayer.seekTo(exoPlayer.getContentPosition());

        exoPlayer.addListener(new Player.EventListener() {
            @Override
            public void onTimelineChanged(Timeline timeline, @Nullable Object manifest, int reason) {

            }

            @Override
            public void onTracksChanged(TrackGroupArray trackGroups, TrackSelectionArray trackSelections) {

            }

            @Override
            public void onLoadingChanged(boolean isLoading) {

            }

            @Override
            public void onPlayerStateChanged(boolean playWhenReady, int playbackState) {
                switch (playbackState) {
                    case Player.STATE_BUFFERING:
                        imageView.setAlpha(0.5f);
//                        uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.VISIBLE);
                        break;

                    case Player.STATE_ENDED:
//                                    player.seekTo(0);
                        /* player.setPlayWhenReady(true);*/
//                                    resumePlayer();
                                    /*imgPlay.animate().alpha(0f).start();
                                    player.setPlayWhenReady(true);
                                    player.getPlaybackState();*/
                        break;

                    case Player.STATE_IDLE:
                        break;

                    case Player.STATE_READY:
                        //exoPlayer.setPlayWhenReady(true);
//                                uImgFullScreenSingleVideoThumbnail.animate().alpha(0f).start();
                        imageView.animate().alpha(0).setDuration(200).start();
//                        uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.GONE);
                        break;

                    default:
                        // status = PlaybackStatus.IDLE;
                        break;
                }
            }

            @Override
            public void onRepeatModeChanged(int repeatMode) {

            }

            @Override
            public void onShuffleModeEnabledChanged(boolean shuffleModeEnabled) {

            }

            @Override
            public void onPlayerError(ExoPlaybackException error) {

            }

            @Override
            public void onPositionDiscontinuity(int reason) {

            }

            @Override
            public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {

            }

            @Override
            public void onSeekProcessed() {

            }
        });
    }

    private void onShareCreatedVideo(String path) {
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
        pausePlayer();
    }

    private void releasePlayer() {
        if (exoPlayer != null) {
            exoPlayer.release();
            exoPlayer = null;
//            adsLoader.setPlayer(null);
        }
    }

    private void pausePlayer() {
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(false);
            exoPlayer.getPlaybackState();
        }
    }

    private void resumePlayer() {
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(true);
            exoPlayer.getPlaybackState();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        pausePlayer();
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        resumePlayer();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        releasePlayer();
    }
}
