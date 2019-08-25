package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.DialogInterface.OnCancelListener;
import android.os.Bundle;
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
import com.rd.vecore.exception.InvalidStateException;
import com.rd.vecore.models.EffectInfo;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.Scene;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.model.VideoOb;
import com.rd.veuisdk.ui.DragItemScrollView;
import com.rd.veuisdk.ui.RdSeekBar;
import com.rd.veuisdk.ui.DragItemScrollView.doo;
import com.rd.veuisdk.utils.charr;
import com.rd.veuisdk.utils.elsee;
import com.rd.veuisdk.utils.intt;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.switchh;
import com.rd.veuisdk.utils.throwss;
import java.util.ArrayList;

public class SpeedPreviewActivity extends BaseActivity {
    private final String mine = "SpeedPreviewActivity";
    PreviewFrameLayout This;
    TextView thing;
    ImageView of;
    VirtualVideoView darkness;
    RdSeekBar I;
    DragItemScrollView acknowledge;
    private int From;
    private MediaObject The;
    private int Tempest;
    private boolean V = true;
    private ArrayList<EffectInfo> i;
    private doo Though;
    private OnClickListener thiss;
    private VideoViewListener be;
    private float madness;

    public SpeedPreviewActivity() {
        SpeedPreviewActivity.this.Though = new doo() {
            public void This(boolean var1, int var2) {
                if (var1) {
                    float var3 = SpeedPreviewActivity.this.This(var2);
                    SpeedPreviewActivity.this.The.setSpeed(var3);
                    SpeedPreviewActivity.this.darkness.stop();
                    SpeedPreviewActivity.this.darkness.reset();
                    SpeedPreviewActivity.this.This();
                    SpeedPreviewActivity.this.darkness();
                }

            }
        };
        SpeedPreviewActivity.this.thiss = new OnClickListener() {
            public void onClick(View var1) {
                if (SpeedPreviewActivity.this.darkness.isPlaying()) {
                    SpeedPreviewActivity.this.I();
                } else {
                    SpeedPreviewActivity.this.darkness();
                }

            }
        };
        SpeedPreviewActivity.this.be = new VideoViewListener() {
            private float thing;

            public void onPlayerPrepared() {
                returnn.This();
                this.thing = -1.0F;
                int var1 = switchh.This(SpeedPreviewActivity.this.darkness.getDuration());
                SpeedPreviewActivity.this.I.setMax(var1);
                SpeedPreviewActivity.this.thing.setText(charr.This((long)var1, true, true));
                SpeedPreviewActivity.this.This(SpeedPreviewActivity.this.darkness.getVideoWidth(), SpeedPreviewActivity.this.darkness.getVideoHeight());
            }

            public boolean onPlayerError(int var1, int var2) {
                switchh.This(SpeedPreviewActivity.this, string.preview_error);
                SpeedPreviewActivity.this.onBackPressed();
                return false;
            }

            public void onPlayerCompletion() {
                SpeedPreviewActivity.this.of();
            }

            public void onGetCurrentPosition(float var1) {
                if (var1 < this.thing && SpeedPreviewActivity.this.V) {
                    this.thing = -1.0F;
                    SpeedPreviewActivity.this.V = false;
                    SpeedPreviewActivity.this.I();
                    SpeedPreviewActivity.this.of();
                } else {
                    this.thing = var1;
                    SpeedPreviewActivity.this.I.setProgress(switchh.This(var1));
                }

            }
        };
        SpeedPreviewActivity.this.madness = 1.0F;
    }

    protected void onCreate(Bundle var1) {
        super.onCreate(var1);
        SpeedPreviewActivity.this.setContentView(layout.activity_speed_prieview);
        SpeedPreviewActivity.this.mStrActivityPageName = SpeedPreviewActivity.this.getString(string.preview_speed);
        Scene var2 = (Scene)SpeedPreviewActivity.this.getIntent().getParcelableExtra("intent_extra_scene");
        SpeedPreviewActivity.this.The = (MediaObject)var2.getAllMedia().get(0);
        SpeedPreviewActivity.this.i = new ArrayList();
        if (null != SpeedPreviewActivity.this.The.getEffectInfos()) {
            SpeedPreviewActivity.this.i.addAll(SpeedPreviewActivity.this.The.getEffectInfos());
        }

        SpeedPreviewActivity.this.The.setEffectInfos((ArrayList)null);
        SpeedPreviewActivity.this.madness = SpeedPreviewActivity.this.The.getSpeed();
        SpeedPreviewActivity.this.thing();
        SpeedPreviewActivity.this.This();
        SpeedPreviewActivity.this.darkness();
        SpeedPreviewActivity.this.Tempest = SpeedPreviewActivity.this.This(SpeedPreviewActivity.this.The.getSpeed());
        SpeedPreviewActivity.this.acknowledge.thing(SpeedPreviewActivity.this.The.getDuration());
        SpeedPreviewActivity.this.acknowledge.This(0.2F);
        SpeedPreviewActivity.this.acknowledge.postDelayed(new Runnable() {
            public void run() {
                SpeedPreviewActivity.this.acknowledge.This(SpeedPreviewActivity.this.Tempest);
            }
        }, 200L);
        SpeedPreviewActivity.this.acknowledge.This(SpeedPreviewActivity.this.Though);
    }

    private int This(float var1) {
        boolean var2 = true;
        byte var3;
        if (var1 == 0.25F) {
            var3 = 0;
        } else if (var1 == 0.5F) {
            var3 = 1;
        } else if (var1 == 2.0F) {
            var3 = 3;
        } else if (var1 == 4.0F) {
            var3 = 4;
        } else {
            var3 = 2;
        }

        return var3;
    }

    private float This(int var1) {
        float var2 = 1.0F;
        if (var1 == 0) {
            var2 = 0.25F;
        } else if (var1 == 1) {
            var2 = 0.5F;
        } else if (var1 == 2) {
            var2 = 1.0F;
        } else if (var1 == 3) {
            var2 = 2.0F;
        } else if (var1 == 4) {
            var2 = 4.0F;
        } else {
            var2 = 1.0F;
        }

        return var2;
    }

    private void This() {
        SpeedPreviewActivity.this.I.This((int[])null);
        Scene var1 = VirtualVideo.createScene();
        var1.addMedia(SpeedPreviewActivity.this.The);
        VirtualVideo var2 = new VirtualVideo();

        try {
            var2.addScene(var1);
            var2.build(SpeedPreviewActivity.this.darkness);
        } catch (InvalidStateException var4) {
            var4.printStackTrace();
        }

    }

    @SuppressLint("WrongConstant")
    private void thing() {
        SpeedPreviewActivity.this.This = (PreviewFrameLayout)SpeedPreviewActivity.this.findViewById(id.rlPreview);
        SpeedPreviewActivity.this.thing = (TextView)SpeedPreviewActivity.this.findViewById(id.tvEditorDuration);
        SpeedPreviewActivity.this.of = (ImageView)SpeedPreviewActivity.this.findViewById(id.ivPlayerState);
        SpeedPreviewActivity.this.darkness = (VirtualVideoView)SpeedPreviewActivity.this.findViewById(id.epvPreview);
        SpeedPreviewActivity.this.acknowledge = (DragItemScrollView)SpeedPreviewActivity.this.findViewById(id.dragViewSpeed);
        PreviewFrameLayout var1 = (PreviewFrameLayout)SpeedPreviewActivity.this.findViewById(id.rlPreviewLayout);
        var1.setAspectRatio((double)intt.This);
        TextView var2 = (TextView)SpeedPreviewActivity.this.findViewById(id.tvTitle);
        var2.setText(SpeedPreviewActivity.this.mStrActivityPageName);
        SpeedPreviewActivity.this.findViewById(id.btnLeft).setVisibility(4);
        SpeedPreviewActivity.this.This.setClickable(true);
        SpeedPreviewActivity.this.From = -1;
        SpeedPreviewActivity.this.darkness = (VirtualVideoView)SpeedPreviewActivity.this.findViewById(id.epvPreview);
        SpeedPreviewActivity.this.darkness.setClearFirst(true);
        SpeedPreviewActivity.this.darkness.setAutoRepeat(SpeedPreviewActivity.this.V);
        SpeedPreviewActivity.this.darkness.setOnClickListener(SpeedPreviewActivity.this.thiss);
        SpeedPreviewActivity.this.darkness.setOnPlaybackListener(SpeedPreviewActivity.this.be);
        SpeedPreviewActivity.this.darkness.setOnInfoListener(new OnInfoListener() {
            public boolean onInfo(int var1, int var2, Object var3) {
                if (var1 == 2) {
                    returnn.This(SpeedPreviewActivity.this, string.isloading, false, (OnCancelListener)null);
                } else if (var1 == VirtualVideo.INFO_WHAT_GET_VIDEO_HIGHTLIGHTS) {
                    int[] var4 = (int[])((int[])var3);
                    SpeedPreviewActivity.this.I.This(var4);
                }

                return false;
            }
        });
        SpeedPreviewActivity.this.I = (RdSeekBar)SpeedPreviewActivity.this.findViewById(id.pbPreview);
        SpeedPreviewActivity.this.I.setOnSeekBarChangeListener(new OnSeekBarChangeListener() {
            boolean This;

            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                if (var3) {
                    SpeedPreviewActivity.this.darkness.seekTo(switchh.This(var2));
                }

            }

            public void onStartTrackingTouch(SeekBar var1) {
                if (this.This = SpeedPreviewActivity.this.darkness.isPlaying()) {
                    SpeedPreviewActivity.this.darkness.pause();
                }

            }

            public void onStopTrackingTouch(SeekBar var1) {
                if (this.This) {
                    SpeedPreviewActivity.this.darkness.start();
                }

            }
        });
    }

    @SuppressLint("WrongConstant")
    private void of() {
        SpeedPreviewActivity.this.of.setImageResource(drawable.btn_play);
        SpeedPreviewActivity.this.of.setVisibility(0);
        SpeedPreviewActivity.this.darkness.seekTo(0.0F);
        SpeedPreviewActivity.this.I.setProgress(0);
        SpeedPreviewActivity.this.darkness.setAutoRepeat(SpeedPreviewActivity.this.V);
    }

    protected void This(int var1, int var2) {
        SpeedPreviewActivity.this.This.setAspectRatio((double)((float)var1 / (float)var2));
    }

    public void clickView(View var1) {
        super.clickView(var1);
        int var2 = var1.getId();
        if (var2 == id.rlPreview) {
            if (SpeedPreviewActivity.this.darkness.isPlaying()) {
                SpeedPreviewActivity.this.I();
            } else {
                SpeedPreviewActivity.this.darkness();
            }
        } else if (var2 == id.public_menu_cancel) {
            SpeedPreviewActivity.this.setResult(0);
            SpeedPreviewActivity.this.onBackPressed();
        } else if (var2 == id.public_menu_sure) {
            Intent var3 = new Intent();
            Scene var4 = new Scene();
            VideoOb var5 = (VideoOb)SpeedPreviewActivity.this.The.getTag();
            if (null != var5) {
                float var6 = SpeedPreviewActivity.this.The.getSpeed() / SpeedPreviewActivity.this.madness;
                var5.This /= var6;
                var5.thing /= var6;
                SpeedPreviewActivity.this.The.setTag(var5);
            }

            elsee.This(SpeedPreviewActivity.this.The, SpeedPreviewActivity.this.i);
            var4.addMedia(SpeedPreviewActivity.this.The);
            var3.putExtra("intent_extra_scene", var4);
            SpeedPreviewActivity.this.setResult(-1, var3);
            SpeedPreviewActivity.this.onBackPressed();
        }

    }

    protected void onPause() {
        super.onPause();
        if (null != SpeedPreviewActivity.this.darkness) {
            SpeedPreviewActivity.this.darkness.pause();
            SpeedPreviewActivity.this.From = switchh.This(SpeedPreviewActivity.this.darkness.getCurrentPosition());
            SpeedPreviewActivity.this.I();
        }

    }

    protected void onDestroy() {
        if (null != SpeedPreviewActivity.this.darkness) {
            SpeedPreviewActivity.this.darkness.stop();
            SpeedPreviewActivity.this.darkness.reset();
        }

        super.onDestroy();
    }

    protected void onResume() {
        super.onResume();
        SpeedPreviewActivity.this.darkness.start();
        if (SpeedPreviewActivity.this.From == 0) {
            SpeedPreviewActivity.this.darkness.seekTo(0.0F);
        }

        if (SpeedPreviewActivity.this.From > 0 && null != SpeedPreviewActivity.this.darkness) {
            SpeedPreviewActivity.this.darkness.seekTo((float)SpeedPreviewActivity.this.From);
            SpeedPreviewActivity.this.From = -1;
            SpeedPreviewActivity.this.darkness();
        }

    }

    private void darkness() {
        SpeedPreviewActivity.this.darkness.start();
        SpeedPreviewActivity.this.of.setImageResource(drawable.btn_pause);
        throwss.This(SpeedPreviewActivity.this, SpeedPreviewActivity.this.of);
    }

    @SuppressLint("WrongConstant")
    private void I() {
        if (SpeedPreviewActivity.this.darkness.isPlaying()) {
            SpeedPreviewActivity.this.darkness.pause();
        }

        SpeedPreviewActivity.this.of.clearAnimation();
        SpeedPreviewActivity.this.of.setImageResource(drawable.btn_play);
        SpeedPreviewActivity.this.of.setVisibility(0);
    }
}
