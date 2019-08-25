package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.SeekBar.OnSeekBarChangeListener;

import com.rd.lib.ui.PreviewFrameLayout;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.VirtualVideoView;
import com.rd.vecore.VirtualVideoView.VideoViewListener;
import com.rd.vecore.exception.InvalidStateException;
import com.rd.vecore.models.EffectInfo;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MediaType;
import com.rd.vecore.models.Scene;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.fragment.tryy;
import com.rd.veuisdk.fragment.tryy.doo;
import com.rd.veuisdk.ui.RdSeekBar;
import com.rd.veuisdk.utils.charr;
import com.rd.veuisdk.utils.intt;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.switchh;

import java.util.ArrayList;

public class MediaEffectActivity extends BaseActivity implements doo, neww {
    private PreviewFrameLayout This;
    private TextView thing;
    private VirtualVideoView of;
    private RdSeekBar darkness;
    private int I;
    private MediaObject acknowledge;
    private boolean mine = true;
    private VirtualVideo From;
    private tryy The;
    private int Tempest = 0;
    private VideoViewListener V = new VideoViewListener() {
        private float thing;

        public void onPlayerPrepared() {
            returnn.This();
            this.thing = -1.0F;
            MediaEffectActivity.this.Tempest = switchh.This(MediaEffectActivity.this.of.getDuration());
            MediaEffectActivity.this.darkness.setMax(MediaEffectActivity.this.Tempest);
            MediaEffectActivity.this.thing.setText(charr.This((long) MediaEffectActivity.this.Tempest, true, true));
            MediaEffectActivity.this.This(MediaEffectActivity.this.of.getVideoWidth(), MediaEffectActivity.this.of.getVideoHeight());
            if (null != MediaEffectActivity.this.The) {
                MediaEffectActivity.this.The.thing();
            }

        }

        public boolean onPlayerError(int var1, int var2) {
            MediaEffectActivity.this.onToast(MediaEffectActivity.this.getString(string.preview_error));
            MediaEffectActivity.this.onBackPressed();
            return false;
        }

        public void onPlayerCompletion() {
            MediaEffectActivity.this.thisss();
        }

        public void onGetCurrentPosition(float var1) {
            if (null != MediaEffectActivity.this.The) {
                MediaEffectActivity.this.The.This(var1);
            }

            if (var1 < this.thing && MediaEffectActivity.this.mine) {
                this.thing = -1.0F;
                MediaEffectActivity.this.mine = false;
                MediaEffectActivity.this.madness();
                MediaEffectActivity.this.thisss();
            } else {
                this.thing = var1;
                MediaEffectActivity.this.darkness.setProgress(switchh.This(var1));
            }

        }
    };
    private ArrayList<EffectInfo> i;

    public MediaEffectActivity() {
    }

    static void This(Context var0, MediaObject var1, int var2) {
        Intent var3 = new Intent(var0, MediaEffectActivity.class);
        var3.putExtra("intent_media_object", var1);
        ((Activity) var0).startActivityForResult(var3, var2);
    }

    @SuppressLint("WrongConstant")
    protected void onCreate(Bundle var1) {
        super.onCreate(var1);
        this.setContentView(layout.activity_media_filter);
        this.findViewById(id.bottomLayout).setVisibility(8);
        this.TAG = "MediaEffectActivity";
        this.mStrActivityPageName = this.getString(string.effect);
        this.From = new VirtualVideo();
        this.acknowledge = (MediaObject) this.getIntent().getParcelableExtra("intent_media_object");
        this.Tempest = switchh.This(this.acknowledge.getDuration());
        ArrayList var2 = this.acknowledge.getEffectInfos();
        this.i = new ArrayList();
        if (null != var2) {
            this.i.addAll(var2);
        }

        this.Though();
        this.i();
        this.The = tryy.This(SdkEntry.getSdkService().of().getEffectUrl());
        this.This((Fragment) this.The);
    }

    private void This(Fragment var1) {
        FragmentTransaction var2 = this.getSupportFragmentManager().beginTransaction();
        var2.replace(id.fl_fragment_container, var1);
        var2.commit();
    }

    private void i() {
        this.darkness.This((int[]) null);
        this.of.reset();
        this.From.reset();

        try {
            Scene var1 = VirtualVideo.createScene();
            var1.addMedia(this.acknowledge);
            this.From.addScene(var1);
            this.From.build(this.of);
        } catch (InvalidStateException var2) {
            var2.printStackTrace();
        }

    }

    @SuppressLint("WrongConstant")
    private void Though() {
        this.This = (PreviewFrameLayout) this.findViewById(id.rlPreview);
        this.thing = (TextView) this.findViewById(id.tvEditorDuration);
        this.findViewById(id.ivPlayerState).setVisibility(8);
        this.of = (VirtualVideoView) this.findViewById(id.epvPreview);
        PreviewFrameLayout var1 = (PreviewFrameLayout) this.findViewById(id.rlPreviewLayout);
        var1.setAspectRatio((double) intt.This);
        TextView var2 = (TextView) this.findViewById(id.tvTitle);
        var2.setText(this.mStrActivityPageName);
        this.findViewById(id.btnLeft).setVisibility(4);
        this.This.setClickable(true);
        this.I = -1;
        this.of = (VirtualVideoView) this.findViewById(id.epvPreview);
        this.of.setClearFirst(true);
        this.of.setAutoRepeat(this.mine);
        this.of.setOnPlaybackListener(this.V);
        this.darkness = (RdSeekBar) this.findViewById(id.pbPreview);
        this.darkness.setVisibility(8);
        this.darkness.setOnSeekBarChangeListener(new OnSeekBarChangeListener() {
            boolean This;

            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                if (var3) {
                    MediaEffectActivity.this.of.seekTo(switchh.This(var2));
                }

            }

            public void onStartTrackingTouch(SeekBar var1) {
                if (this.This = MediaEffectActivity.this.of.isPlaying()) {
                    MediaEffectActivity.this.of.pause();
                }

            }

            public void onStopTrackingTouch(SeekBar var1) {
                if (this.This) {
                    MediaEffectActivity.this.of.start();
                }

            }
        });
    }

    private void thisss() {
        if (null != this.The) {
            this.The.This();
        }

        this.of.seekTo(0.0F);
        this.darkness.setProgress(0);
        this.of.setAutoRepeat(this.mine);
    }

    protected void This(int var1, int var2) {
        this.This.setAspectRatio((double) ((float) var1 / (float) var2));
    }

    protected void onResume() {
        super.onResume();
        if (this.I == 0) {
            this.of.seekTo(0.0F);
        }

        if (this.I > 0 && null != this.of) {
            this.of.seekTo((float) this.I);
            this.I = -1;
        }

    }

    protected void onPause() {
        super.onPause();
        if (null != this.of) {
            this.of.pause();
            this.I = switchh.This(this.of.getCurrentPosition());
            this.madness();
        }

    }

    protected void onDestroy() {
        if (null != this.of) {
            this.of.stop();
            this.of.reset();
        }

        if (null != this.From) {
            this.From.release();
            this.From = null;
        }

        super.onDestroy();
    }

    private void be() {
        this.of.start();
    }

    private void madness() {
        if (this.of.isPlaying()) {
            this.of.pause();
        }

    }

    public void This() {
        if (this.of != null) {
            this.be();
        }
    }

    public void thing() {
        this.madness();
    }

    public void thing(int var1) {
        this.of.seekTo(switchh.This(var1));
    }

    public int mine() {
        return this.Tempest;
    }

    public int of() {
        return switchh.This(this.of.getCurrentPosition());
    }

    public boolean I() {
        return this.of != null && this.of.isPlaying();
    }

    public VirtualVideoView darkness() {
        return this.of;
    }

    public ArrayList<EffectInfo> b_() {
        if (null == this.i) {
            this.i = new ArrayList();
        }

        return this.i;
    }

    public VirtualVideo From() {
        VirtualVideo var1 = new VirtualVideo();
        Scene var2 = VirtualVideo.createScene();
        var2.addMedia(this.acknowledge.clone());
        var1.addScene(var2);
        return var1;
    }

    public void This(ArrayList<EffectInfo> var1) {
        boolean var2 = this.I();
        if (var2) {
            this.thing();
        }

        this.i = var1;
        this.acknowledge.setEffectInfos(this.i);
        this.From.updateEffects(this.of, this.acknowledge);
        if (var2) {
            this.be();
        }

    }

    public void This(ArrayList<EffectInfo> var1, int var2) {
        boolean var3 = this.of.isPlaying();
        if (var3) {
            this.thing();
        }

        this.i = var1;
        this.acknowledge.setEffectInfos(this.i);
        this.i();
        this.thing(var2);
    }

    public void The() {
        this.onBackPressed();
    }

    public void thing(ArrayList<EffectInfo> var1) {
        this.i = var1;
        this.acknowledge.setEffectInfos(var1);
        Intent var2 = new Intent();
        var2.putExtra("intent_media_object", this.acknowledge);
        this.setResult(-1, var2);
        this.finish();
    }

    public MediaObject Tempest() {
        return this.acknowledge.getMediaType() == MediaType.MEDIA_VIDEO_TYPE ? this.acknowledge : null;
    }

    public boolean V() {
        return false;
    }
}
