package com.snappily;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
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
import com.rd.veuisdk.VideoView;
import com.rd.veuisdk.manager.VideoMetadataRetriever;

import java.io.File;
import java.util.Formatter;
import java.util.Locale;

import cn.jzvd.Jzvd;
import cn.jzvd.JzvdStd;

public class VideoPlayerActivity extends AppCompatActivity {

    public static final String ACTION_PATH = "ACTION_PATH";

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_player);
        String path = getIntent().getStringExtra(ACTION_PATH);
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

        uJzvdStdVideoPlayer.setUp(path, "", Jzvd.SCREEN_WINDOW_NORMAL);

//        uJzvdStdVideoPlayer.thumbImageView.setScaleType(ImageView.ScaleType.FIT_XY);

        Glide.with(VideoPlayerActivity.this)
                .load(path)
                .into(uJzvdStdVideoPlayer.thumbImageView);
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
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
