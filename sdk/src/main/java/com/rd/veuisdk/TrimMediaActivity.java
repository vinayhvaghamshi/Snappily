package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.DialogInterface.OnCancelListener;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.RelativeLayout.LayoutParams;

import com.rd.lib.ui.ExtButton;
import com.rd.lib.ui.PreviewFrameLayout_1;
import com.rd.lib.utils.CoreUtils;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.VirtualVideoView;
import com.rd.vecore.VirtualVideo.OnInfoListener;
import com.rd.vecore.VirtualVideoView.VideoViewListener;
import com.rd.vecore.exception.InvalidStateException;
import com.rd.vecore.listener.ExportListener;
import com.rd.vecore.models.AspectRatioFitMode;
import com.rd.vecore.models.EffectInfo;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MediaType;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.VideoConfig;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.crop.CropView;
import com.rd.veuisdk.manager.TrimConfiguration;
import com.rd.veuisdk.model.ExtPicInfo;
import com.rd.veuisdk.model.VideoOb;
import com.rd.veuisdk.ui.HorizontalScrollViewEx;
import com.rd.veuisdk.ui.ProgressView;
import com.rd.veuisdk.ui.VideoThumbNailAlterView;
import com.rd.veuisdk.ui.intt;
import com.rd.veuisdk.ui.ProgressView.iff;
import com.rd.veuisdk.ui.extrangseekbar.ExtRangeSeekbarPlus;
import com.rd.veuisdk.ui.extrangseekbar.ExtRangeSeekbarPlus.doo;
import com.rd.veuisdk.utils.charr;
import com.rd.veuisdk.utils.elsee;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.switchh;
import com.rd.veuisdk.utils.throwss;

import java.io.File;
import java.util.ArrayList;

@SuppressLint({"HandlerLeak"})
public class TrimMediaActivity extends BaseActivity {
    private final int darkness = 1000;
    private int I = 4;
    private int acknowledge = 2;
    private int mine = 0;
    private final String From = "thisisfirst";
    private PreviewFrameLayout_1 The;
    private TextView Tempest;
    private TextView V;
    private TextView i;
    //    private RelativeLayout Though;
    private ImageView thiss;
    private boolean be = false;
    private VirtualVideoView madness;
    private boolean yet;
    private int there;
    private Scene is;
    private MediaObject method;
    private VideoOb in;
    private ProgressView t;
    private VideoThumbNailAlterView Hamlet;
    private boolean II = true;
    private String ii;
    private RadioGroup What;
    private TextView s;
    private RadioButton a;
    private RadioButton name;
    private float That = 0.0F;
    private int which = 2;
    private int we = 4;
    private RelativeLayout call;
    private TextView rose;
    private TextView By;
    private boolean any = true;
    private int other;
    private CheckBox word;
    private boolean would;
    private int smell;
    private float as;
    ScrollView This;
    HorizontalScrollViewEx thing;
    private boolean sweet;
    private boolean Romeo = true;
    private int and;
    private TrimConfiguration Juliet;
    private int b;
    public static boolean of = false;
    private boolean c = false;
    private boolean d = true;
    private CropView e;
    private float f = 1.0F;
    private boolean g = false;
    private boolean h = false;
    private int j = 0;
    private ArrayList<EffectInfo> k;
    private ExtRangeSeekbarPlus l;
    private View m;
    private VirtualVideo n;
    private Handler o = new Handler();
    private Runnable p;
    private OnCheckedChangeListener q;
    private OnClickListener r;
    private android.widget.RadioGroup.OnCheckedChangeListener u;
    private int v;
    private int w;
    private Dialog x;
    private Handler y;
    private boolean z;
    private OnInfoListener A;
    private RectF B;
    private VideoViewListener C;
    private long D;
    private PreviewFrameLayout_1 E;
    private VirtualVideo F;
    private String G;
    private ExportListener H;
    private doo J;
    private com.rd.veuisdk.ui.extrangseekbar.RangSeekBarBase.doo K;
    private boolean L;
    private iff M;
    private boolean N;
    private BroadcastReceiver O;
    private boolean P;

    public TrimMediaActivity() {
        TrimMediaActivity.this.p = new Runnable() {
            @SuppressLint("WrongConstant")
            public void run() {
//                if (TrimMediaActivity.this.Though != null) {
//                    TrimMediaActivity.this.Though.setVisibility(4);
//                }
            }
        };
        TrimMediaActivity.this.q = new OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton var1, boolean var2) {
                TrimMediaActivity.this.would = var2;
                LayoutParams var3;
                android.widget.LinearLayout.LayoutParams var4;
                if (var2) {
                    TrimMediaActivity.this.t.This(false);
                    if (TrimMediaActivity.this.c) {
                        TrimMediaActivity.this.thing.This(false);
                    } else {
                        TrimMediaActivity.this.thing.This(true);
                    }

                    var3 = new LayoutParams(TrimMediaActivity.this.smell, TrimMediaActivity.this.smell+200);
                    TrimMediaActivity.this.This.setLayoutParams(var3);
                    TrimMediaActivity.this.thing.setLayoutParams(var3);
                    TrimMediaActivity.this.This.post(new Runnable() {
                        public void run() {
                            TrimMediaActivity.this.This.scrollTo(0, ((int) ((float) TrimMediaActivity.this.smell / TrimMediaActivity.this.as) - TrimMediaActivity.this.smell) / 2);
                        }
                    });
                    TrimMediaActivity.this.thing.post(new Runnable() {
                        public void run() {
                            TrimMediaActivity.this.thing.scrollTo(((int) ((float) TrimMediaActivity.this.smell * TrimMediaActivity.this.as) - TrimMediaActivity.this.smell) / 2, 0);
                        }
                    });
                    if (TrimMediaActivity.this.c) {
                        TrimMediaActivity.this.The.setAspectRatio(0.0D);
                    } else {
                        if ((double) TrimMediaActivity.this.as > 1.0D) {
                            var4 = new android.widget.LinearLayout.LayoutParams((int) ((float) TrimMediaActivity.this.smell * TrimMediaActivity.this.as), LayoutParams.MATCH_PARENT);
                        } else {
                            var4 = new android.widget.LinearLayout.LayoutParams(TrimMediaActivity.this.smell, (int) ((float) TrimMediaActivity.this.smell / TrimMediaActivity.this.as));
                        }

                        TrimMediaActivity.this.The.setAspectRatio(0.0D);
                        TrimMediaActivity.this.The.setLayoutParams(var4);
                    }
                } else {
                    TrimMediaActivity.this.t.This(true);
                    TrimMediaActivity.this.thing.This(false);
                    var3 = new LayoutParams(-2, -2);
                    TrimMediaActivity.this.This.setLayoutParams(var3);
                    TrimMediaActivity.this.thing.setLayoutParams(var3);
                    var4 = new android.widget.LinearLayout.LayoutParams(TrimMediaActivity.this.smell, LayoutParams.MATCH_PARENT);
                    TrimMediaActivity.this.The.setLayoutParams(var4);
                    TrimMediaActivity.this.The.setAspectRatio(0.0D);
                }

            }
        };
        TrimMediaActivity.this.r = new OnClickListener() {
            public void onClick(View var1) {
                TrimMediaActivity.this.darkness();
            }
        };
        TrimMediaActivity.this.u = new android.widget.RadioGroup.OnCheckedChangeListener() {
            public void onCheckedChanged(RadioGroup var1, int var2) {
                int var3;
                int var4;
                if (var2 == TrimMediaActivity.this.a.getId()) {
                    if (null != TrimMediaActivity.this.in) {
                        var3 = (int) ((float) switchh.This(TrimMediaActivity.this.in.acknowledge - TrimMediaActivity.this.in.I) / TrimMediaActivity.this.method.getSpeed());
                        if (TrimMediaActivity.this.b == 1) {
                            var4 = var3 < TrimMediaActivity.this.mine ? var3 : TrimMediaActivity.this.mine;
                        } else {
                            var4 = var3 < TrimMediaActivity.this.acknowledge ? var3 : TrimMediaActivity.this.acknowledge;
                        }

                        TrimMediaActivity.this.l.This(var4);
                    }

                    TrimMediaActivity.this.name.setBackgroundResource(0);
                    TrimMediaActivity.this.a.setBackgroundResource(drawable.menu_item_checked);
                } else {
                    if (null != TrimMediaActivity.this.in) {
                        var3 = (int) ((float) switchh.This(TrimMediaActivity.this.in.acknowledge - TrimMediaActivity.this.in.I) / TrimMediaActivity.this.method.getSpeed());
                        var4 = var3 < TrimMediaActivity.this.I ? var3 : TrimMediaActivity.this.I;
                        TrimMediaActivity.this.l.This(var4);
                    }

                    TrimMediaActivity.this.a.setBackgroundResource(0);
                    TrimMediaActivity.this.name.setBackgroundResource(drawable.menu_item_checked);
                }

                TrimMediaActivity.this.I();
            }
        };
        TrimMediaActivity.this.v = 106;
        TrimMediaActivity.this.w = 7;
        TrimMediaActivity.this.y = new Handler() {
            @SuppressLint("WrongConstant")
            public void handleMessage(Message var1) {
                switch (var1.what) {
                    case 7:
                        TrimMediaActivity.this.x = returnn.This(TrimMediaActivity.this, string.canceling, false, new OnCancelListener() {
                            public void onCancel(DialogInterface var1) {
                                if (null != TrimMediaActivity.this.F) {
                                    TrimMediaActivity.this.F = null;
                                }

                                TrimMediaActivity.this.x = null;
                            }
                        });
                        TrimMediaActivity.this.x.show();
                        TrimMediaActivity.this.y.postDelayed(new Runnable() {
                            public void run() {
                                if (null != TrimMediaActivity.this.x) {
                                    TrimMediaActivity.this.x.setCancelable(true);
                                }

                            }
                        }, 5000L);
                        break;
                    case 106:
                        VirtualVideo var2 = new VirtualVideo();
                        Scene var3 = VirtualVideo.createScene();
                        var3.addMedia((MediaObject) var1.obj);
                        var2.addScene(var3);
                        float var4 = ((float) TrimMediaActivity.this.madness.getVideoWidth() + 0.0F) / (float) TrimMediaActivity.this.madness.getVideoHeight();
                        TrimMediaActivity.this.Hamlet.thing();
                        TrimMediaActivity.this.Hamlet.This(var4, var2);
                        TrimMediaActivity.this.Hamlet.This();
                        if (null != TrimMediaActivity.this.in) {
                            int var5 = (int) ((float) switchh.This(TrimMediaActivity.this.in.acknowledge - TrimMediaActivity.this.in.I) / TrimMediaActivity.this.method.getSpeed());
                            int var6;
                            if (TrimMediaActivity.this.b == 1) {
                                var6 = var5 < TrimMediaActivity.this.mine ? var5 : TrimMediaActivity.this.mine;
                                TrimMediaActivity.this.l.This(var6);
                            } else if (TrimMediaActivity.this.b == 2) {
                                var6 = var5 < TrimMediaActivity.this.acknowledge ? var5 : TrimMediaActivity.this.acknowledge;
                                TrimMediaActivity.this.l.This(var6);
                            }
                        }

                        if (TrimMediaActivity.this.b == 1) {
                            TrimMediaActivity.this.What.setVisibility(4);
                            TrimMediaActivity.this.s.setVisibility(0);
                        } else if (TrimMediaActivity.this.b == 2) {
                            TrimMediaActivity.this.What.check(id.trim_shot);
                            TrimMediaActivity.this.What.setVisibility(0);
                            TrimMediaActivity.this.s.setVisibility(4);
                            TrimMediaActivity.this.name.setBackgroundResource(0);
                            TrimMediaActivity.this.a.setBackgroundResource(drawable.menu_item_checked);
                        }

                        TrimMediaActivity.this.l.setVisibility(0);
                        TrimMediaActivity.this.madness.seekTo(TrimMediaActivity.this.in.This + 0.25F);
                        TrimMediaActivity.this.I();
                }

            }
        };
        TrimMediaActivity.this.z = true;
        TrimMediaActivity.this.A = new OnInfoListener() {
            public boolean onInfo(int var1, int var2, Object var3) {
                if (var1 != 2 && var1 == VirtualVideo.INFO_WHAT_GET_VIDEO_HIGHTLIGHTS && var3 != null) {
                    int[] var4 = (int[]) ((int[]) var3);
                    if (TrimMediaActivity.this.z) {
                        TrimMediaActivity.this.l.This(var4);
                        TrimMediaActivity.this.z = false;
                    }
                }

                return false;
            }
        };
        TrimMediaActivity.this.B = new RectF();
        TrimMediaActivity.this.C = new VideoViewListener() {
            private boolean thing = true;

            public void onPlayerPrepared() {
                if (TrimMediaActivity.this.II) {
                    if (TrimMediaActivity.this.Juliet.default1x1CropMode) {
                        TrimMediaActivity.this.word.setChecked(true);
                    } else {
                        TrimMediaActivity.this.word.setChecked(false);
                    }

                    TrimMediaActivity.this.II = false;
                }

                if (!TrimMediaActivity.this.g) {
                    TrimMediaActivity.this.This(TrimMediaActivity.this.madness.getVideoWidth(), TrimMediaActivity.this.madness.getVideoHeight());
                }

                if (TrimMediaActivity.this.in != null) {
                    TrimMediaActivity.this.V.setText(TrimMediaActivity.this.This(switchh.This(TrimMediaActivity.this.in.This)));
                    TrimMediaActivity.this.i.setText(TrimMediaActivity.this.This(switchh.This(TrimMediaActivity.this.in.thing)));
                    if (TrimMediaActivity.this.in.thing - TrimMediaActivity.this.in.This <= 1.0F) {
                        TrimMediaActivity.this.Tempest.setText(TrimMediaActivity.this.This(1000));
                    } else {
                        TrimMediaActivity.this.Tempest.setText(TrimMediaActivity.this.This(switchh.This(TrimMediaActivity.this.in.thing - TrimMediaActivity.this.in.This)));
                    }
                }

                if (TrimMediaActivity.this.in != null) {
                    int var1 = (int) ((float) switchh.This(TrimMediaActivity.this.in.acknowledge - TrimMediaActivity.this.in.I) / TrimMediaActivity.this.method.getSpeed());
                    TrimMediaActivity.this.l.This((long) var1);
                    TrimMediaActivity.this.l.This((long) switchh.This(TrimMediaActivity.this.in.This), (long) switchh.This(TrimMediaActivity.this.in.thing));
                    TrimMediaActivity.this.l.darkness((long) switchh.This(TrimMediaActivity.this.in.This));
                }

                if (TrimMediaActivity.this.in != null) {
                    TrimMediaActivity.this.t.This(switchh.This(TrimMediaActivity.this.in.acknowledge - TrimMediaActivity.this.in.I));
                    TrimMediaActivity.this.t.thing(switchh.This(TrimMediaActivity.this.in.This));
                }

                VideoConfig var6 = new VideoConfig();
                RectF var2 = new RectF(0.0F, 0.0F, (float) TrimMediaActivity.this.madness.getVideoWidth(), (float) TrimMediaActivity.this.madness.getVideoHeight());
                if (VirtualVideo.getMediaInfo(TrimMediaActivity.this.method.getMediaPath(), var6) > 0.0F) {
                    var2.set(0.0F, 0.0F, (float) var6.getVideoWidth(), (float) var6.getVideoHeight());
                }

                if (TrimMediaActivity.this.B.isEmpty()) {
                    int var3 = (int) var2.width();
                    int var4 = (int) var2.height();
                    Rect var5 = new Rect();
                    MediaObject.getClipSrcRect(var3, var4, TrimMediaActivity.this.f, var5);
                    TrimMediaActivity.this.B = new RectF(var5);
                }

                if (!TrimMediaActivity.this.d) {
                    TrimMediaActivity.this.e.This(TrimMediaActivity.this.B, var2, 0);
                    TrimMediaActivity.this.e.This(1.0F, 1.0F / TrimMediaActivity.this.f);
                    if (!this.thing) {
                        TrimMediaActivity.this.e.This(true);
                    }

                    TrimMediaActivity.this.e.thing(true);
                }

                returnn.This();
                MediaObject var7 = TrimMediaActivity.this.method.clone();
                var7.setTimeRange(TrimMediaActivity.this.in.I, TrimMediaActivity.this.in.acknowledge);
                TrimMediaActivity.this.y.sendMessage(TrimMediaActivity.this.y.obtainMessage(106, var7));
            }

            public boolean onPlayerError(int var1, int var2) {
                Log.e("TrimMediaActivity", "Player error:" + var1 + "," + var2);
                returnn.This();
                returnn.This(TrimMediaActivity.this, "", TrimMediaActivity.this.getString(string.preview_error), TrimMediaActivity.this.getString(string.sure), (android.content.DialogInterface.OnClickListener) null, (String) null, (android.content.DialogInterface.OnClickListener) null);
                return false;
            }

            @SuppressLint("WrongConstant")
            public void onPlayerCompletion() {
                TrimMediaActivity.this.madness.seekTo(TrimMediaActivity.this.in.of);
                TrimMediaActivity.this.thiss.setImageResource(drawable.btn_play);
                TrimMediaActivity.this.thiss.setVisibility(0);
                TrimMediaActivity.this.l.darkness(TrimMediaActivity.this.l.This());
            }

            public void onGetCurrentPosition(float var1) {
                if (TrimMediaActivity.this.yet && var1 > 0.0F) {
                    TrimMediaActivity.this.there++;
                    if (TrimMediaActivity.this.there > 1) {
                        TrimMediaActivity.this.madness.pause();
                        TrimMediaActivity.this.there = 0;
                    }
                }

                int var2 = switchh.This(var1);
                if (TrimMediaActivity.this.be) {
                    TrimMediaActivity.this.l.darkness((long) var2);
                    TrimMediaActivity.this.t.thing(var2);
                } else {
                    if (null != TrimMediaActivity.this.in) {
                        TrimMediaActivity.this.l.darkness((long) var2);
                    }

                    TrimMediaActivity.this.t.thing(var2);
                }

                if (var2 < switchh.This(TrimMediaActivity.this.in.This) - 50) {
                    TrimMediaActivity.this.madness.seekTo(TrimMediaActivity.this.in.This);
                    TrimMediaActivity.this.t.thing(switchh.This(TrimMediaActivity.this.in.This));
                }

                if (var2 > switchh.This(TrimMediaActivity.this.in.thing)) {
                    TrimMediaActivity.this.madness.seekTo(TrimMediaActivity.this.in.This);
                    TrimMediaActivity.this.t.thing(switchh.This(TrimMediaActivity.this.in.This));
                    TrimMediaActivity.this.l.darkness((long) switchh.This(TrimMediaActivity.this.in.This));
                    TrimMediaActivity.this.madness.pause();
                }

            }
        };
        TrimMediaActivity.this.D = 0L;
        TrimMediaActivity.this.H = new ExportListener() {
            private intt thing;

            public void onExportStart() {
                if (this.thing == null) {
                    String var1 = TrimMediaActivity.this.getString(string.exporting);
                    this.thing = returnn.This(TrimMediaActivity.this, var1, false, true, new OnCancelListener() {
                        public void onCancel(DialogInterface var1) {
                            TrimMediaActivity.this.F.cancelExport();
                            thing = null;
                            TrimMediaActivity.this.y.obtainMessage(7).sendToTarget();
                        }
                    });
                    this.thing.setCanceledOnTouchOutside(false);
                    this.thing.This(new com.rd.veuisdk.ui.intt.doo() {
                        public void This() {
                            returnn.This(TrimMediaActivity.this, "", TrimMediaActivity.this.getString(string.cancel_export), TrimMediaActivity.this.getString(string.no), new android.content.DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface var1, int var2) {
                                }
                            }, TrimMediaActivity.this.getString(string.yes), new android.content.DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface var1, int var2) {
                                    thing.cancel();
                                    thing.dismiss();
                                    TrimMediaActivity.this.F.cancelExport();
                                }
                            });
                        }
                    });
                }

                TrimMediaActivity.this.getWindow().addFlags(128);
            }

            public boolean onExporting(int var1, int var2) {
                if (null != this.thing) {
                    this.thing.thing(var1);
                    this.thing.This(var2);
                }

                return true;
            }

            public void onExportEnd(int var1) {
                if (null != TrimMediaActivity.this.F) {
                    TrimMediaActivity.this.F.release();
                    TrimMediaActivity.this.F = null;
                }

                TrimMediaActivity.this.method.setTimeRange(TrimMediaActivity.this.in.I, TrimMediaActivity.this.in.acknowledge);
                TrimMediaActivity.this.getWindow().clearFlags(128);
                if (var1 >= VirtualVideo.RESULT_SUCCESS) {
                    if (!TextUtils.isEmpty(TrimMediaActivity.this.G)) {
                        Intent var2;
                        if (TrimMediaActivity.this.c) {
                            var2 = new Intent();
                            var2.putExtra("intent_key_video_path", TrimMediaActivity.this.G);
                            TrimMediaActivity.this.setResult(-1, var2);
                        } else {
                            var2 = new Intent();
                            var2.putExtra("trim_media_path", TrimMediaActivity.this.G);
                            TrimMediaActivity.this.setResult(-1, var2);
                            SdkEntryHandler.This().darkness(TrimMediaActivity.this, TrimMediaActivity.this.G);
                        }

                        TrimMediaActivity.this.finish();
                    }
                } else {
                    (new File(TrimMediaActivity.this.G)).delete();
                    if (var1 != VirtualVideo.RESULT_EXPORT_CANCEL) {
                        if (var1 == VirtualVideo.RESULT_CORE_ERROR_ENCODE_VIDEO && TrimMediaActivity.this.P) {
                            TrimMediaActivity.this.P = false;
                            TrimMediaActivity.this.The();
                            return;
                        }

                        String var3 = TrimMediaActivity.this.getString(string.export_failed);
                        returnn.This(TrimMediaActivity.this, (String) null, var3, 0);
                        com.rd.veuisdk.utils.thisss.thing(var3 + ",result:" + var1);
                    } else if (null != TrimMediaActivity.this.x) {
                        TrimMediaActivity.this.x.dismiss();
                        TrimMediaActivity.this.x = null;
                    }
                }

                if (this.thing != null) {
                    this.thing.dismiss();
                    this.thing = null;
                }

            }
        };
        TrimMediaActivity.this.J = new doo() {
            public void This(long var1, long var3) {
                TrimMediaActivity.this.This(var1, var3);
            }

            public void thing(long var1, long var3) {
                if (null != TrimMediaActivity.this.method) {
                    if (null != TrimMediaActivity.this.in) {
                        TrimMediaActivity.this.V.setText(TrimMediaActivity.this.This((int) var1));
                        TrimMediaActivity.this.i.setText(TrimMediaActivity.this.This((int) var3));
                        if (var3 - var1 <= 1000L) {
                            TrimMediaActivity.this.Tempest.setText(TrimMediaActivity.this.This(1000));
                        } else {
                            TrimMediaActivity.this.Tempest.setText(TrimMediaActivity.this.This((int) (var3 - var1)));
                        }
                    }

                    TrimMediaActivity.this.This(var1);
                }

            }

            public void This(long var1) {
                TrimMediaActivity.this.This(var1);
            }

            public void This(int var1) {
                TrimMediaActivity.this.mine();
                TrimMediaActivity.this.This((long) var1);
            }
        };
        TrimMediaActivity.this.K = new com.rd.veuisdk.ui.extrangseekbar.RangSeekBarBase.doo() {
            private int thing;

            public void This(long var1, long var3, long var5) {
                switch (this.thing) {
                    case 1:
                        TrimMediaActivity.this.This(var1);
                        TrimMediaActivity.this.This(TrimMediaActivity.this.l.This(), TrimMediaActivity.this.l.thing());
                        break;
                    case 2:
                        TrimMediaActivity.this.L = true;
                        TrimMediaActivity.this.This(var3);
                        TrimMediaActivity.this.This(TrimMediaActivity.this.l.This(), TrimMediaActivity.this.l.thing());
                        break;
                    case 3:
                        TrimMediaActivity.this.L = false;
                        TrimMediaActivity.this.This(var5);
                }

                this.thing = 0;
            }

            public void This(long var1) {
                switch (this.thing) {
                    case 1:
                    case 2:
                        TrimMediaActivity.this.This((long) ((int) var1));
                        if (null != TrimMediaActivity.this.method && null != TrimMediaActivity.this.in) {
                            TrimMediaActivity.this.V.setText(TrimMediaActivity.this.This((int) TrimMediaActivity.this.l.This()));
                            TrimMediaActivity.this.i.setText(TrimMediaActivity.this.This((int) TrimMediaActivity.this.l.thing()));
                            if (TrimMediaActivity.this.l.thing() - TrimMediaActivity.this.l.This() <= 1000L) {
                                TrimMediaActivity.this.Tempest.setText(TrimMediaActivity.this.This(1000));
                            } else {
                                TrimMediaActivity.this.Tempest.setText(TrimMediaActivity.this.This((int) (TrimMediaActivity.this.l.thing() - TrimMediaActivity.this.l.This())));
                            }
                        }
                        break;
                    case 3:
                        TrimMediaActivity.this.This((long) ((int) var1));
                }

            }

            public boolean This(int var1) {
                this.thing = var1;
                if (this.thing != 0) {
                    if (TrimMediaActivity.this.madness.isPlaying()) {
                        TrimMediaActivity.this.mine();
                        return this.thing != 3;
                    } else {
                        return true;
                    }
                } else {
                    return false;
                }
            }
        };
        TrimMediaActivity.this.M = new iff() {
            boolean This = false;

            public void This() {
                this.This = TrimMediaActivity.this.madness.isPlaying();
                if (this.This) {
                    TrimMediaActivity.this.mine();
                }

            }

            public void This(int var1) {
                int var10000 = TrimMediaActivity.this.l.darkness;
                TrimMediaActivity.this.l.getClass();
                if (var10000 == 0) {
                    TrimMediaActivity.this.L = false;
                    int var2 = switchh.This(TrimMediaActivity.this.in.This);
                    if (var1 < var2) {
                        var1 = var2;
                    }

                    int var3 = switchh.This(TrimMediaActivity.this.in.thing);
                    if (var1 > var3) {
                        var1 = var3;
                    }

                    TrimMediaActivity.this.madness.seekTo(switchh.This(var1));
                    if (null != TrimMediaActivity.this.method && TrimMediaActivity.this.method.getMediaType() == MediaType.MEDIA_VIDEO_TYPE && null != TrimMediaActivity.this.in) {
                        TrimMediaActivity.this.l.darkness((long) var1);
                    }
                }

            }

            @SuppressLint("WrongConstant")
            public void thing() {
                TrimMediaActivity.this.call.setVisibility(4);
                TrimMediaActivity.this.any = true;
                TrimMediaActivity.this.t.thing(true);
                int var10000 = TrimMediaActivity.this.l.darkness;
                TrimMediaActivity.this.l.getClass();
                if (var10000 != 1) {
                    var10000 = TrimMediaActivity.this.l.darkness;
                    TrimMediaActivity.this.l.getClass();
                    if (var10000 != 2) {
                        return;
                    }
                }

                var10000 = TrimMediaActivity.this.l.darkness;
                TrimMediaActivity.this.l.getClass();
                if (var10000 == 2) {
                    TrimMediaActivity.this.L = true;
                }

                if (null != TrimMediaActivity.this.method && null != TrimMediaActivity.this.in) {
                    TrimMediaActivity.this.in.This = switchh.This(TrimMediaActivity.this.l.This());
                    TrimMediaActivity.this.in.thing = switchh.This(TrimMediaActivity.this.l.thing());
                    float var1 = TrimMediaActivity.this.in.thing * TrimMediaActivity.this.method.getSpeed();
                    TrimMediaActivity.this.in.darkness = var1;
                    TrimMediaActivity.this.in.of = TrimMediaActivity.this.in.This * TrimMediaActivity.this.method.getSpeed();
                    float var2 = TrimMediaActivity.this.in.of + TrimMediaActivity.this.in.I;
                    float var3 = TrimMediaActivity.this.in.darkness + TrimMediaActivity.this.in.I;
                    TrimMediaActivity.this.V.setText(TrimMediaActivity.this.This((int) TrimMediaActivity.this.l.This()));
                    TrimMediaActivity.this.i.setText(TrimMediaActivity.this.This((int) TrimMediaActivity.this.l.thing()));
                    if (TrimMediaActivity.this.in.thing - TrimMediaActivity.this.in.This <= 1.0F) {
                        TrimMediaActivity.this.Tempest.setText(TrimMediaActivity.this.This(1000));
                    } else {
                        TrimMediaActivity.this.Tempest.setText(TrimMediaActivity.this.This(switchh.This(TrimMediaActivity.this.in.thing - TrimMediaActivity.this.in.This)));
                    }
                }

            }

            public void of() {
                TrimMediaActivity.this.darkness();
            }

            @SuppressLint("WrongConstant")
            public void thing(int var1) {
                int var2 = var1;
                int var10000 = TrimMediaActivity.this.l.darkness;
                TrimMediaActivity.this.l.getClass();
                int var3;
                String var4;
                float var5;
                if (var10000 == 1) {
                    if (TrimMediaActivity.this.any) {
                        TrimMediaActivity.this.any = false;
                        TrimMediaActivity.this.t.thing(false);
                        TrimMediaActivity.this.other = (int) TrimMediaActivity.this.l.This();
                    }

                    TrimMediaActivity.this.call.setVisibility(0);
                    TrimMediaActivity.this.By.setText(TrimMediaActivity.this.This(TrimMediaActivity.this.other));
                    var3 = switchh.This(TrimMediaActivity.this.in.This) + var1;
                    if (var3 < 0) {
                        var3 = 0;
                        var2 = 0 - switchh.This(TrimMediaActivity.this.in.This);
                    }

                    if ((long) var3 > TrimMediaActivity.this.l.thing() - 1000L) {
                        var3 = (int) (TrimMediaActivity.this.l.thing() - 1000L);
                        var2 = (int) (TrimMediaActivity.this.l.thing() - 1000L) - switchh.This(TrimMediaActivity.this.in.This);
                    }

                    if ((float) switchh.This(TrimMediaActivity.this.in.acknowledge - TrimMediaActivity.this.in.I) / TrimMediaActivity.this.method.getSpeed() <= 1000.0F) {
                        var2 = 0;
                    }

                    var4 = charr.thing((long) (var3 - switchh.This(TrimMediaActivity.this.in.This)));
                    if (var2 < 0) {
                        var4 = "-" + var4;
                    } else {
                        var4 = "+" + var4;
                    }

                    TrimMediaActivity.this.rose.setText(var4);
                    var5 = switchh.This(var3);
                    TrimMediaActivity.this.l.thing((long) var3);
                    TrimMediaActivity.this.madness.seekTo(var5);
                    TrimMediaActivity.this.t.thing(var3);
                    if (null != TrimMediaActivity.this.in) {
                        TrimMediaActivity.this.V.setText(TrimMediaActivity.this.This((int) TrimMediaActivity.this.l.This()));
                        TrimMediaActivity.this.i.setText(TrimMediaActivity.this.This((int) TrimMediaActivity.this.l.thing()));
                        if (TrimMediaActivity.this.l.thing() - TrimMediaActivity.this.l.This() <= 1000L) {
                            TrimMediaActivity.this.Tempest.setText(TrimMediaActivity.this.This(1000));
                        } else {
                            TrimMediaActivity.this.Tempest.setText(TrimMediaActivity.this.This((int) (TrimMediaActivity.this.l.thing() - TrimMediaActivity.this.l.This())));
                        }
                    }
                } else {
                    var10000 = TrimMediaActivity.this.l.darkness;
                    TrimMediaActivity.this.l.getClass();
                    if (var10000 == 2) {
                        TrimMediaActivity.this.call.setVisibility(0);
                        if (TrimMediaActivity.this.any) {
                            TrimMediaActivity.this.any = false;
                            TrimMediaActivity.this.t.thing(false);
                            TrimMediaActivity.this.other = (int) TrimMediaActivity.this.l.thing();
                        }

                        TrimMediaActivity.this.call.setVisibility(0);
                        TrimMediaActivity.this.By.setText(TrimMediaActivity.this.This(TrimMediaActivity.this.other));
                        var3 = switchh.This(TrimMediaActivity.this.in.thing) + var1;
                        if ((float) var3 > (float) switchh.This(TrimMediaActivity.this.in.acknowledge - TrimMediaActivity.this.in.I) / TrimMediaActivity.this.method.getSpeed()) {
                            var3 = switchh.This((TrimMediaActivity.this.in.acknowledge - TrimMediaActivity.this.in.I) / TrimMediaActivity.this.method.getSpeed());
                            var2 = var3 - switchh.This(TrimMediaActivity.this.in.thing);
                        }

                        if ((long) var3 < TrimMediaActivity.this.l.This() + 1000L) {
                            var3 = (int) (TrimMediaActivity.this.l.This() + 1000L);
                            var2 = (int) (TrimMediaActivity.this.l.This() + 1000L) - switchh.This(TrimMediaActivity.this.in.thing);
                        }

                        if ((float) switchh.This(TrimMediaActivity.this.in.acknowledge - TrimMediaActivity.this.in.I) / TrimMediaActivity.this.method.getSpeed() <= 1000.0F) {
                            var2 = 0;
                        }

                        var4 = charr.thing((long) var2);
                        if (var2 < 0) {
                            var4 = "-" + var4;
                        } else {
                            var4 = "+" + var4;
                        }

                        TrimMediaActivity.this.rose.setText(var4);
                        var5 = switchh.This(var3);
                        TrimMediaActivity.this.l.of((long) var3);
                        TrimMediaActivity.this.madness.seekTo(var5);
                        TrimMediaActivity.this.t.thing(var3);
                        if (null != TrimMediaActivity.this.in) {
                            TrimMediaActivity.this.V.setText(TrimMediaActivity.this.This((int) TrimMediaActivity.this.l.This()));
                            TrimMediaActivity.this.i.setText(TrimMediaActivity.this.This((int) TrimMediaActivity.this.l.thing()));
                            if (TrimMediaActivity.this.l.thing() - TrimMediaActivity.this.l.This() <= 1000L) {
                                TrimMediaActivity.this.Tempest.setText(TrimMediaActivity.this.This(1000));
                            } else {
                                TrimMediaActivity.this.Tempest.setText(TrimMediaActivity.this.This((int) (TrimMediaActivity.this.l.thing() - TrimMediaActivity.this.l.This())));
                            }
                        }
                    }
                }

            }
        };
        TrimMediaActivity.this.N = false;
        TrimMediaActivity.this.O = new BroadcastReceiver() {
            public void onReceive(Context var1, Intent var2) {
                String var3 = var2.getAction();
                if (TextUtils.equals(var3, "trim_return")) {
                    int var4 = var2.getIntExtra("trim_return_type", -1);
                    TrimMediaActivity.this.N = true;
                    if (var4 == 0) {
                        TrimMediaActivity.this.From();
                        TrimMediaActivity.this.The();
                    } else if (var4 == 1 && TrimMediaActivity.this.in != null) {
                        SdkEntryHandler.This().This(TrimMediaActivity.this, (float) switchh.This(TrimMediaActivity.this.in.This), (float) switchh.This(TrimMediaActivity.this.in.thing));
                        Intent var5 = new Intent();
                        var5.putExtra("trim_start_time", TrimMediaActivity.this.in.This);
                        var5.putExtra("trim_end_time", TrimMediaActivity.this.in.thing);
                        var5.putExtra("trim_media_path", TrimMediaActivity.this.method.getMediaPath());
                        if (TrimMediaActivity.this.would) {
                            int var6 = (int) ((float) TrimMediaActivity.this.method.getWidth() * ((float) TrimMediaActivity.this.thing.getScrollX() / (float) TrimMediaActivity.this.The.getWidth()));
                            int var7 = (int) ((float) TrimMediaActivity.this.method.getWidth() * ((float) TrimMediaActivity.this.thing.getScrollX() + (float) TrimMediaActivity.this.smell) / (float) TrimMediaActivity.this.The.getWidth());
                            int var8 = (int) ((float) TrimMediaActivity.this.method.getHeight() * ((float) TrimMediaActivity.this.This.getScrollY() / (float) TrimMediaActivity.this.The.getHeight()));
                            int var9 = (int) ((float) TrimMediaActivity.this.method.getHeight() * ((float) TrimMediaActivity.this.This.getScrollY() + (float) TrimMediaActivity.this.smell) / (float) TrimMediaActivity.this.The.getHeight());
                            Rect var10 = new Rect(var6, var8, var7, var9);
                            var5.putExtra("trim_crop_rect", var10);
                        }

                        TrimMediaActivity.this.setResult(-1, var5);
                        TrimMediaActivity.this.finish();
                    }
                }

            }
        };
        TrimMediaActivity.this.P = CoreUtils.hasJELLY_BEAN_MR2();
    }

    static void This(Context var0, Scene var1, boolean var2, float var3, float var4, int var5) {
        Intent var6 = new Intent(var0, TrimMediaActivity.class);
        var6.putExtra("intent_extra_scene", var1);
        var6.putExtra("intercept_from_edit", var2);
        var6.putExtra("crop_aspectratio", var4);
        var6.putExtra("param_from_ae", true);
        var6.putExtra("param_singlefixtrim_duration", var3);
        ((Activity) var0).startActivityForResult(var6, var5);
    }

    static void This(Context var0, MediaObject var1, int var2) {
        Intent var3 = new Intent(var0, TrimMediaActivity.class);
        Scene var4 = VirtualVideo.createScene();
        var4.addMedia(var1);
        var3.putExtra("intent_extra_scene", var4);
        var3.putExtra("intercept_from_edit", true);
        var3.putExtra("param_from_ae", false);
        var3.putExtra("param_rotate", true);
        ((Activity) var0).startActivityForResult(var3, var2);
    }

    protected void onCreate(Bundle var1) {
        Intent var2 = TrimMediaActivity.this.getIntent();
        TrimMediaActivity.this.g = var2.getBooleanExtra("param_from_ae", false);
        TrimMediaActivity.this.h = var2.getBooleanExtra("param_rotate", false);
        if (TrimMediaActivity.this.g) {
            of = true;
            TrimMediaActivity.this.c = true;
            TrimMediaActivity.this.d = false;
        } else {
            of = var2.getBooleanExtra("intercept_from_edit", false);
            TrimMediaActivity.this.c = var2.getBooleanExtra("result_data", false);
            TrimMediaActivity.this.d = var2.getBooleanExtra("only_line_trim", true);
        }

        TrimMediaActivity.this.f = var2.getFloatExtra("crop_aspectratio", 1.0F);
        super.onCreate(var1);
        TrimMediaActivity.this.mStrActivityPageName = TrimMediaActivity.this.getString(R.string.preview_trim);
        TrimMediaActivity.this.setContentView(R.layout.activity_trim_meida);
        TrimMediaActivity.this.Juliet = SdkEntry.getSdkService().acknowledge();
        TrimMediaActivity.this.smell =TrimMediaActivity.this.getWindowManager().getDefaultDisplay().getWidth();
        TrimMediaActivity.this.Romeo = TrimMediaActivity.this.Juliet.enable1x1;
        TrimMediaActivity.this.and = TrimMediaActivity.this.Juliet.trimReturnMode;
        TrimMediaActivity.this.which = TrimMediaActivity.this.Juliet.trimDuration1;
        TrimMediaActivity.this.we = TrimMediaActivity.this.Juliet.trimDuration2;
        if (TrimMediaActivity.this.g) {
            TrimMediaActivity.this.That = var2.getFloatExtra("param_singlefixtrim_duration", 1.0F);
        } else {
            TrimMediaActivity.this.That = (float) TrimMediaActivity.this.Juliet.trimSingleFixDuration;
            TrimMediaActivity.this.b = TrimMediaActivity.this.Juliet.trimType;
        }

        TrimMediaActivity.this.acknowledge = TrimMediaActivity.this.which * 1000;
        TrimMediaActivity.this.I = TrimMediaActivity.this.we * 1000;
        TrimMediaActivity.this.mine = (int) (TrimMediaActivity.this.That * 1000.0F);
        TrimMediaActivity.this.is = (Scene) var2.getParcelableExtra("intent_extra_scene");
        if (of) {
            TrimMediaActivity.this.Romeo = false;
            TrimMediaActivity.this.b = 0;
        }

        TrimMediaActivity.this.registerReceiver(TrimMediaActivity.this.O, new IntentFilter("trim_return"));
        if (TrimMediaActivity.this.is == null) {
            Log.w("TrimMediaActivity", "Trim media object not exists!");
            TrimMediaActivity.this.finish();
        } else {
            TrimMediaActivity.this.method = (MediaObject) TrimMediaActivity.this.is.getAllMedia().get(0);
            TrimMediaActivity.this.k = new ArrayList();
            if (null != TrimMediaActivity.this.method.getEffectInfos()) {
                TrimMediaActivity.this.k.addAll(TrimMediaActivity.this.method.getEffectInfos());
            }

            TrimMediaActivity.this.method.setEffectInfos((ArrayList) null);
            TrimMediaActivity.this.in = (VideoOb) TrimMediaActivity.this.method.getTag();
            TrimMediaActivity.this.as = (float) TrimMediaActivity.this.method.getWidth() / (float) TrimMediaActivity.this.method.getHeight();
            if ((double) TrimMediaActivity.this.as >= 1.0D) {
                TrimMediaActivity.this.sweet = true;
            } else {
                TrimMediaActivity.this.sweet = false;
            }

            if (TrimMediaActivity.this.g) {
                TrimMediaActivity.this.b = 1;
                TrimMediaActivity.this.c = true;
            } else if (TrimMediaActivity.this.c) {
                TrimMediaActivity.this.sweet = true;
            }

            TrimMediaActivity.this.of();
            TrimMediaActivity.this.This();
        }
    }

    private void This() {
        Intent var1 = TrimMediaActivity.this.getIntent();
        TrimMediaActivity.this.z = var1.getBooleanExtra("thisisfirst", true);
        if (TrimMediaActivity.this.in == null) {
            TrimMediaActivity.this.in = new VideoOb(TrimMediaActivity.this.method.getTrimStart(), TrimMediaActivity.this.method.getTrimEnd(), TrimMediaActivity.this.method.getTrimStart(), TrimMediaActivity.this.method.getTrimEnd(), TrimMediaActivity.this.method.getTrimStart(), TrimMediaActivity.this.method.getTrimEnd(), 0, (ExtPicInfo) null, 0);
        }

        TrimMediaActivity.this.method.setTimeRange(TrimMediaActivity.this.in.I, TrimMediaActivity.this.in.acknowledge);
        TrimMediaActivity.this.n = new VirtualVideo();
        TrimMediaActivity.this.thing();
    }

    private void thing() {
        TrimMediaActivity.this.madness.reset();
        TrimMediaActivity.this.n.reset();
        Scene var1 = VirtualVideo.createScene();
        MediaObject var2 = TrimMediaActivity.this.method.clone();
        var1.addMedia(var2);
        TrimMediaActivity.this.n.addScene(var1);

        try {
            TrimMediaActivity.this.n.build(TrimMediaActivity.this.madness);
        } catch (InvalidStateException var4) {
            var4.printStackTrace();
        }

    }

    @SuppressLint("WrongConstant")
    private void of() {
        TrimMediaActivity.this.m = TrimMediaActivity.this.findViewById(id.btnRotate);
        if (TrimMediaActivity.this.h) {
            TrimMediaActivity.this.m.setVisibility(0);
            TrimMediaActivity.this.m.setOnClickListener(new OnClickListener() {
                public void onClick(View var1) {
                    if (TrimMediaActivity.this.madness.isPlaying()) {
                        TrimMediaActivity.this.madness.pause();
                    }

                    TrimMediaActivity.this.j = TrimMediaActivity.this.j + 90;
                    returnn.This(TrimMediaActivity.this, string.isloading);
                    TrimMediaActivity.this.thing();
                }
            });
        }

        TrimMediaActivity.this.ii = TrimMediaActivity.this.Juliet.savePath;
        String var1 = TrimMediaActivity.this.Juliet.title;
        int var2 = TrimMediaActivity.this.Juliet.titleBarColor;
        String var3 = TrimMediaActivity.this.Juliet.buttonCancelText;
        String var4 = TrimMediaActivity.this.Juliet.buttonConfirmText;
        int var5 = TrimMediaActivity.this.Juliet.buttonColor;
        TrimMediaActivity.this.This = (ScrollView) TrimMediaActivity.this.findViewById(id.svPlayer);
        TrimMediaActivity.this.thing = (HorizontalScrollViewEx) TrimMediaActivity.this.findViewById(id.hsvPlayer);
        TrimMediaActivity.this.call = (RelativeLayout) TrimMediaActivity.this.findViewById(id.rlAddTime);
        TrimMediaActivity.this.rose = (TextView) TrimMediaActivity.this.findViewById(id.tvAddTime);
        TrimMediaActivity.this.By = (TextView) TrimMediaActivity.this.findViewById(id.tvOldTime);
        if (TrimMediaActivity.this.sweet) {
            TrimMediaActivity.this.This.setVisibility(8);
            TrimMediaActivity.this.thing.setVisibility(0);
            TrimMediaActivity.this.t = (ProgressView) TrimMediaActivity.this.findViewById(id.progressViewHori);
            TrimMediaActivity.this.The = (PreviewFrameLayout_1) TrimMediaActivity.this.findViewById(id.rlPreviewHori);
            TrimMediaActivity.this.E = (PreviewFrameLayout_1) TrimMediaActivity.this.findViewById(id.rlPreview_playerHori);
            TrimMediaActivity.this.madness = (VirtualVideoView) TrimMediaActivity.this.findViewById(id.epvPreviewHori);
            TrimMediaActivity.this.e = (CropView) TrimMediaActivity.this.findViewById(id.cvVideoCropHori);
        } else {
            TrimMediaActivity.this.This.setVisibility(0);
            TrimMediaActivity.this.thing.setVisibility(8);
            TrimMediaActivity.this.The = (PreviewFrameLayout_1) TrimMediaActivity.this.findViewById(id.rlPreview);
            TrimMediaActivity.this.E = (PreviewFrameLayout_1) TrimMediaActivity.this.findViewById(id.rlPreview_player);
            TrimMediaActivity.this.madness = (VirtualVideoView) TrimMediaActivity.this.findViewById(id.epvPreview);
            TrimMediaActivity.this.e = (CropView) TrimMediaActivity.this.findViewById(id.cvVideoCrop);
            TrimMediaActivity.this.t = (ProgressView) TrimMediaActivity.this.findViewById(id.progressView);
        }

        if (TrimMediaActivity.this.c) {
            if (TrimMediaActivity.this.d) {
                TrimMediaActivity.this.e.setVisibility(8);
            } else {
                TrimMediaActivity.this.e.setVisibility(0);
                TrimMediaActivity.this.e.thing(true);
                TrimMediaActivity.this.e.This(new com.rd.veuisdk.crop.CropView.doo() {
                    public void This() {
                    }

                    public void thing() {
                    }
                });
            }
        } else {
            TrimMediaActivity.this.e.setVisibility(8);
        }

        TrimMediaActivity.this.thing.This(false);
//        TrimMediaActivity.this.Though = (RelativeLayout)TrimMediaActivity.this.findViewById(id.rlTitleBar);
        if (TrimMediaActivity.this.g) {
            TrimMediaActivity.this.The.setAspectRatio(0.0D);
            TrimMediaActivity.this.E.setAspectRatio((double) TrimMediaActivity.this.as);
            TrimMediaActivity.this.madness.setAspectRatioFitMode(AspectRatioFitMode.KEEP_ASPECTRATIO);
        } else {
            android.widget.LinearLayout.LayoutParams var6 = new android.widget.LinearLayout.LayoutParams(TrimMediaActivity.this.smell, LayoutParams.MATCH_PARENT);
            TrimMediaActivity.this.The.setLayoutParams(var6);
            TrimMediaActivity.this.The.setAspectRatio(0.0D);
        }


        if (var2 != 0) {
//            TrimMediaActivity.this.Though.setBackgroundColor(var2);
        }

        if (var5 != 0) {
            TrimMediaActivity.this.findViewById(id.public_menu_sure).setBackgroundColor(var5);
            TrimMediaActivity.this.findViewById(id.public_menu_cancel).setBackgroundColor(var5);
        }

        androidx.constraintlayout.widget.ConstraintLayout var7;
        if (var4 != null) {
            var7 = (androidx.constraintlayout.widget.ConstraintLayout) TrimMediaActivity.this.findViewById(id.ebtnSure);
//            var7.setText(var4);
//            var7.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }

        if (var3 != null) {
            var7 = (androidx.constraintlayout.widget.ConstraintLayout) TrimMediaActivity.this.findViewById(id.ebtnCancel);
//            var7.setText(var3);
//            var7.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }

        TrimMediaActivity.this.word = (CheckBox) TrimMediaActivity.this.findViewById(id.cbTrim1x1);
        TrimMediaActivity.this.word.setOnCheckedChangeListener(TrimMediaActivity.this.q);
        if (TrimMediaActivity.this.c) {
            TrimMediaActivity.this.word.setVisibility(4);
            TrimMediaActivity.this.t.setVisibility(8);
        } else {
            TrimMediaActivity.this.t.This(true);
            TrimMediaActivity.this.t.This(TrimMediaActivity.this.M);
            if (TrimMediaActivity.this.Romeo) {
                TrimMediaActivity.this.word.setVisibility(0);
            } else {
                TrimMediaActivity.this.word.setVisibility(4);
            }
        }

        TrimMediaActivity.this.What = (RadioGroup) TrimMediaActivity.this.findViewById(id.trim_menu_group);
        TrimMediaActivity.this.s = (TextView) TrimMediaActivity.this.findViewById(id.tv_single_fixed_time);
        TrimMediaActivity.this.a = (RadioButton) TrimMediaActivity.this.findViewById(id.trim_shot);
        TrimMediaActivity.this.name = (RadioButton) TrimMediaActivity.this.findViewById(id.trim_long);
        if (TrimMediaActivity.this.b == 1) {
            TrimMediaActivity.this.What.setVisibility(4);
            TrimMediaActivity.this.s.setVisibility(0);
            TrimMediaActivity.this.s.setText(TrimMediaActivity.this.getString(string.duration_fix_format_f, new Object[]{TrimMediaActivity.this.That}));
        } else if (TrimMediaActivity.this.b == 2) {
            TrimMediaActivity.this.What.setVisibility(0);
            TrimMediaActivity.this.s.setVisibility(4);
        }

        TrimMediaActivity.this.a.setText(TrimMediaActivity.this.getString(string.duration_fix_format_int, new Object[]{TrimMediaActivity.this.which}));
        TrimMediaActivity.this.name.setText(TrimMediaActivity.this.getString(string.duration_fix_format_int, new Object[]{TrimMediaActivity.this.we}));
        TrimMediaActivity.this.What.setVisibility(4);
        TrimMediaActivity.this.Hamlet = (VideoThumbNailAlterView) TrimMediaActivity.this.findViewById(id.split_videoview);
        TrimMediaActivity.this.l = (ExtRangeSeekbarPlus) TrimMediaActivity.this.findViewById(id.m_extRangeSeekBar);
        TrimMediaActivity.this.l.setHorizontalFadingEdgeEnabled(false);
        if (TrimMediaActivity.this.b == 0) {
            TrimMediaActivity.this.l.This(true);
            TrimMediaActivity.this.l.This(TrimMediaActivity.this.K);
        } else {
            TrimMediaActivity.this.l.This(false);
            TrimMediaActivity.this.l.This(TrimMediaActivity.this.J);
            TrimMediaActivity.this.What.setOnCheckedChangeListener(TrimMediaActivity.this.u);
        }

        TrimMediaActivity.this.E.setOnClickListener(TrimMediaActivity.this.r);
        TrimMediaActivity.this.thiss = (ImageView) TrimMediaActivity.this.findViewById(id.ivPlayerState);
        TrimMediaActivity.this.thiss.setOnClickListener(TrimMediaActivity.this.r);
        TrimMediaActivity.this.V = (TextView) TrimMediaActivity.this.findViewById(id.tvInterceptFrontTime);
        TrimMediaActivity.this.i = (TextView) TrimMediaActivity.this.findViewById(id.tvInterceptBehindTime);
        TrimMediaActivity.this.Tempest = (TextView) TrimMediaActivity.this.findViewById(id.tvRemainDuration);
        TrimMediaActivity.this.madness.setOnPlaybackListener(TrimMediaActivity.this.C);
        TrimMediaActivity.this.madness.setOnInfoListener(TrimMediaActivity.this.A);
    }

    @SuppressLint("WrongConstant")
    private void darkness() {
//        TrimMediaActivity.this.Though.bringToFront();
        TrimMediaActivity.this.thiss.bringToFront();
        if (TrimMediaActivity.this.madness.isPlaying()) {
            TrimMediaActivity.this.mine();
            TrimMediaActivity.this.o.postDelayed(TrimMediaActivity.this.p, 5000L);
//            TrimMediaActivity.this.Though.setVisibility(0);
        } else {
            if (TrimMediaActivity.this.L) {
                TrimMediaActivity.this.madness.seekTo(TrimMediaActivity.this.in.This);
                TrimMediaActivity.this.L = false;
            }

            TrimMediaActivity.this.acknowledge();
            TrimMediaActivity.this.o.removeCallbacks(TrimMediaActivity.this.p);
//            TrimMediaActivity.this.Though.setVisibility(4);
        }

    }

    private void I() {
        long var1 = TrimMediaActivity.this.l.This();
        long var3 = TrimMediaActivity.this.l.thing();
        TrimMediaActivity.this.J.This(var1, var3);
    }

    private void This(long var1) {
        int var3 = (int) var1;
        if (var3 < 500 || Math.abs(TrimMediaActivity.this.D - (long) var3) > 150L) {
            TrimMediaActivity.this.madness.seekTo(switchh.This(var3));
            TrimMediaActivity.this.t.thing(var3);
            TrimMediaActivity.this.D = (long) var3;
        }

    }

    private String This(int var1) {
        var1 = Math.max(0, var1);
        return charr.This((long) var1, true, true);
    }

    protected void This(int var1, int var2) {
        TrimMediaActivity.this.E.setAspectRatio((double) ((float) var1 / ((float) var2 + 0.0F)));
    }

    public void onBackPressed() {
        TrimMediaActivity.this.finish();
    }

    public void clickView(View var1) {
        super.clickView(var1);
        int var2 = var1.getId();
        if (var2 != id.public_menu_sure && var2 != id.ebtnSure) {
            if (var2 == id.public_menu_cancel || var2 == id.ebtnCancel) {
                TrimMediaActivity.this.setResult(0);
                TrimMediaActivity.this.onBackPressed();
            }
        } else {
            Intent var3;
            if (of) {
                var3 = new Intent();
                TrimMediaActivity.this.method.setTimeRange(TrimMediaActivity.this.in.I + TrimMediaActivity.this.in.of, TrimMediaActivity.this.in.I + TrimMediaActivity.this.in.darkness);
                elsee.This(TrimMediaActivity.this.method, TrimMediaActivity.this.k);
                if (TrimMediaActivity.this.g) {
                    TrimMediaActivity.this.method.setClipRectF(new RectF(TrimMediaActivity.this.e.This()));
                }

                Scene var4 = new Scene();
                var4.addMedia(TrimMediaActivity.this.method);
                var3.putExtra("intent_extra_scene", var4);
                var3.putExtra("thisisfirst", false);
                TrimMediaActivity.this.setResult(-1, var3);
                TrimMediaActivity.this.onBackPressed();
            } else if (TrimMediaActivity.this.and == 2) {
                SdkEntryHandler.This().This(TrimMediaActivity.this, 5);
            } else if (TrimMediaActivity.this.and == 0) {
                TrimMediaActivity.this.From();
                TrimMediaActivity.this.The();
            } else if (TrimMediaActivity.this.in != null) {
                var3 = new Intent();
                float var11 = TrimMediaActivity.this.in.This;
                float var5 = TrimMediaActivity.this.in.thing;
                var3.putExtra("trim_start_time", var11);
                var3.putExtra("trim_end_time", var5);
                var3.putExtra("trim_media_path", TrimMediaActivity.this.method.getMediaPath());
                if (TrimMediaActivity.this.would) {
                    int var6 = (int) ((float) TrimMediaActivity.this.method.getWidth() * ((float) TrimMediaActivity.this.thing.getScrollX() / (float) TrimMediaActivity.this.The.getWidth()));
                    int var7 = (int) ((float) TrimMediaActivity.this.method.getWidth() * ((float) TrimMediaActivity.this.thing.getScrollX() + (float) TrimMediaActivity.this.smell) / (float) TrimMediaActivity.this.The.getWidth());
                    int var8 = (int) ((float) TrimMediaActivity.this.method.getHeight() * ((float) TrimMediaActivity.this.This.getScrollY() / (float) TrimMediaActivity.this.The.getHeight()));
                    int var9 = (int) ((float) TrimMediaActivity.this.method.getHeight() * ((float) TrimMediaActivity.this.This.getScrollY() + (float) TrimMediaActivity.this.smell) / (float) TrimMediaActivity.this.The.getHeight());
                    Rect var10 = new Rect(var6, var8, var7, var9);
                    var3.putExtra("trim_crop_rect", var10);
                }

                TrimMediaActivity.this.setResult(-1, var3);
                SdkEntryHandler.This().This(TrimMediaActivity.this, var11, var5);
                TrimMediaActivity.this.finish();
            }
        }

    }

    protected void onPause() {
        super.onPause();
        if (null != TrimMediaActivity.this.madness) {
            TrimMediaActivity.this.mine();
        }

    }

    protected void onDestroy() {
        if (null != TrimMediaActivity.this.madness) {
            TrimMediaActivity.this.madness.cleanUp();
            TrimMediaActivity.this.madness = null;
        }

        TrimMediaActivity.this.unregisterReceiver(TrimMediaActivity.this.O);
        super.onDestroy();
    }

    protected void onResume() {
        super.onResume();
        if (!TrimMediaActivity.this.II && !TrimMediaActivity.this.N) {
            TrimMediaActivity.this.acknowledge();
        }

        TrimMediaActivity.this.N = false;
    }

    private void acknowledge() {
        TrimMediaActivity.this.madness.start();
        TrimMediaActivity.this.thiss.setImageResource(drawable.btn_pause);
        throwss.This(TrimMediaActivity.this, TrimMediaActivity.this.thiss);
    }

    @SuppressLint("WrongConstant")
    private void mine() {
        if (TrimMediaActivity.this.madness.isPlaying()) {
            TrimMediaActivity.this.madness.pause();
        }

        TrimMediaActivity.this.thiss.setImageResource(drawable.btn_play);
        TrimMediaActivity.this.thiss.setVisibility(0);
    }

    @SuppressLint("WrongConstant")
    private void From() {
        TrimMediaActivity.this.madness.stop();
        TrimMediaActivity.this.thiss.setImageResource(drawable.btn_play);
        TrimMediaActivity.this.thiss.setVisibility(0);
    }

    private void This(long var1, long var3) {
        if (null != TrimMediaActivity.this.method && null != TrimMediaActivity.this.in) {
            int var5 = (int) (var3 - var1);
            if (var5 <= 1000 && switchh.This(TrimMediaActivity.this.in.acknowledge - TrimMediaActivity.this.in.I) >= 1000) {
                var1 = var3 - 1000L;
            }

            TrimMediaActivity.this.in.This = switchh.This(var1);
            TrimMediaActivity.this.in.thing = switchh.This(var3);
            TrimMediaActivity.this.in.of = switchh.This((int) ((float) var1 * TrimMediaActivity.this.method.getSpeed()));
            TrimMediaActivity.this.in.darkness = switchh.This((int) ((float) var3 * TrimMediaActivity.this.method.getSpeed()));
            TrimMediaActivity.this.V.setText(TrimMediaActivity.this.This(switchh.This(TrimMediaActivity.this.in.This)));
            TrimMediaActivity.this.i.setText(TrimMediaActivity.this.This(switchh.This(TrimMediaActivity.this.in.thing)));
            TrimMediaActivity.this.l.This(TrimMediaActivity.this.l.This(), TrimMediaActivity.this.l.thing());
            TrimMediaActivity.this.Tempest.setText(TrimMediaActivity.this.This(Math.max(1000, var5)));
        }

    }

    private void The() {
        VideoConfig var1 = new VideoConfig();
        if (TrimMediaActivity.this.c) {
            if (!TrimMediaActivity.this.d) {
                RectF var2 = TrimMediaActivity.this.e.This();
                TrimMediaActivity.this.method.setClipRectF(new RectF(var2.left, var2.top, var2.right, var2.bottom));
                TrimMediaActivity.this.method.setShowRectF((RectF) null);
            }
        } else {
            float var8 = 1.0F;
            if (TrimMediaActivity.this.would) {
                int var3 = (int) ((float) TrimMediaActivity.this.method.getWidth() * ((float) TrimMediaActivity.this.thing.getScrollX() / (float) TrimMediaActivity.this.The.getWidth()));
                int var4 = (int) ((float) TrimMediaActivity.this.method.getWidth() * ((float) TrimMediaActivity.this.thing.getScrollX() + (float) TrimMediaActivity.this.smell) / (float) TrimMediaActivity.this.The.getWidth());
                int var5 = (int) ((float) TrimMediaActivity.this.method.getHeight() * ((float) TrimMediaActivity.this.This.getScrollY() / (float) TrimMediaActivity.this.The.getHeight()));
                int var6 = (int) ((float) TrimMediaActivity.this.method.getHeight() * ((float) TrimMediaActivity.this.This.getScrollY() + (float) TrimMediaActivity.this.smell) / (float) TrimMediaActivity.this.The.getHeight());
                TrimMediaActivity.this.method.setClipRectF(new RectF((float) var3, (float) var5, (float) var4, (float) var6));
                TrimMediaActivity.this.method.setShowRectF((RectF) null);
                RectF var7 = TrimMediaActivity.this.method.getClipRectF();
                var8 = var7.width() / var7.height();
            } else {
                var8 = (float) TrimMediaActivity.this.method.getWidth() / ((float) TrimMediaActivity.this.method.getHeight() + 0.0F);
            }

            var1.setAspectRatio(TrimMediaActivity.this.Juliet.getVideoMaxWH(), var8);
        }

        TrimMediaActivity.this.method.setTimeRange(TrimMediaActivity.this.in.This, TrimMediaActivity.this.in.thing);
        TrimMediaActivity.this.F = new VirtualVideo();
        Scene var10 = VirtualVideo.createScene();
        var10.addMedia(TrimMediaActivity.this.method);
        TrimMediaActivity.this.F.addScene(var10);
        VideoConfig var9 = new VideoConfig();
        if (VirtualVideo.getMediaInfo(TrimMediaActivity.this.method.getMediaPath(), var9, true) > 0.0F) {
            var1.setVideoFrameRate(Math.max(10, Math.min(var9.getVideoFrameRate(), 30)));
            if (var9.getVideoEncodingBitRate() <= 0) {
                var1.setVideoEncodingBitRate(SdkEntry.getSdkService().acknowledge().getVideoBitratebps());
            } else {
                var1.setVideoEncodingBitRate(Math.min(var9.getVideoEncodingBitRate(), SdkEntry.getSdkService().acknowledge().getVideoBitratebps()));
            }
        } else {
            var1.setVideoEncodingBitRate(SdkEntry.getSdkService().acknowledge().getVideoBitratebps());
        }

        TrimMediaActivity.this.G = importt.thing(TrimMediaActivity.this.ii);
        var1.enableHWEncoder(TrimMediaActivity.this.P);
        var1.enableHWDecoder(TrimMediaActivity.this.P);
        TrimMediaActivity.this.F.export(TrimMediaActivity.this, TrimMediaActivity.this.G, var1, TrimMediaActivity.this.H);
    }
}
