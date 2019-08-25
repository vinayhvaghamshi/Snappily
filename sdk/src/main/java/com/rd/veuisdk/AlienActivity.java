package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.DialogInterface.OnCancelListener;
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
import com.rd.lib.utils.CoreUtils;
import com.rd.lib.utils.FileUtils;
import com.rd.recorder.api.RecorderCore;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.VirtualVideoView;
import com.rd.vecore.VirtualVideo.OnInfoListener;
import com.rd.vecore.VirtualVideoView.VideoViewListener;
import com.rd.vecore.exception.InvalidStateException;
import com.rd.vecore.listener.ExportListener;
import com.rd.vecore.models.AspectRatioFitMode;
import com.rd.vecore.models.MaskObject;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.PermutationMode;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.VideoConfig;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.ui.RdSeekBar;
import com.rd.veuisdk.ui.intt;
import com.rd.veuisdk.ui.intt.doo;
import com.rd.veuisdk.utils.charr;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.switchh;
import com.rd.veuisdk.utils.throwss;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class AlienActivity extends BaseActivity {
    private String This = "AlienActivity";
    private final int thing = 8;
    private final int of = 128;
    private PreviewFrameLayout darkness;
    private ExtButton I;
    private ExtButton acknowledge;
    private TextView mine;
    private VirtualVideoView From;
    private ImageView The;
    private RdSeekBar Tempest;
    private TextView V;
    private TextView i;
    private RotateRelativeLayout Though;
    private List<MediaObject> thiss = new ArrayList();
    private Dialog be;
    private Handler madness;
    private int yet;
    private boolean there;
    private boolean is;
    private VirtualVideo method;
    private float in;
    private VirtualVideo t;
    private intt Hamlet;

    public AlienActivity() {
        AlienActivity.this.madness = new Handler(Looper.getMainLooper()) {
            public void handleMessage(Message var1) {
                super.handleMessage(var1);
                switch(var1.what) {
                    case 8:
                        if (null != var1.obj) {
                            String var2 = (String)var1.obj;
                        }

                        AlienActivity.this.darkness();
                        break;
                    case 128:
                        AlienActivity.this.be = returnn.This(AlienActivity.this, string.canceling, false, new OnCancelListener() {
                        public void onCancel(DialogInterface var1) {
                            if (null != AlienActivity.this.t) {
                                AlienActivity.this.t = null;
                            }

                            AlienActivity.this.be = null;
                        }
                    });
                    AlienActivity.this.madness.postDelayed(new Runnable() {
                        public void run() {
                            if (null != AlienActivity.this.be) {
                                AlienActivity.this.be.setCancelable(true);
                            }

                        }
                    }, 5000L);
                }

            }
        };
        AlienActivity.this.yet = 2;
        AlienActivity.this.there = false;
        AlienActivity.this.is = false;
        AlienActivity.this.in = -1.0F;
    }

    protected void onCreate(Bundle var1) {
        super.onCreate(var1);
        AlienActivity.this.getWindow().setFlags(128, 128);
        AlienActivity.this.setContentView(layout.activity_alien_layout);
        AlienActivity.this.thiss = AlienActivity.this.getIntent().getParcelableArrayListExtra("extra_media_list");
        MediaObject var2;
        if (AlienActivity.this.thiss.size() > 1) {
            var2 = (MediaObject)AlienActivity.this.thiss.get(1);
        } else {
            var2 = (MediaObject)AlienActivity.this.thiss.get(0);
        }

        String var3 = importt.thing("mask", ".png");
        CoreUtils.assetRes2File(AlienActivity.this.getAssets(), "", var3);
        if (FileUtils.isExist(var3)) {
            MaskObject var4 = new MaskObject();
            var4.setMediaPath(var3);
            var2.setMaskObject(var4);
        }

        AlienActivity.this.of();
        AlienActivity.this.mine.setText(string.priview_title);
        AlienActivity.this.From.setAutoRepeat(true);
        AlienActivity.this.method = new VirtualVideo();
        AlienActivity.this.From.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                if (!AlienActivity.this.is) {
                    AlienActivity.this.is = true;
                    AlienActivity.this.madness.postDelayed(new Runnable() {
                        public void run() {
                            AlienActivity.this.is = false;
                        }
                    }, 500L);
                    if (AlienActivity.this.there) {
                        AlienActivity.this.thing();
                    } else {
                        AlienActivity.this.This();
                    }
                }

            }
        });
        AlienActivity.this.This(AlienActivity.this.From);
        AlienActivity.this.darkness();
    }

    private void This() {
        AlienActivity.this.there = true;
        AlienActivity.this.From.start();
        AlienActivity.this.The.setImageResource(drawable.btn_pause);
        throwss.This(AlienActivity.this, AlienActivity.this.The);
    }

    @SuppressLint("WrongConstant")
    private void thing() {
        AlienActivity.this.From.pause();
        AlienActivity.this.The.clearAnimation();
        AlienActivity.this.The.setImageResource(drawable.btn_play);
        AlienActivity.this.The.setVisibility(0);
        AlienActivity.this.there = false;
    }

    @SuppressLint("WrongConstant")
    private void of() {
        AlienActivity.this.Though = (RotateRelativeLayout)AlienActivity.this.findViewById(id.rlPlayerBottomMenu);
        AlienActivity.this.Tempest = (RdSeekBar)AlienActivity.this.findViewById(id.sbEditor);
        AlienActivity.this.V = (TextView)AlienActivity.this.findViewById(id.tvCurTime);
        AlienActivity.this.i = (TextView)AlienActivity.this.findViewById(id.tvTotalTime);
        AlienActivity.this.darkness = (PreviewFrameLayout)AlienActivity.this.findViewById(id.previewFrame);
        AlienActivity.this.I = (ExtButton)AlienActivity.this.findViewById(id.btnRight);
        AlienActivity.this.acknowledge = (ExtButton)AlienActivity.this.findViewById(id.btnLeft);
        AlienActivity.this.mine = (TextView)AlienActivity.this.findViewById(id.tvTitle);
        AlienActivity.this.From = (VirtualVideoView)AlienActivity.this.findViewById(id.player);
        AlienActivity.this.The = (ImageView)AlienActivity.this.findViewById(id.ivPlayerState);
        AlienActivity.this.I.setVisibility(0);
        AlienActivity.this.I.setText(string.export);
        AlienActivity.this.I.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                AlienActivity.this.I();
            }
        });
        AlienActivity.this.acknowledge.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                AlienActivity.this.onBackPressed();
            }
        });
        AlienActivity.this.Tempest.setOnSeekBarChangeListener(new OnSeekBarChangeListener() {
            private boolean thing = false;

            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                if (var3) {
                    float var4 = switchh.This(var2);
                    AlienActivity.this.From.seekTo(var4);
                    AlienActivity.this.V.setText(AlienActivity.this.This(var2));
                }

            }

            public void onStartTrackingTouch(SeekBar var1) {
                if (this.thing = AlienActivity.this.From.isPlaying()) {
                    this.thing = true;
                    AlienActivity.this.From.pause();
                }

            }

            public void onStopTrackingTouch(SeekBar var1) {
                if (this.thing) {
                    AlienActivity.this.From.start();
                }

            }
        });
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
                AlienActivity.this.Tempest.setMax(var2);
                AlienActivity.this.i.setText(AlienActivity.this.This(var2));
                AlienActivity.this.This(0.0F);
                AlienActivity.this.Though.setVisibility(0);
            }

            public boolean onPlayerError(int var1x, int var2) {
//                //Log.e(AlienActivity.this.This, "mute-onPlayerError: " + var1x + "..." + var2);
                AlienActivity.this.This(0.0F);
                return false;
            }

            public void onPlayerCompletion() {
//                //Log.i(AlienActivity.this.This, "onPlayerCompletion:  播放完毕-->" + var1.getDuration());
            }

            public void onGetCurrentPosition(float var1x) {
                AlienActivity.this.This(var1x);
            }
        });
        var1.setOnInfoListener(new OnInfoListener() {
            public boolean onInfo(int var1, int var2, Object var3) {
//                //Log.i(AlienActivity.this.This, "onInfo: " + var1 + "..." + var2 + "..." + var3);
                return true;
            }
        });
    }

    private void darkness() {
        AlienActivity.this.method.reset();
        AlienActivity.this.From.reset();
        AlienActivity.this.From.setAspectRatioFitMode(AspectRatioFitMode.KEEP_ASPECTRATIO);
        boolean var1 = AlienActivity.this.This(AlienActivity.this.method);
        if (var1) {
            try {
                AlienActivity.this.method.build(AlienActivity.this.From);
            } catch (InvalidStateException var3) {
                var3.printStackTrace();
            }
        } else {
//            //Log.e(AlienActivity.this.This, "initPlayerData: 没有视频!");
        }

        AlienActivity.this.This(0.0F);
    }

    private void This(float var1) {
        int var2 = switchh.This(var1);
        AlienActivity.this.V.setText(AlienActivity.this.This(var2));
        AlienActivity.this.Tempest.setProgress(var2);
    }

    protected void onDestroy() {
        if (null != AlienActivity.this.From) {
            AlienActivity.this.From.setOnPlaybackListener((VideoViewListener)null);
            AlienActivity.this.From.stop();
            AlienActivity.this.From.cleanUp();
        }

        AlienActivity.this.method.release();
        super.onDestroy();
        RecorderCore.unRegisterReceiver();
        RecorderCore.onExit(AlienActivity.this);
    }

    protected void onStart() {
        super.onStart();
        AlienActivity.this.there = false;
    }

    protected void onResume() {
        super.onResume();
        if (AlienActivity.this.in != -1.0F) {
            AlienActivity.this.From.seekTo(AlienActivity.this.in);
            AlienActivity.this.This(AlienActivity.this.in);
        }

    }

    protected void onPause() {
        super.onPause();
        AlienActivity.this.in = -1.0F;
        if (null != AlienActivity.this.From) {
            if (AlienActivity.this.From.isPlaying()) {
                AlienActivity.this.From.pause();
            }

            AlienActivity.this.in = AlienActivity.this.From.getCurrentPosition();
        }

    }

    @SuppressLint("WrongConstant")
    public void onToast(String var1) {
        Toast.makeText(AlienActivity.this, var1, 0).show();
    }

    public void onBackPressed() {
        String var1 = AlienActivity.this.getString(string.quit_edit);
        returnn.This(AlienActivity.this, "", var1, AlienActivity.this.getString(string.cancel), new android.content.DialogInterface.OnClickListener() {
            public void onClick(DialogInterface var1, int var2) {
                var1.dismiss();
            }
        }, AlienActivity.this.getString(string.sure), new android.content.DialogInterface.OnClickListener() {
            public void onClick(DialogInterface var1, int var2) {
                if (null != AlienActivity.this.From) {
                    AlienActivity.this.From.stop();
                }

                AlienActivity.this.finish();
            }
        });
    }

    private boolean This(VirtualVideo var1) {
        var1.reset();
        Scene var2 = VirtualVideo.createScene();
        Iterator var3 = AlienActivity.this.thiss.iterator();

        while(var3.hasNext()) {
            MediaObject var4 = (MediaObject)var3.next();
            var2.addMedia(var4);
        }

        var2.setPermutationMode(PermutationMode.COMBINATION_MODE);
        var1.addScene(var2);
        return true;
    }

    private void I() {
        AlienActivity.this.onPause();
        AlienActivity.this.t = new VirtualVideo();
        if (AlienActivity.this.This(AlienActivity.this.t)) {
            final String var1 = importt.thing((String)null);
            VideoConfig var2 = new VideoConfig();
            short var3 = 540;
            short var4 = 960;
            var2.setVideoSize(var3, var4);
            AlienActivity.this.t.export(AlienActivity.this, var1, var2, new ExportListener() {
                public void onExportStart() {
                    AlienActivity.this.Hamlet = returnn.This(AlienActivity.this, AlienActivity.this.getString(string.exporting), false, false, new OnCancelListener() {
                        public void onCancel(DialogInterface var1x) {
                        }
                    });
                    AlienActivity.this.Hamlet.setCanceledOnTouchOutside(false);
                    AlienActivity.this.Hamlet.This(new doo() {
                        public void This() {
                            returnn.This(AlienActivity.this, "", AlienActivity.this.getString(string.cancel_export), AlienActivity.this.getString(string.no), new android.content.DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface var1x, int var2) {
                                }
                            }, AlienActivity.this.getString(string.yes), new android.content.DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface var1x, int var2) {
                                    AlienActivity.this.Hamlet.cancel();
                                    AlienActivity.this.Hamlet.dismiss();
                                    AlienActivity.this.t.cancelExport();
                                    AlienActivity.this.madness.obtainMessage(128).sendToTarget();
                                }
                            });
                        }
                    });
                }

                public boolean onExporting(int var1x, int var2) {
                    if (null != AlienActivity.this.Hamlet) {
                        AlienActivity.this.Hamlet.This(var2);
                        AlienActivity.this.Hamlet.thing(var1x);
                    }

                    return true;
                }

                public void onExportEnd(int var1x) {
                    AlienActivity.this.t.release();
                    if (null != AlienActivity.this.Hamlet) {
                        AlienActivity.this.Hamlet.cancel();
                        AlienActivity.this.Hamlet = null;
                    }

                    returnn.This();
                    if (var1x >= VirtualVideo.RESULT_SUCCESS) {
                        AlienActivity.this.t = null;
                        VideoConfig var2 = new VideoConfig();
                        VirtualVideo.getMediaInfo(var1, var2);
                        AlienActivity.this.This(var1);
                    } else {
                        if (null != AlienActivity.this.be) {
                            AlienActivity.this.be.cancel();
                            AlienActivity.this.be.dismiss();
                            AlienActivity.this.be = null;
                        }

                        if (var1x == VirtualVideo.RESULT_EXPORT_CANCEL) {
                            AlienActivity.this.onToast(AlienActivity.this.getString(string.export_canceled));
                        } else {
                            AlienActivity.this.onToast(AlienActivity.this.getString(string.export_failed));
                        }

                        FileUtils.deleteAll(var1);
                    }

                }
            });
        } else {
            AlienActivity.this.t.release();
            AlienActivity.this.onToast(AlienActivity.this.getResources().getString(string.album_no_video));
        }

    }

    private void This(String var1) {
        SdkEntryHandler.This().of(AlienActivity.this, var1);
        Intent var2 = new Intent();
        var2.putExtra("edit_result", var1);
        AlienActivity.this.setResult(-1, var2);
        AlienActivity.this.finish();
    }
}
