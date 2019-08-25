package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.DialogInterface.OnCancelListener;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.SeekBar.OnSeekBarChangeListener;

import com.rd.lib.ui.ExtButton;
import com.rd.lib.ui.PreviewFrameLayout;
import com.rd.lib.ui.RotateRelativeLayout;
import com.rd.lib.utils.FileUtils;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.VirtualVideoView;
import com.rd.vecore.VirtualVideo.OnInfoListener;
import com.rd.vecore.VirtualVideoView.VideoViewListener;
import com.rd.vecore.exception.InvalidStateException;
import com.rd.vecore.listener.ExportListener;
import com.rd.vecore.models.AspectRatioFitMode;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MusicFilterType;
import com.rd.vecore.models.PermutationMode;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.VideoConfig;
//import com.rd.vecore.utils.Log;
import com.rd.veuisdk.R.array;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.ui.RdSeekBar;
import com.rd.veuisdk.ui.intt;
import com.rd.veuisdk.utils.charr;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.switchh;
import com.rd.veuisdk.utils.throwss;
import java.util.List;

public class MusicFilterActivity extends BaseActivity {
    private final int This = 128;
    private PreviewFrameLayout thing;
    private ExtButton of;
    private TextView darkness;
    private VirtualVideoView I;
    private TextView acknowledge;
    private TextView mine;
    private TextView From;
    private ImageView The;
    private RdSeekBar Tempest;
    private SeekBar V;
    private SeekBar i;
    private TextView Though;
    private TextView thiss;
    private RotateRelativeLayout be;
    private int madness = 0;
    private int yet = 0;
    private int there = 0;
    private List<MediaObject> is;
    private MusicFilterActivity.doo[] method;
    private Dialog in;
    private Handler t;
    private boolean Hamlet;
    private boolean II;
    private VirtualVideo ii;
    private float What;
    private VirtualVideo s;
    private intt a;

    public MusicFilterActivity() {
        MusicFilterActivity.this.t = new Handler(Looper.getMainLooper()) {
            public void handleMessage(Message var1) {
                super.handleMessage(var1);
                switch(var1.what) {
                    case 128:
                        MusicFilterActivity.this.in = returnn.This(MusicFilterActivity.this, string.canceling, false, new OnCancelListener() {
                        public void onCancel(DialogInterface var1) {
                            if (null != MusicFilterActivity.this.s) {
                                MusicFilterActivity.this.s = null;
                            }

                            MusicFilterActivity.this.in = null;
                        }
                    });
                    MusicFilterActivity.this.t.postDelayed(new Runnable() {
                        public void run() {
                            if (null != MusicFilterActivity.this.in) {
                                MusicFilterActivity.this.in.setCancelable(true);
                            }

                        }
                    }, 5000L);
                    default:
                }
            }
        };
        MusicFilterActivity.this.Hamlet = false;
        MusicFilterActivity.this.II = false;
        MusicFilterActivity.this.What = -1.0F;
    }

    protected void onCreate(Bundle var1) {
        super.onCreate(var1);
        MusicFilterActivity.this.TAG = "MusicFilterActivity";
        MusicFilterActivity.this.getWindow().setFlags(128, 128);
        MusicFilterActivity.this.setContentView(layout.activity_music_filter_layout);
        MusicFilterActivity.this.This(MusicFilterActivity.this.getResources().getStringArray(array.music_filter_titles));
        MusicFilterActivity.this.is = MusicFilterActivity.this.getIntent().getParcelableArrayListExtra("extra_media_list");
        MusicFilterActivity.this.This();
        MusicFilterActivity.this.darkness.setText(string.priview_title);
        MusicFilterActivity.this.thing.setAspectRatio(1.0D);
        MusicFilterActivity.this.I.setPreviewAspectRatio(1.0F);
        MusicFilterActivity.this.I.setAutoRepeat(true);
        MusicFilterActivity.this.ii = new VirtualVideo();
        MusicFilterActivity.this.I.setOnClickListener(new OnClickListener() {
            @SuppressLint("WrongConstant")
            public void onClick(View var1) {
                if (!MusicFilterActivity.this.II) {
                    MusicFilterActivity.this.II = true;
                    MusicFilterActivity.this.t.postDelayed(new Runnable() {
                        public void run() {
                            MusicFilterActivity.this.II = false;
                        }
                    }, 500L);
                    if (MusicFilterActivity.this.Hamlet) {
                        MusicFilterActivity.this.I.pause();
                        MusicFilterActivity.this.The.clearAnimation();
                        MusicFilterActivity.this.The.setImageResource(drawable.btn_play);
                        MusicFilterActivity.this.The.setVisibility(0);
                        MusicFilterActivity.this.Hamlet = false;
                    } else {
                        MusicFilterActivity.this.Hamlet = true;
                        MusicFilterActivity.this.I.start();
                        MusicFilterActivity.this.The.setImageResource(drawable.btn_pause);
                        throwss.This(MusicFilterActivity.this, MusicFilterActivity.this.The);
                    }
                }

            }
        });
        MusicFilterActivity.this.This(MusicFilterActivity.this.I);
        MusicFilterActivity.this.of();
    }

    @SuppressLint("WrongConstant")
    private void This() {
        MusicFilterActivity.this.be = (RotateRelativeLayout)MusicFilterActivity.this.findViewById(id.rlPlayerBottomMenu);
        MusicFilterActivity.this.Tempest = (RdSeekBar)MusicFilterActivity.this.findViewById(id.sbEditor);
        MusicFilterActivity.this.Though = (TextView)MusicFilterActivity.this.findViewById(id.tvCurTime);
        MusicFilterActivity.this.thiss = (TextView)MusicFilterActivity.this.findViewById(id.tvTotalTime);
        MusicFilterActivity.this.thing = (PreviewFrameLayout)MusicFilterActivity.this.findViewById(id.previewFrame);
        MusicFilterActivity.this.of = (ExtButton)MusicFilterActivity.this.findViewById(id.btnRight);
        MusicFilterActivity.this.darkness = (TextView)MusicFilterActivity.this.findViewById(id.tvTitle);
        MusicFilterActivity.this.I = (VirtualVideoView)MusicFilterActivity.this.findViewById(id.palyer);
        MusicFilterActivity.this.V = (SeekBar)MusicFilterActivity.this.findViewById(id.sb_volume1);
        MusicFilterActivity.this.i = (SeekBar)MusicFilterActivity.this.findViewById(id.sb_volume2);
        MusicFilterActivity.this.acknowledge = (TextView)MusicFilterActivity.this.findViewById(id.tvMusicFilter1);
        MusicFilterActivity.this.mine = (TextView)MusicFilterActivity.this.findViewById(id.tvMusicFilter2);
        MusicFilterActivity.this.From = (TextView)MusicFilterActivity.this.findViewById(id.tvMusicFilterAll);
        MusicFilterActivity.this.The = (ImageView)MusicFilterActivity.this.findViewById(id.ivPlayerState);
        if (MusicFilterActivity.this.is.size() == 1) {
            MusicFilterActivity.this.findViewById(id.llSingleSoundEffect).setVisibility(8);
            MusicFilterActivity.this.findViewById(id.llVoice2).setVisibility(8);
        }

        MusicFilterActivity.this.of.setText(string.export);
        MusicFilterActivity.this.of.setVisibility(0);
        MusicFilterActivity.this.findViewById(id.llMusicFilter1).setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                MusicFilterActivity.doo var2 = MusicFilterActivity.this.thing(++MusicFilterActivity.this.madness % MusicFilterActivity.this.method.length);
                ((MediaObject)MusicFilterActivity.this.is.get(0)).setMusicFilterType(var2.This);
                MusicFilterActivity.this.acknowledge.setText(var2.thing);
                MusicFilterActivity.this.there = 0;
                MusicFilterActivity.this.From.setText(MusicFilterActivity.this.thing(MusicFilterActivity.this.there).thing);
            }
        });
        MusicFilterActivity.this.findViewById(id.llMusicFilter2).setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                MusicFilterActivity.doo var2 = MusicFilterActivity.this.thing(++MusicFilterActivity.this.yet % MusicFilterActivity.this.method.length);
                MusicFilterActivity.this.ii.setMusicFilter(((MediaObject)MusicFilterActivity.this.is.get(1)).getMediaPath(), var2.This);
                MusicFilterActivity.this.mine.setText(var2.thing);
                MusicFilterActivity.this.there = 0;
                MusicFilterActivity.this.From.setText(MusicFilterActivity.this.thing(0).thing);
            }
        });
        MusicFilterActivity.this.findViewById(id.llMusicFilterAll).setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                MusicFilterActivity.this.there = ++MusicFilterActivity.this.there % MusicFilterActivity.this.method.length;
                MusicFilterActivity.this.thing();
                int var2 = MusicFilterActivity.this.is.size();

                for(int var3 = 0; var3 < var2; ++var3) {
                    ((MediaObject)MusicFilterActivity.this.is.get(var3)).setMusicFilterType(MusicFilterActivity.this.thing(MusicFilterActivity.this.there).This);
                }

            }
        });
        MusicFilterActivity.this.V.setOnSeekBarChangeListener(new OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                MusicFilterActivity.this.ii.setOriginalMixFactor(((MediaObject)MusicFilterActivity.this.is.get(0)).getMediaPath(), var2);
            }

            public void onStartTrackingTouch(SeekBar var1) {
            }

            public void onStopTrackingTouch(SeekBar var1) {
            }
        });
        MusicFilterActivity.this.i.setOnSeekBarChangeListener(new OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                MusicFilterActivity.this.ii.setOriginalMixFactor(((MediaObject)MusicFilterActivity.this.is.get(1)).getMediaPath(), var2);
            }

            public void onStartTrackingTouch(SeekBar var1) {
            }

            public void onStopTrackingTouch(SeekBar var1) {
            }
        });
        MusicFilterActivity.this.findViewById(id.btnLeft).setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                MusicFilterActivity.this.darkness();
            }
        });
        MusicFilterActivity.this.of.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                MusicFilterActivity.this.I();
            }
        });
        MusicFilterActivity.this.Tempest.setOnSeekBarChangeListener(new OnSeekBarChangeListener() {
            private boolean thing = false;

            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                if (var3) {
                    float var4 = switchh.This(var2);
                    MusicFilterActivity.this.I.seekTo(var4);
                    MusicFilterActivity.this.Though.setText(MusicFilterActivity.this.This(var2));
                }

            }

            public void onStartTrackingTouch(SeekBar var1) {
                if (this.thing = MusicFilterActivity.this.I.isPlaying()) {
                    this.thing = true;
                    MusicFilterActivity.this.I.pause();
                }

            }

            public void onStopTrackingTouch(SeekBar var1) {
                if (this.thing) {
                    MusicFilterActivity.this.I.start();
                }

            }
        });
        MusicFilterActivity.this.thing();
    }

    private void thing() {
        MusicFilterActivity.doo var1 = MusicFilterActivity.this.thing(MusicFilterActivity.this.there);
        MusicFilterActivity.this.From.setText(var1.thing);
        MusicFilterActivity.this.yet = MusicFilterActivity.this.madness = MusicFilterActivity.this.there;
        MusicFilterActivity.this.acknowledge.setText(MusicFilterActivity.this.thing(MusicFilterActivity.this.madness).thing);
        MusicFilterActivity.this.mine.setText(MusicFilterActivity.this.thing(MusicFilterActivity.this.yet).thing);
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
                MusicFilterActivity.this.Tempest.setMax(var2);
                MusicFilterActivity.this.thiss.setText(MusicFilterActivity.this.This(var2));
                MusicFilterActivity.this.This(0.0F);
                MusicFilterActivity.this.be.setVisibility(0);
            }

            public boolean onPlayerError(int var1x, int var2) {
//                Log.e(MusicFilterActivity.this.TAG, "mute-onPlayerError: " + var1x + "..." + var2);
                MusicFilterActivity.this.This(0.0F);
                return false;
            }

            public void onPlayerCompletion() {
//                Log.i(MusicFilterActivity.this.TAG, "onPlayerCompletion:  ->" + var1.getDuration());
            }

            public void onGetCurrentPosition(float var1x) {
                MusicFilterActivity.this.This(var1x);
            }
        });
        var1.setOnInfoListener(new OnInfoListener() {
            public boolean onInfo(int var1, int var2, Object var3) {
//                Log.i(MusicFilterActivity.this.TAG, "onInfo: " + var1 + "..." + var2 + "..." + var3);
                return true;
            }
        });
    }

    private void of() {
        MusicFilterActivity.this.ii.reset();
        MusicFilterActivity.this.I.reset();

        try {
            MusicFilterActivity.this.I.setAspectRatioFitMode(AspectRatioFitMode.IGNORE_ASPECTRATIO);
            boolean var1 = MusicFilterActivity.this.This(MusicFilterActivity.this.ii);
            if (var1) {
                MusicFilterActivity.this.ii.build(MusicFilterActivity.this.I);
            } else {
//                Log.e(MusicFilterActivity.this.TAG, "initPlayerData: no video!");
            }
        } catch (InvalidStateException var2) {
            var2.printStackTrace();
        }

        MusicFilterActivity.this.This(0.0F);
    }

    private void This(float var1) {
        int var2 = switchh.This(var1);
        MusicFilterActivity.this.Though.setText(MusicFilterActivity.this.This(var2));
        MusicFilterActivity.this.Tempest.setProgress(var2);
    }

    protected void onDestroy() {
        if (null != MusicFilterActivity.this.I) {
            MusicFilterActivity.this.I.setOnPlaybackListener((VideoViewListener)null);
            MusicFilterActivity.this.I.stop();
            MusicFilterActivity.this.I.cleanUp();
        }

        MusicFilterActivity.this.ii.release();
        super.onDestroy();
    }

    protected void onStart() {
        super.onStart();
        MusicFilterActivity.this.Hamlet = false;
    }

    protected void onResume() {
        super.onResume();
        if (MusicFilterActivity.this.What != -1.0F) {
            MusicFilterActivity.this.I.seekTo(MusicFilterActivity.this.What);
            MusicFilterActivity.this.This(MusicFilterActivity.this.What);
        }

    }

    protected void onPause() {
        super.onPause();
        MusicFilterActivity.this.What = -1.0F;
        if (null != MusicFilterActivity.this.I) {
            if (MusicFilterActivity.this.I.isPlaying()) {
                MusicFilterActivity.this.I.pause();
            }

            MusicFilterActivity.this.What = MusicFilterActivity.this.I.getCurrentPosition();
        }

    }

    public void onBackPressed() {
        String var1 = MusicFilterActivity.this.getString(string.quit_edit);
        returnn.This(MusicFilterActivity.this, "", var1, MusicFilterActivity.this.getString(string.cancel), new android.content.DialogInterface.OnClickListener() {
            public void onClick(DialogInterface var1, int var2) {
                var1.dismiss();
            }
        }, MusicFilterActivity.this.getString(string.sure), new android.content.DialogInterface.OnClickListener() {
            public void onClick(DialogInterface var1, int var2) {
                if (null != MusicFilterActivity.this.I) {
                    MusicFilterActivity.this.I.stop();
                }

                MusicFilterActivity.this.finish();
            }
        });
    }

    private void darkness() {
        MusicFilterActivity.this.onBackPressed();
    }

    private void I() {
        MusicFilterActivity.this.acknowledge();
    }

    private boolean This(VirtualVideo var1) {
        Scene var2 = VirtualVideo.createScene();
        boolean var3 = false;
        int var4 = MusicFilterActivity.this.is.size();

        for(int var5 = 0; var5 < var4; ++var5) {
            var3 = true;
            MediaObject var6 = (MediaObject)MusicFilterActivity.this.is.get(var5);
            if (var4 == 1) {
                var6.setAspectRatioFitMode(AspectRatioFitMode.KEEP_ASPECTRATIO);
            } else {
                if (var5 == 0) {
                    var6.setShowRectF(new RectF(0.0F, 0.0F, 0.5F, 0.5F));
                } else {
                    var6.setShowRectF(new RectF(0.5F, 0.5F, 1.0F, 1.0F));
                }

                var6.setAspectRatioFitMode(AspectRatioFitMode.KEEP_ASPECTRATIO_EXPANDING);
            }

            if (var5 == 0) {
                var6.setMixFactor(MusicFilterActivity.this.V.getProgress());
                var6.setMusicFilterType(MusicFilterActivity.this.thing(MusicFilterActivity.this.madness).This);
            } else {
                var6.setMixFactor(MusicFilterActivity.this.i.getProgress());
                var6.setMusicFilterType(MusicFilterActivity.this.thing(MusicFilterActivity.this.yet).This);
            }

            var2.addMedia(var6);
        }

        if (var3) {
            var2.setPermutationMode(PermutationMode.COMBINATION_MODE);
            var1.addScene(var2);
        }

        return var3;
    }

    private void acknowledge() {
        MusicFilterActivity.this.onPause();
        MusicFilterActivity.this.s = new VirtualVideo();
        if (MusicFilterActivity.this.This(MusicFilterActivity.this.s)) {
            final String var1 = importt.thing((String)null);
            VideoConfig var2 = new VideoConfig();
            short var3 = 480;
            var2.setVideoSize(var3, var3);
            var2.setAspectRatio(1.0F);
            var2.setVideoEncodingBitRate(4000000);
            var2.setKeyFrameTime(0);
            MusicFilterActivity.this.s.export(MusicFilterActivity.this, var1, var2, new ExportListener() {
                public void onExportStart() {
                    MusicFilterActivity.this.a = returnn.This(MusicFilterActivity.this, MusicFilterActivity.this.getString(string.exporting), false, false, new OnCancelListener() {
                        public void onCancel(DialogInterface var1x) {
                        }
                    });
                    MusicFilterActivity.this.a.setCanceledOnTouchOutside(false);
                    MusicFilterActivity.this.a.This(new com.rd.veuisdk.ui.intt.doo() {
                        public void This() {
                            returnn.This(MusicFilterActivity.this, "", MusicFilterActivity.this.getString(string.cancel_export), MusicFilterActivity.this.getString(string.no), new android.content.DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface var1x, int var2) {
                                }
                            }, MusicFilterActivity.this.getString(string.yes), new android.content.DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface var1x, int var2) {
                                    MusicFilterActivity.this.a.cancel();
                                    MusicFilterActivity.this.a.dismiss();
                                    MusicFilterActivity.this.s.cancelExport();
                                    MusicFilterActivity.this.t.obtainMessage(128).sendToTarget();
                                }
                            });
                        }
                    });
                }

                public boolean onExporting(int var1x, int var2) {
                    if (null != MusicFilterActivity.this.a) {
                        MusicFilterActivity.this.a.This(var2);
                        MusicFilterActivity.this.a.thing(var1x);
                    }

                    return true;
                }

                public void onExportEnd(int var1x) {
                    MusicFilterActivity.this.s.release();
                    if (null != MusicFilterActivity.this.a) {
                        MusicFilterActivity.this.a.cancel();
                        MusicFilterActivity.this.a = null;
                    }

                    returnn.This();
                    if (var1x >= VirtualVideo.RESULT_SUCCESS) {
                        MusicFilterActivity.this.s = null;
                        VideoConfig var2 = new VideoConfig();
                        VirtualVideo.getMediaInfo(var1, var2);
                        MusicFilterActivity.this.This(var1);
                    } else {
                        if (null != MusicFilterActivity.this.in) {
                            MusicFilterActivity.this.in.cancel();
                            MusicFilterActivity.this.in.dismiss();
                            MusicFilterActivity.this.in = null;
                        }

                        if (var1x == VirtualVideo.RESULT_EXPORT_CANCEL) {
                            MusicFilterActivity.this.onToast(MusicFilterActivity.this.getString(string.export_canceled));
                        } else {
                            MusicFilterActivity.this.onToast(MusicFilterActivity.this.getString(string.export_failed));
                        }

                        FileUtils.deleteAll(var1);
                    }

                }
            });
        } else {
            MusicFilterActivity.this.s.release();
            MusicFilterActivity.this.onToast(MusicFilterActivity.this.getResources().getString(string.album_no_video));
        }

    }

    private void This(String var1) {
        SdkEntryHandler.This().of(MusicFilterActivity.this, var1);
        Intent var2 = new Intent();
        var2.putExtra("edit_result", var1);
        MusicFilterActivity.this.setResult(-1, var2);
        MusicFilterActivity.this.finish();
    }

    private MusicFilterActivity.doo thing(int var1) {
        return var1 >= 0 && var1 < MusicFilterActivity.this.method.length ? MusicFilterActivity.this.method[var1] : MusicFilterActivity.this.method[0];
    }

    private void This(String[] var1) {
        MusicFilterActivity.this.method = new MusicFilterActivity.doo[]{new MusicFilterActivity.doo(var1[0], MusicFilterType.MUSIC_FILTER_NORMAL), new MusicFilterActivity.doo(var1[1], MusicFilterType.MUSIC_FILTER_BOY), new MusicFilterActivity.doo(var1[2], MusicFilterType.MUSIC_FILTER_GIRL), new MusicFilterActivity.doo(var1[3], MusicFilterType.MUSIC_FILTER_MONSTER), new MusicFilterActivity.doo(var1[4], MusicFilterType.MUSIC_FILTER_CARTOON), new MusicFilterActivity.doo(var1[5], MusicFilterType.MUSIC_FILTER_REVERB), new MusicFilterActivity.doo(var1[6], MusicFilterType.MUSIC_FILTER_ECHO), new MusicFilterActivity.doo(var1[7], MusicFilterType.MUSIC_FILTER_ROOM), new MusicFilterActivity.doo(var1[8], MusicFilterType.MUSIC_FILTER_DANCE), new MusicFilterActivity.doo(var1[9], MusicFilterType.MUSIC_FILTER_KTV), new MusicFilterActivity.doo(var1[10], MusicFilterType.MUSIC_FILTER_FACTORY), new MusicFilterActivity.doo(var1[11], MusicFilterType.MUSIC_FILTER_ARENA), new MusicFilterActivity.doo(var1[12], MusicFilterType.MUSIC_FILTER_ELECTRI)};
    }

    private static class doo {
        public final MusicFilterType This;
        public final String thing;

        public doo(String var1, MusicFilterType var2) {
            this.This = var2;
            this.thing = var1;
        }
    }
}
