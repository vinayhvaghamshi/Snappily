package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.DialogInterface.OnCancelListener;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.SeekBar.OnSeekBarChangeListener;

import com.rd.lib.ui.ExtButton;
import com.rd.lib.ui.PreviewFrameLayout;
import com.rd.lib.ui.RotateRelativeLayout;
import com.rd.lib.utils.FileUtils;
import com.rd.recorder.api.RecorderCore;
import com.rd.vecore.RdVECore;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.VirtualVideoView;
import com.rd.vecore.VirtualVideo.OnInfoListener;
import com.rd.vecore.VirtualVideoView.VideoViewListener;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.exception.InvalidStateException;
import com.rd.vecore.listener.ExportListener;
import com.rd.vecore.models.AnimationObject;
import com.rd.vecore.models.AspectRatioFitMode;
import com.rd.vecore.models.MVInfo;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.PermutationMode;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.VideoConfig;
import com.rd.vecore.models.VisualFilterConfig;
import com.rd.vecore.models.caption.CaptionLiteObject;
//import com.rd.vecore.utils.Log;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.ui.ExtCircleImageView;
import com.rd.veuisdk.ui.RdSeekBar;
import com.rd.veuisdk.ui.intt;
import com.rd.veuisdk.ui.intt.doo;
import com.rd.veuisdk.utils.charr;
import com.rd.veuisdk.utils.forr;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.switchh;
import com.rd.veuisdk.utils.throwss;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;

public class SilhouetteActivity extends BaseActivity {
    private String darkness = "SilhouetteActivity";
    private PreviewFrameLayout I;
    private ExtButton acknowledge;
    private TextView mine;
    private VirtualVideoView From;
    private ImageView The;
    private RdSeekBar Tempest;
    private TextView V;
    private TextView i;
    private ExtCircleImageView Though;
    private ExtCircleImageView thiss;
    private ExtCircleImageView be;
    private ExtCircleImageView madness;
    private RotateRelativeLayout yet;
    private int there;
    private MediaObject is;
    private CaptionLiteObject method;
    private MediaObject in;
    private VirtualVideo t;
    private String Hamlet;
    private String II;
    private String ii;
    private String What;
    MVInfo This;
    MVInfo thing;
    MVInfo of;
    private Dialog s;
    private Handler a;
    private int name;
    private boolean That;
    private boolean which;
    private float we;
    private VirtualVideo call;
    private intt rose;

    public SilhouetteActivity() {
        SilhouetteActivity.this.a = new Handler(Looper.getMainLooper()) {
            public void handleMessage(Message var1) {
                super.handleMessage(var1);
                switch(var1.what) {
                    case 128:
                        SilhouetteActivity.this.s = returnn.This(SilhouetteActivity.this, string.canceling, false, new OnCancelListener() {
                        public void onCancel(DialogInterface var1) {
                            if (null != SilhouetteActivity.this.call) {
                                SilhouetteActivity.this.call = null;
                            }

                            SilhouetteActivity.this.s = null;
                        }
                    });
                    SilhouetteActivity.this.a.postDelayed(new Runnable() {
                        public void run() {
                            if (null != SilhouetteActivity.this.s) {
                                SilhouetteActivity.this.s.setCancelable(true);
                            }

                        }
                    }, 5000L);
                    default:
                }
            }
        };
        SilhouetteActivity.this.name = 2;
        SilhouetteActivity.this.That = false;
        SilhouetteActivity.this.which = false;
        SilhouetteActivity.this.we = -1.0F;
    }

    protected void onCreate(Bundle var1) {
        super.onCreate(var1);
        SilhouetteActivity.this.II = (new File(importt.I(), "jy_sky.zip")).getAbsolutePath();
        SilhouetteActivity.this.Hamlet = (new File(importt.I(), "jy_ad.zip")).getAbsolutePath();
        SilhouetteActivity.this.ii = (new File(importt.I(), "jy_sky_asset4.mp4")).getAbsolutePath();
        SilhouetteActivity.this.What = (new File(importt.I(), "jy_goodnight.zip")).getAbsolutePath();
        SilhouetteActivity.this.getWindow().setFlags(128, 128);
        SilhouetteActivity.this.setContentView(layout.activity_silhouette_layout);
        SilhouetteActivity.this.of();
        SilhouetteActivity.this.is = (MediaObject)SilhouetteActivity.this.getIntent().getParcelableArrayListExtra("extra_media_list").get(0);
        SilhouetteActivity.this.is.setAspectRatioFitMode(AspectRatioFitMode.KEEP_ASPECTRATIO_EXPANDING);
        SilhouetteActivity.this.mine.setText(string.priview_title);
        SilhouetteActivity.this.I.setAspectRatio(0.5625D);
        SilhouetteActivity.this.From.setPreviewAspectRatio(0.5625F);
        SilhouetteActivity.this.From.setAutoRepeat(true);
        SilhouetteActivity.this.t = new VirtualVideo();
        SilhouetteActivity.this.From.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                if (!SilhouetteActivity.this.which) {
                    SilhouetteActivity.this.which = true;
                    SilhouetteActivity.this.a.postDelayed(new Runnable() {
                        public void run() {
                            SilhouetteActivity.this.which = false;
                        }
                    }, 500L);
                    if (SilhouetteActivity.this.That) {
                        SilhouetteActivity.this.thing();
                    } else {
                        SilhouetteActivity.this.This();
                    }
                }

            }
        });
        SilhouetteActivity.this.This(SilhouetteActivity.this.From);
        SilhouetteActivity.this.Tempest();
    }

    private void This() {
        SilhouetteActivity.this.That = true;
        SilhouetteActivity.this.From.start();
        SilhouetteActivity.this.The.setImageResource(drawable.btn_pause);
        throwss.This(SilhouetteActivity.this, SilhouetteActivity.this.The);
    }

    @SuppressLint("WrongConstant")
    private void thing() {
        SilhouetteActivity.this.From.pause();
        SilhouetteActivity.this.The.clearAnimation();
        SilhouetteActivity.this.The.setImageResource(drawable.btn_play);
        SilhouetteActivity.this.The.setVisibility(0);
        SilhouetteActivity.this.That = false;
    }

    @SuppressLint("WrongConstant")
    private void of() {
        SilhouetteActivity.this.yet = (RotateRelativeLayout)SilhouetteActivity.this.findViewById(id.rlPlayerBottomMenu);
        SilhouetteActivity.this.Tempest = (RdSeekBar)SilhouetteActivity.this.findViewById(id.sbEditor);
        SilhouetteActivity.this.V = (TextView)SilhouetteActivity.this.findViewById(id.tvCurTime);
        SilhouetteActivity.this.i = (TextView)SilhouetteActivity.this.findViewById(id.tvTotalTime);
        SilhouetteActivity.this.I = (PreviewFrameLayout)SilhouetteActivity.this.findViewById(id.previewFrame);
        SilhouetteActivity.this.acknowledge = (ExtButton)SilhouetteActivity.this.findViewById(id.btnRight);
        SilhouetteActivity.this.mine = (TextView)SilhouetteActivity.this.findViewById(id.tvTitle);
        SilhouetteActivity.this.From = (VirtualVideoView)SilhouetteActivity.this.findViewById(id.player);
        SilhouetteActivity.this.The = (ImageView)SilhouetteActivity.this.findViewById(id.ivPlayerState);
        SilhouetteActivity.this.acknowledge.setVisibility(0);
        SilhouetteActivity.this.acknowledge.setText(string.export);
        SilhouetteActivity.this.Though = (ExtCircleImageView)SilhouetteActivity.this.findViewById(id.ivMvNone);
        SilhouetteActivity.this.madness = (ExtCircleImageView)SilhouetteActivity.this.findViewById(id.civGoodNight);
        SilhouetteActivity.this.madness.This((int)SilhouetteActivity.this.getResources().getDimension(dimen.circlebuttonborderwidth));
        SilhouetteActivity.this.thiss = (ExtCircleImageView)SilhouetteActivity.this.findViewById(id.civSky);
        SilhouetteActivity.this.thiss.This((int)SilhouetteActivity.this.getResources().getDimension(dimen.circlebuttonborderwidth));
        SilhouetteActivity.this.be = (ExtCircleImageView)SilhouetteActivity.this.findViewById(id.civAd);
        SilhouetteActivity.this.be.This((int)SilhouetteActivity.this.getResources().getDimension(dimen.circlebuttonborderwidth));
        SilhouetteActivity.this.Though.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                if (!SilhouetteActivity.this.Though.isChecked()) {
                    SilhouetteActivity.this.I();
                    SilhouetteActivity.this.Though.setChecked(true);
                    SilhouetteActivity.this.Though.setBackgroundResource(drawable.none_filter_p);
                    SilhouetteActivity.this.there = 0;
                    SilhouetteActivity.this.is.setAnimationList((List)null);
                    SilhouetteActivity.this.is.setShowRectF(new RectF(0.0F, 0.0F, 1.0F, 1.0F));
                    SilhouetteActivity.this.is.setTimelineRange(0.0F, 5.0F);
                    SilhouetteActivity.this.is.setAudioMute(false);
                    SilhouetteActivity.this.darkness();
                }
            }
        });
        SilhouetteActivity.this.madness.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                if (!SilhouetteActivity.this.madness.isChecked()) {
                    SilhouetteActivity.this.I();
                    SilhouetteActivity.this.madness.setChecked(true);
                    SilhouetteActivity.this.I.setAspectRatio(0.5625D);
                    SilhouetteActivity.this.From.setPreviewAspectRatio(0.5625F);
                    SilhouetteActivity.this.there = SilhouetteActivity.this.of.getId();
                    SilhouetteActivity.this.is.setShowRectF(new RectF(0.0F, 0.0F, 1.0F, 1.0F));
                    SilhouetteActivity.this.is.setTimelineRange(0.0F, 14.0F);
                    SilhouetteActivity.this.is.setAudioMute(true);
                    SilhouetteActivity.this.is.setAnimationList((List)null);
                    SilhouetteActivity.this.method = new CaptionLiteObject(SilhouetteActivity.this, "asset://jyMV/jy_goodnight_subtitle.png");
                    SilhouetteActivity.this.method.setFadeInOut(0.5F, 0.5F);
                    SilhouetteActivity.this.method.setTimelineRange(0.0F, 14.0F);

                    try {
                        SilhouetteActivity.this.method.changeFilter(new VisualFilterConfig(65548));
                        SilhouetteActivity.this.method.changeFilter(new VisualFilterConfig(4));
                    } catch (InvalidArgumentException var3) {
                        var3.printStackTrace();
                    }

                    RectF var2 = new RectF(0.1F, 0.104166664F, 0.23148148F, 0.5833333F);
                    SilhouetteActivity.this.method.setShowRectangle(var2);
                    SilhouetteActivity.this.method.setAnimationList((new forr()).This(1, var2, SilhouetteActivity.this.method.getTimelineEnd() - SilhouetteActivity.this.method.getTimelineStart()));
                    SilhouetteActivity.this.darkness();
                }
            }
        });
        SilhouetteActivity.this.thiss.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                if (!SilhouetteActivity.this.thiss.isChecked()) {
                    SilhouetteActivity.this.I.setAspectRatio(0.5625D);
                    SilhouetteActivity.this.From.setPreviewAspectRatio(0.5625F);
                    SilhouetteActivity.this.I();
                    SilhouetteActivity.this.thiss.setChecked(true);
                    SilhouetteActivity.this.there = SilhouetteActivity.this.This.getId();
                    ArrayList var2 = new ArrayList();
                    AnimationObject var3 = new AnimationObject();
                    var3.setAlpha(0.0F);
                    var3.setAtTime(0.0F);
                    var2.add(var3);
                    var3 = new AnimationObject();
                    var3.setAtTime(3.0F);
                    var3.setAlpha(0.7F);
                    var2.add(var3);
                    var3 = new AnimationObject();
                    var3.setAtTime(10.0F);
                    var3.setAlpha(0.7F);
                    var2.add(var3);
                    SilhouetteActivity.this.is.setAnimationList(var2);
                    SilhouetteActivity.this.is.setShowRectF(new RectF(0.0F, 0.0F, 1.0F, 0.7F));
                    SilhouetteActivity.this.is.setTimelineRange(7.0F, 17.0F);
                    SilhouetteActivity.this.is.setAudioMute(true);
                    SilhouetteActivity.this.darkness();
                }
            }
        });
        SilhouetteActivity.this.be.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                if (!SilhouetteActivity.this.be.isChecked()) {
                    SilhouetteActivity.this.I();
                    SilhouetteActivity.this.be.setChecked(true);
                    SilhouetteActivity.this.I.setAspectRatio(1.0D);
                    SilhouetteActivity.this.From.setPreviewAspectRatio(1.0F);
                    SilhouetteActivity.this.is.setShowPointFs(new PointF(0.42F, 0.22F), new PointF(0.78F, 0.09F), new PointF(0.42F, 0.58F), new PointF(0.91F, 0.47F));
                    SilhouetteActivity.this.there = SilhouetteActivity.this.thing.getId();
                    SilhouetteActivity.this.is.setTimeRange(0.0F, 5.0F);
                    SilhouetteActivity.this.is.setTimelineRange(0.0F, 5.0F);
                    SilhouetteActivity.this.is.setAudioMute(true);
                    SilhouetteActivity.this.is.setAnimationList((List)null);
                    SilhouetteActivity.this.darkness();
                }
            }
        });
        SilhouetteActivity.this.findViewById(id.btnLeft).setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                SilhouetteActivity.this.mine();
            }
        });
        SilhouetteActivity.this.acknowledge.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                SilhouetteActivity.this.From();
            }
        });
        SilhouetteActivity.this.Tempest.setOnSeekBarChangeListener(new OnSeekBarChangeListener() {
            private boolean thing = false;

            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                if (var3) {
                    float var4 = switchh.This(var2);
                    SilhouetteActivity.this.From.seekTo(var4);
                    SilhouetteActivity.this.V.setText(SilhouetteActivity.this.This(var2));
                }

            }

            public void onStartTrackingTouch(SeekBar var1) {
                if (this.thing = SilhouetteActivity.this.From.isPlaying()) {
                    this.thing = true;
                    SilhouetteActivity.this.From.pause();
                }

            }

            public void onStopTrackingTouch(SeekBar var1) {
                if (this.thing) {
                    SilhouetteActivity.this.From.start();
                }

            }
        });
    }

    private void darkness() {
        SilhouetteActivity.this.This(SilhouetteActivity.this.t);

        try {
            SilhouetteActivity.this.t.build(SilhouetteActivity.this.From);
        } catch (InvalidStateException var2) {
            var2.printStackTrace();
        }

        SilhouetteActivity.this.This();
    }

    private void I() {
        SilhouetteActivity.this.Though.setBackgroundResource(drawable.none_filter_n);
        SilhouetteActivity.this.Though.setChecked(false);
        SilhouetteActivity.this.thiss.setChecked(false);
        SilhouetteActivity.this.be.setChecked(false);
        SilhouetteActivity.this.madness.setChecked(false);
        SilhouetteActivity.this.method = null;
    }

    private String This(int var1) {
        return charr.This((long)var1, true, true);
    }

    private void This(final VirtualVideoView var1) {
        var1.setOnPlaybackListener(new VideoViewListener() {
            @SuppressLint("WrongConstant")
            public void onPlayerPrepared() {
                float var1x = var1.getDuration();
                returnn.This();
                int var2 = switchh.This(var1x);
                SilhouetteActivity.this.Tempest.setMax(var2);
                SilhouetteActivity.this.i.setText(SilhouetteActivity.this.This(var2));
                SilhouetteActivity.this.This(0.0F);
                SilhouetteActivity.this.yet.setVisibility(0);
            }

            public boolean onPlayerError(int var1x, int var2) {
//                Log.e(SilhouetteActivity.this.darkness, "mute-onPlayerError: " + var1x + "..." + var2);
                SilhouetteActivity.this.This(0.0F);
                return false;
            }

            public void onPlayerCompletion() {
//                Log.i(SilhouetteActivity.this.darkness, "onPlayerCompletion:  播放完毕-->" + var1.getDuration());
            }

            public void onGetCurrentPosition(float var1x) {
                SilhouetteActivity.this.This(var1x);
            }
        });
        var1.setOnInfoListener(new OnInfoListener() {
            public boolean onInfo(int var1, int var2, Object var3) {
//                Log.i(SilhouetteActivity.this.darkness, "onInfo: " + var1 + "..." + var2 + "..." + var3);
                return true;
            }
        });
    }

    private void acknowledge() {
        SilhouetteActivity.this.t.reset();
        SilhouetteActivity.this.From.reset();

        try {
            SilhouetteActivity.this.From.setAspectRatioFitMode(AspectRatioFitMode.IGNORE_ASPECTRATIO);
            boolean var1 = SilhouetteActivity.this.This(SilhouetteActivity.this.t);
            if (var1) {
                SilhouetteActivity.this.t.build(SilhouetteActivity.this.From);
            } else {
//                Log.e(SilhouetteActivity.this.darkness, "initPlayerData: 没有视频!");
            }
        } catch (InvalidStateException var5) {
            var5.printStackTrace();
        }

        SilhouetteActivity.this.This(0.0F);

        try {
            SilhouetteActivity.this.of = RdVECore.registerMV(SilhouetteActivity.this.What);
            SilhouetteActivity.this.This = RdVECore.registerMV(SilhouetteActivity.this.II);
            SilhouetteActivity.this.thing = RdVECore.registerMV(SilhouetteActivity.this.Hamlet);
        } catch (JSONException var3) {
            var3.printStackTrace();
        } catch (IOException var4) {
            var4.printStackTrace();
        }

        try {
            SilhouetteActivity.this.in = new MediaObject(SilhouetteActivity.this, SilhouetteActivity.this.ii);
        } catch (InvalidArgumentException var2) {
            var2.printStackTrace();
        }

    }

    private void This(float var1) {
        int var2 = switchh.This(var1);
        SilhouetteActivity.this.V.setText(SilhouetteActivity.this.This(var2));
        SilhouetteActivity.this.Tempest.setProgress(var2);
    }

    protected void onDestroy() {
        if (null != SilhouetteActivity.this.From) {
            SilhouetteActivity.this.From.setOnPlaybackListener((VideoViewListener)null);
            SilhouetteActivity.this.From.stop();
            SilhouetteActivity.this.From.cleanUp();
        }

        SilhouetteActivity.this.t.release();
        super.onDestroy();
        RecorderCore.unRegisterReceiver();
        RecorderCore.onExit(SilhouetteActivity.this);
    }

    protected void onStart() {
        super.onStart();
        SilhouetteActivity.this.That = false;
    }

    protected void onResume() {
        super.onResume();
        if (SilhouetteActivity.this.we != -1.0F) {
            SilhouetteActivity.this.From.seekTo(SilhouetteActivity.this.we);
            SilhouetteActivity.this.This(SilhouetteActivity.this.we);
        }

    }

    protected void onPause() {
        super.onPause();
        SilhouetteActivity.this.we = -1.0F;
        if (null != SilhouetteActivity.this.From) {
            if (SilhouetteActivity.this.From.isPlaying()) {
                SilhouetteActivity.this.From.pause();
            }

            SilhouetteActivity.this.we = SilhouetteActivity.this.From.getCurrentPosition();
        }

    }

    @SuppressLint("WrongConstant")
    public void onToast(String var1) {
        Toast.makeText(SilhouetteActivity.this, var1, 0).show();
    }

    public void onBackPressed() {
        String var1 = SilhouetteActivity.this.getString(string.quit_edit);
        returnn.This(SilhouetteActivity.this, "", var1, SilhouetteActivity.this.getString(string.cancel), new android.content.DialogInterface.OnClickListener() {
            public void onClick(DialogInterface var1, int var2) {
                var1.dismiss();
                var1 = null;
            }
        }, SilhouetteActivity.this.getString(string.sure), new android.content.DialogInterface.OnClickListener() {
            public void onClick(DialogInterface var1, int var2) {
                if (null != SilhouetteActivity.this.From) {
                    SilhouetteActivity.this.From.stop();
                }

                SilhouetteActivity.this.finish();
            }
        });
    }

    private void mine() {
        SilhouetteActivity.this.onBackPressed();
    }

    private void From() {
        SilhouetteActivity.this.The();
    }

    private boolean This(VirtualVideo var1) {
        var1.reset();
        Scene var2 = VirtualVideo.createScene();
        if (SilhouetteActivity.this.thiss.isChecked()) {
            var2.addMedia(SilhouetteActivity.this.in);
        }

        var1.setMV(SilhouetteActivity.this.there);
        var2.addMedia(SilhouetteActivity.this.is);
        var2.setPermutationMode(PermutationMode.COMBINATION_MODE);
        var1.addScene(var2);
        if (SilhouetteActivity.this.method != null) {
            var1.addSubtitle(SilhouetteActivity.this.method);
        }

        return true;
    }

    private void The() {
        SilhouetteActivity.this.onPause();
        SilhouetteActivity.this.call = new VirtualVideo();
        if (SilhouetteActivity.this.This(SilhouetteActivity.this.call)) {
            final String var1 = importt.thing((String)null);
            VideoConfig var2 = new VideoConfig();
            var2.setCalcSquareSize(true);
            if (SilhouetteActivity.this.be.isChecked()) {
                var2.setAspectRatio(960, 1.0F);
            } else {
                var2.setAspectRatio(960, 0.5625F);
            }

            var2.setVideoFrameRate(15);
            SilhouetteActivity.this.call.export(SilhouetteActivity.this, var1, var2, new ExportListener() {
                public void onExportStart() {
                    SilhouetteActivity.this.rose = returnn.This(SilhouetteActivity.this, SilhouetteActivity.this.getString(string.exporting), false, false, new OnCancelListener() {
                        public void onCancel(DialogInterface var1x) {
                        }
                    });
                    SilhouetteActivity.this.rose.setCanceledOnTouchOutside(false);
                    SilhouetteActivity.this.rose.This(new doo() {
                        public void This() {
                            returnn.This(SilhouetteActivity.this, "", SilhouetteActivity.this.getString(string.cancel_export), SilhouetteActivity.this.getString(string.no), new android.content.DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface var1x, int var2) {
                                }
                            }, SilhouetteActivity.this.getString(string.yes), new android.content.DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface var1x, int var2) {
                                    SilhouetteActivity.this.rose.cancel();
                                    SilhouetteActivity.this.rose.dismiss();
                                    SilhouetteActivity.this.call.cancelExport();
                                    SilhouetteActivity.this.a.obtainMessage(128).sendToTarget();
                                }
                            });
                        }
                    });
                }

                public boolean onExporting(int var1x, int var2) {
                    if (null != SilhouetteActivity.this.rose) {
                        SilhouetteActivity.this.rose.This(var2);
                        SilhouetteActivity.this.rose.thing(var1x);
                    }

                    return true;
                }

                public void onExportEnd(int var1x) {
                    SilhouetteActivity.this.call.release();
                    if (null != SilhouetteActivity.this.rose) {
                        SilhouetteActivity.this.rose.cancel();
                        SilhouetteActivity.this.rose = null;
                    }

                    returnn.This();
                    if (var1x >= VirtualVideo.RESULT_SUCCESS) {
                        SilhouetteActivity.this.call = null;
                        VideoConfig var2 = new VideoConfig();
                        VirtualVideo.getMediaInfo(var1, var2);
                        SilhouetteActivity.this.This(var1);
                    } else {
                        if (null != SilhouetteActivity.this.s) {
                            SilhouetteActivity.this.s.cancel();
                            SilhouetteActivity.this.s.dismiss();
                            SilhouetteActivity.this.s = null;
                        }

                        if (var1x == VirtualVideo.RESULT_EXPORT_CANCEL) {
                            SilhouetteActivity.this.onToast(SilhouetteActivity.this.getString(string.export_canceled));
                        } else {
                            SilhouetteActivity.this.onToast(SilhouetteActivity.this.getString(string.export_failed));
                        }

                        FileUtils.deleteAll(var1);
                    }

                }
            });
        } else {
            SilhouetteActivity.this.call.release();
            SilhouetteActivity.this.onToast(SilhouetteActivity.this.getResources().getString(string.album_no_video));
        }

    }

    private void This(String var1) {
        SdkEntryHandler.This().of(SilhouetteActivity.this, var1);
        Intent var2 = new Intent();
        var2.putExtra("edit_result", var1);
        SilhouetteActivity.this.setResult(-1, var2);
        SilhouetteActivity.this.finish();
    }

    @SuppressLint({"StaticFieldLeak"})
    private void Tempest() {
        if (importt.acknowledge(SilhouetteActivity.this.Hamlet) && importt.acknowledge(SilhouetteActivity.this.II) && importt.acknowledge(SilhouetteActivity.this.ii) && importt.acknowledge(SilhouetteActivity.this.What)) {
            SilhouetteActivity.this.acknowledge();
        } else {
            (new AsyncTask<Integer, Integer, Void>() {
                private boolean thing;

                @Override
                protected Void doInBackground(Integer... integers) {
                    return null;
                }

                protected void onPreExecute() {
                    returnn.This(SilhouetteActivity.this, "导出MV资源...");
                }

                protected Void This(Integer... var1) {
                    this.thing = true;
                    if (switchh.This(SilhouetteActivity.this.getAssets(), "jyMV/jy_sky.zip", SilhouetteActivity.this.II) && switchh.This(SilhouetteActivity.this.getAssets(), "jyMV/jy_ad.zip", SilhouetteActivity.this.Hamlet) && switchh.This(SilhouetteActivity.this.getAssets(), "jyMV/jy_sky_asset4.mp4", SilhouetteActivity.this.ii) && switchh.This(SilhouetteActivity.this.getAssets(), "jyMV/jy_goodnight.zip", SilhouetteActivity.this.What)) {
                        this.thing = false;
                    }

                    return null;
                }

                protected void This(Void var1) {
                    returnn.This();
                    if (this.thing) {
                        returnn.This(SilhouetteActivity.this, "MV资源不存在!", "", 0);
                        SilhouetteActivity.this.finish();
                    } else {
                        SilhouetteActivity.this.acknowledge();
                    }

                }
            }).execute(new Integer[0]);
        }

    }
}
