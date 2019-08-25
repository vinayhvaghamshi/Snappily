package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.media.MediaPlayer;
import android.media.MediaPlayer.OnCompletionListener;
import android.media.MediaPlayer.OnErrorListener;
import android.media.MediaPlayer.OnPreparedListener;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.VideoView;
import android.widget.SeekBar.OnSeekBarChangeListener;

import com.rd.lib.ui.PreviewFrameLayout;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.utils.charr;
import com.rd.veuisdk.utils.switchh;

@SuppressLint({"HandlerLeak"})
public class VideoPreviewActivity extends BaseActivity {
    PreviewFrameLayout This;
    TextView thing;
    TextView of;
    SeekBar darkness;
    ImageView I;
    VideoView acknowledge;
    private int mine;
    private String From;
    private Runnable The = new Runnable() {
        public void run() {
            int var1 = VideoPreviewActivity.this.acknowledge.getCurrentPosition();
            VideoPreviewActivity.this.acknowledge.postDelayed(this, 100L);
            VideoPreviewActivity.this.darkness.setProgress(var1);
            VideoPreviewActivity.this.thing.setText(VideoPreviewActivity.this.This(var1));
        }
    };
    private OnClickListener Tempest = new OnClickListener() {
        public void onClick(View var1) {
            VideoPreviewActivity.this.clickView(var1);
        }
    };
    private OnSeekBarChangeListener V = new OnSeekBarChangeListener() {
        private boolean thing;

        public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
            if (var3) {
                VideoPreviewActivity.this.thing.setText(charr.This((long)var2, false, true));
                VideoPreviewActivity.this.thing(var2);
            }

        }

        public void onStartTrackingTouch(SeekBar var1) {
            if (VideoPreviewActivity.this.acknowledge.isPlaying()) {
                VideoPreviewActivity.this.of();
                this.thing = true;
            } else {
                this.thing = false;
            }

        }

        public void onStopTrackingTouch(SeekBar var1) {
            if (this.thing) {
                VideoPreviewActivity.this.thing();
            }

        }
    };

    public VideoPreviewActivity() {
    }

    @SuppressLint({"NewApi"})
    protected void onCreate(Bundle var1) {
        super.onCreate(var1);
        this.mStrActivityPageName = this.getString(string.priview_title);
        this.setContentView(R.layout.activity_video_prieview);
        Intent var2 = this.getIntent();
        Uri var3 = null;
        if ("android.intent.action.VIEW".equals(var2.getAction())) {
            var3 = var2.getData();
        } else {
            this.From = var2.getStringExtra("action_path");
        }

        this.This = (PreviewFrameLayout)this.findViewById(id.rlPreview);
        this.thing = (TextView)this.findViewById(id.tvEditorCurrentPos);
        this.of = (TextView)this.findViewById(id.tvEditorDuration);
        this.darkness = (SeekBar)this.findViewById(id.sbEditor);
        this.I = (ImageView)this.findViewById(id.ivPlayerState);
        this.acknowledge = (VideoView)this.findViewById(id.vvPriview);
        this.findViewById(id.btnLeft).setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                VideoPreviewActivity.this.onBackPressed();
            }
        });
        TextView var4 = (TextView)this.findViewById(id.tvTitle);
        var4.setText(this.mStrActivityPageName);
        this.This.setClickable(true);
        this.This.setOnClickListener(this.Tempest);
        this.darkness.setOnSeekBarChangeListener(this.V);
        this.darkness.setMax(100);
        this.mine = -1;
        this.acknowledge.setOnPreparedListener(new OnPreparedListener() {
            public void onPrepared(MediaPlayer var1) {
                VideoPreviewActivity.this.This(var1);
            }
        });
        this.acknowledge.setOnErrorListener(new OnErrorListener() {
            public boolean onError(MediaPlayer var1, int var2, int var3) {
                switchh.This(VideoPreviewActivity.this, string.preview_error);
                VideoPreviewActivity.this.onBackPressed();
                return false;
            }
        });
        this.acknowledge.setOnCompletionListener(new OnCompletionListener() {
            public void onCompletion(MediaPlayer var1) {
                VideoPreviewActivity.this.This();
                VideoPreviewActivity.this.acknowledge.removeCallbacks(VideoPreviewActivity.this.The);
            }
        });
        if (!TextUtils.isEmpty(this.From)) {
            this.acknowledge.setVideoPath(this.From);
        }

        if (null != var3) {
            this.acknowledge.setVideoURI(var3);
        }

    }

    @SuppressLint("WrongConstant")
    private void This(MediaPlayer var1) {
        if (this.I.getVisibility() != 0) {
            this.I.setVisibility(0);
        }

        this.thing(0);
        if (this.mine == -1) {
            this.thing.setText(this.This(0));
            this.of.setText(this.This(var1.getDuration()));
            this.darkness.setMax(var1.getDuration());
            this.This(var1.getVideoWidth(), var1.getVideoHeight());
        }

        this.thing();
    }

    private String This(int var1) {
        return charr.This((long)var1, false, true);
    }

    private void thing(int var1) {
        this.acknowledge.removeCallbacks(this.The);
        this.acknowledge.seekTo(var1);
    }

    @SuppressLint("WrongConstant")
    private void This() {
        this.thing(0);
        this.darkness.setProgress(0);
        this.I.setImageResource(drawable.btn_play);
        this.I.setVisibility(0);
        this.thing.setText(charr.This(0L, false, true));
    }

    protected void This(int var1, int var2) {
        if (this.This != null) {
            if (var1 > 0 && var2 > 0) {
                this.This.setAspectRatio((double)((float)var1 / (float)var2));
            } else {
                this.This.setAspectRatio(1.3333333333333333D);
            }
        }

    }

    public void onBackPressed() {
        if (null != this.acknowledge && this.acknowledge.isPlaying()) {
            this.of();
        }

        super.onBackPressed();
    }

    public void clickView(View var1) {
        if (this.acknowledge.isPlaying()) {
            this.of();
        } else {
            this.thing();
        }

    }

    protected void onPause() {
        super.onPause();
        if (null != this.acknowledge) {
            this.mine = this.acknowledge.getCurrentPosition();
            this.of();
        }

    }

    protected void onDestroy() {
        if (null != this.acknowledge) {
            this.acknowledge.stopPlayback();
        }

        super.onDestroy();
    }

    protected void onResume() {
        super.onResume();
        if (this.mine > 0 && null != this.acknowledge) {
            this.thing(this.mine);
            this.mine = -1;
            this.thing();
        }

    }

    @SuppressLint("WrongConstant")
    private void thing() {
        this.acknowledge.start();
        this.I.setImageResource(drawable.btn_pause);
        @SuppressLint("ResourceType") Animation var1 = AnimationUtils.loadAnimation(this.getApplicationContext(), 17432577);
        this.I.setAnimation(var1);
        this.I.setVisibility(4);
        this.acknowledge.removeCallbacks(this.The);
        this.acknowledge.post(this.The);
    }

    @SuppressLint("WrongConstant")
    private void of() {
        if (this.acknowledge.isPlaying()) {
            this.acknowledge.pause();
        }

        this.I.setImageResource(drawable.btn_play);
        this.I.setVisibility(0);
        this.acknowledge.removeCallbacks(this.The);
    }
}
