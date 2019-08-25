package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.DialogInterface.OnCancelListener;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Bitmap.Config;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Build.VERSION;

import androidx.fragment.app.FragmentTransaction;

import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.view.View.OnClickListener;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.Animation.AnimationListener;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.SeekBar.OnSeekBarChangeListener;

import com.rd.lib.ui.ExtButton;
import com.rd.lib.ui.PreviewFrameLayout;
import com.rd.lib.ui.RotateRelativeLayout;
import com.rd.lib.utils.CoreUtils;
import com.rd.lib.utils.FileUtils;
import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.vecore.Music;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.VirtualVideoView;
import com.rd.vecore.VirtualVideo.OnInfoListener;
import com.rd.vecore.VirtualVideo.Size;
import com.rd.vecore.VirtualVideoView.VideoViewListener;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.exception.InvalidStateException;
import com.rd.vecore.listener.ExportListener;
import com.rd.vecore.models.EffectInfo;
import com.rd.vecore.models.EffectType;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MediaType;
import com.rd.vecore.models.MusicFilterType;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.VisualFilterConfig;
import com.rd.vecore.models.caption.CaptionLiteObject;
import com.rd.vecore.models.caption.CaptionObject;
//import com.rd.vecore.utils.Log;
import com.rd.vecore.utils.MiscUtils;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.ae.model.AETemplateInfo;
import com.rd.veuisdk.fragment.AudioInfo;
import com.rd.veuisdk.fragment.breakk;
import com.rd.veuisdk.fragment.casee;
import com.rd.veuisdk.fragment.catchh;
import com.rd.veuisdk.fragment.charr;
import com.rd.veuisdk.fragment.classs;
import com.rd.veuisdk.fragment.constt;
import com.rd.veuisdk.fragment.doublee;
import com.rd.veuisdk.fragment.forr;
import com.rd.veuisdk.fragment.gotoo;
import com.rd.veuisdk.fragment.iff;
import com.rd.veuisdk.fragment.whilee;
import com.rd.veuisdk.ifff.bytee;
import com.rd.veuisdk.ifff.neww;
import com.rd.veuisdk.manager.ExportConfiguration;
import com.rd.veuisdk.manager.UIConfiguration;
import com.rd.veuisdk.model.ShortVideoInfoImp;
import com.rd.veuisdk.model.StickerInfo;
import com.rd.veuisdk.model.VideoOb;
import com.rd.veuisdk.ui.ProgressView;
import com.rd.veuisdk.ui.RdSeekBar;
import com.rd.veuisdk.utils.IMediaParamImp;
import com.rd.veuisdk.utils.finall;
import com.rd.veuisdk.utils.floatt;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.intt;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.shortt;
import com.rd.veuisdk.utils.switchh;
import com.rd.veuisdk.utils.throwss;
import com.snappily.CameraCallBack;
import com.snappily.call_backs.DownloadCallBacks;
import com.snappily.configs.AppConfig;
import com.snappily.core_of_snappily.SDKUtils;
import com.snappily.databases.DatabaseHelper;

import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

@SuppressLint({"HandlerLeak"})
public class VideoEditActivity extends BaseActivity implements com.rd.veuisdk.fragment.classs.doo, com.rd.veuisdk.fragment.tryy.doo, tryy, shortt {
    private final String of = "VideoEditActivity";
    private final int darkness = 1;
    private boolean I = false;
    private PreviewFrameLayout acknowledge;
    private RdSeekBar mine;
    private ImageView From;
    private float The;
    private boolean Tempest;
    private ExtButton V;
    private ExtButton i;
    private TextView Though;
    private RadioGroup thiss;
    private int be;
    private doublee madness;
    private whilee yet;
    private com.rd.veuisdk.fragment.tryy there;
    private constt is;
    private classs method;
    private breakk in;
    private iff t;
    private boolean Hamlet = false;
    private casee II;
    private gotoo ii;
    private catchh What;
    protected boolean This;
    private ArrayList<Scene> s;
    private SparseArray<com.rd.veuisdk.tryy.doo> a = new SparseArray();
    private boolean name = true;
    private boolean That = true;
    private ProgressView which;
    private FrameLayout we;
    private boolean call;
    private boolean rose;
    private boolean By = false;
    private PreviewFrameLayout any;
    private boolean other = true;
    private float word = 0.0F;
    private Size would;
    private Handler smell;
    private final int as = 1;
    private String sweet = null;
    private boolean Romeo = true;
    private boolean and = false;
    private RotateRelativeLayout Juliet;
    private TimerTask b;
    private Timer c;
    private int d;
    private TextView e;
    private TextView f;
    private ImageView g;
    private boolean h;
    private RelativeLayout j;
    private float k;
    private int l;
    private View m;
    private boolean n = false;
    private ExportConfiguration o = null;
    private UIConfiguration p = null;
    private VirtualVideoView virtualVideoView;
    private VirtualVideo r;
    //    private Button u;
    private floatt v = new floatt();
    private ShortVideoInfoImp w;
    private boolean x = true;
    private com.rd.veuisdk.fragment.constt.doo y;
    private charr z;
    private int A;
    private int B;
    private int C;
    private VideoViewListener D;
    private com.rd.veuisdk.ui.ProgressView.iff E;
    private com.rd.veuisdk.ui.ProgressView.doo F;
    private boolean G;
    private OnClickListener H;
    private int J;
    private boolean K;
    private forr L;
    private OnSeekBarChangeListener M;
    private com.rd.veuisdk.fragment.doublee.forr N;
    private com.rd.veuisdk.fragment.whilee.iff O;
    private List<CaptionLiteObject> P;
    private boolean Q;
    protected String thing;
    private com.rd.veuisdk.utils.gotoo Rr;
    private VideoEditActivity.doo S;
    private String T;
    private int U;
    private int W;
    private int X;
    private Dialog Y;
    private int Z;
    private int aa;
    private int ab;
    private boolean ac;
    private VirtualVideo ad;
    private boolean ae;
    private BroadcastReceiver af;
    private int ag;
    private int ah;
    private int ai;
    private int aj;
    private ArrayList<EffectInfo> ak;

    public VideoEditActivity() {
        VideoEditActivity.this.y = new com.rd.veuisdk.fragment.constt.doo() {
            public void This(boolean var1) {
                if (var1) {
                    VideoEditActivity.this.v.This(false);
                } else {
                    VideoEditActivity.this.v.This(true);
                }

                int var2 = VideoEditActivity.this.s.size();

                for (int var3 = 0; var3 < var2; ++var3) {
                    List var4 = ((Scene) VideoEditActivity.this.s.get(var3)).getAllMedia();
                    if (null != var4 && var4.size() > 0) {
                        for (int var5 = 0; var5 < var4.size(); ++var5) {
                            if (((MediaObject) var4.get(var5)).getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                                ((MediaObject) var4.get(var5)).setAudioMute(VideoEditActivity.this.v.Tempest());
                            }
                        }
                    }
                }

                VideoEditActivity.this.This(false);
                VideoEditActivity.this.This();
            }

            public void This(View var1) {
                VideoEditActivity.this.H.onClick(var1);
            }
        };
        VideoEditActivity.this.D = new VideoViewListener() {
            private boolean thing = true;
            private boolean of = true;

            public void onPlayerPrepared() {
                VideoEditActivity.this.B = VideoEditActivity.this.virtualVideoView.getVideoWidth();
                VideoEditActivity.this.C = VideoEditActivity.this.virtualVideoView.getVideoHeight();
                VideoEditActivity.this.ag = VideoEditActivity.this.virtualVideoView.getVideoWidth();
                VideoEditActivity.this.ah = VideoEditActivity.this.virtualVideoView.getVideoHeight();
                VideoEditActivity.this.A = switchh.This(VideoEditActivity.this.virtualVideoView.getDuration());
                if (!VideoEditActivity.this.rose) {
                    elsee.This().darkness(VideoEditActivity.this.A);
                }

                if (this.thing && VideoEditActivity.this.v.thing() != 0) {
                    VideoEditActivity.this.virtualVideoView.setFilterType(VideoEditActivity.this.v.thing());
                    this.thing = false;
                }

                VideoEditActivity.this.which.This(VideoEditActivity.this.A);
                returnn.This();
                VideoEditActivity.this.setText(id.tvEditorDuration, VideoEditActivity.this.I(VideoEditActivity.this.A));
                VideoEditActivity.this.e.setText(VideoEditActivity.this.I(VideoEditActivity.this.A));
                VideoEditActivity.this.mine.setMax(VideoEditActivity.this.A);
                int var1 = VideoEditActivity.this.a.size();

                for (int var2 = 0; var2 < var1; ++var2) {
                    ((com.rd.veuisdk.tryy.doo) VideoEditActivity.this.a.valueAt(var2)).This();
                }

                if (VideoEditActivity.this.other) {
                    VideoEditActivity.this.thing(VideoEditActivity.this.virtualVideoView.getVideoWidth(), VideoEditActivity.this.virtualVideoView.getVideoHeight());
                    VideoEditActivity.this.other = false;
                    VideoEditActivity.this.thing(this.of);
                    this.of = false;
                }

                VideoEditActivity.this.This(switchh.This(VideoEditActivity.this.virtualVideoView.getCurrentPosition()));
            }

            public boolean onPlayerError(int var1, int var2) {
                returnn.This();
                switchh.This(VideoEditActivity.this, string.preview_error);
                return false;
            }

            @SuppressLint("WrongConstant")
            public void onPlayerCompletion() {
                if (VideoEditActivity.this.be != id.rb_word && VideoEditActivity.this.be != id.rb_sticker && !(VideoEditActivity.this.L instanceof iff)) {
                    VideoEditActivity.this.From.setImageResource(drawable.btn_play);
                    if (VideoEditActivity.this.That) {
                        VideoEditActivity.this.From.setVisibility(0);
                    }

                    VideoEditActivity.this.which.thing(0);
                    VideoEditActivity.this.mine.setProgress(0);
                    VideoEditActivity.this.This(0);
                    VideoEditActivity.this.f.setText(VideoEditActivity.this.I(0));
                    VideoEditActivity.this.The = 0.0F;
                    VideoEditActivity.this.virtualVideoView.seekTo(0.0F);
                }

                for (int var1 = 0; var1 < VideoEditActivity.this.a.size(); ++var1) {
                    ((com.rd.veuisdk.tryy.doo) VideoEditActivity.this.a.valueAt(var1)).thing();
                }

            }

            public void onGetCurrentPosition(float var1) {
                int var2 = switchh.This(var1);
                VideoEditActivity.this.which.thing(var2);
                VideoEditActivity.this.mine.setProgress(var2);
                VideoEditActivity.this.The = var1;
                VideoEditActivity.this.f.setText(VideoEditActivity.this.I(var2));
                VideoEditActivity.this.This(var2);
                if (null != VideoEditActivity.this.there && VideoEditActivity.this.L == VideoEditActivity.this.there) {
                    VideoEditActivity.this.there.This(var1);
                }

            }
        };
        VideoEditActivity.this.E = new com.rd.veuisdk.ui.ProgressView.iff() {
            boolean This = false;

            public void This() {
                this.This = VideoEditActivity.this.I();
                if (this.This) {
                    VideoEditActivity.this.thing();
                }

            }

            public void This(int var1) {
                VideoEditActivity.this.thing(var1);
                VideoEditActivity.this.D.onGetCurrentPosition(switchh.This(VideoEditActivity.this.of()));
            }

            public void thing() {
                if (this.This && !VideoEditActivity.this.in()) {
                    VideoEditActivity.this.This();
                }

            }

            public void of() {
                VideoEditActivity.this.we();
            }

            public void thing(int var1) {
            }
        };
        VideoEditActivity.this.F = new com.rd.veuisdk.ui.ProgressView.doo() {
            public void This(View var1, Rect var2) {
            }
        };
        VideoEditActivity.this.G = true;
        VideoEditActivity.this.H = new OnClickListener() {
            public void onClick(View var1) {
                int var2 = var1.getId();
                VideoEditActivity.this.darkness(var2);
            }
        };
        VideoEditActivity.this.J = 15;
        VideoEditActivity.this.K = true;
        VideoEditActivity.this.M = new OnSeekBarChangeListener() {
            private boolean thing;

            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                if (var3) {
                    VideoEditActivity.this.E.This(var2);
                    VideoEditActivity.this.d = 0;
                }

            }

            public void onStartTrackingTouch(SeekBar var1) {
                if (VideoEditActivity.this.virtualVideoView.isPlaying()) {
                    VideoEditActivity.this.thing();
                    this.thing = true;
                } else {
                    this.thing = false;
                }

            }

            public void onStopTrackingTouch(SeekBar var1) {
                if (this.thing && !VideoEditActivity.this.in()) {
                    VideoEditActivity.this.This();
                }

            }
        };
        VideoEditActivity.this.N = new com.rd.veuisdk.fragment.doublee.forr() {
            public void This() {
                VideoEditActivity.this.acknowledge(true);
            }

            @SuppressLint("WrongConstant")
            public void This(boolean var1) {
                VideoEditActivity.this.i.setVisibility(var1 ? 0 : 4);
            }
        };
        VideoEditActivity.this.O = new com.rd.veuisdk.fragment.whilee.iff() {
            @SuppressLint("WrongConstant")
            public void This(boolean var1) {
                VideoEditActivity.this.i.setVisibility(var1 ? 0 : 4);
            }

            public void This() {
                VideoEditActivity.this.acknowledge(false);
            }
        };
        VideoEditActivity.this.P = new ArrayList();
        VideoEditActivity.this.Q = intt.This();
        VideoEditActivity.this.U = 6;
        VideoEditActivity.this.W = 55;
        VideoEditActivity.this.X = 58;
        VideoEditActivity.this.Z = 7;
        VideoEditActivity.this.aa = 21;
        VideoEditActivity.this.ab = 22;
        VideoEditActivity.this.ac = true;
        VideoEditActivity.this.ae = false;
        VideoEditActivity.this.af = new BroadcastReceiver() {
            public void onReceive(Context var1, Intent var2) {
                String var3 = var2.getAction();
                if (TextUtils.equals(var3, "action_show_right_btn")) {
                    boolean var4 = var2.getBooleanExtra("item_is_downloading", true);
                    if (null != VideoEditActivity.this.yet) {
                        VideoEditActivity.this.yet.This(var4);
                    }
                } else if (TextUtils.equals(var3, "msg_export")) {
                    VideoEditActivity.this.Romeo = var2.getBooleanExtra("export_with_watermark", true);
                    if (VideoEditActivity.this.o.useExportVideoSizeDialog) {
                        VideoEditActivity.this.ae = true;
                        VideoEditActivity.this.virtualVideoView.stop();
                        com.rd.veuisdk.utils.gotoo.This(VideoEditActivity.this, new com.rd.veuisdk.utils.gotoo.doo() {
                            public void This(boolean var1) {
                                VideoEditActivity.this.Q = var1;
                                VideoEditActivity.this.any();
                            }
                        }, null != VideoEditActivity.this.w);
                    } else {
                        VideoEditActivity.this.any();
                    }
                }

            }
        };
        VideoEditActivity.this.ag = 0;
        VideoEditActivity.this.ah = 0;
        VideoEditActivity.this.ai = 1;
        VideoEditActivity.this.aj = 2;
    }

    private void darkness(final boolean var1) {
        VideoEditActivity.this.thing();
        returnn.This(VideoEditActivity.this, string.isDrafting);
        com.rd.veuisdk.ifff.iff.This().This(VideoEditActivity.this);
        ThreadPoolUtils.executeEx(new Runnable() {
            public void run() {
                float var1x = switchh.This(VideoEditActivity.this.A);
                ShortVideoInfoImp var2 = null;
                if (null == VideoEditActivity.this.w) {
                    var2 = new ShortVideoInfoImp(System.currentTimeMillis(), var1x);
                } else {
                    var2 = VideoEditActivity.this.w;
                    var2.This(var1x);
                    var2.This(System.currentTimeMillis());
                }

                var2.This(VideoEditActivity.this.s);
                var2.thing(elsee.This().acknowledge());
                var2.darkness(elsee.This().V());
                var2.of(elsee.This().mine());
                var2.This(VideoEditActivity.this.o);
                var2.This(VideoEditActivity.this.p);
                var2.I(VideoEditActivity.this.ak);
                var2.This(VideoEditActivity.this.v.darkness());
                var2.This(VideoEditActivity.this.v.From(), VideoEditActivity.this.v.The(), VideoEditActivity.this.v.Tempest(), VideoEditActivity.this.v.acknowledge(), elsee.This().Though(), VideoEditActivity.this.v.mine());
                var2.This(VideoEditActivity.this.l, VideoEditActivity.this.word);
                var2.This(VideoEditActivity.this.v.This(), VideoEditActivity.this.v.thing(), VideoEditActivity.this.v.of());
                var2.This(VideoEditActivity.this.v.I(), VideoEditActivity.this.v.V());
                var2.II();
                Rect var3 = new Rect();
                MiscUtils.fixZoomTarget(VideoEditActivity.this.B, VideoEditActivity.this.C, var3, 200);
                if (!var3.isEmpty()) {
                    Bitmap var4 = Bitmap.createBitmap(var3.width(), var3.height(), Config.ARGB_8888);
                    if (VideoEditActivity.this.madness().getSnapshot(VideoEditActivity.this, Math.min(1.0F, var1x), var4)) {
                        String var5 = importt.This(var2.acknowledge(), "cover", "jpg");
                        com.rd.veuisdk.utils.tryy.This(var4, var5);
                        var4.recycle();
                        var2.This(var5);
                    }
                }

                if (null == VideoEditActivity.this.w) {
                    com.rd.veuisdk.ifff.iff.This().This(var2);
                } else {
                    com.rd.veuisdk.ifff.iff.This().thing(var2);
                }

                VideoEditActivity.this.smell.obtainMessage(58, var1).sendToTarget();
            }
        });
    }

    @SuppressLint("WrongConstant")
    private void I(boolean var1) {
        /*if (VideoEditActivity.this.p.isEnableDraft() && !var1) {
            VideoEditActivity.this.u.setVisibility(0);
        } else {
            VideoEditActivity.this.u.setVisibility(8);
        }*/
    }

    @SuppressLint("WrongConstant")
    protected void onCreate(Bundle var1) {
        super.onCreate(var1);
        VideoEditActivity.this.n = true;
        bytee.This().This(VideoEditActivity.this);
        com.rd.veuisdk.ifff.forr.This().This(VideoEditActivity.this);
        com.rd.veuisdk.ifff.intt.This().This(VideoEditActivity.this);
        VideoEditActivity.this.w = null;
        int var2 = VideoEditActivity.this.getIntent().getIntExtra("intent_extra_short_id", -1);
        VideoEditActivity.this.o = SdkEntry.getSdkService().thing();
        VideoEditActivity.this.p = SdkEntry.getSdkService().of();
        int var3;
        if (var2 != -1) {
            com.rd.veuisdk.ifff.iff.This().This(VideoEditActivity.this);
            VideoEditActivity.this.w = com.rd.veuisdk.ifff.iff.This().This(var2);
            if (null == VideoEditActivity.this.w) {
                VideoEditActivity.this.finish();
                return;
            }

            var3 = VideoEditActivity.this.getIntent().getIntExtra("extra_last_duration", -1);
            if (var3 > 0) {
                VideoEditActivity.this.w.This(switchh.This(var3));
            }
        }

        VideoEditActivity.this.setContentView(R.layout.activity_video_edit);
        /*VideoEditActivity.this.u = (Button) VideoEditActivity.this.findViewById(R.id.btnDraft);
        if (VideoEditActivity.this.p.isEnableDraft()) {
            VideoEditActivity.this.u.setVisibility(0);
            VideoEditActivity.this.u.setOnClickListener(new OnClickListener() {
                public void onClick(View var1) {
                    VideoEditActivity.this.darkness(false);
                }
            });
        } else {
            VideoEditActivity.this.u.setVisibility(8);
        }*/

        intt.thing(VideoEditActivity.this);
        VideoEditActivity.this.word();
        if (VERSION.SDK_INT >= 23) {
            var3 = VideoEditActivity.this.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE");
            ArrayList var4 = new ArrayList();
            if (var3 != 0) {
                var4.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }

            if (!var4.isEmpty()) {
                VideoEditActivity.this.requestPermissions((String[]) var4.toArray(new String[var4.size()]), 1);
            } else {
                VideoEditActivity.this.s();
            }
        } else {
            VideoEditActivity.this.s();
        }

    }

    public void onRequestPermissionsResult(int var1, String[] var2, int[] var3) {
        switch (var1) {
            case 1:
                for (int var4 = 0; var4 < var2.length; ++var4) {
                    if (var3[var4] == 0) {
                        VideoEditActivity.this.s();
                    } else {
                        returnn.This(VideoEditActivity.this, (String) null, VideoEditActivity.this.getString(string.un_allow_video_photo), 0);
                        VideoEditActivity.this.finish();
                    }
                }

                return;
            default:
                super.onRequestPermissionsResult(var1, var2, var3);
        }
    }

    @SuppressLint("ResourceType")
    private void s() {
        Intent var1 = VideoEditActivity.this.getIntent();
        if (null != VideoEditActivity.this.w) {
            ArrayList var2 = var1.getParcelableArrayListExtra("intent_extra_scene");
            if (null != var2) {
                VideoEditActivity.this.s = var2;
            } else {
                VideoEditActivity.this.s = VideoEditActivity.this.w.mine();
            }

            elsee.This().of(VideoEditActivity.this.w.there());
            elsee.This().This(VideoEditActivity.this.w.From());
            elsee.This().thing(VideoEditActivity.this.w.The());
            elsee.This().This(VideoEditActivity.this.w.Tempest());
            VideoEditActivity.this.l = VideoEditActivity.this.w.thing();
            VideoEditActivity.this.word = VideoEditActivity.this.w.This();
            VideoEditActivity.this.ak = VideoEditActivity.this.w.is();
            VideoEditActivity.this.v.This(VideoEditActivity.this.w);
        } else {
            VideoEditActivity.this.s = var1.getParcelableArrayListExtra("intent_extra_scene");
            VideoEditActivity.this.l = var1.getIntExtra("edit_proportion_status", 0);
            VideoEditActivity.this.word = var1.getFloatExtra("extra_media_proportion", 0.0F);
            if (!VideoEditActivity.this.p.isEnableWizard()) {
                if (VideoEditActivity.this.p.videoProportion == 0) {
                    VideoEditActivity.this.word = 0.0F;
                    VideoEditActivity.this.l = 0;
                } else if (VideoEditActivity.this.p.videoProportion == 1) {
                    VideoEditActivity.this.word = 1.0F;
                    VideoEditActivity.this.l = 1;
                } else {
                    VideoEditActivity.this.word = 1.7777778F;
                    VideoEditActivity.this.l = 2;
                }
            }
        }

        VideoEditActivity.this.m = VideoEditActivity.this.findViewById(16908290);
        VideoEditActivity.this.and = true;
        com.rd.veuisdk.ifff.elsee.This().This(VideoEditActivity.this);
        com.rd.veuisdk.ifff.charr.This().This(VideoEditActivity.this);
        com.rd.veuisdk.ifff.gotoo.This().This(VideoEditActivity.this);
        VideoEditActivity.this.By = VideoEditActivity.this.getIntent().getBooleanExtra("来自录像界面->editpriview->videoedit", false);
        VideoEditActivity.this.sweet = VideoEditActivity.this.getIntent().getStringExtra("temp_file");
        VideoEditActivity.this.which();
        VideoEditActivity.this.I(false);
        int var4 = null != VideoEditActivity.this.w ? switchh.This(VideoEditActivity.this.w.getDuration()) : VideoEditActivity.this.name();
        elsee.This().I(var4);
        elsee.This().darkness(var4);
        VideoEditActivity.this.virtualVideoView.setPreviewAspectRatio(VideoEditActivity.this.word);
        VideoEditActivity.this.would = new Size(0, 0);
        VirtualVideo.getMediaObjectOutSize(VideoEditActivity.this.s, VideoEditActivity.this.word, VideoEditActivity.this.would);
        IntentFilter var3 = new IntentFilter();
        var3.addAction("action_show_right_btn");
        var3.addAction("msg_export");
        VideoEditActivity.this.registerReceiver(VideoEditActivity.this.af, var3);
        VideoEditActivity.this.a();
    }

    private void a() {
        VideoEditActivity.this.This(false);
        VideoEditActivity.this.This();
    }

    protected void onPause() {
        super.onPause();
        VideoEditActivity.this.call = true;
        if (VideoEditActivity.this.virtualVideoView != null) {
            VideoEditActivity.this.The = VideoEditActivity.this.virtualVideoView.getCurrentPosition();
            VideoEditActivity.this.Tempest = VideoEditActivity.this.virtualVideoView.isPlaying();
            if (VideoEditActivity.this.Tempest) {
                VideoEditActivity.this.thing();
            }
        }

    }

    protected void onResume() {
        super.onResume();
        VideoEditActivity.this.call = false;
        if (VideoEditActivity.this.virtualVideoView != null) {
            if (VideoEditActivity.this.The > 0.0F) {
                VideoEditActivity.this.virtualVideoView.seekTo(VideoEditActivity.this.The);
                VideoEditActivity.this.The = -1.0F;
                if (!VideoEditActivity.this.in() && VideoEditActivity.this.Tempest && !VideoEditActivity.this.ae) {
                    VideoEditActivity.this.This();
                }
            } else {
                VideoEditActivity.this.virtualVideoView.seekTo(0.0F);
            }
        }

    }

    private void This(String var1, android.content.DialogInterface.OnClickListener var2, android.content.DialogInterface.OnClickListener var3) {
        returnn.This(VideoEditActivity.this, VideoEditActivity.this.getString(string.dialog_tips), var1, VideoEditActivity.this.getString(string.cancel), var2, VideoEditActivity.this.getString(string.sure), var3);
    }

    protected void there() {
        VideoEditActivity.this.This(VideoEditActivity.this.getString(string.cancel_all_changed), new android.content.DialogInterface.OnClickListener() {
            public void onClick(DialogInterface var1, int var2) {
            }
        }, new android.content.DialogInterface.OnClickListener() {
            public void onClick(DialogInterface var1, int var2) {
                if (null != VideoEditActivity.this.t) {
                    VideoEditActivity.this.t.darkness();
                }

                VideoEditActivity.this.II();
            }
        });
    }

    protected void onDestroy() {
        returnn.This();
        if (!VideoEditActivity.this.and) {
            super.onDestroy();
        } else {
            VideoEditActivity.this.unregisterReceiver(VideoEditActivity.this.af);
            if (null != VideoEditActivity.this.virtualVideoView) {
                VideoEditActivity.this.virtualVideoView.cleanUp();
                VideoEditActivity.this.virtualVideoView = null;
            }

            if (VideoEditActivity.this.ad != null) {
                VideoEditActivity.this.ad.release();
                VideoEditActivity.this.ad = null;
            }

            com.rd.veuisdk.newww.iff.darkness().acknowledge();
            com.rd.veuisdk.newww.doo.darkness().I();
            if (!VideoEditActivity.this.p.isEnableWizard()) {
                importt.darkness("reverse");
                if (null != elsee.This()) {
                    elsee.This().Tempest();
                }

                if (!TextUtils.isEmpty(VideoEditActivity.this.sweet)) {
                    try {
                        (new File(VideoEditActivity.this.sweet)).delete();
                    } catch (Exception var2) {
                        var2.printStackTrace();
                    }

                    VideoEditActivity.this.sweet = null;
                }
            }

            if (null != VideoEditActivity.this.b) {
                VideoEditActivity.this.b.cancel();
                VideoEditActivity.this.b = null;
            }

            if (null != VideoEditActivity.this.c) {
                VideoEditActivity.this.c.cancel();
                VideoEditActivity.this.c = null;
            }

            com.rd.veuisdk.newww.forr.This();
            com.rd.veuisdk.ifff.elsee.This().of();
            com.rd.veuisdk.ifff.charr.This().thing();
            com.rd.veuisdk.ifff.gotoo.This().of();
            com.rd.veuisdk.ifff.forr.This().of();
            com.rd.veuisdk.ifff.tryy.This().of();
            elsee.This().This(0);
            bytee.This().thing();
            com.rd.veuisdk.ifff.intt.This().thing();
            neww.This().thing();
            switchh.This(VideoEditActivity.this.thing);
            super.onDestroy();
            if (null != VideoEditActivity.this.P) {
                VideoEditActivity.this.P.clear();
            }

            if (null != VideoEditActivity.this.in) {
                VideoEditActivity.this.in = null;
            }

            VideoEditActivity.this.madness = null;
            VideoEditActivity.this.yet = null;
        }
    }

    private void This(VirtualVideo var1) {
        var1.clearMusic();
        Music var2 = elsee.This().Though();
        if (var2 != null) {
            try {
                var1.addMusic(var2);
            } catch (InvalidArgumentException var9) {
                var9.printStackTrace();
            }
        }

        if (VideoEditActivity.this.Hamlet) {
            if (VideoEditActivity.this.t != null) {
                Iterator var3 = VideoEditActivity.this.t.thing().iterator();

                while (var3.hasNext()) {
                    Music var4 = (Music) var3.next();

                    try {
                        var1.addMusic(var4);
                    } catch (InvalidArgumentException var8) {
                        var8.printStackTrace();
                    }
                }
            }
        } else {
            ArrayList var10 = elsee.This().V();
            int var11 = var10.size();

            for (int var5 = 0; var5 < var11; ++var5) {
                try {
                    var1.addMusic(((AudioInfo) var10.get(var5)).acknowledge());
                } catch (InvalidArgumentException var7) {
                    var7.printStackTrace();
                }
            }
        }

    }

    private void This(boolean var1, boolean var2, List<Scene> var3) {
        VideoEditActivity.this.rose = var2;
        if (var1) {
            if (VideoEditActivity.this.virtualVideoView.isPlaying()) {
                VideoEditActivity.this.virtualVideoView.pause();
            }

            VideoEditActivity.this.This(VideoEditActivity.this.r);
            VideoEditActivity.this.r.updateMusic(VideoEditActivity.this.virtualVideoView);
        } else {
            if (VideoEditActivity.this.virtualVideoView == null) {
                return;
            }

            float var4 = (float) VideoEditActivity.this.virtualVideoView.getWidth() / (float) VideoEditActivity.this.virtualVideoView.getHeight();
            VideoEditActivity.this.virtualVideoView.reset();
            VideoEditActivity.this.r.reset();
            if (VideoEditActivity.this.rose) {
                VideoEditActivity.this.virtualVideoView.setPreviewAspectRatio(var4);
            }

            ArrayList<Scene> var5 = new ArrayList<>();
            if (var3 != null && var3.size() > 0) {
                var5.addAll(var3);
            } else {
                if (null != VideoEditActivity.this.yet && !VideoEditActivity.this.yet.of() && null != VideoEditActivity.this.madness && !VideoEditActivity.this.madness.darkness() && VideoEditActivity.this.x) {
                    VideoEditActivity.this.x = false;
                    returnn.This(VideoEditActivity.this, VideoEditActivity.this.getString(string.isloading), false, (OnCancelListener) null);
                }

                VideoEditActivity.this.This((List) var5);
            }

            VideoEditActivity.this.mine.This((int[]) null);
            if (VideoEditActivity.this.ak == null || VideoEditActivity.this.ak.size() <= 0 || !com.rd.veuisdk.utils.gotoo.This(VideoEditActivity.this.r, VideoEditActivity.this.ak)) {
                Iterator var6 = var5.iterator();

                while (var6.hasNext()) {
                    Scene var7 = (Scene) var6.next();
                    VideoEditActivity.this.r.addScene(var7);
                }
            }

            if (VideoEditActivity.this.v.I() != 0) {
                VideoEditActivity.this.r.setMV(VideoEditActivity.this.v.I());
            }

            VideoEditActivity.this.r.setEnableTitlingAndSpEffectOuter(VideoEditActivity.this.p.enableTitlingAndSpecialEffectOuter);
            VideoEditActivity.this.r.removeMVMusic(VideoEditActivity.this.v.V());
            ArrayList var12 = elsee.This().thisss();
            int var8;
            int var13;
            if (null != var12) {
                var13 = var12.size();

                for (var8 = 0; var8 < var13; ++var8) {
                    CaptionObject var9 = (CaptionObject) var12.get(var8);
                    VideoEditActivity.this.r.addCaption(var9);
                }
            }

            if (null == VideoEditActivity.this.yet || !VideoEditActivity.this.yet.of()) {
                var13 = VideoEditActivity.this.P.size();

                for (var8 = 0; var8 < var13; ++var8) {
                    CaptionLiteObject var14 = (CaptionLiteObject) VideoEditActivity.this.P.get(var8);
                    VideoEditActivity.this.r.addSubtitle(var14);
                }
            }

            VideoEditActivity.this.This(VideoEditActivity.this.r);
            if (null != VideoEditActivity.this.v.of()) {
                try {
                    VideoEditActivity.this.r.changeFilter(VideoEditActivity.this.v.of());
                } catch (InvalidArgumentException var11) {
                    var11.printStackTrace();
                }
            } else {
                var13 = VideoEditActivity.this.v.thing();
                VideoEditActivity.this.r.changeFilter(var13);
            }

            com.rd.veuisdk.utils.gotoo.This(var5);
            VideoEditActivity.this.r.setMusicFilter(MusicFilterType.valueOf(VideoEditActivity.this.v.darkness()));

            try {
                VideoEditActivity.this.r.build(VideoEditActivity.this.virtualVideoView);
            } catch (InvalidStateException var10) {
                var10.printStackTrace();
            }
        }

    }

    private void This(ArrayList<Scene> var1, int var2, int var3, VisualFilterConfig var4) {
        Iterator var5 = var1.iterator();

        while (true) {
            List var7;
            do {
                if (!var5.hasNext()) {
                    return;
                }

                Scene var6 = (Scene) var5.next();
                var7 = var6.getAllMedia();
            } while (null == var7);

            int var8 = var7.size();

            for (int var9 = 0; var9 < var8; ++var9) {
                MediaObject var10 = (MediaObject) var7.get(var9);
                Object var11 = var10.getTag();
                VideoOb var12;
                if (null != var11 && var11 instanceof VideoOb) {
                    var12 = (VideoOb) var11;
                    if (null != var12) {
                        IMediaParamImp var13 = var12.This();
                        if (null != var13) {
                            var13.This(var2);
                            var13.thing(var3);
                            var13.This(var4);
                        } else {
                            var12.This(new IMediaParamImp(var2, var3, var4));
                        }
                    }
                } else {
                    var12 = new VideoOb(var10);
                    var12.This(new IMediaParamImp(var2, var3, var4));
                    var10.setTag(var12);
                }
            }
        }
    }

    public void This(boolean var1) {
        VideoEditActivity.this.This(var1, false, (List) null);
    }

    public void This() {
        if (VideoEditActivity.this.virtualVideoView != null) {
            VideoEditActivity.this.virtualVideoView.start();
            VideoEditActivity.this.From.setImageResource(drawable.btn_pause);
            int var1 = VideoEditActivity.this.thiss.getCheckedRadioButtonId();
            if (var1 == id.rb_word) {
                if (null != VideoEditActivity.this.madness) {
                    VideoEditActivity.this.madness.of(drawable.edit_music_pause);
                }
            } else if (var1 == id.rb_sticker) {
                if (null != VideoEditActivity.this.yet) {
                    VideoEditActivity.this.yet.darkness(drawable.edit_music_pause);
                }
            } else if (VideoEditActivity.this.That) {
                throwss.This(VideoEditActivity.this, VideoEditActivity.this.From);
            }

        }
    }

    @SuppressLint("WrongConstant")
    public void thing() {
        if (VideoEditActivity.this.virtualVideoView.isPlaying()) {
            VideoEditActivity.this.virtualVideoView.pause();
        }

        boolean var1 = false;
        int var2 = VideoEditActivity.this.thiss.getCheckedRadioButtonId();
        if (var2 == id.rb_word) {
            VideoEditActivity.this.madness.of(drawable.edit_music_play);
        } else if (var2 == id.rb_sticker) {
            VideoEditActivity.this.yet.darkness(drawable.edit_music_play);
        } else {
            VideoEditActivity.this.From.clearAnimation();
            VideoEditActivity.this.From.setImageResource(drawable.btn_play);
            if (VideoEditActivity.this.That) {
                VideoEditActivity.this.From.setVisibility(0);
            }
        }

    }

    public void thing(int var1) {
        VideoEditActivity.this.virtualVideoView.seekTo(switchh.This(var1));
        VideoEditActivity.this.mine.setProgress(var1);
        VideoEditActivity.this.which.thing(var1);
        VideoEditActivity.this.f.setText(VideoEditActivity.this.I(var1));
    }

    public int of() {
        return null != VideoEditActivity.this.virtualVideoView ? switchh.This(VideoEditActivity.this.virtualVideoView.getCurrentPosition()) : 0;
    }

    @SuppressLint("WrongConstant")
    public void a_() {
        VideoEditActivity.this.virtualVideoView.stop();
        VideoEditActivity.this.mine.setProgress(0);
        VideoEditActivity.this.The = -1.0F;
        int var1 = VideoEditActivity.this.thiss.getCheckedRadioButtonId();
        if (var1 == id.rb_word) {
            if (null != VideoEditActivity.this.madness) {
                VideoEditActivity.this.madness.of(R.drawable.edit_music_play);
            }
        } else if (var1 == id.rb_sticker) {
            if (null != VideoEditActivity.this.yet) {
                VideoEditActivity.this.yet.darkness(drawable.edit_music_play);
            }
        } else {
            VideoEditActivity.this.From.clearAnimation();
            VideoEditActivity.this.From.setImageResource(drawable.btn_play);
            if (VideoEditActivity.this.That) {
                VideoEditActivity.this.From.setVisibility(0);
            }
        }

    }

    public boolean I() {
        return VideoEditActivity.this.virtualVideoView != null && VideoEditActivity.this.virtualVideoView.isPlaying();
    }

    public void This(int var1, int var2) {
        if (VideoEditActivity.this.virtualVideoView != null) {
            if (!VideoEditActivity.this.virtualVideoView.isPlaying()) {
                VideoEditActivity.this.This();
            }

            VideoEditActivity.this.r.changeFilter(var2);
        }

    }

    public void This(VisualFilterConfig var1, int var2) {
        if (VideoEditActivity.this.virtualVideoView != null) {
            if (!VideoEditActivity.this.virtualVideoView.isPlaying()) {
                VideoEditActivity.this.This();
            }

            try {
                VideoEditActivity.this.r.changeFilter(var1);
            } catch (InvalidArgumentException var4) {
                var4.printStackTrace();
            }
        }

    }

    public int acknowledge() {
        return VideoEditActivity.this.v.This();
    }

    public void is() {
        if (null != VideoEditActivity.this.virtualVideoView) {
            VideoEditActivity.this.r.setMusicFilter(MusicFilterType.valueOf(VideoEditActivity.this.v.darkness()));
            if (!VideoEditActivity.this.I()) {
                VideoEditActivity.this.This();
            }
        }
    }

    public int mine() {
        return null == VideoEditActivity.this.virtualVideoView ? 1 : switchh.This(VideoEditActivity.this.virtualVideoView.getDuration());
    }

    public void This(com.rd.veuisdk.tryy.doo var1) {
        VideoEditActivity.this.a.append(var1.hashCode(), var1);
    }

    public void thing(com.rd.veuisdk.tryy.doo var1) {
        VideoEditActivity.this.a.remove(var1.hashCode());
    }

    private int name() {
        int var1 = 0;
        int var2 = VideoEditActivity.this.s.size();

        for (int var3 = 0; var3 < var2; ++var3) {
            Scene var4 = (Scene) VideoEditActivity.this.s.get(var3);
            var1 += switchh.This(var4.getDuration());
        }

        return var1;
    }

    private void acknowledge(boolean var1) {
        VideoEditActivity.this.G = false;
        VideoEditActivity.this.a_();
        returnn.This(VideoEditActivity.this, VideoEditActivity.this.getString(string.isloading), false, (OnCancelListener) null).show();
        VideoEditActivity.this.getWindow().addFlags(128);
        if (var1) {
            VideoEditActivity.this.smell.sendEmptyMessage(55);
        } else {
            VideoEditActivity.this.yet.This(VideoEditActivity.this.virtualVideoView.getVideoWidth(), VideoEditActivity.this.virtualVideoView.getVideoHeight(), new com.rd.veuisdk.forrr.doo() {
                public void This() {
                    VideoEditActivity.this.smell.sendEmptyMessage(55);
                }
            });
        }

    }

    @SuppressLint("WrongConstant")
    public void method() {
        VideoEditActivity.this.G = false;
        VideoEditActivity.this.a_();
        returnn.This(VideoEditActivity.this, VideoEditActivity.this.getString(string.isloading), false, (OnCancelListener) null).show();
        VideoEditActivity.this.V.setVisibility(0);
        VideoEditActivity.this.smell.sendEmptyMessage(55);
    }

    @SuppressLint("WrongConstant")
    public void onBackPressed() {
        if (VideoEditActivity.this.h) {
            VideoEditActivity.this.mine(false);
        } else if (!VideoEditActivity.this.getSupportFragmentManager().popBackStackImmediate()) {
            int var1 = VideoEditActivity.this.thiss.getCheckedRadioButtonId();
            int var2;
            if (var1 == id.rb_word) {
                var2 = VideoEditActivity.this.madness.thing();
                if (var2 == 1) {
                    VideoEditActivity.this.N.This();
                }

            } else if (var1 == id.rb_sticker) {
                var2 = VideoEditActivity.this.yet.This();
                if (var2 == 1) {
                    VideoEditActivity.this.O.This();
                }

            } else {
                if (var1 == id.rb_effect) {
                    if (0 != VideoEditActivity.this.there.From()) {
                        VideoEditActivity.this.method();
                        return;
                    }
                } else if (var1 == id.rb_filter) {
                    VideoEditActivity.this.smell.obtainMessage(55).sendToTarget();
                    return;
                }

                if (!VideoEditActivity.this.Hamlet) {
                    if (VideoEditActivity.this.p.isEnableWizard() && !VideoEditActivity.this.p.isHidePartEdit()) {
                        VideoEditActivity.this.This(false, (String) null);
                    } else {
                        elsee.This().This(elsee.This);
                        VideoEditActivity.this.onCreateDialog(1).show();
                    }
                } else {
                    if (VideoEditActivity.this.t != null && VideoEditActivity.this.t.acknowledge()) {
                        VideoEditActivity.this.there();
                    } else {
                        VideoEditActivity.this.t.I();
                        VideoEditActivity.this.Hamlet = false;
                        VideoEditActivity.this.t.thing(false);
                        VideoEditActivity.this.findViewById(id.llAudioFactor).setVisibility(8);
                        VideoEditActivity.this.call();
                    }

                }
            }
        }
    }

    private void This(boolean var1, String var2) {
        if (var1) {
            Intent var7 = new Intent();
            var7.putExtra("edit_result", var2);
            Log.d("Hidden", " and " + " 3  3");
            VideoEditActivity.this.setResult(0, var7);
            if (null != VideoEditActivity.this.r) {
                VideoEditActivity.this.r.release();
                VideoEditActivity.this.r = null;
            }

            VideoEditActivity.this.finish();
        } else {
            ArrayList var3 = new ArrayList();
            int var4 = VideoEditActivity.this.s.size();

            for (int var5 = 0; var5 < var4; ++var5) {
                List var6 = ((Scene) VideoEditActivity.this.s.get(var5)).getAllMedia();
                if (null != var6 && var6.size() > 0) {
                    var3.addAll(var6);
                }
            }

            Intent var8 = new Intent();
            var8.putExtra("extra_media_list", var3);
            var8.putExtra("edit_proportion_status", VideoEditActivity.this.l);
            var8.putExtra("extra_media_proportion", VideoEditActivity.this.word);
            var8.putExtra("xpk_all_media_mute", VideoEditActivity.this.v.Tempest());
            VideoEditActivity.this.setResult(-1, var8);
            VideoEditActivity.this.overridePendingTransition(0, 0);
            VideoEditActivity.this.finish();
        }
    }

    private int That() {
        int var1 = 0;
        Display var2 = VideoEditActivity.this.getWindowManager().getDefaultDisplay();
        DisplayMetrics var3 = new DisplayMetrics();

        try {
            Class var4 = Class.forName("android.view.Display");
            Method var5 = var4.getMethod("getRealMetrics", DisplayMetrics.class);
            var5.invoke(var2, var3);
            var1 = var3.heightPixels;
        } catch (Exception var6) {
            var6.printStackTrace();
        }

        return var1;
    }

    @SuppressLint("WrongConstant")
    private void which() {
        WindowManager var1 = (WindowManager) VideoEditActivity.this.getSystemService("window");
        Point var2 = new Point();
        var1.getDefaultDisplay().getSize(var2);
        int var3 = VideoEditActivity.this.That();
        if (var3 == 0) {
            var3 = var2.y;
        }

        VideoEditActivity.this.k = (float) var2.x / (float) var3;
        VideoEditActivity.this.any = (PreviewFrameLayout) VideoEditActivity.this.findViewById(R.id.rlPreviewLayout);
        VideoEditActivity.this.Though = (TextView) VideoEditActivity.this.findViewById(id.tvTitle);
        VideoEditActivity.this.Though.setText(R.string.priview_title);
        VideoEditActivity.this.thiss = (RadioGroup) VideoEditActivity.this.findViewById(id.edit_groups);
        VideoEditActivity.this.findViewById(id.rb_theme).setOnClickListener(VideoEditActivity.this.H);
        VideoEditActivity.this.findViewById(id.rb_music).setOnClickListener(VideoEditActivity.this.H);
        VideoEditActivity.this.findViewById(id.rb_audio).setOnClickListener(VideoEditActivity.this.H);
        VideoEditActivity.this.findViewById(R.id.rb_sound_effect).setOnClickListener(VideoEditActivity.this.H);
        VideoEditActivity.this.findViewById(id.rb_word).setOnClickListener(VideoEditActivity.this.H);
        VideoEditActivity.this.findViewById(id.rb_filter).setOnClickListener(VideoEditActivity.this.H);
        VideoEditActivity.this.findViewById(id.rb_sticker).setOnClickListener(VideoEditActivity.this.H);
        VideoEditActivity.this.findViewById(id.rb_effect).setOnClickListener(VideoEditActivity.this.H);
        VideoEditActivity.this.findViewById(id.rb_partedit).setOnClickListener(VideoEditActivity.this.H);
        VideoEditActivity.this.findViewById(R.id.rb_mv).setOnClickListener(VideoEditActivity.this.H);
        int var4 = 9;
       /* if (!VideoEditActivity.this.p.enableMV) {
            VideoEditActivity.this.setViewVisibility(id.rb_mv, false);
            --var4;
        }*/

        if (VideoEditActivity.this.p.isHideDubbing()) {
            VideoEditActivity.this.K = true;
            VideoEditActivity.this.setViewVisibility(id.rb_audio, false);
            VideoEditActivity.this.setViewVisibility(R.id.btnVoice2, false);
            --var4;
        } else if (VideoEditActivity.this.p.voiceLayoutTpye == 2) {
            VideoEditActivity.this.setViewVisibility(id.rb_audio, false);
            --var4;
            VideoEditActivity.this.K = false;
        } else {
            VideoEditActivity.this.K = true;
            VideoEditActivity.this.setViewVisibility(id.rb_audio, true);
            VideoEditActivity.this.setViewVisibility(id.btnVoice2, false);
        }

        /*if (VideoEditActivity.this.p.isHideSoundTrack()) {
            VideoEditActivity.this.setViewVisibility(id.rb_music, false);
            --var4;
        }*/

        if (VideoEditActivity.this.p.isHideTitling()) {
            VideoEditActivity.this.setViewVisibility(R.id.rb_word, false);
            --var4;
        }

        if (VideoEditActivity.this.p.isHideFilter()) {
            VideoEditActivity.this.setViewVisibility(id.rb_filter, false);
            --var4;
        }

        /*if (VideoEditActivity.this.p.isHideMusicEffect()) {
            VideoEditActivity.this.setViewVisibility(id.rb_sound_effect, false);
            --var4;
        }*/

        if (VideoEditActivity.this.p.isHideSpecialEffects()) {
            VideoEditActivity.this.setViewVisibility(id.rb_sticker, false);
            --var4;
        }

        /*if (VideoEditActivity.this.p.isHideEffects()) {
            VideoEditActivity.this.setViewVisibility(id.rb_effect, false);
            --var4;
        }*/

        VideoEditActivity.this.findViewById(id.rb_word).measure(0, 0);
        int var5 = VideoEditActivity.this.findViewById(id.rb_word).getMeasuredWidth();
        boolean var6 = false;
        int var7;
        int var8;
        if (!VideoEditActivity.this.p.isHidePartEdit() && !VideoEditActivity.this.p.isEnableWizard()) {
            if (var4 < 6) {
                VideoEditActivity.this.findViewById(id.rb_partedit).measure(0, 0);
                var7 = VideoEditActivity.this.findViewById(id.rb_partedit).getMeasuredWidth();
                var8 = (var2.x - (var4 - 1) * var5 - var7 - (var4 + 1) * CoreUtils.dpToPixel(15.0F)) / (var4 + 1);
                VideoEditActivity.this.findViewById(id.rb_word).setPadding(var8, 0, 0, 0);
                VideoEditActivity.this.findViewById(id.rb_music).setPadding(var8, 0, 0, 0);
                VideoEditActivity.this.findViewById(id.rb_audio).setPadding(var8, 0, 0, 0);
                VideoEditActivity.this.findViewById(id.rb_filter).setPadding(var8, 0, 0, 0);
                VideoEditActivity.this.findViewById(id.rb_sticker).setPadding(var8, 0, 0, 0);
                VideoEditActivity.this.findViewById(id.rb_effect).setPadding(var8, 0, 0, 0);
                VideoEditActivity.this.findViewById(id.rb_partedit).setPadding(var8, 0, 0, 0);
                VideoEditActivity.this.findViewById(id.rb_mv).setPadding(var8, 0, 0, 0);
            }
        } else {
            VideoEditActivity.this.setViewVisibility(id.rb_partedit, false);
            --var4;
            var8 = (var2.x - (var5 + CoreUtils.dpToPixel(15.0F)) * var4 - CoreUtils.dpToPixel(15.0F)) / (var4 + 1);
            VideoEditActivity.this.findViewById(id.rb_word).setPadding(var8, 0, 0, 0);
            VideoEditActivity.this.findViewById(id.rb_filter).setPadding(var8, 0, 0, 0);
            VideoEditActivity.this.findViewById(id.rb_sticker).setPadding(var8, 0, 0, 0);
            VideoEditActivity.this.findViewById(id.rb_effect).setPadding(var8, 0, 0, 0);
            VideoEditActivity.this.findViewById(id.rb_music).setPadding(var8, 0, 0, 0);
            VideoEditActivity.this.findViewById(id.rb_audio).setPadding(var8, 0, 0, 0);
            VideoEditActivity.this.findViewById(id.rb_mv).setPadding(var8, 0, 0, 0);
        }

        VideoEditActivity.this.j = (RelativeLayout) VideoEditActivity.this.findViewById(id.titlebar_layout);
        VideoEditActivity.this.V = (ExtButton) VideoEditActivity.this.findViewById(id.btnLeft);
        VideoEditActivity.this.V.setCompoundDrawablesWithIntrinsicBounds(drawable.public_menu_cancel, 0, 0, 0);
        VideoEditActivity.this.V.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                VideoEditActivity.this.onBackPressed();
            }
        });
        VideoEditActivity.this.V.setPadding(25, 0, 0, 0);
        VideoEditActivity.this.i = (ExtButton) VideoEditActivity.this.findViewById(id.btnRight);
        VideoEditActivity.this.i.setVisibility(0);
        VideoEditActivity.this.i.setText(R.string.export);
        VideoEditActivity.this.i.setTextColor(VideoEditActivity.this.getResources().getColor(color.main_orange));
        VideoEditActivity.this.i.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                VideoEditActivity.this.By();
                VideoEditActivity.this.II();
            }
        });
        VideoEditActivity.this.any.setAspectRatio((double) intt.This);
        VideoEditActivity.this.Juliet = (RotateRelativeLayout) VideoEditActivity.this.findViewById(id.rlPlayerBottomMenu);
        VideoEditActivity.this.f = (TextView) VideoEditActivity.this.findViewById(id.tvCurTime);
        VideoEditActivity.this.e = (TextView) VideoEditActivity.this.findViewById(id.tvTotalTime);
        VideoEditActivity.this.e.measure(0, 0);
        var7 = VideoEditActivity.this.e.getMeasuredWidth();
        VideoEditActivity.this.f.setWidth(var7 + CoreUtils.dpToPixel(5.0F));
        VideoEditActivity.this.g = (ImageView) VideoEditActivity.this.findViewById(id.ivFullScreen);
        VideoEditActivity.this.g.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                if (VideoEditActivity.this.j.getVisibility() == 0) {
                    VideoEditActivity.this.mine(true);
                } else {
                    VideoEditActivity.this.mine(false);
                }

            }
        });
        VideoEditActivity.this.acknowledge = (PreviewFrameLayout) VideoEditActivity.this.findViewById(id.rlPreview);
        VideoEditActivity.this.we = (FrameLayout) VideoEditActivity.this.findViewById(id.linear_words);
        VideoEditActivity.this.which = (ProgressView) VideoEditActivity.this.findViewById(id.progressView);
        VideoEditActivity.this.which.This(true);
        VideoEditActivity.this.which.This(VideoEditActivity.this.E);
        VideoEditActivity.this.which.This(VideoEditActivity.this.F);
        VideoEditActivity.this.t();
        VideoEditActivity.this.From = (ImageView) VideoEditActivity.this.findViewById(id.ivPlayerState);
        VideoEditActivity.this.mine = (RdSeekBar) VideoEditActivity.this.findViewById(id.sbEditor);
        VideoEditActivity.this.mine.setOnSeekBarChangeListener(VideoEditActivity.this.M);
        VideoEditActivity.this.mine.setMax(100);
        VideoEditActivity.this.The = -1.0F;
        VideoEditActivity.this.r = new VirtualVideo();
        VideoEditActivity.this.virtualVideoView = (VirtualVideoView) VideoEditActivity.this.findViewById(id.epvPreview);
        VideoEditActivity.this.virtualVideoView.setOnPlaybackListener(VideoEditActivity.this.D);
        VideoEditActivity.this.virtualVideoView.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
               /* if (null != VideoEditActivity.this.madness && !VideoEditActivity.this.madness.darkness() && null != VideoEditActivity.this.yet && !VideoEditActivity.this.yet.of() && VideoEditActivity.this.That) {
                    VideoEditActivity.this.we();
                }*/
            }
        });
        VideoEditActivity.this.virtualVideoView.setOnInfoListener(new OnInfoListener() {
            @SuppressLint("WrongConstant")
            public boolean onInfo(int var1, int var2, Object var3) {
                if (var1 == 2) {
                    returnn.This(VideoEditActivity.this, VideoEditActivity.this.getString(string.isloading), false, (OnCancelListener) null);
                    if (VideoEditActivity.this.n) {
                        VideoEditActivity.this.setRequestedOrientation(1);
                        VideoEditActivity.this.n = false;
                    }
                } else if (var1 == VirtualVideo.INFO_WHAT_GET_VIDEO_HIGHTLIGHTS && var3 != null) {
                    int[] var4 = (int[]) ((int[]) var3);
                    VideoEditActivity.this.mine.This(var4);
                }

                return false;
            }
        });
    }

    @SuppressLint("WrongConstant")
    private void mine(boolean var1) {
        if (var1) {
            VideoEditActivity.this.j.setVisibility(8);
            if (CoreUtils.hasIceCreamSandwich()) {
                VideoEditActivity.this.m.setSystemUiVisibility(5894);
            }

            VideoEditActivity.this.findViewById(id.rlEditorMenuAndSubLayout).setVisibility(8);
            VideoEditActivity.this.d = 0;
            VideoEditActivity.this.h = true;
            if (VideoEditActivity.this.virtualVideoView.getVideoWidth() > VideoEditActivity.this.virtualVideoView.getVideoHeight()) {
                VideoEditActivity.this.any.setAspectRatio((double) (1.0F / VideoEditActivity.this.k));
                if (VideoEditActivity.this.getRequestedOrientation() != 6) {
                    VideoEditActivity.this.setRequestedOrientation(6);
                }
            } else {
                VideoEditActivity.this.any.setAspectRatio((double) VideoEditActivity.this.k);
                VideoEditActivity.this.setRequestedOrientation(1);
            }

            VideoEditActivity.this.g.setBackgroundResource(drawable.edit_intercept_revert);
        } else {
            VideoEditActivity.this.j.setVisibility(0);
            if (CoreUtils.hasIceCreamSandwich()) {
                VideoEditActivity.this.m.setSystemUiVisibility(1024);
            }

            VideoEditActivity.this.findViewById(id.rlEditorMenuAndSubLayout).setVisibility(0);
            VideoEditActivity.this.d = 0;
            VideoEditActivity.this.h = false;
            VideoEditActivity.this.any.setAspectRatio((double) intt.This);
            if (VideoEditActivity.this.getRequestedOrientation() == 6) {
                VideoEditActivity.this.setRequestedOrientation(1);
            }

            VideoEditActivity.this.g.setBackgroundResource(drawable.edit_intercept_fullscreen);
        }

    }

    private void This(int var1) {
        for (int var2 = 0; var2 < VideoEditActivity.this.a.size(); ++var2) {
            ((com.rd.veuisdk.tryy.doo) VideoEditActivity.this.a.valueAt(var2)).This(var1, switchh.This(VideoEditActivity.this.virtualVideoView.getDuration()));
        }

    }

    protected boolean in() {
        return VideoEditActivity.this.thiss.getCheckedRadioButtonId() == id.rb_theme;
    }

    @SuppressLint("WrongConstant")
    private void we() {
        if (VideoEditActivity.this.Juliet.getVisibility() == 0) {
            if (VideoEditActivity.this.I()) {
                VideoEditActivity.this.thing();
                if (VideoEditActivity.this.in()) {
                    VideoEditActivity.this.D.onGetCurrentPosition(switchh.This(VideoEditActivity.this.of()));
                }
            } else {
                VideoEditActivity.this.This();
            }
        } else {
            if (VideoEditActivity.this.b == null) {
                VideoEditActivity.this.b = new TimerTask() {
                    public void run() {
                        VideoEditActivity.this.d = VideoEditActivity.this.d + 1;
                        if (VideoEditActivity.this.d > 8) {
                            VideoEditActivity.this.smell.sendEmptyMessage(7);
                        }

                    }
                };
            }

            if (VideoEditActivity.this.c == null) {
                VideoEditActivity.this.c = new Timer();
                VideoEditActivity.this.c.schedule(VideoEditActivity.this.b, 0L, 500L);
            }
        }

        VideoEditActivity.this.d = 0;
        VideoEditActivity.this.Juliet.setVisibility(0);
    }

    protected void thing(boolean var1) {
        VideoEditActivity.this.setViewVisibility(id.rb_theme, false);
        if (var1) {
            if (VideoEditActivity.this.p.enableMV) {
                VideoEditActivity.this.be = id.rb_mv;
            } else if (!VideoEditActivity.this.p.isHideSoundTrack()) {
                VideoEditActivity.this.be = id.rb_music;
            } else {
                VideoEditActivity.this.be = -1;
            }

            VideoEditActivity.this.thiss.check(VideoEditActivity.this.be);
            if (VideoEditActivity.this.be == -1) {
                VideoEditActivity.this.darkness(15);
            } else {
                VideoEditActivity.this.darkness(VideoEditActivity.this.be);
            }
        }

    }

    private void call() {
        VideoEditActivity.this.thiss.check(VideoEditActivity.this.be);
        if (VideoEditActivity.this.be == -1) {
            VideoEditActivity.this.darkness(15);
        } else {
            VideoEditActivity.this.darkness(VideoEditActivity.this.be);
        }

    }

    private void From(boolean var1) {
        VideoEditActivity.this.t();
        VideoEditActivity.this.which.This(true);
        VideoEditActivity.this.Though.setText(VideoEditActivity.this.getString(string.music));
        if (null == VideoEditActivity.this.is) {
            VideoEditActivity.this.is = constt.This();
        }

        String var2 = VideoEditActivity.this.p.newMusicUrl;
        boolean var3 = true;
        if (TextUtils.isEmpty(var2)) {
            var3 = false;
            var2 = VideoEditActivity.this.p.musicUrl;
        }

        String var4 = VideoEditActivity.this.p.newCloudMusicUrl;
        boolean var5 = true;
        if (TextUtils.isEmpty(var4)) {
            var5 = false;
            var4 = VideoEditActivity.this.p.cloudMusicUrl;
        }

        VideoEditActivity.this.is.This(var3, VideoEditActivity.this.o.trailerDuration, var2, VideoEditActivity.this.p.voiceLayoutTpye, VideoEditActivity.this.y, var4, var5, VideoEditActivity.this.p.enableLocalMusic, VideoEditActivity.this.p.isHideDubbing(), VideoEditActivity.this.p.mCloudAuthorizationInfo);
        VideoEditActivity.this.This((forr) VideoEditActivity.this.is, true);
        if (!VideoEditActivity.this.I() && VideoEditActivity.this.G) {
            VideoEditActivity.this.This();
        }

        if (!var1 && VideoEditActivity.this.G) {
            VideoEditActivity.this.thing(0);
        }

    }

    private void The(boolean var1) {
        VideoEditActivity.this.t();
        VideoEditActivity.this.which.This(true);
        VideoEditActivity.this.Though.setText(VideoEditActivity.this.getString(string.sound_effect));
        if (null == VideoEditActivity.this.method) {
            VideoEditActivity.this.method = classs.This();
        }

        VideoEditActivity.this.This((forr) VideoEditActivity.this.method, true);
        if (!VideoEditActivity.this.I() && VideoEditActivity.this.G) {
            VideoEditActivity.this.This();
        }

        if (!var1 && VideoEditActivity.this.G) {
            VideoEditActivity.this.thing(0);
        }

    }

    private void Tempest(boolean var1) {
        VideoEditActivity.this.t();
        if (!VideoEditActivity.this.I()) {
            VideoEditActivity.this.This();
        }

        if (!var1) {
            VideoEditActivity.this.thing(0);
        }

        VideoEditActivity.this.Though.setText(string.theme);
    }

    private void V(boolean var1) {
        VideoEditActivity.this.t();
        if (null == VideoEditActivity.this.in) {
            boolean var2 = !TextUtils.isEmpty(VideoEditActivity.this.p.newMvUrl);
            VideoEditActivity.this.in = new breakk(var2, var2 ? VideoEditActivity.this.p.newMvUrl : VideoEditActivity.this.p.mvUrl, true);
        }

        VideoEditActivity.this.This((forr) VideoEditActivity.this.in, true);
        if (!VideoEditActivity.this.I()) {
            VideoEditActivity.this.This();
        }

        if (!var1) {
            VideoEditActivity.this.thing(0);
        }

        VideoEditActivity.this.Though.setText(VideoEditActivity.this.getString(string.mv));
    }

    @SuppressLint("WrongConstant")
    private void darkness(int var1) {
        boolean var2 = false;
        boolean var3 = VideoEditActivity.this.name;
        if (var1 != -1 && var1 != 15) {
            View var4 = VideoEditActivity.this.findViewById(var1);
            RadioButton var5 = null;
            if (null != var4 && var4 instanceof RadioButton) {
                var5 = (RadioButton) var4;
            }

            if (var5 != null) {
                var2 = var5.isChecked();
            }
        }

        VideoEditActivity.this.name = true;
        VideoEditActivity.this.Hamlet = false;
        VideoEditActivity.this.That = true;
        VideoEditActivity.this.which.This(true);
        VideoEditActivity.this.which.setVisibility(0);
        VideoEditActivity.this.i.setVisibility(0);
        if (var1 == 15) {
            if (VideoEditActivity.this.What == null) {
                VideoEditActivity.this.What = new catchh();
            }

            VideoEditActivity.this.This((forr) VideoEditActivity.this.What, true);
            VideoEditActivity.this.t();
            VideoEditActivity.this.This();
        } else if (var1 == id.rb_music) {
            VideoEditActivity.this.From(var3);
        } else if (var1 == id.rb_sound_effect) {
            VideoEditActivity.this.The(var3);
        } else if (var1 == id.rb_theme) {
            VideoEditActivity.this.Tempest(var3);
        } else if (var1 == id.rb_mv) {
            VideoEditActivity.this.V(var3);
        } else if (var1 != id.rb_audio && var1 != id.btnVoice2) {
            if (var1 == id.rb_word) {
                VideoEditActivity.this.Hamlet();
                VideoEditActivity.this.virtualVideoView.setAutoRepeat(false);
                VideoEditActivity.this.setRequestedOrientation(1);
                VideoEditActivity.this.That = false;
                VideoEditActivity.this.a_();
                VideoEditActivity.this.Juliet.setVisibility(4);
                VideoEditActivity.this.From.setVisibility(8);
                if (null == VideoEditActivity.this.madness) {
                    VideoEditActivity.this.madness = doublee.This(VideoEditActivity.this.p.subUrl, VideoEditActivity.this.p.fontUrl);
                }

                VideoEditActivity.this.madness.This(VideoEditActivity.this.N);
                VideoEditActivity.this.This((forr) VideoEditActivity.this.madness, false);
                VideoEditActivity.this.Though.setText(string.subtitle);
                VideoEditActivity.this.name = false;
                var1 = -1;
                VideoEditActivity.this.This = false;
            } else if (var1 == id.rb_filter) {
                VideoEditActivity.this.Hamlet();
                if (!TextUtils.isEmpty(VideoEditActivity.this.p.filterUrl)) {
                    if (null == VideoEditActivity.this.z) {
                        VideoEditActivity.this.z = charr.This(VideoEditActivity.this.p.filterUrl);
                    }

                    VideoEditActivity.this.This((forr) VideoEditActivity.this.z, true);
                } else if (VideoEditActivity.this.p.filterLayoutTpye == 3) {
                    if (null == VideoEditActivity.this.ii) {
                        VideoEditActivity.this.ii = gotoo.of();
                    }

                    VideoEditActivity.this.This((forr) VideoEditActivity.this.ii, true);
                    var1 = -1;
                } else {
                    if (VideoEditActivity.this.II == null) {
                        VideoEditActivity.this.II = casee.This();
                    }

                    if (VideoEditActivity.this.p.filterLayoutTpye == 2) {
                        VideoEditActivity.this.II.This(true);
                        VideoEditActivity.this.This((forr) VideoEditActivity.this.II, true);
                        var1 = -1;
                    } else {
                        VideoEditActivity.this.This((forr) VideoEditActivity.this.II, false);
                        var1 = -1;
                    }
                }

                VideoEditActivity.this.name = false;
                if (!VideoEditActivity.this.I()) {
                    VideoEditActivity.this.This();
                }

                if (!var3) {
                    VideoEditActivity.this.thing(0);
                }

                VideoEditActivity.this.Though.setText(string.filter);
            } else if (var1 == id.rb_sticker) {
                VideoEditActivity.this.Hamlet();
                VideoEditActivity.this.virtualVideoView.setAutoRepeat(false);
                VideoEditActivity.this.That = false;
                VideoEditActivity.this.Juliet.setVisibility(4);
                VideoEditActivity.this.a_();
                VideoEditActivity.this.From.setVisibility(8);
                if (null == VideoEditActivity.this.yet) {
                    VideoEditActivity.this.yet = whilee.This(VideoEditActivity.this.p.spUrl);
                }

                VideoEditActivity.this.yet.This(VideoEditActivity.this.we, VideoEditActivity.this.O);
                VideoEditActivity.this.This((forr) VideoEditActivity.this.yet, false);
                VideoEditActivity.this.Though.setText(string.special);
                VideoEditActivity.this.name = false;
                var1 = -1;
                VideoEditActivity.this.This = false;
            } else if (var1 == R.id.rb_effect) {
                VideoEditActivity.this.V.setVisibility(8);
                VideoEditActivity.this.i.setVisibility(8);
                VideoEditActivity.this.virtualVideoView.setAutoRepeat(false);
                VideoEditActivity.this.That = false;
                VideoEditActivity.this.Juliet.setVisibility(4);
                VideoEditActivity.this.a_();
                VideoEditActivity.this.From.setVisibility(8);
                if (null == VideoEditActivity.this.there) {
                    VideoEditActivity.this.there = com.rd.veuisdk.fragment.tryy.This(VideoEditActivity.this.p.getEffectUrl());
                }

                VideoEditActivity.this.This((forr) VideoEditActivity.this.there, false);
                VideoEditActivity.this.Though.setText(string.effect);
                VideoEditActivity.this.name = false;
                var1 = -1;
                VideoEditActivity.this.This = false;
            } else if (var1 == id.rb_partedit) {
//                //Log.d("Hidden","See and Okk");
                VideoEditActivity.this.t();
                VideoEditActivity.this.a_();
                Intent var7 = new Intent(VideoEditActivity.this, EditPreviewActivity.class);
                var7.putExtra("intent_extra_scene", VideoEditActivity.this.s);
                var7.putExtra("extra_media_proportion", VideoEditActivity.this.word);
                var7.putExtra("edit_proportion_status", VideoEditActivity.this.l);
                var7.putExtra("xpk_all_media_mute", VideoEditActivity.this.v.Tempest());
                VideoEditActivity.this.startActivityForResult(var7, 1);
                VideoEditActivity.this.overridePendingTransition(0, 0);
                var1 = -1;
            }
        } else {
            VideoEditActivity.this.Hamlet();
            VideoEditActivity.this.setRequestedOrientation(1);
            VideoEditActivity.this.Juliet.setVisibility(4);
            VideoEditActivity.this.That = false;
            VideoEditActivity.this.Hamlet = true;
            VideoEditActivity.this.a_();
            if (VideoEditActivity.this.t == null) {
                VideoEditActivity.this.t = new iff();
                LinearLayout var6 = (LinearLayout) VideoEditActivity.this.findViewById(R.id.llAudioFactor);
                VideoEditActivity.this.t.This(var6);
            }

            VideoEditActivity.this.t.thing(true);
            VideoEditActivity.this.This((forr) VideoEditActivity.this.t, false);
            VideoEditActivity.this.Though.setText(string.audio);
            VideoEditActivity.this.name = false;
            var1 = -1;
        }

        if (var1 != -1) {
            VideoEditActivity.this.This = true;
        }

        if (!VideoEditActivity.this.That) {
            VideoEditActivity.this.From.setVisibility(8);
            VideoEditActivity.this.which.This(false);
            VideoEditActivity.this.which.setVisibility(8);
        }

    }

    public void t() {
        VideoEditActivity.this.V.setCompoundDrawablesWithIntrinsicBounds(drawable.edit_back_button, 0, 0, 0);
        VideoEditActivity.this.i.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        VideoEditActivity.this.i.setText(string.export);
    }

    protected void Hamlet() {
        VideoEditActivity.this.i.setText("");
        VideoEditActivity.this.V.setCompoundDrawablesWithIntrinsicBounds(drawable.public_menu_cancel, 0, 0, 0);
        VideoEditActivity.this.i.setCompoundDrawablesWithIntrinsicBounds(0, 0, drawable.public_menu_sure, 0);
    }

    private void This(forr var1, boolean var2) {
        VideoEditActivity.this.This(var1, VideoEditActivity.this.This, var2);
    }

    private void This(forr var1) {
        VideoEditActivity.this.L = var1;
        if (VideoEditActivity.this.p.enableAutoRepeat && var1 != null && !(var1 instanceof iff)) {
            VideoEditActivity.this.virtualVideoView.setAutoRepeat(true);
        } else {
            VideoEditActivity.this.virtualVideoView.setAutoRepeat(false);
        }

    }

    private void This(final forr var1, boolean var2, final boolean var3) {
        if (VideoEditActivity.this.L == var1) {
            VideoEditActivity.this.This(var1);
        } else {
            VideoEditActivity.this.I(var1 instanceof casee || var1 instanceof com.rd.veuisdk.fragment.elsee || var1 instanceof iff || var1 instanceof doublee || var1 instanceof whilee || var1 instanceof com.rd.veuisdk.fragment.tryy);

            try {
                if (!var2) {
                    FragmentTransaction var4 = VideoEditActivity.this.getSupportFragmentManager().beginTransaction();
                    var4.replace(R.id.fl_fragment_container, var1);
                    var4.commit();
                    VideoEditActivity.this.This(var1);
                    VideoEditActivity.this.setViewVisibility(id.llEditorGroups, var3);
                } else {
                    Animation var6 = AnimationUtils.loadAnimation(VideoEditActivity.this, R.anim.editor_preview_slide_out);
                    VideoEditActivity.this.findViewById(R.id.rlEditorMenuAndSubLayout).startAnimation(var6);
                    var6.setAnimationListener(new AnimationListener() {
                        public void onAnimationStart(Animation var1x) {
                        }

                        public void onAnimationRepeat(Animation var1x) {
                        }

                        public void onAnimationEnd(Animation var1x) {
                            FragmentTransaction var2 = VideoEditActivity.this.getSupportFragmentManager().beginTransaction();
                            var2.replace(R.id.fl_fragment_container, var1);
                            var2.commit();
                            Animation var3x = AnimationUtils.loadAnimation(VideoEditActivity.this.getBaseContext(), R.anim.editor_preview_slide_in);
                            VideoEditActivity.this.findViewById(R.id.rlEditorMenuAndSubLayout).startAnimation(var3x);
                            VideoEditActivity.this.setViewVisibility(R.id.llEditorGroups, var3);
                            VideoEditActivity.this.This(var1);
                        }
                    });
                }
            } catch (Exception var5) {
                var5.printStackTrace();
            }

        }
    }

    @SuppressLint("WrongConstant")
    protected void thing(int var1, int var2) {
        VideoEditActivity.this.acknowledge.setAspectRatio((double) ((float) ((double) var1 + 0.0D) / (float) var2));
        elsee.This = (double) var1 / (double) var2;
        VideoEditActivity.this.acknowledge.post(new Runnable() {
            public void run() {
                com.rd.veuisdk.utils.casee.This((double) VideoEditActivity.this.acknowledge.getWidth(), (double) VideoEditActivity.this.acknowledge.getHeight());
            }
        });
        VideoEditActivity.this.acknowledge.setVisibility(0);
    }

    private void rose() {
        VideoEditActivity.this.P.clear();
        ArrayList var1 = elsee.This().From();
        boolean var2 = false;
        int var6;
        if (var1 != null && (var6 = var1.size()) > 0) {
            for (int var4 = 0; var4 < var6; ++var4) {
                StickerInfo var3 = (StickerInfo) var1.get(var4);
                if (null != var3) {
                    ArrayList var5 = var3.ii();
                    if (null != var5 && var5.size() > 0) {
                        VideoEditActivity.this.P.addAll(var5);
                    }
                }
            }
        }

    }

    private void This(List<Scene> var1) {
        var1.addAll(VideoEditActivity.this.s);
        if (null == VideoEditActivity.this.yet || !VideoEditActivity.this.yet.of()) {
            VideoEditActivity.this.rose();
        }

    }

    @SuppressLint("WrongConstant")
    private void By() {
        if (null != VideoEditActivity.this.t && VideoEditActivity.this.t.isVisible()) {
            VideoEditActivity.this.t.of();
            VideoEditActivity.this.t.thing(false);
            VideoEditActivity.this.findViewById(R.id.llAudioFactor).setVisibility(8);
        }

    }

    @SuppressLint("WrongConstant")
    protected void II() {
        if (VideoEditActivity.this.getSupportFragmentManager().getBackStackEntryCount() <= 0) {
            if (!VideoEditActivity.this.name) {
                int var1 = VideoEditActivity.this.thiss.getCheckedRadioButtonId();
                if (var1 == id.rb_music) {
                    if (null != VideoEditActivity.this.t) {
                        VideoEditActivity.this.t.thing(false);
                    }

                    VideoEditActivity.this.findViewById(id.llAudioFactor).setVisibility(8);
                } else if (var1 == id.rb_audio) {
                    if (null != VideoEditActivity.this.t) {
                        VideoEditActivity.this.t.thing(false);
                        VideoEditActivity.this.findViewById(R.id.llAudioFactor).setVisibility(8);
                    }
                } else if (var1 == id.rb_word) {
                    if (VideoEditActivity.this.madness.darkness()) {
                        if (VideoEditActivity.this.madness.of() == 1) {
                            VideoEditActivity.this.N.This();
                        }

                        return;
                    }
                } else if (var1 == id.rb_sticker) {
                    if (VideoEditActivity.this.yet.of()) {
                        VideoEditActivity.this.yet.thing();
                        VideoEditActivity.this.O.This();
                        return;
                    }
                } else if (var1 == id.rb_filter) {
                    if (null != VideoEditActivity.this.ii) {
                        VideoEditActivity.this.ii.This();
                    } else if (null != VideoEditActivity.this.z) {
                        VideoEditActivity.this.z.This();
                    } else if (null != VideoEditActivity.this.II) {
                        VideoEditActivity.this.v.This(VideoEditActivity.this.II.thing());
                        VideoEditActivity.this.v.thing(VideoEditActivity.this.II.of());
                        VideoEditActivity.this.v.This((VisualFilterConfig) null);
                    }

                    VideoEditActivity.this.This(VideoEditActivity.this.s, VideoEditActivity.this.v.This(), VideoEditActivity.this.v.thing(), VideoEditActivity.this.v.of());
                }

                VideoEditActivity.this.call();
            } else if (VideoEditActivity.this.o.exportVideoDuration != 0.0F && VideoEditActivity.this.o.exportVideoDuration < VideoEditActivity.this.virtualVideoView.getDuration()) {
                VideoEditActivity.this.onCreateDialog(2);
            } else {
                VideoEditActivity.this.smell();
            }
        }
    }

    private void any() {
        if (null != VideoEditActivity.this.Rr) {
            //Log.e("VideoEditActivity", "is exporting....");
        } else {
            VideoEditActivity.this.virtualVideoView.stop();
            VideoEditActivity.this.Rr = new com.rd.veuisdk.utils.gotoo(VideoEditActivity.this);
            VideoEditActivity.this.other();
        }
    }

    private void other() {
        ArrayList var1 = new ArrayList();
        VideoEditActivity.this.This((List) var1);
        ArrayList var2 = elsee.This().thisss();
        VideoEditActivity.this.S = new VideoEditActivity.doo();
        VideoEditActivity.this.S.This(VideoEditActivity.this.Rr.This(var1, VideoEditActivity.this.v, VideoEditActivity.this.p, var2, VideoEditActivity.this.P, elsee.This().Though(), elsee.This().V(), VideoEditActivity.this.o, (float) VideoEditActivity.this.virtualVideoView.getVideoWidth() / (float) VideoEditActivity.this.virtualVideoView.getVideoHeight(), VideoEditActivity.this.S, VideoEditActivity.this.Romeo, VideoEditActivity.this.ak));
    }

    private void word() {
        VideoEditActivity.this.smell = new Handler(VideoEditActivity.this.getMainLooper()) {
            @SuppressLint("WrongConstant")
            public void handleMessage(Message var1) {
                if (var1.what == 58) {
                    returnn.This();
                    if ((Boolean) var1.obj) {
                        Intent var2 = new Intent();
                        var2.putExtra("edit_result", VideoEditActivity.this.T);
                        Log.d("Hidden", " and " + " 1  1");

                        String mediaPath = VideoEditActivity.this.T;
                        if (mediaPath != null) {
                            File destinationFile = new com.snappily.utils.FileUtils().getRealPathOfFile(AppConfig.post_board_download_action_my_creation, new File(mediaPath).getName() + "", VideoEditActivity.this);

                            if (new com.snappily.utils.FileUtils().copyFileFromSourceToDestination(VideoEditActivity.this, new File(mediaPath), destinationFile, true)) {
                                SDKUtils.onVideoExport(VideoEditActivity.this, destinationFile.toString());
                                SDKUtils.onPlayVideo(VideoEditActivity.this, destinationFile.toString());

                                SQLiteDatabase uMyDatabase = DatabaseHelper.getInstance(VideoEditActivity.this).getWritableDatabase();
                                ContentValues row = new ContentValues();
                                row.put("publisher_name", "My Creation");
                                row.put("publisher_for_what", "");
                                row.put("data", mediaPath.toString());
                                row.put("message", "");
                                row.put("media_url",destinationFile.toString());
                                row.put("media_mime_type", "media_mime_type");
                                row.put("media_mime_type_int", "jpg");
                                row.put("time_stamp", new Date().toString());
                                row.put("width",250);
                                row.put("height", 250);
                                row.put("status",1);
                                row.put("type",1113);
                                uMyDatabase.insert("download", null, row);

                                DownloadCallBacks.onDownloadedListener.onDownloaded(1);

                            } else {
                                Log.d("Hidden", "Error 1");
                            }
                        } else {
                            Log.d("Hidden", "Error 2");
                        }

                        VideoEditActivity.this.setResult(-1, var2);
                    } else {
                        VideoEditActivity.this.setResult(0);
                    }

                    VideoEditActivity.this.finish();
                } else if (var1.what == 6) {
                    VideoEditActivity.this.ac = true;
                    VideoEditActivity.this.Y = returnn.This(VideoEditActivity.this, VideoEditActivity.this.getString(string.canceling), false, new OnCancelListener() {
                        public void onCancel(DialogInterface var1) {
                            VideoEditActivity.this.Y = null;
                            if (VideoEditActivity.this.ac) {
                                VideoEditActivity.this.finish();
                            }

                            VideoEditActivity.this.Rr = null;
                        }
                    });
                    VideoEditActivity.this.smell.postDelayed(new Runnable() {
                        public void run() {
                            if (null != VideoEditActivity.this.Y) {
                                VideoEditActivity.this.Y.setCancelable(true);
                            }

                        }
                    }, 5000L);
                } else if (var1.what == 55) {
                    VideoEditActivity.this.G = true;
                    VideoEditActivity.this.x = false;
                    VideoEditActivity.this.From.setVisibility(8);
                    VideoEditActivity.this.call();
                    VideoEditActivity.this.setViewVisibility(id.edit_video_layout, true);
                    VideoEditActivity.this.This(false);
                    VideoEditActivity.this.This();
                    VideoEditActivity.this.getWindow().clearFlags(128);
                } else if (var1.what == 7) {
                    if (VideoEditActivity.this.Juliet.getVisibility() == 0) {
                        VideoEditActivity.this.Juliet.setVisibility(4);
                        if (VideoEditActivity.this.j.getVisibility() != 0 && CoreUtils.hasIceCreamSandwich()) {
                            VideoEditActivity.this.m.setSystemUiVisibility(5894);
                        }
                    }
                } else if (var1.what == VideoEditActivity.this.aa) {
                    VideoEditActivity.this.recreate();
                } else if (var1.what == VideoEditActivity.this.ab) {
                    VideoEditActivity.this.This(false);
                    VideoEditActivity.this.This();
                }

            }
        };
    }

    private String I(int var1) {
        return com.rd.veuisdk.utils.charr.This((long) var1, true, true);
    }

    public void i() {
        returnn.This();
    }

    public VirtualVideoView Though() {
        return VideoEditActivity.this.virtualVideoView != null ? VideoEditActivity.this.virtualVideoView : null;
    }

    public VirtualVideo thisss() {
        return VideoEditActivity.this.r != null ? VideoEditActivity.this.r : null;
    }

    public FrameLayout be() {
        return VideoEditActivity.this.we;
    }

    private void would() {
        VideoEditActivity.this.ad = new VirtualVideo();
        Iterator var1 = VideoEditActivity.this.s.iterator();

        while (var1.hasNext()) {
            Scene var2 = (Scene) var1.next();
            VideoEditActivity.this.ad.addScene(var2);
        }

    }

    public VirtualVideo madness() {
        if (VideoEditActivity.this.ad == null) {
            VideoEditActivity.this.would();
        }

        return VideoEditActivity.this.ad;
    }

    protected void onActivityResult(int var1, int var2, Intent var3) {
        super.onActivityResult(var1, var2, var3);
        if (var1 == 1000) {
            if (null != VideoEditActivity.this.is) {
                VideoEditActivity.this.r.reset();
                if (var2 == -1) {
                    VideoEditActivity.this.virtualVideoView.reset();
                    VideoEditActivity.this.The = -1.0F;
                }

                VideoEditActivity.this.is.onActivityResult(var1, var2, var3);
            }
        } else if (var1 == 1) {
            VideoEditActivity.this.The = 0.0F;
            if (var2 == -1) {
                VideoEditActivity.this.virtualVideoView.reset();
                VideoEditActivity.this.other = true;
                VideoEditActivity.this.s.clear();
                if (var3.getBooleanExtra("extra_is_edit_part", false)) {
                    VideoEditActivity.this.I = true;
                }

                int var4 = var3.getIntExtra("extra_last_duration", 0);
                if (var4 < elsee.This().I() && null != VideoEditActivity.this.ak) {
                    VideoEditActivity.this.ak.clear();
                }

                if (var4 > 0) {
                    elsee.This().darkness(var4);
                }

                VideoEditActivity.this.word = var3.getFloatExtra("extra_media_proportion", 0.0F);
                int var5 = var3.getIntExtra("extra_player_width", 0);
                int var6 = var3.getIntExtra("extra_player_height", 0);
                boolean var7 = var5 != VideoEditActivity.this.ag || var6 != VideoEditActivity.this.ah;
                if (var7) {
                    com.rd.veuisdk.utils.casee.This((double) var5, (double) var6);
                    VideoEditActivity.this.of(com.rd.veuisdk.newww.iff.darkness().of());
                    VideoEditActivity.this.of(com.rd.veuisdk.newww.iff.darkness().thing());
                    if (null != VideoEditActivity.this.madness) {
                        VideoEditActivity.this.madness.This(var5, var6);
                    }
                }

                VideoEditActivity.this.s = var3.getParcelableArrayListExtra("intent_extra_scene");
                if ((VideoEditActivity.this.s.size() > 1 || ((MediaObject) ((Scene) VideoEditActivity.this.s.get(0)).getAllMedia().get(0)).getMediaType() != MediaType.MEDIA_VIDEO_TYPE) && null != VideoEditActivity.this.ak) {
                    for (int var8 = 0; var8 < VideoEditActivity.this.ak.size(); ++var8) {
                        EffectInfo var9 = (EffectInfo) VideoEditActivity.this.ak.get(var8);
                        EffectType var10 = var9.getEffectType();
                        if (null != var10 && var10.ordinal() >= EffectType.SLOW.ordinal() && var10.ordinal() <= EffectType.REVERSE.ordinal()) {
                            VideoEditActivity.this.ak.remove(var8);
                        }
                    }
                }

                VideoEditActivity.this.l = var3.getIntExtra("edit_proportion_status", 0);
                if (VideoEditActivity.this.ad != null) {
                    VideoEditActivity.this.ad.reset();
                    Iterator var11 = VideoEditActivity.this.s.iterator();

                    while (var11.hasNext()) {
                        Scene var12 = (Scene) var11.next();
                        VideoEditActivity.this.ad.addScene(var12);
                    }
                }

                VirtualVideo.getMediaObjectOutSize(VideoEditActivity.this.s, VideoEditActivity.this.word, VideoEditActivity.this.would);
                VideoEditActivity.this.virtualVideoView.setPreviewAspectRatio(VideoEditActivity.this.word);
                VideoEditActivity.this.thing(true);
                returnn.This(VideoEditActivity.this, VideoEditActivity.this.getString(string.isloading), false, (OnCancelListener) null);
                if (var7) {
                    VideoEditActivity.this.of(com.rd.veuisdk.newww.doo.darkness().This());
                    VideoEditActivity.this.of(com.rd.veuisdk.newww.doo.darkness().thing());
                    if (null != VideoEditActivity.this.yet) {
                        VideoEditActivity.this.yet.This(var5, var6, new com.rd.veuisdk.fragment.whilee.doo() {
                            public void This() {
                                VideoEditActivity.this.smell.sendEmptyMessage(VideoEditActivity.this.ab);
                            }
                        });
                    } else {
                        VideoEditActivity.this.smell.sendEmptyMessage(VideoEditActivity.this.ab);
                    }
                } else {
                    VideoEditActivity.this.smell.sendEmptyMessage(VideoEditActivity.this.ab);
                }
            } else {
                VideoEditActivity.this.thing(true);
                VideoEditActivity.this.This();
            }
        }

    }

    private void of(ArrayList<com.rd.veuisdk.model.floatt> var1) {
        if (null != var1 && var1.size() > 0) {
            Iterator var2 = var1.iterator();

            while (var2.hasNext()) {
                com.rd.veuisdk.model.floatt var3 = (com.rd.veuisdk.model.floatt) var2.next();
                String var4 = var3.I;
                if (!TextUtils.isEmpty(var4) && FileUtils.isExist(var4) && var3.mine) {
                    com.rd.veuisdk.utils.casee.thing(new File(var3.I), var3);
                }
            }
        }

    }

    public void of(int var1) {
    }

    public void This(AETemplateInfo var1) {
    }

    private void smell() {
        if (VideoEditActivity.this.o.useCustomExportGuide) {
            SdkEntryHandler.This().of(VideoEditActivity.this);
        } else if (VideoEditActivity.this.o.useExportVideoSizeDialog) {
            VideoEditActivity.this.virtualVideoView.stop();
            VideoEditActivity.this.ae = true;
            com.rd.veuisdk.utils.gotoo.This(VideoEditActivity.this, new com.rd.veuisdk.utils.gotoo.doo() {
                public void This(boolean var1) {
                    VideoEditActivity.this.Q = var1;
                    VideoEditActivity.this.any();
                }
            }, null != VideoEditActivity.this.w);
        } else {
            VideoEditActivity.this.any();
        }

    }

    @SuppressLint("WrongConstant")
    protected Dialog onCreateDialog(int var1) {
        Dialog var2 = null;
        String var3 = null;
        if (var1 == 1) {
            VideoEditActivity.this.setRequestedOrientation(1);
            var3 = VideoEditActivity.this.getString(string.quit_edit);
            var2 = returnn.This(VideoEditActivity.this, "", var3, VideoEditActivity.this.getString(string.cancel), new android.content.DialogInterface.OnClickListener() {
                public void onClick(DialogInterface var1, int var2) {
                }
            }, VideoEditActivity.this.getString(string.sure), new android.content.DialogInterface.OnClickListener() {
                public void onClick(DialogInterface var1, int var2) {
                    VideoEditActivity.this.setResult(0);
                    VideoEditActivity.this.finish();
                }
            });
        } else if (var1 == 2) {
            VideoEditActivity.this.setRequestedOrientation(1);
            var3 = VideoEditActivity.this.getString(R.string.export_duration_limit, new Object[]{(int) VideoEditActivity.this.o.exportVideoDuration});
            var2 = returnn.This(VideoEditActivity.this, "", var3, VideoEditActivity.this.getString(string.close), new android.content.DialogInterface.OnClickListener() {
                public void onClick(DialogInterface var1, int var2) {
                }
            }, VideoEditActivity.this.getString(string.continue_txt), new android.content.DialogInterface.OnClickListener() {
                public void onClick(DialogInterface var1, int var2) {
                    VideoEditActivity.this.smell();
                }
            });
        }

        return var2;
    }

    public boolean yet() {
        return VideoEditActivity.this.v.Tempest();
    }

    public void of(boolean var1) {
        VideoEditActivity.this.v.thing(var1);
        VirtualVideo var2;
        if (null != (var2 = VideoEditActivity.this.thisss())) {
            var2.removeMVMusic(var1);
        }

    }

    public floatt ii() {
        return VideoEditActivity.this.v;
    }

    public VirtualVideoView darkness() {
        return VideoEditActivity.this.virtualVideoView;
    }

    public ArrayList<EffectInfo> b_() {
        if (null == VideoEditActivity.this.ak) {
            VideoEditActivity.this.ak = new ArrayList();
        }

        return VideoEditActivity.this.ak;
    }

    public VirtualVideo From() {
        VirtualVideo var1 = new VirtualVideo();
        Iterator var2 = VideoEditActivity.this.s.iterator();

        while (var2.hasNext()) {
            Scene var3 = (Scene) var2.next();
            var1.addScene(var3);
        }

        return var1;
    }

    public void This(ArrayList<EffectInfo> var1) {
        boolean var2 = VideoEditActivity.this.virtualVideoView.isPlaying();
        if (var2) {
            VideoEditActivity.this.virtualVideoView.pause();
        }

        VideoEditActivity.this.ak = var1;
        VideoEditActivity.this.r.clearEffects(VideoEditActivity.this.virtualVideoView);
        com.rd.veuisdk.utils.gotoo.This(VideoEditActivity.this.r, VideoEditActivity.this.ak);
        VideoEditActivity.this.r.updateEffects(VideoEditActivity.this.virtualVideoView);
        if (var2) {
            VideoEditActivity.this.virtualVideoView.start();
        }

    }

    public void This(ArrayList<EffectInfo> var1, int var2) {
        boolean var3 = VideoEditActivity.this.virtualVideoView.isPlaying();
        if (var3) {
            VideoEditActivity.this.virtualVideoView.pause();
        }

        VideoEditActivity.this.ak = var1;
        VideoEditActivity.this.This(false);
        VideoEditActivity.this.thing(var2);
    }

    public void The() {
        VideoEditActivity.this.onBackPressed();
    }

    public void thing(ArrayList<EffectInfo> var1) {
        VideoEditActivity.this.ak = var1;
        VideoEditActivity.this.method();
    }

    public MediaObject Tempest() {
        MediaObject var1;
        return VideoEditActivity.this.s.size() == 1 && ((Scene) VideoEditActivity.this.s.get(0)).getAllMedia().size() == 1 && (var1 = (MediaObject) ((Scene) VideoEditActivity.this.s.get(0)).getAllMedia().get(0)).getMediaType() == MediaType.MEDIA_VIDEO_TYPE ? var1 : null;
    }

    public boolean V() {
        return true;
    }

    @Override
    public finall What() {
        return this.v;
    }

    private class doo implements ExportListener {
        private com.rd.veuisdk.ui.intt thing;
        private Dialog of;
        private boolean darkness;

        private doo() {
            this.thing = null;
            this.of = null;
            this.darkness = false;
        }

        public void This(String var1) {
            VideoEditActivity.this.T = var1;
        }

        public boolean onExporting(int var1, int var2) {
            if (null != this.thing) {
                this.thing.thing(var1);
                this.thing.This(var2);
            }

            return !this.darkness;
        }

        @SuppressLint("WrongConstant")
        public void onExportStart() {
            this.darkness = false;
            if (this.thing == null) {
                this.thing = returnn.This(VideoEditActivity.this, VideoEditActivity.this.getString(string.exporting), false, true, new OnCancelListener() {
                    public void onCancel(DialogInterface var1) {
                        doo.this.darkness = true;
                        VideoEditActivity.this.smell.obtainMessage(6).sendToTarget();
                    }
                });
                this.thing.setCanceledOnTouchOutside(false);
                this.thing.This(new com.rd.veuisdk.ui.intt.doo() {
                    public void This() {
                        doo.this.of = returnn.This(VideoEditActivity.this, "", VideoEditActivity.this.getString(string.cancel_export), VideoEditActivity.this.getString(string.no), new android.content.DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface var1, int var2) {
                            }
                        }, VideoEditActivity.this.getString(string.yes), new android.content.DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface var1, int var2) {
                                if (doo.this.thing != null) {
                                    doo.this.thing.cancel();
                                }
                            }
                        });
                    }
                });
                VideoEditActivity.this.setRequestedOrientation(1);
            }

            VideoEditActivity.this.getWindow().addFlags(128);
        }

        public void onExportEnd(int var1) {
            VideoEditActivity.this.ae = false;
            VideoEditActivity.this.ac = false;
            VideoEditActivity.this.getWindow().clearFlags(128);
            if (!VideoEditActivity.this.isFinishing()) {
                if (this.thing != null) {
                    this.thing.dismiss();
                    this.thing = null;
                }

                if (this.of != null) {
                    this.of.dismiss();
                    this.of.cancel();
                    this.of = null;
                }
            }

            if (var1 >= VirtualVideo.RESULT_SUCCESS) {
                VideoEditActivity.this.Rr = null;
                if (VideoEditActivity.this.By) {
                    SdkEntryHandler.This().thing(VideoEditActivity.this, VideoEditActivity.this.T);
                } else {
                    SdkEntryHandler.This().of(VideoEditActivity.this, VideoEditActivity.this.T);
                }

                if (VideoEditActivity.this.p.isEnableWizard()) {
                    VideoEditActivity.this.This(true, VideoEditActivity.this.T);
                } else {
                    if (!VideoEditActivity.this.Q) {
                        VideoEditActivity.this.darkness(true);
                    } else {
                        Intent var2 = new Intent();
                        var2.putExtra("edit_result", VideoEditActivity.this.T);
                        Log.d("Hidden", " and " + " 2  2");
                        VideoEditActivity.this.setResult(-1, var2);
                        VideoEditActivity.this.finish();
                    }

                    if (null != VideoEditActivity.this.w && VideoEditActivity.this.Q) {
                        SdkEntry.deleteDraft(VideoEditActivity.this, VideoEditActivity.this.w);
                    }
                }
            } else {
                (new File(VideoEditActivity.this.T)).delete();
                if (var1 != VirtualVideo.RESULT_EXPORT_CANCEL) {
                    String var3;
                    if (var1 == -2002) {
                        var3 = VideoEditActivity.this.getString(string.export_failed);
                        VideoEditActivity.this.onToast(var3);
                        var3 = VideoEditActivity.this.getString(string.export_failed_by_appverify);
                        com.rd.veuisdk.utils.thisss.thing(var3 + ",result:" + var1);
//                        //Log.e("VideoEditActivity", "onExportEnd:" + var3 + ",result:" + var1);
                        if (null != VideoEditActivity.this.Rr) {
                            VideoEditActivity.this.Rr = null;
                        }
                    } else {
                        if ((var1 == VirtualVideo.RESULT_CORE_ERROR_ENCODE_VIDEO || var1 == VirtualVideo.RESULT_CORE_ERROR_OPEN_VIDEO_ENCODER) && VideoEditActivity.this.Rr.This()) {
                            VideoEditActivity.this.Rr.This(false);
                            VideoEditActivity.this.other();
                            return;
                        }

                        if (null != VideoEditActivity.this.Rr) {
                            VideoEditActivity.this.Rr = null;
                        }

                        var3 = VideoEditActivity.this.getString(string.export_failed);
                        if (var1 == VirtualVideo.RESULT_CORE_ERROR_LOW_DISK) {
                            var3 = VideoEditActivity.this.getString(string.export_failed_no_free_space);
                        }

                        returnn.This(VideoEditActivity.this, (String) null, var3, 0);
                        com.rd.veuisdk.utils.thisss.thing(var3 + ",result:" + var1);
                        //Log.e("VideoEditActivity", var3 + ",result:" + var1);
                    }
                } else if (null != VideoEditActivity.this.Rr) {
                    VideoEditActivity.this.Rr = null;
                }

                VideoEditActivity.this.This(false);
                if (!VideoEditActivity.this.call) {
                    VideoEditActivity.this.This();
                }
            }

        }
    }
}
