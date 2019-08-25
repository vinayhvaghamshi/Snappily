package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnTouchListener;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.SeekBar.OnSeekBarChangeListener;

import com.rd.lib.ui.ExtButton;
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
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.fragment.bytee;
import com.rd.veuisdk.model.ClipInfo;
import com.rd.veuisdk.model.VideoOb;
import com.rd.veuisdk.ui.RdSeekBar;
import com.rd.veuisdk.utils.IMediaParamImp;
import com.rd.veuisdk.utils.charr;
import com.rd.veuisdk.utils.classs;
import com.rd.veuisdk.utils.intt;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.switchh;
import com.rd.veuisdk.utils.throwss;

import java.text.DecimalFormat;
import java.util.ArrayList;

public class MediaFilterConfigActivity extends BaseActivity implements classs {
    private PreviewFrameLayout This;
    private TextView thing;
    private ImageView of;
    private VirtualVideoView darkness;
    private RdSeekBar I;
    private int acknowledge;
    private boolean mine = true;
    private VirtualVideo From;
    private bytee The;
    private TextView Tempest;
    private IMediaParamImp V;
    private Scene i;
    private OnClickListener Though;
    private VideoViewListener thiss;
    private Handler be;
    private Runnable madness;
    private String yet;
    private DecimalFormat there;

    public MediaFilterConfigActivity() {
        MediaFilterConfigActivity.this.Though = new OnClickListener() {
            public void onClick(View var1) {
                if (MediaFilterConfigActivity.this.darkness.isPlaying()) {
                    MediaFilterConfigActivity.this.The();
                } else {
                    MediaFilterConfigActivity.this.From();
                }

            }
        };
        MediaFilterConfigActivity.this.thiss = new VideoViewListener() {
            private float thing;

            public void onPlayerPrepared() {
                returnn.This();
                this.thing = -1.0F;
                int var1 = switchh.This(MediaFilterConfigActivity.this.darkness.getDuration());
                MediaFilterConfigActivity.this.I.setMax(var1);
                MediaFilterConfigActivity.this.thing.setText(charr.This((long) var1, true, true));
                MediaFilterConfigActivity.this.This(MediaFilterConfigActivity.this.darkness.getVideoWidth(), MediaFilterConfigActivity.this.darkness.getVideoHeight());
            }

            public boolean onPlayerError(int var1, int var2) {
                MediaFilterConfigActivity.this.onToast(MediaFilterConfigActivity.this.getString(string.preview_error));
                MediaFilterConfigActivity.this.onBackPressed();
                return false;
            }

            public void onPlayerCompletion() {
                MediaFilterConfigActivity.this.acknowledge();
            }

            public void onGetCurrentPosition(float var1) {
                if (var1 < this.thing && MediaFilterConfigActivity.this.mine) {
                    this.thing = -1.0F;
                    MediaFilterConfigActivity.this.mine = false;
                    MediaFilterConfigActivity.this.The();
                    MediaFilterConfigActivity.this.acknowledge();
                } else {
                    this.thing = var1;
                    MediaFilterConfigActivity.this.I.setProgress(switchh.This(var1));
                }

            }
        };
        MediaFilterConfigActivity.this.be = new Handler() {
            public void handleMessage(Message var1) {
                super.handleMessage(var1);
                switch (var1.what) {
                    case 0:
                    default:
                }
            }
        };
        MediaFilterConfigActivity.this.madness = new Runnable() {
            @SuppressLint("WrongConstant")
            public void run() {
                if (null != MediaFilterConfigActivity.this.Tempest) {
                    MediaFilterConfigActivity.this.Tempest.setText("");
                    MediaFilterConfigActivity.this.Tempest.setVisibility(8);
                }

                if (null != MediaFilterConfigActivity.this.The) {
                    MediaFilterConfigActivity.this.The.darkness();
                }

            }
        };
        MediaFilterConfigActivity.this.there = new DecimalFormat("0.00");
    }

    static void This(Context var0, Scene var1, int var2) {
        Intent var3 = new Intent(var0, MediaFilterConfigActivity.class);
        var3.putExtra("intent_extra_scene", var1);
        ((Activity) var0).startActivityForResult(var3, var2);
    }

    protected void onCreate(Bundle var1) {
        super.onCreate(var1);
        MediaFilterConfigActivity.this.setContentView(layout.activity_media_filter_config);
        MediaFilterConfigActivity.this.Tempest = (TextView) MediaFilterConfigActivity.this.findViewById(id.tvFilterName);
        MediaFilterConfigActivity.this.TAG = "MediaFilterConfigActivity";
        MediaFilterConfigActivity.this.mStrActivityPageName = MediaFilterConfigActivity.this.getString(string.toning);
        MediaFilterConfigActivity.this.From = new VirtualVideo();
        MediaFilterConfigActivity.this.i = (Scene) MediaFilterConfigActivity.this.getIntent().getParcelableExtra("intent_extra_scene");
        Object var2 = ((MediaObject) MediaFilterConfigActivity.this.i.getAllMedia().get(0)).getTag();
        if (null != var2 && var2 instanceof VideoOb) {
            IMediaParamImp var3 = ((VideoOb) var2).This();
            if (null != var3) {
                MediaFilterConfigActivity.this.V = var3.i();
            } else {
                MediaFilterConfigActivity.this.V = new IMediaParamImp();
            }
        } else {
            MediaFilterConfigActivity.this.V = new IMediaParamImp();
        }

        MediaFilterConfigActivity.this.The = bytee.This();
        MediaFilterConfigActivity.this.I();
        MediaFilterConfigActivity.this.darkness();
        MediaFilterConfigActivity.this.From();
        MediaFilterConfigActivity.this.This((Fragment) MediaFilterConfigActivity.this.The);
        MediaFilterConfigActivity.this.findViewById(id.public_menu_cancel).setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                MediaFilterConfigActivity.this.onBackPressed();
            }
        });
        MediaFilterConfigActivity.this.findViewById(id.public_menu_sure).setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                MediaFilterConfigActivity.this.mine();
            }
        });
    }

    private void This(Fragment var1) {
        FragmentTransaction var2 = MediaFilterConfigActivity.this.getSupportFragmentManager().beginTransaction();
        var2.replace(id.fl_fragment_container, var1);
        var2.commit();
    }

    private void darkness() {
        MediaFilterConfigActivity.this.I.This((int[]) null);
        MediaFilterConfigActivity.this.From.reset();

        try {
            MediaFilterConfigActivity.this.From.addScene(MediaFilterConfigActivity.this.i);
            MediaFilterConfigActivity.this.From.build(MediaFilterConfigActivity.this.darkness);
        } catch (InvalidStateException var2) {
            var2.printStackTrace();
        }

    }

    @SuppressLint("WrongConstant")
    private void I() {
        MediaFilterConfigActivity.this.This = (PreviewFrameLayout) MediaFilterConfigActivity.this.findViewById(id.rlPreview);
        MediaFilterConfigActivity.this.thing = (TextView) MediaFilterConfigActivity.this.findViewById(id.tvEditorDuration);
        MediaFilterConfigActivity.this.of = (ImageView) MediaFilterConfigActivity.this.findViewById(id.ivPlayerState);
        MediaFilterConfigActivity.this.darkness = (VirtualVideoView) MediaFilterConfigActivity.this.findViewById(id.epvPreview);
        PreviewFrameLayout var1 = (PreviewFrameLayout) MediaFilterConfigActivity.this.findViewById(id.rlPreviewLayout);
        var1.setAspectRatio((double) intt.This);
        TextView var2 = (TextView) MediaFilterConfigActivity.this.findViewById(id.tvTitle);
        var2.setText(MediaFilterConfigActivity.this.mStrActivityPageName);
        MediaFilterConfigActivity.this.findViewById(id.btnLeft).setVisibility(8);
        ExtButton var3 = (ExtButton) MediaFilterConfigActivity.this.findViewById(id.btnRight);
        var3.setText(string.toning_diff);
        var3.setVisibility(0);
        var3.setOnTouchListener(new OnTouchListener() {
            public boolean onTouch(View var1, MotionEvent var2) {
                int var3 = var2.getAction();
                if (var3 == 0) {
                    MediaFilterConfigActivity.this.be.removeCallbacks(MediaFilterConfigActivity.this.madness);
                    MediaFilterConfigActivity.this.The.of();
                    MediaFilterConfigActivity.this.Tempest.setText(string.toning_diff_msg);
                    MediaFilterConfigActivity.this.Tempest.setVisibility(0);
                } else if (var3 == 3 || var3 == 1) {
                    MediaFilterConfigActivity.this.be.removeCallbacks(MediaFilterConfigActivity.this.madness);
                    MediaFilterConfigActivity.this.be.postDelayed(MediaFilterConfigActivity.this.madness, 200L);
                }

                return true;
            }
        });
        MediaFilterConfigActivity.this.This.setClickable(true);
        MediaFilterConfigActivity.this.acknowledge = -1;
        MediaFilterConfigActivity.this.darkness = (VirtualVideoView) MediaFilterConfigActivity.this.findViewById(id.epvPreview);
        MediaFilterConfigActivity.this.darkness.setClearFirst(true);
        MediaFilterConfigActivity.this.darkness.setAutoRepeat(MediaFilterConfigActivity.this.mine);
        MediaFilterConfigActivity.this.darkness.setOnClickListener(MediaFilterConfigActivity.this.Though);
        MediaFilterConfigActivity.this.darkness.setOnPlaybackListener(MediaFilterConfigActivity.this.thiss);
        MediaFilterConfigActivity.this.darkness.setOnInfoListener(new OnInfoListener() {
            public boolean onInfo(int var1, int var2, Object var3) {
                if (var1 != 2 && var1 == VirtualVideo.INFO_WHAT_GET_VIDEO_HIGHTLIGHTS) {
                    int[] var4 = (int[]) ((int[]) var3);
                    MediaFilterConfigActivity.this.I.This(var4);
                }

                return false;
            }
        });
        MediaFilterConfigActivity.this.I = (RdSeekBar) MediaFilterConfigActivity.this.findViewById(id.pbPreview);
        MediaFilterConfigActivity.this.I.setOnSeekBarChangeListener(new OnSeekBarChangeListener() {
            boolean This;

            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                if (var3) {
                    MediaFilterConfigActivity.this.darkness.seekTo(switchh.This(var2));
                }

            }

            public void onStartTrackingTouch(SeekBar var1) {
                if (this.This = MediaFilterConfigActivity.this.darkness.isPlaying()) {
                    MediaFilterConfigActivity.this.darkness.pause();
                }

            }

            public void onStopTrackingTouch(SeekBar var1) {
                if (this.This) {
                    MediaFilterConfigActivity.this.darkness.start();
                }

            }
        });
    }

    @SuppressLint("WrongConstant")
    private void acknowledge() {
        MediaFilterConfigActivity.this.of.setImageResource(drawable.btn_play);
        MediaFilterConfigActivity.this.of.setVisibility(0);
        MediaFilterConfigActivity.this.darkness.seekTo(0.0F);
        MediaFilterConfigActivity.this.I.setProgress(0);
        MediaFilterConfigActivity.this.darkness.setAutoRepeat(MediaFilterConfigActivity.this.mine);
    }

    protected void This(int var1, int var2) {
        MediaFilterConfigActivity.this.This.setAspectRatio((double) ((float) var1 / (float) var2));
    }

    public void clickView(View var1) {
        super.clickView(var1);
        int var2 = var1.getId();
        if (var2 == id.rlPreview) {
            if (MediaFilterConfigActivity.this.darkness.isPlaying()) {
                MediaFilterConfigActivity.this.The();
            } else {
                MediaFilterConfigActivity.this.From();
            }
        }

    }

    private void mine() {
        boolean var1 = MediaFilterConfigActivity.this.The.thing();
        Intent var2 = new Intent();
        MediaObject var3 = (MediaObject) MediaFilterConfigActivity.this.i.getAllMedia().get(0);

        try {
            ArrayList<VisualFilterConfig> var4 = switchh.This(MediaFilterConfigActivity.this.V);
            var3.changeFilterList(var4);
        } catch (InvalidArgumentException var8) {
            var8.printStackTrace();
        }

        Object var9 = var3.getTag();
        VideoOb var5 = null;
        if (var9 instanceof VideoOb) {
            var5 = (VideoOb) var9;
        } else {
            var5 = new VideoOb(var3);
        }

        var5.This(MediaFilterConfigActivity.this.V);
        var3.setTag(var5);
        Object var6 = MediaFilterConfigActivity.this.i.getTag();
        if (var6 instanceof ClipInfo) {
            ClipInfo var7 = (ClipInfo) var6;
            var7.This(var3);
        }

        var2.putExtra("intent_extra_scene", MediaFilterConfigActivity.this.i);
        if (var1) {
            var2.putExtra("intent_to_all_part", var1);
        }

        MediaFilterConfigActivity.this.setResult(-1, var2);
        MediaFilterConfigActivity.this.finish();
    }

    public void onBackPressed() {
        String var1 = MediaFilterConfigActivity.this.getString(string.quit_edit);
        returnn.This(MediaFilterConfigActivity.this, "", var1, MediaFilterConfigActivity.this.getString(string.cancel), new android.content.DialogInterface.OnClickListener() {
            public void onClick(DialogInterface var1, int var2) {
            }
        }, MediaFilterConfigActivity.this.getString(string.sure), new android.content.DialogInterface.OnClickListener() {
            public void onClick(DialogInterface var1, int var2) {
                MediaFilterConfigActivity.this.setResult(0);
                MediaFilterConfigActivity.this.finish();
            }
        });
    }

    protected void onPause() {
        super.onPause();
        MediaFilterConfigActivity.this.be.removeCallbacks(MediaFilterConfigActivity.this.madness);
        if (null != MediaFilterConfigActivity.this.darkness) {
            MediaFilterConfigActivity.this.darkness.pause();
            MediaFilterConfigActivity.this.acknowledge = switchh.This(MediaFilterConfigActivity.this.darkness.getCurrentPosition());
            MediaFilterConfigActivity.this.The();
        }

    }

    protected void onDestroy() {
        if (null != MediaFilterConfigActivity.this.darkness) {
            MediaFilterConfigActivity.this.darkness.stop();
            MediaFilterConfigActivity.this.darkness.reset();
        }

        super.onDestroy();
        MediaFilterConfigActivity.this.The = null;
    }

    protected void onResume() {
        super.onResume();
        MediaFilterConfigActivity.this.darkness.start();
        if (MediaFilterConfigActivity.this.acknowledge == 0) {
            MediaFilterConfigActivity.this.darkness.seekTo(0.0F);
        }

        if (MediaFilterConfigActivity.this.acknowledge > 0 && null != MediaFilterConfigActivity.this.darkness) {
            MediaFilterConfigActivity.this.darkness.seekTo((float) MediaFilterConfigActivity.this.acknowledge);
            MediaFilterConfigActivity.this.acknowledge = -1;
            MediaFilterConfigActivity.this.From();
        }

    }

    private void From() {
        MediaFilterConfigActivity.this.darkness.start();
        MediaFilterConfigActivity.this.of.setImageResource(drawable.btn_pause);
        throwss.This(MediaFilterConfigActivity.this, MediaFilterConfigActivity.this.of);
    }

    @SuppressLint("WrongConstant")
    private void The() {
        if (MediaFilterConfigActivity.this.darkness.isPlaying()) {
            MediaFilterConfigActivity.this.darkness.pause();
        }

        MediaFilterConfigActivity.this.of.clearAnimation();
        MediaFilterConfigActivity.this.of.setImageResource(drawable.btn_play);
        MediaFilterConfigActivity.this.of.setVisibility(0);
    }

    public void This() {
        if (MediaFilterConfigActivity.this.darkness != null) {
            MediaFilterConfigActivity.this.darkness.start();
            MediaFilterConfigActivity.this.of.setImageResource(drawable.btn_pause);
            throwss.This(MediaFilterConfigActivity.this, MediaFilterConfigActivity.this.of);
        }
    }

    public IMediaParamImp thing() {
        return MediaFilterConfigActivity.this.V;
    }

    @SuppressLint("WrongConstant")
    public void This(int var1, float var2) {
        MediaFilterConfigActivity.this.Tempest.setVisibility(0);
        MediaFilterConfigActivity.this.yet = MediaFilterConfigActivity.this.getString(var1);
        String var3 = MediaFilterConfigActivity.this.there.format((double) var2);
        MediaFilterConfigActivity.this.Tempest.setText(MediaFilterConfigActivity.this.yet + " " + var3);
    }

    public void This(float var1) {
        String var2 = MediaFilterConfigActivity.this.there.format((double) var1);
        MediaFilterConfigActivity.this.Tempest.setText(MediaFilterConfigActivity.this.yet + " " + var2);
        if (MediaFilterConfigActivity.this.darkness != null) {
            if (!MediaFilterConfigActivity.this.darkness.isPlaying()) {
                MediaFilterConfigActivity.this.This();
            }

            try {
                ArrayList var3 = switchh.This(MediaFilterConfigActivity.this.V);
                ((MediaObject) MediaFilterConfigActivity.this.i.getAllMedia().get(0)).changeFilterList(var3);
            } catch (InvalidArgumentException var4) {
                var4.printStackTrace();
            }
        }

    }

    @SuppressLint("WrongConstant")
    public void of() {
        MediaFilterConfigActivity.this.Tempest.setVisibility(8);
        if (!MediaFilterConfigActivity.this.darkness.isPlaying()) {
            MediaFilterConfigActivity.this.This();
        }

        try {
            ArrayList var1 = switchh.This(MediaFilterConfigActivity.this.V);
            ((MediaObject) MediaFilterConfigActivity.this.i.getAllMedia().get(0)).changeFilterList(var1);
        } catch (InvalidArgumentException var2) {
            var2.printStackTrace();
        }

    }
}
