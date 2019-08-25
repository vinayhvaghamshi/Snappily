package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.SeekBar.OnSeekBarChangeListener;

import com.rd.lib.ui.PreviewFrameLayout;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.VirtualVideoView;
import com.rd.vecore.VirtualVideo.OnInfoListener;
import com.rd.vecore.VirtualVideoView.VideoViewListener;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.exception.InvalidStateException;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.VisualFilterConfig;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.fragment.casee;
import com.rd.veuisdk.fragment.elsee;
import com.rd.veuisdk.fragment.gotoo;
import com.rd.veuisdk.fragment.dooo.neww;
import com.rd.veuisdk.manager.UIConfiguration;
import com.rd.veuisdk.model.ClipInfo;
import com.rd.veuisdk.model.VideoOb;
import com.rd.veuisdk.ui.RdSeekBar;
import com.rd.veuisdk.utils.IMediaParamImp;
import com.rd.veuisdk.utils.charr;
import com.rd.veuisdk.utils.intt;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.switchh;
import com.rd.veuisdk.utils.throwss;

public class MediaFilterActivity extends BaseActivity implements neww {
    private PreviewFrameLayout This;
    private TextView thing;
    private ImageView of;
    private VirtualVideoView darkness;
    private RdSeekBar I;
    private int acknowledge;
    private Scene mine;
    private boolean From = true;
    private elsee The;
    private VirtualVideo Tempest;
    private IMediaParamImp V;
    private casee i;
    private OnClickListener Though;
    private VideoViewListener thiss;

    public MediaFilterActivity() {
        MediaFilterActivity.this.Though = new OnClickListener() {
            public void onClick(View var1) {
                if (MediaFilterActivity.this.darkness.isPlaying()) {
                    MediaFilterActivity.this.i();
                } else {
                    MediaFilterActivity.this.V();
                }

            }
        };
        MediaFilterActivity.this.thiss = new VideoViewListener() {
            private float thing;

            public void onPlayerPrepared() {
                returnn.This();
                this.thing = -1.0F;
                int var1 = switchh.This(MediaFilterActivity.this.darkness.getDuration());
                MediaFilterActivity.this.I.setMax(var1);
                MediaFilterActivity.this.thing.setText(charr.This((long) var1, true, true));
                MediaFilterActivity.this.thing(MediaFilterActivity.this.darkness.getVideoWidth(), MediaFilterActivity.this.darkness.getVideoHeight());
            }

            public boolean onPlayerError(int var1, int var2) {
                MediaFilterActivity.this.onToast(MediaFilterActivity.this.getString(string.preview_error));
                MediaFilterActivity.this.onBackPressed();
                return false;
            }

            public void onPlayerCompletion() {
                MediaFilterActivity.this.The();
            }

            public void onGetCurrentPosition(float var1) {
                if (var1 < this.thing && MediaFilterActivity.this.From) {
                    this.thing = -1.0F;
                    MediaFilterActivity.this.From = false;
                    MediaFilterActivity.this.i();
                    MediaFilterActivity.this.The();
                } else {
                    this.thing = var1;
                    MediaFilterActivity.this.I.setProgress(switchh.This(var1));
                }

            }
        };
    }

    static void This(Context var0, Scene var1, int var2) {
        Intent var3 = new Intent(var0, MediaFilterActivity.class);
        var3.putExtra("intent_extra_scene", var1);
        ((Activity) var0).startActivityForResult(var3, var2);
    }

    protected void onCreate(Bundle var1) {
        super.onCreate(var1);
        MediaFilterActivity.this.setContentView(R.layout.activity_media_filter);
        MediaFilterActivity.this.TAG = "MediaFilterActivity";
        MediaFilterActivity.this.mStrActivityPageName = MediaFilterActivity.this.getString(string.filter);
        MediaFilterActivity.this.Tempest = new VirtualVideo();
        MediaFilterActivity.this.mine = (Scene) MediaFilterActivity.this.getIntent().getParcelableExtra("intent_extra_scene");
        Object var2 = ((MediaObject) MediaFilterActivity.this.mine.getAllMedia().get(0)).getTag();
        if (var2 instanceof VideoOb) {
            IMediaParamImp var3 = ((VideoOb) var2).This();
            if (null != var3) {
                MediaFilterActivity.this.V = var3.i();
            } else {
                MediaFilterActivity.this.V = new IMediaParamImp();
            }
        } else {
            MediaFilterActivity.this.V = new IMediaParamImp();
        }

        MediaFilterActivity.this.From();
        MediaFilterActivity.this.darkness();
        MediaFilterActivity.this.V();
        UIConfiguration var4 = SdkEntry.getSdkService().of();
        if (!TextUtils.isEmpty(var4.filterUrl)) {
            MediaFilterActivity.this.The = com.rd.veuisdk.fragment.charr.This(var4.filterUrl);
            MediaFilterActivity.this.The.This(true);
            MediaFilterActivity.this.The.This(MediaFilterActivity.this.V);
            MediaFilterActivity.this.This((Fragment) MediaFilterActivity.this.The);
        } else if (var4.filterLayoutTpye == 3) {
            MediaFilterActivity.this.The = gotoo.of();
            MediaFilterActivity.this.The.This(true);
            MediaFilterActivity.this.The.This(MediaFilterActivity.this.V);
            MediaFilterActivity.this.This((Fragment) MediaFilterActivity.this.The);
        } else {
            MediaFilterActivity.this.i = casee.This();
            if (var4.filterLayoutTpye == 2) {
                MediaFilterActivity.this.i.This(true);
            } else {
                MediaFilterActivity.this.i.This(false);
            }

            MediaFilterActivity.this.i.This(MediaFilterActivity.this.V);
            MediaFilterActivity.this.This((Fragment) MediaFilterActivity.this.i);
        }

    }

    private void This(Fragment var1) {
        FragmentTransaction var2 = MediaFilterActivity.this.getSupportFragmentManager().beginTransaction();
        var2.replace(id.fl_fragment_container, var1);
        var2.commit();
    }

    private void darkness() {
        MediaFilterActivity.this.I.This((int[]) null);
        MediaFilterActivity.this.Tempest.reset();

        try {
            MediaFilterActivity.this.Tempest.addScene(MediaFilterActivity.this.mine);
            MediaFilterActivity.this.Tempest.build(MediaFilterActivity.this.darkness);
        } catch (InvalidStateException var2) {
            var2.printStackTrace();
        }

    }

    @SuppressLint("WrongConstant")
    private void From() {
        MediaFilterActivity.this.This = (PreviewFrameLayout) MediaFilterActivity.this.findViewById(id.rlPreview);
        MediaFilterActivity.this.thing = (TextView) MediaFilterActivity.this.findViewById(id.tvEditorDuration);
        MediaFilterActivity.this.of = (ImageView) MediaFilterActivity.this.findViewById(id.ivPlayerState);
        MediaFilterActivity.this.darkness = (VirtualVideoView) MediaFilterActivity.this.findViewById(id.epvPreview);
        PreviewFrameLayout var1 = (PreviewFrameLayout) MediaFilterActivity.this.findViewById(id.rlPreviewLayout);
        var1.setAspectRatio((double) intt.This);
        TextView var2 = (TextView) MediaFilterActivity.this.findViewById(id.tvTitle);
        var2.setText(MediaFilterActivity.this.mStrActivityPageName);
        MediaFilterActivity.this.findViewById(id.btnLeft).setVisibility(4);
        MediaFilterActivity.this.This.setClickable(true);
        MediaFilterActivity.this.acknowledge = -1;
        MediaFilterActivity.this.darkness = (VirtualVideoView) MediaFilterActivity.this.findViewById(id.epvPreview);
        MediaFilterActivity.this.darkness.setClearFirst(true);
        MediaFilterActivity.this.darkness.setAutoRepeat(MediaFilterActivity.this.From);
        MediaFilterActivity.this.darkness.setOnClickListener(MediaFilterActivity.this.Though);
        MediaFilterActivity.this.darkness.setOnPlaybackListener(MediaFilterActivity.this.thiss);
        MediaFilterActivity.this.darkness.setOnInfoListener(new OnInfoListener() {
            public boolean onInfo(int var1, int var2, Object var3) {
                if (var1 != 2 && var1 == VirtualVideo.INFO_WHAT_GET_VIDEO_HIGHTLIGHTS) {
                    int[] var4 = (int[]) ((int[]) var3);
                    MediaFilterActivity.this.I.This(var4);
                }

                return false;
            }
        });
        MediaFilterActivity.this.I = (RdSeekBar) MediaFilterActivity.this.findViewById(id.pbPreview);
        MediaFilterActivity.this.I.setOnSeekBarChangeListener(new OnSeekBarChangeListener() {
            boolean This;

            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                if (var3) {
                    MediaFilterActivity.this.darkness.seekTo(switchh.This(var2));
                }

            }

            public void onStartTrackingTouch(SeekBar var1) {
                if (this.This = MediaFilterActivity.this.darkness.isPlaying()) {
                    MediaFilterActivity.this.darkness.pause();
                }

            }

            public void onStopTrackingTouch(SeekBar var1) {
                if (this.This) {
                    MediaFilterActivity.this.darkness.start();
                }

            }
        });
    }

    @SuppressLint("WrongConstant")
    private void The() {
        MediaFilterActivity.this.of.setImageResource(drawable.btn_play);
        MediaFilterActivity.this.of.setVisibility(0);
        MediaFilterActivity.this.darkness.seekTo(0.0F);
        MediaFilterActivity.this.I.setProgress(0);
        MediaFilterActivity.this.darkness.setAutoRepeat(MediaFilterActivity.this.From);
    }

    protected void thing(int var1, int var2) {
        MediaFilterActivity.this.This.setAspectRatio((double) ((float) var1 / (float) var2));
    }

    public void clickView(View var1) {
        super.clickView(var1);
        int var2 = var1.getId();
        if (var2 == id.rlPreview) {
            if (MediaFilterActivity.this.darkness.isPlaying()) {
                MediaFilterActivity.this.i();
            } else {
                MediaFilterActivity.this.V();
            }
        } else if (var2 == id.public_menu_cancel) {
            MediaFilterActivity.this.setResult(0);
            MediaFilterActivity.this.onBackPressed();
        } else if (var2 == id.public_menu_sure) {
            MediaFilterActivity.this.Tempest();
        }

    }

    private void Tempest() {
        boolean var1 = false;
        MediaFilterActivity.this.darkness.stop();
        if (null != MediaFilterActivity.this.The) {
            var1 = MediaFilterActivity.this.The.This();
        } else if (null != MediaFilterActivity.this.i) {
            MediaFilterActivity.this.V.This(MediaFilterActivity.this.i.thing());
            MediaFilterActivity.this.V.thing(MediaFilterActivity.this.i.of());
            MediaFilterActivity.this.V.This((VisualFilterConfig) null);
        }

        Intent var2 = new Intent();
        MediaObject var3 = (MediaObject) MediaFilterActivity.this.mine.getAllMedia().get(0);
        Object var4 = var3.getTag();
        VideoOb var5 = null;
        if (var4 instanceof VideoOb) {
            var5 = (VideoOb) var4;
        } else {
            var5 = new VideoOb(var3);
        }

        var5.This(MediaFilterActivity.this.V);
        var3.setTag(var5);

        try {
            var3.changeFilterList(switchh.This(MediaFilterActivity.this.V));
        } catch (InvalidArgumentException var8) {
            var8.printStackTrace();
        }

        Object var6 = MediaFilterActivity.this.mine.getTag();
        if (var6 instanceof ClipInfo) {
            ClipInfo var7 = (ClipInfo) var6;
            var7.This(var3);
        }

        var2.putExtra("intent_extra_scene", MediaFilterActivity.this.mine);
        var2.putExtra("intent_to_all_part", var1);
        MediaFilterActivity.this.setResult(-1, var2);
        MediaFilterActivity.this.onBackPressed();
    }

    protected void onPause() {
        super.onPause();
        if (null != MediaFilterActivity.this.darkness) {
            MediaFilterActivity.this.acknowledge = switchh.This(MediaFilterActivity.this.darkness.getCurrentPosition());
            MediaFilterActivity.this.i();
        }

    }

    protected void onDestroy() {
        if (null != MediaFilterActivity.this.darkness) {
            MediaFilterActivity.this.darkness.stop();
            MediaFilterActivity.this.darkness.reset();
        }

        super.onDestroy();
    }

    protected void onResume() {
        super.onResume();
        MediaFilterActivity.this.darkness.start();
        if (MediaFilterActivity.this.acknowledge == 0) {
            MediaFilterActivity.this.darkness.seekTo(0.0F);
        }

        if (MediaFilterActivity.this.acknowledge > 0 && null != MediaFilterActivity.this.darkness) {
            MediaFilterActivity.this.darkness.seekTo((float) MediaFilterActivity.this.acknowledge);
            MediaFilterActivity.this.acknowledge = -1;
            MediaFilterActivity.this.V();
        }

    }

    private void V() {
        MediaFilterActivity.this.darkness.start();
        MediaFilterActivity.this.of.setImageResource(drawable.btn_pause);
        throwss.This(MediaFilterActivity.this, MediaFilterActivity.this.of);
    }

    @SuppressLint("WrongConstant")
    private void i() {
        if (MediaFilterActivity.this.darkness.isPlaying()) {
            MediaFilterActivity.this.darkness.pause();
        }

        MediaFilterActivity.this.of.clearAnimation();
        MediaFilterActivity.this.of.setImageResource(drawable.btn_play);
        MediaFilterActivity.this.of.setVisibility(0);
    }

    public void This() {
        if (MediaFilterActivity.this.darkness != null) {
            MediaFilterActivity.this.V();
        }
    }

    public void thing() {
        MediaFilterActivity.this.i();
    }

    public void thing(int var1) {
        MediaFilterActivity.this.darkness.seekTo(switchh.This(var1));
    }

    public int mine() {
        return switchh.This(MediaFilterActivity.this.darkness.getDuration());
    }

    public int of() {
        return switchh.This(MediaFilterActivity.this.darkness.getCurrentPosition());
    }

    public boolean I() {
        return MediaFilterActivity.this.darkness != null && MediaFilterActivity.this.darkness.isPlaying();
    }

    public void This(int var1, int var2) {
        if (MediaFilterActivity.this.darkness != null) {
            if (!MediaFilterActivity.this.darkness.isPlaying()) {
                MediaFilterActivity.this.This();
            }

            MediaFilterActivity.this.V.thing(var2);

            try {
                ((MediaObject) MediaFilterActivity.this.mine.getAllMedia().get(0)).changeFilterList(switchh.This(MediaFilterActivity.this.V));
            } catch (InvalidArgumentException var4) {
                var4.printStackTrace();
            }
        }

    }

    public void This(VisualFilterConfig var1, int var2) {
        if (MediaFilterActivity.this.darkness != null) {
            if (!MediaFilterActivity.this.darkness.isPlaying()) {
                MediaFilterActivity.this.This();
            }

            MediaFilterActivity.this.V.This(var1);

            try {
                ((MediaObject) MediaFilterActivity.this.mine.getAllMedia().get(0)).changeFilterList(switchh.This(MediaFilterActivity.this.V));
            } catch (InvalidArgumentException var4) {
                var4.printStackTrace();
            }
        }

    }

    public int acknowledge() {
        return MediaFilterActivity.this.V.This();
    }
}
