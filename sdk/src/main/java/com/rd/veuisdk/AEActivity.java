package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.DialogInterface.OnCancelListener;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Build.VERSION;
import androidx.fragment.app.FragmentTransaction;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.Animation.AnimationListener;
import android.widget.FrameLayout;
import android.widget.ImageView;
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
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.VirtualVideoView;
import com.rd.vecore.VirtualVideo.OnInfoListener;
import com.rd.vecore.VirtualVideo.PreviewSizeCallBack;
import com.rd.vecore.VirtualVideo.Size;
import com.rd.vecore.VirtualVideoView.VideoViewListener;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.exception.InvalidStateException;
import com.rd.vecore.listener.ExportListener;
import com.rd.vecore.models.AEFragmentInfo;
import com.rd.vecore.models.BlendEffectObject;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.Trailer;
import com.rd.vecore.models.VideoConfig;
import com.rd.vecore.models.VisualFilterConfig;
import com.rd.vecore.models.Watermark;
import com.rd.vecore.models.caption.CaptionObject;
import com.rd.vecore.utils.AEFragmentUtils;
import com.rd.vecore.utils.AEFragmentUtils.AEFragmentListener;
import com.rd.veuisdk.R.anim;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.ae.model.AETemplateInfo;
import com.rd.veuisdk.ae.model.BackgroundMedia;
import com.rd.veuisdk.fragment.casee;
import com.rd.veuisdk.fragment.catchh;
import com.rd.veuisdk.fragment.charr;
import com.rd.veuisdk.fragment.doublee;
import com.rd.veuisdk.fragment.elsee;
import com.rd.veuisdk.fragment.floatt;
import com.rd.veuisdk.fragment.forr;
import com.rd.veuisdk.ifff.bytee;
import com.rd.veuisdk.ifff.gotoo;
import com.rd.veuisdk.manager.ExportConfiguration;
import com.rd.veuisdk.manager.TextWatermarkBuilder;
import com.rd.veuisdk.manager.UIConfiguration;
import com.rd.veuisdk.ui.ProgressView;
import com.rd.veuisdk.ui.RdSeekBar;
import com.rd.veuisdk.ui.intt;
import com.rd.veuisdk.ui.ProgressView.iff;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.switchh;
import com.rd.veuisdk.utils.throwss;
import com.rd.veuisdk.utils.voidd;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class AEActivity extends BaseActivity implements tryy {
    private final String darkness = "AEActivity";
    private final int I = 1;
    private RdSeekBar acknowledge;
    private ImageView mine;
    private float From;
    private boolean The;
    private ExtButton Tempest;
    private ExtButton V;
    private TextView i;
    private RadioGroup Though;
    private int thiss;
    private doublee be;
    private com.rd.veuisdk.fragment.doo madness;
    private floatt yet;
    private casee there;
    private catchh is;
    protected boolean This;
    public static int thing = 0;
    private ArrayList<MediaObject> method;
    private ArrayList<Scene> in;
    private SparseArray<com.rd.veuisdk.tryy.doo> t = new SparseArray();
    private boolean Hamlet = true;
    private boolean II = true;
    private ProgressView ii;
    private FrameLayout What;
    private boolean s;
    private int a;
    private boolean name;
    private PreviewFrameLayout That;
    private boolean which = true;
    private float we = 0.0F;
    private Size call;
    private Handler rose;
    private String By = null;
    private boolean any = false;
    private RotateRelativeLayout other;
    private TimerTask word;
    private Timer would;
    private int smell;
    private TextView as;
    private TextView sweet;
    private RelativeLayout Romeo;
    private String and = null;
    private boolean Juliet = false;
    private View b;
    private boolean c = false;
    private ExportConfiguration d = null;
    private UIConfiguration e = null;
    private VirtualVideoView f;
    private VirtualVideo g;
    private VirtualVideo h;
    private boolean j = false;
    private AETemplateInfo k;
    private boolean l = false;
    private Handler m = new Handler(Looper.getMainLooper());
    private Runnable n;
    private boolean o;
    private VisualFilterConfig p;
    private int q;
    private boolean r;
    private elsee u;
    private VideoViewListener v;
    private iff w;
    private com.rd.veuisdk.ui.ProgressView.doo x;
    private boolean y;
    private OnClickListener z;
    private int A;
    private forr B;
    private OnSeekBarChangeListener C;
    private com.rd.veuisdk.fragment.doublee.forr D;
    private boolean E;
    protected String of;
    private String F;
    private float G;
    private boolean H;
    private ExportListener J;
    private int K;
    private int L;
    private Dialog M;
    private int N;
    private int O;
    private int P;
    private boolean Q;
    private VirtualVideo R;
    private boolean S;
    private BroadcastReceiver T;
    private int U;
    private int W;
    private int X;
    private int Y;

    public AEActivity() {
        AEActivity.this.n = new Runnable() {
            public void run() {
                AEActivity.this.This(false);
                AEActivity.this.This();
            }
        };
        AEActivity.this.o = true;
        AEActivity.this.q = 0;
        AEActivity.this.r = true;
        AEActivity.this.v = new VideoViewListener() {
            private boolean thing = true;
            private boolean of = true;

            public void onPlayerPrepared() {
                AEActivity.this.U = AEActivity.this.f.getVideoWidth();
                AEActivity.this.W = AEActivity.this.f.getVideoHeight();
                int var1 = switchh.This(AEActivity.this.f.getDuration());
                if (!AEActivity.this.name) {
                    com.rd.veuisdk.elsee.This().darkness(var1);
                }

                if (this.thing && AEActivity.thing != 0) {
                    AEActivity.this.f.setFilterType(AEActivity.thing);
                    this.thing = false;
                }

                AEActivity.this.ii.This(var1);
                returnn.This();
                AEActivity.this.as.setText(AEActivity.this.acknowledge(var1));
                AEActivity.this.acknowledge.setMax(var1);
                int var2 = AEActivity.this.t.size();

                for (int var3 = 0; var3 < var2; ++var3) {
                    ((com.rd.veuisdk.tryy.doo) AEActivity.this.t.valueAt(var3)).This();
                }

                AEActivity.this.thing(AEActivity.this.f.getVideoWidth(), AEActivity.this.f.getVideoHeight());
                if (AEActivity.this.which) {
                    AEActivity.this.which = false;
                    AEActivity.this.thing(this.of);
                    this.of = false;
                }

                AEActivity.this.darkness(switchh.This(AEActivity.this.f.getCurrentPosition()));
                if (AEActivity.this.Though.getCheckedRadioButtonId() == id.rb_lottie) {
                    AEActivity.this.thing(0);
                    AEActivity.this.This();
                }

            }

            public boolean onPlayerError(int var1, int var2) {
                returnn.This();
                switchh.This(AEActivity.this, string.preview_error);
                return false;
            }

            @SuppressLint("WrongConstant")
            public void onPlayerCompletion() {
                if (null != AEActivity.this.be && !AEActivity.this.be.darkness() && !(AEActivity.this.B instanceof com.rd.veuisdk.fragment.iff)) {
                    AEActivity.this.mine.setImageResource(drawable.btn_play);
                    if (AEActivity.this.II) {
                        AEActivity.this.mine.setVisibility(0);
                    }

                    AEActivity.this.ii.thing(0);
                    AEActivity.this.acknowledge.setProgress(0);
                    AEActivity.this.darkness(0);
                    AEActivity.this.sweet.setText(AEActivity.this.acknowledge(0));
                    AEActivity.this.From = 0.0F;
                    AEActivity.this.f.seekTo(0.0F);
                }

                for (int var1 = 0; var1 < AEActivity.this.t.size(); ++var1) {
                    ((com.rd.veuisdk.tryy.doo) AEActivity.this.t.valueAt(var1)).thing();
                }

            }

            public void onGetCurrentPosition(float var1) {
                int var2 = switchh.This(var1);
                AEActivity.this.ii.thing(var2);
                AEActivity.this.acknowledge.setProgress(var2);
                AEActivity.this.From = var1;
                AEActivity.this.sweet.setText(AEActivity.this.acknowledge(var2));
                AEActivity.this.darkness(var2);
            }
        };
        AEActivity.this.w = new iff() {
            boolean This = false;

            public void This() {
                this.This = AEActivity.this.I();
                if (this.This) {
                    AEActivity.this.thing();
                }

            }

            public void This(int var1) {
                AEActivity.this.thing(var1);
                AEActivity.this.v.onGetCurrentPosition(switchh.This(AEActivity.this.of()));
            }

            public void thing() {
                if (this.This && !AEActivity.this.From()) {
                    AEActivity.this.This();
                }

            }

            public void of() {
                AEActivity.this.in();
            }

            public void thing(int var1) {
            }
        };
        AEActivity.this.x = new com.rd.veuisdk.ui.ProgressView.doo() {
            public void This(View var1, Rect var2) {
            }
        };
        AEActivity.this.y = true;
        AEActivity.this.z = new OnClickListener() {
            public void onClick(View var1) {
                int var2 = var1.getId();
                AEActivity.this.I(var2);
            }
        };
        AEActivity.this.A = 15;
        AEActivity.this.C = new OnSeekBarChangeListener() {
            private boolean thing;

            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                if (var3) {
                    AEActivity.this.w.This(var2);
                    AEActivity.this.smell = 0;
                }

            }

            public void onStartTrackingTouch(SeekBar var1) {
                if (AEActivity.this.f.isPlaying()) {
                    AEActivity.this.thing();
                    this.thing = true;
                } else {
                    this.thing = false;
                }

            }

            public void onStopTrackingTouch(SeekBar var1) {
                if (this.thing && !AEActivity.this.From()) {
                    AEActivity.this.This();
                }

            }
        };
        AEActivity.this.D = new com.rd.veuisdk.fragment.doublee.forr() {
            public void This() {
                AEActivity.this.darkness(true);
            }

            public void This(boolean var1) {
                AEActivity.this.This(var1 ? 0 : 4);
            }
        };
        AEActivity.this.H = false;
        AEActivity.this.J = new ExportListener() {
            private intt thing = null;
            private Dialog of = null;
            private boolean darkness = false;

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
                    this.thing = returnn.This(AEActivity.this, AEActivity.this.getString(string.exporting), false, true, new OnCancelListener() {
                        public void onCancel(DialogInterface var1) {
                            darkness = true;
                            AEActivity.this.rose.obtainMessage(6).sendToTarget();
                        }
                    });
                    this.thing.setCanceledOnTouchOutside(false);
                    this.thing.This(new com.rd.veuisdk.ui.intt.doo() {
                        public void This() {
                            of = returnn.This(AEActivity.this, "", AEActivity.this.getString(string.cancel_export), AEActivity.this.getString(string.no), new android.content.DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface var1, int var2) {
                                }
                            }, AEActivity.this.getString(string.yes), new android.content.DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface var1, int var2) {
                                    if (thing != null) {
                                        thing.cancel();
                                    }

                                }
                            });
                        }
                    });
                    AEActivity.this.setRequestedOrientation(1);
                }

                AEActivity.this.getWindow().addFlags(128);
            }

            public void onExportEnd(int var1) {
                AEActivity.this.l = false;
                if (null != AEActivity.this.h) {
                    AEActivity.this.h = null;
                }

                AEActivity.this.Q = false;
                AEActivity.this.getWindow().clearFlags(128);
                if (!AEActivity.this.isFinishing()) {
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
                    SdkEntryHandler.This().of(AEActivity.this, AEActivity.this.of);
                    Intent var2 = new Intent();
                    var2.putExtra("edit_result", AEActivity.this.of);
                    AEActivity.this.setResult(-1, var2);
                    AEActivity.this.finish();
                } else {
                    (new File(AEActivity.this.of)).delete();
                    if (var1 != VirtualVideo.RESULT_EXPORT_CANCEL) {
                        String var3;
                        if (var1 == -2002) {
                            var3 = AEActivity.this.getString(string.export_failed);
                            AEActivity.this.onToast(var3);
                            var3 = AEActivity.this.getString(string.export_failed_by_appverify);
                            com.rd.veuisdk.utils.thisss.thing(var3 + ",result:" + var1);
                            Log.e("AEActivity", "onExportEnd:" + var3 + ",result:" + var1);
                        } else {
                            if ((var1 == VirtualVideo.RESULT_CORE_ERROR_ENCODE_VIDEO || var1 == VirtualVideo.RESULT_CORE_ERROR_OPEN_VIDEO_ENCODER) && AEActivity.this.E) {
                                AEActivity.this.E = false;
                                AEActivity.this.II();
                                return;
                            }

                            var3 = AEActivity.this.getString(string.export_failed);
                            if (var1 == VirtualVideo.RESULT_CORE_ERROR_LOW_DISK) {
                                var3 = AEActivity.this.getString(string.export_failed_no_free_space);
                            }

                            returnn.This(AEActivity.this, (String) null, var3, 0);
                            com.rd.veuisdk.utils.thisss.thing(var3 + ",result:" + var1);
                            Log.e("AEActivity", var3 + ",result:" + var1);
                        }
                    }

                    AEActivity.this.This(false);
                    if (!AEActivity.this.s) {
                        AEActivity.this.This();
                    }
                }

            }
        };
        AEActivity.this.K = 6;
        AEActivity.this.L = 55;
        AEActivity.this.N = 7;
        AEActivity.this.O = 21;
        AEActivity.this.P = 22;
        AEActivity.this.Q = true;
        AEActivity.this.S = true;
        AEActivity.this.T = new BroadcastReceiver() {
            public void onReceive(Context var1, Intent var2) {
                String var3 = var2.getAction();
                if (!TextUtils.equals(var3, "action_show_right_btn") && TextUtils.equals(var3, "msg_export")) {
                    AEActivity.this.S = var2.getBooleanExtra("export_with_watermark", true);
                    AEActivity.this.Hamlet();
                }

            }
        };
        AEActivity.this.U = 0;
        AEActivity.this.W = 0;
        AEActivity.this.X = 1;
        AEActivity.this.Y = 2;
    }

    @SuppressLint({"NewApi"})
    protected void onCreate(Bundle var1) {
        AEActivity.this.c = true;
        bytee.This().This(AEActivity.this);
        com.rd.veuisdk.ifff.intt.This().This(AEActivity.this);
        AEActivity.this.d = SdkEntry.getSdkService().thing();
        AEActivity.this.e = SdkEntry.getSdkService().of();
        super.onCreate(var1);
        AEActivity.this.setContentView(layout.activity_lottie_layout);
        com.rd.veuisdk.utils.intt.thing(AEActivity.this);
        AEActivity.this.ii();
        if (VERSION.SDK_INT >= 23) {
            int var2 = AEActivity.this.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE");
            ArrayList var3 = new ArrayList();
            if (var2 != 0) {
                var3.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }

            if (!var3.isEmpty()) {
                AEActivity.this.requestPermissions((String[]) var3.toArray(new String[var3.size()]), 1);
            } else {
                AEActivity.this.there();
            }
        } else {
            AEActivity.this.there();
        }

    }

    public void This(int var1) {
        AEActivity.this.V.setVisibility(var1);
    }

    public void onRequestPermissionsResult(int var1, String[] var2, int[] var3) {
        switch (var1) {
            case 1:
                for (int var4 = 0; var4 < var2.length; ++var4) {
                    if (var3[var4] == 0) {
                        AEActivity.this.there();
                    } else {
                        returnn.This(AEActivity.this, (String) null, AEActivity.this.getString(string.un_allow_video_photo), 0);
                        AEActivity.this.finish();
                    }
                }

                return;
            default:
                super.onRequestPermissionsResult(var1, var2, var3);
        }
    }

    @SuppressLint("ResourceType")
    private void there() {
        Intent var1 = AEActivity.this.getIntent();
        AEActivity.this.in = var1.getParcelableArrayListExtra("intent_extra_scene");
        AEActivity.this.j = var1.getBooleanExtra("intent_ae_support_video", false);
        AEActivity.this.method = new ArrayList();
        Iterator var2 = AEActivity.this.in.iterator();

        while (var2.hasNext()) {
            Scene var3 = (Scene) var2.next();
            AEActivity.this.method.add(var3.getAllMedia().get(0));
        }

        AEActivity.this.and = AEActivity.this.d.saveDir;
        AEActivity.this.G = AEActivity.this.d.exportVideoDuration;
        AEActivity.this.b = AEActivity.this.findViewById(16908290);
        AEActivity.this.any = true;
        com.rd.veuisdk.ifff.elsee.This().This(AEActivity.this);
        gotoo.This().This(AEActivity.this);
        AEActivity.this.By = AEActivity.this.getIntent().getStringExtra("temp_file");
        AEActivity.this.method();
        int var4 = AEActivity.this.is();
        com.rd.veuisdk.elsee.This().I(var4);
        com.rd.veuisdk.elsee.This().darkness(var4);
        AEActivity.this.f.setPreviewAspectRatio(AEActivity.this.we);
        AEActivity.this.call = new Size(0, 0);
        VirtualVideo.getMediaObjectOutSize(AEActivity.this.in, AEActivity.this.we, AEActivity.this.call);
        IntentFilter var5 = new IntentFilter();
        var5.addAction("action_show_right_btn");
        var5.addAction("msg_export");
        AEActivity.this.registerReceiver(AEActivity.this.T, var5);
        AEActivity.this.m.removeCallbacks(AEActivity.this.n);
        AEActivity.this.m.postDelayed(AEActivity.this.n, 500L);
    }

    protected void onPause() {
        super.onPause();
        AEActivity.this.s = true;
        if (AEActivity.this.f != null) {
            AEActivity.this.From = AEActivity.this.f.getCurrentPosition();
            AEActivity.this.The = AEActivity.this.f.isPlaying();
            if (AEActivity.this.The) {
                AEActivity.this.thing();
            }
        }

    }

    protected void onResume() {
        super.onResume();
        AEActivity.this.s = false;
        if (AEActivity.this.f != null) {
            if (AEActivity.this.From > 0.0F) {
                AEActivity.this.f.seekTo(AEActivity.this.From);
                AEActivity.this.From = -1.0F;
                if (!AEActivity.this.From() && AEActivity.this.The && !AEActivity.this.l) {
                    AEActivity.this.This();
                }
            } else {
                AEActivity.this.f.seekTo(0.0F);
            }
        }

    }

    protected void onDestroy() {
        returnn.This();
        if (!AEActivity.this.any) {
            super.onDestroy();
        } else {
            AEActivity.this.unregisterReceiver(AEActivity.this.T);
            if (null != AEActivity.this.f) {
                AEActivity.this.f.cleanUp();
                AEActivity.this.f = null;
            }

            if (AEActivity.this.R != null) {
                AEActivity.this.R.release();
                AEActivity.this.R = null;
            }

            com.rd.veuisdk.newww.iff.darkness().acknowledge();
            com.rd.veuisdk.elsee.This().Tempest();
            if (!AEActivity.this.e.isEnableWizard()) {
                importt.darkness("reverse");
                if (!TextUtils.isEmpty(AEActivity.this.By)) {
                    try {
                        (new File(AEActivity.this.By)).delete();
                    } catch (Exception var3) {
                        var3.printStackTrace();
                    }

                    AEActivity.this.By = null;
                }
            }

            if (!TextUtils.isEmpty(AEActivity.this.F)) {
                try {
                    (new File(AEActivity.this.F)).delete();
                } catch (Exception var2) {
                    var2.printStackTrace();
                }

                AEActivity.this.F = null;
            }

            if (null != AEActivity.this.word) {
                AEActivity.this.word.cancel();
                AEActivity.this.word = null;
            }

            if (null != AEActivity.this.would) {
                AEActivity.this.would.cancel();
                AEActivity.this.would = null;
            }

            com.rd.veuisdk.newww.forr.This();
            com.rd.veuisdk.ifff.elsee.This().of();
            gotoo.This().of();
            com.rd.veuisdk.elsee.This().This(0);
            com.rd.veuisdk.ifff.intt.This().thing();
            super.onDestroy();
            AEActivity.this.be = null;
        }
    }

    private void This(boolean var1, boolean var2, List<Scene> var3) {
        AEActivity.this.name = var2;
        if (var1) {
            if (AEActivity.this.f.isPlaying()) {
                AEActivity.this.f.pause();
            }

            AEActivity.this.g.updateMusic(AEActivity.this.f);
        } else {
            if (AEActivity.this.f == null) {
                return;
            }

            float var4 = (float) AEActivity.this.f.getWidth() / (float) AEActivity.this.f.getHeight();
            AEActivity.this.f.reset();
            AEActivity.this.g.reset();
            if (AEActivity.this.name) {
                AEActivity.this.f.setPreviewAspectRatio(var4);
            }

            ArrayList var5 = new ArrayList();
            if (var3 != null && var3.size() > 0) {
                var5.addAll(var3);
            } else {
                if (AEActivity.this.o) {
                    AEActivity.this.o = false;
                    returnn.This(AEActivity.this, AEActivity.this.getString(string.isloading), false, (OnCancelListener) null);
                }

                AEActivity.this.This((List) var5);
            }

            AEActivity.this.acknowledge.This((int[]) null);
            Iterator var6 = var5.iterator();

            while (var6.hasNext()) {
                Scene var7 = (Scene) var6.next();
                AEActivity.this.g.addScene(var7);
            }

            AEActivity.this.f.setPreviewAspectRatio(0.0F);
            if (AEActivity.this.k != null && AEActivity.this.k.The() != null) {
                try {
                    AEActivity.this.g.addMusic(AEActivity.this.k.Though());
                } catch (InvalidArgumentException var11) {
                }

                var6 = AEActivity.this.k.thisss().iterator();

                while (var6.hasNext()) {
                    BackgroundMedia var13 = (BackgroundMedia) var6.next();
                    MediaObject var8 = var13.This();
                    if (var8 != null) {
                        AEActivity.this.g.addBackgroundMedia(var8);
                    }
                }

                var6 = AEActivity.this.k.acknowledge().iterator();

                while (var6.hasNext()) {
                    BlendEffectObject var15 = (BlendEffectObject) var6.next();
                    AEActivity.this.g.addMVEffect(var15);
                    if (!var15.isSameMediaPath()) {
                        AEActivity.this.f.setSWDecoderSize(522240);
                    }
                }

                AEActivity.this.g.addAEFragment(AEActivity.this.k.The());
                float var12 = (float) AEActivity.this.k.The().getWidth() / (float) AEActivity.this.k.The().getHeight();
                AEActivity.this.f.setPreviewAspectRatio(var12);
            } else {
                AEActivity.this.g.setMV(AEActivity.this.a);
            }

            AEActivity.this.g.setEnableTitlingAndSpEffectOuter(AEActivity.this.e.enableTitlingAndSpecialEffectOuter);
            AEActivity.this.g.removeMVMusic(AEActivity.this.H);
            if (null != AEActivity.this.p) {
                try {
                    AEActivity.this.g.changeFilter(AEActivity.this.p);
                } catch (InvalidArgumentException var10) {
                    var10.printStackTrace();
                }
            } else {
                AEActivity.this.g.changeFilter(thing);
            }

            if (AEActivity.this.k != null && AEActivity.this.k.The() != null) {
                AEFragmentInfo var14 = AEActivity.this.k.The();
                float var16 = (float) var14.getWidth() / ((float) var14.getHeight() + 0.0F);
                Size var17 = new Size(AEActivity.this.f.getPreviewMaxWH(), 0);
                AEActivity.this.g.getMediaObjectOutSize(var16, var17);
                AEActivity.this.That.setAspectRatio((double) var16);
                AEActivity.this.This(AEActivity.this.g, var17);
            } else {
                try {
                    AEActivity.this.g.asyncGetPreviewSize(AEActivity.this.f, new PreviewSizeCallBack() {
                        public void onPreivewSize(Size var1) {
                            if (null != var1) {
                                AEActivity.this.That.setAspectRatio((double) ((float) var1.width / (float) var1.height));
                            }

                            AEActivity.this.This(AEActivity.this.g, var1);
                        }
                    });
                } catch (InvalidArgumentException var9) {
                    var9.printStackTrace();
                    AEActivity.this.This((VirtualVideo) AEActivity.this.g, (Size) null);
                }
            }
        }

    }

    private void This(VirtualVideo var1, Size var2) {
        if (null != var2) {
            int var3 = var2.width;
            int var4 = var2.height;
            boolean var5 = var3 != AEActivity.this.U || var4 != AEActivity.this.W;
            if (var5) {
                com.rd.veuisdk.utils.casee.This((double) var3, (double) var4);
                AEActivity.this.This(com.rd.veuisdk.newww.iff.darkness().of());
                AEActivity.this.This(com.rd.veuisdk.newww.iff.darkness().thing());
                if (null != AEActivity.this.be) {
                    AEActivity.this.be.This(var3, var4);
                }
            }
        }

        AEActivity.this.This(AEActivity.this.g);

        try {
            var1.build(AEActivity.this.f);
        } catch (InvalidStateException var6) {
            var6.printStackTrace();
        }

    }

    private void This(VirtualVideo var1) {
        ArrayList var2 = com.rd.veuisdk.elsee.This().thisss();
        if (null != var2) {
            int var3 = var2.size();

            for (int var4 = 0; var4 < var3; ++var4) {
                CaptionObject var5 = (CaptionObject) var2.get(var4);
                var1.addCaption(var5);
            }
        }

    }

    public void This(boolean var1) {
        AEActivity.this.This(var1, false, (List) null);
    }

    public void This() {
        if (AEActivity.this.f != null) {
            AEActivity.this.f.start();
            AEActivity.this.mine.setImageResource(drawable.btn_pause);
            boolean var1 = false;
            int var2 = AEActivity.this.Though.getCheckedRadioButtonId();
            if (var2 == id.rb_word) {
                if (null != AEActivity.this.be) {
                    AEActivity.this.be.of(drawable.edit_music_pause);
                }
            } else if (AEActivity.this.II) {
                throwss.This(AEActivity.this, AEActivity.this.mine);
            }

        }
    }

    @SuppressLint("WrongConstant")
    public void thing() {
        if (AEActivity.this.f.isPlaying()) {
            AEActivity.this.f.pause();
        }

        boolean var1 = false;
        int var2 = AEActivity.this.Though.getCheckedRadioButtonId();
        if (var2 == id.rb_word) {
            AEActivity.this.be.of(drawable.edit_music_play);
        } else {
            AEActivity.this.mine.clearAnimation();
            AEActivity.this.mine.setImageResource(drawable.btn_play);
            if (AEActivity.this.II) {
                AEActivity.this.mine.setVisibility(0);
            }
        }

    }

    public void thing(int var1) {
        AEActivity.this.f.seekTo(switchh.This(var1));
        AEActivity.this.acknowledge.setProgress(var1);
        AEActivity.this.ii.thing(var1);
        AEActivity.this.sweet.setText(AEActivity.this.acknowledge(var1));
    }

    public int of() {
        return null != AEActivity.this.f ? switchh.This(AEActivity.this.f.getCurrentPosition()) : 0;
    }

    @SuppressLint("WrongConstant")
    public void a_() {
        AEActivity.this.f.stop();
        AEActivity.this.acknowledge.setProgress(0);
        AEActivity.this.From = -1.0F;
        if (AEActivity.this.Though.getCheckedRadioButtonId() == id.rb_word && null != AEActivity.this.be) {
            AEActivity.this.be.of(drawable.edit_music_play);
        }

        AEActivity.this.mine.clearAnimation();
        AEActivity.this.mine.setImageResource(drawable.btn_play);
        if (AEActivity.this.II) {
            AEActivity.this.mine.setVisibility(0);
        }

    }

    public boolean I() {
        return AEActivity.this.f != null && AEActivity.this.f.isPlaying();
    }

    public void This(int var1, int var2) {
        if (AEActivity.this.f != null) {
            if (!AEActivity.this.f.isPlaying()) {
                AEActivity.this.This();
            }

            AEActivity.this.g.changeFilter(var2);
        }

    }

    public void This(VisualFilterConfig var1, int var2) {
        AEActivity.this.q = var2;
        if (AEActivity.this.f != null) {
            if (!AEActivity.this.f.isPlaying()) {
                AEActivity.this.This();
            }

            try {
                AEActivity.this.g.changeFilter(var1);
            } catch (InvalidArgumentException var4) {
                var4.printStackTrace();
            }
        }

    }

    public int acknowledge() {
        return AEActivity.this.q;
    }

    public int mine() {
        return null == AEActivity.this.f ? 1 : switchh.This(AEActivity.this.f.getDuration());
    }

    public void This(com.rd.veuisdk.tryy.doo var1) {
        AEActivity.this.t.append(var1.hashCode(), var1);
    }

    public void thing(com.rd.veuisdk.tryy.doo var1) {
        AEActivity.this.t.remove(var1.hashCode());
    }

    private int is() {
        int var1 = 0;

        for (int var2 = 0; var2 < AEActivity.this.method.size(); ++var2) {
            var1 += switchh.This(((MediaObject) AEActivity.this.method.get(var2)).getDuration());
        }

        return var1;
    }

    private void darkness(boolean var1) {
        AEActivity.this.y = false;
        AEActivity.this.a_();
        returnn.This(AEActivity.this, AEActivity.this.getString(string.isloading), false, (OnCancelListener) null).show();
        AEActivity.this.getWindow().addFlags(128);
        if (var1) {
            AEActivity.this.rose.sendEmptyMessage(55);
        }

    }

    public void onBackPressed() {
        int var1 = AEActivity.this.Though.getCheckedRadioButtonId();
        if (var1 == id.rb_word) {
            int var2 = AEActivity.this.be.thing();
            if (var2 == 1) {
                AEActivity.this.D.This();
            }

        } else if (var1 == id.rb_filter) {
            AEActivity.this.This(false);
            AEActivity.this.t();
        } else {
            com.rd.veuisdk.elsee.This().This(com.rd.veuisdk.elsee.This);
            AEActivity.this.onCreateDialog(1).show();
        }
    }

    private void method() {
        AEActivity.this.That = (PreviewFrameLayout) AEActivity.this.findViewById(id.rlPreviewLayout);
        PreviewFrameLayout var1 = (PreviewFrameLayout) AEActivity.this.findViewById(id.rlPreviewParentLayout);
        AEActivity.this.r = true;
        var1.setOnSizeChangedListener(new PreviewFrameLayout.OnSizeChangedListener() {
            public void onSizeChanged(int var1, int var2) {
                if (AEActivity.this.r) {
                    AEActivity.this.r = false;
                    AEActivity.this.That.setAspectRatio(1.0D);
                }

            }
        });
        var1.setAspectRatio((double) com.rd.veuisdk.utils.intt.This);
        AEActivity.this.i = (TextView) AEActivity.this.findViewById(id.tvTitle);
        AEActivity.this.i.setText(string.priview_title);
        AEActivity.this.Though = (RadioGroup) AEActivity.this.findViewById(id.edit_groups);
        AEActivity.this.findViewById(id.rb_word).setOnClickListener(AEActivity.this.z);
        AEActivity.this.findViewById(id.rb_filter).setOnClickListener(AEActivity.this.z);
        AEActivity.this.findViewById(id.rb_partedit).setOnClickListener(AEActivity.this.z);
        AEActivity.this.findViewById(id.rb_lottie).setOnClickListener(AEActivity.this.z);
        AEActivity.this.findViewById(id.rb_word).measure(0, 0);
        AEActivity.this.Romeo = (RelativeLayout) AEActivity.this.findViewById(id.titlebar_layout);
        AEActivity.this.Tempest = (ExtButton) AEActivity.this.findViewById(id.btnLeft);
        AEActivity.this.Tempest.setCompoundDrawablesWithIntrinsicBounds(drawable.public_menu_cancel, 0, 0, 0);
        AEActivity.this.Tempest.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                AEActivity.this.onBackPressed();
            }
        });
        AEActivity.this.Tempest.setPadding(25, 0, 0, 0);
        AEActivity.this.V = (ExtButton) AEActivity.this.findViewById(id.btnRight);
        AEActivity.this.This(0);
        AEActivity.this.V.setText(string.export);
        AEActivity.this.V.setTextColor(AEActivity.this.getResources().getColor(color.main_orange));
        AEActivity.this.V.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                AEActivity.this.V();
            }
        });
        AEActivity.this.other = (RotateRelativeLayout) AEActivity.this.findViewById(id.rlPlayerBottomMenu);
        AEActivity.this.sweet = (TextView) AEActivity.this.findViewById(id.tvCurTime);
        AEActivity.this.as = (TextView) AEActivity.this.findViewById(id.tvTotalTime);
        AEActivity.this.as.measure(0, 0);
        int var2 = AEActivity.this.as.getMeasuredWidth();
        AEActivity.this.sweet.setWidth(var2 + CoreUtils.dpToPixel(5.0F));
        AEActivity.this.What = (FrameLayout) AEActivity.this.findViewById(id.linear_words);
        AEActivity.this.ii = (ProgressView) AEActivity.this.findViewById(id.progressView);
        AEActivity.this.ii.This(true);
        AEActivity.this.ii.This(AEActivity.this.w);
        AEActivity.this.ii.This(AEActivity.this.x);
        AEActivity.this.The();
        AEActivity.this.mine = (ImageView) AEActivity.this.findViewById(id.ivPlayerState);
        AEActivity.this.acknowledge = (RdSeekBar) AEActivity.this.findViewById(id.sbEditor);
        AEActivity.this.acknowledge.setOnSeekBarChangeListener(AEActivity.this.C);
        AEActivity.this.acknowledge.setMax(100);
        AEActivity.this.From = -1.0F;
        AEActivity.this.g = new VirtualVideo();
        AEActivity.this.f = (VirtualVideoView) AEActivity.this.findViewById(id.epvPreview);
        AEActivity.this.f.setOnPlaybackListener(AEActivity.this.v);
        AEActivity.this.f.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                if (null != AEActivity.this.be && !AEActivity.this.be.darkness() && AEActivity.this.II) {
                    AEActivity.this.in();
                }

            }
        });
        AEActivity.this.f.setOnInfoListener(new OnInfoListener() {
            @SuppressLint("WrongConstant")
            public boolean onInfo(int var1, int var2, Object var3) {
                if (var1 == 2) {
                    if (AEActivity.this.c) {
                        AEActivity.this.setRequestedOrientation(1);
                        AEActivity.this.c = false;
                    }
                } else if (var1 == VirtualVideo.INFO_WHAT_GET_VIDEO_HIGHTLIGHTS && var3 != null) {
                    int[] var4 = (int[]) ((int[]) var3);
                    AEActivity.this.acknowledge.This(var4);
                }

                return false;
            }
        });
    }

    private void darkness(int var1) {
        for (int var2 = 0; var2 < AEActivity.this.t.size(); ++var2) {
            ((com.rd.veuisdk.tryy.doo) AEActivity.this.t.valueAt(var2)).This(var1, switchh.This(AEActivity.this.f.getDuration()));
        }

    }

    protected boolean From() {
        return AEActivity.this.Though.getCheckedRadioButtonId() == id.rb_theme;
    }

    @SuppressLint("WrongConstant")
    private void in() {
        if (AEActivity.this.other.getVisibility() == 0) {
            if (AEActivity.this.I()) {
                AEActivity.this.thing();
                if (AEActivity.this.From()) {
                    AEActivity.this.v.onGetCurrentPosition(switchh.This(AEActivity.this.of()));
                }
            } else {
                AEActivity.this.This();
            }
        } else {
            if (AEActivity.this.word == null) {
                AEActivity.this.word = new TimerTask() {
                    public void run() {
                        AEActivity.this.smell = AEActivity.this.smell + 1;
                        if (AEActivity.this.smell > 8) {
                            AEActivity.this.rose.sendEmptyMessage(7);
                        }

                    }
                };
            }

            if (AEActivity.this.would == null) {
                AEActivity.this.would = new Timer();
                AEActivity.this.would.schedule(AEActivity.this.word, 0L, 500L);
            }
        }

        AEActivity.this.smell = 0;
        AEActivity.this.other.setVisibility(0);
    }

    protected void thing(boolean var1) {
        if (var1) {
            AEActivity.this.thiss = id.rb_lottie;
            AEActivity.this.Though.check(AEActivity.this.thiss);
            if (AEActivity.this.thiss == -1) {
                AEActivity.this.I(15);
            } else {
                AEActivity.this.I(AEActivity.this.thiss);
            }
        }

    }

    private void t() {
        AEActivity.this.Though.check(AEActivity.this.thiss);
        if (AEActivity.this.thiss == -1) {
            AEActivity.this.I(15);
        } else {
            AEActivity.this.I(AEActivity.this.thiss);
        }

    }

    private void I(boolean var1) {
        AEActivity.this.The();
        if (AEActivity.this.madness == null) {
            AEActivity.this.madness = new com.rd.veuisdk.fragment.doo(AEActivity.this.e.lottieUrl, true, AEActivity.this.j);
        }

        AEActivity.this.This((forr) AEActivity.this.madness, true);
        if (!AEActivity.this.I()) {
            AEActivity.this.This();
        }

        if (!var1) {
            AEActivity.this.thing(0);
        }

        AEActivity.this.i.setText(AEActivity.this.getString(string.temp));
    }

    private void acknowledge(boolean var1) {
        AEActivity.this.The();
        if (AEActivity.this.yet == null) {
            AEActivity.this.yet = new floatt();
            AEActivity.this.yet.This(AEActivity.this.findViewById(id.mroot_priview_layout));
            AEActivity.this.yet.This(AEActivity.this.e);
            AEActivity.this.yet.This(AEActivity.this.in);
        }

        AEActivity.this.This((forr) AEActivity.this.yet, true);
        if (!AEActivity.this.I()) {
            AEActivity.this.This();
        }

        if (!var1) {
            AEActivity.this.thing(0);
        }

        AEActivity.this.i.setText(AEActivity.this.getString(string.partedit));
    }

    @SuppressLint("WrongConstant")
    private void I(int var1) {
        boolean var2 = false;
        boolean var3 = AEActivity.this.Hamlet;
        if (var1 != -1 && var1 != 15) {
            View var4 = AEActivity.this.findViewById(var1);
            RadioButton var5 = null;
            if (null != var4 && var4 instanceof RadioButton) {
                var5 = (RadioButton) var4;
            }

            if (var5 != null) {
                var2 = var5.isChecked();
            }
        }

        AEActivity.this.Hamlet = true;
        AEActivity.this.II = true;
        AEActivity.this.ii.This(true);
        AEActivity.this.ii.setVisibility(0);
        AEActivity.this.This(0);
        if (var1 == 15) {
            if (AEActivity.this.is == null) {
                AEActivity.this.is = new catchh();
            }

            AEActivity.this.This((forr) AEActivity.this.is, true);
            AEActivity.this.The();
            AEActivity.this.This();
        } else if (var1 == id.rb_lottie) {
            AEActivity.this.I(var3);
        } else {
            AEActivity.this.Tempest();
            if (var1 == id.rb_word) {
                AEActivity.this.f.setAutoRepeat(false);
                AEActivity.this.setRequestedOrientation(1);
                AEActivity.this.II = false;
                AEActivity.this.a_();
                AEActivity.this.other.setVisibility(4);
                AEActivity.this.mine.setVisibility(8);
                if (null == AEActivity.this.be) {
                    AEActivity.this.be = doublee.This("http://d.56show.com/filemanage2/public/filemanage/file/appData", "http://d.56show.com/filemanage2/public/filemanage/file/appData");
                }

                AEActivity.this.be.This(AEActivity.this.D);
                AEActivity.this.This((forr) AEActivity.this.be, false);
                AEActivity.this.i.setText(string.add_subtitle);
                AEActivity.this.Hamlet = false;
                var1 = -1;
                AEActivity.this.This = false;
            } else if (var1 == id.rb_filter) {
                if (!TextUtils.isEmpty(AEActivity.this.e.filterUrl)) {
                    if (AEActivity.this.u == null) {
                        AEActivity.this.u = charr.This(AEActivity.this.e.filterUrl);
                    }

                    AEActivity.this.This((forr) AEActivity.this.u, true);
                } else if (AEActivity.this.e.filterLayoutTpye == 3) {
                    if (AEActivity.this.u == null) {
                        AEActivity.this.u = com.rd.veuisdk.fragment.gotoo.of();
                    }

                    AEActivity.this.This((forr) AEActivity.this.u, true);
                } else {
                    if (AEActivity.this.there == null) {
                        AEActivity.this.there = casee.This();
                    }

                    if (AEActivity.this.e.filterLayoutTpye == 2) {
                        AEActivity.this.there.This(true);
                        AEActivity.this.This((forr) AEActivity.this.there, true);
                    } else {
                        AEActivity.this.This((forr) AEActivity.this.there, false);
                    }
                }

                AEActivity.this.Hamlet = false;
                var1 = -1;
                if (!AEActivity.this.I()) {
                    AEActivity.this.This();
                }

                if (!var3) {
                    AEActivity.this.thing(0);
                }

                AEActivity.this.i.setText(string.filter);
            } else if (var1 == id.rb_partedit) {
                AEActivity.this.acknowledge(true);
            }
        }

        if (var1 != -1) {
            AEActivity.this.This = true;
        }

        if (!AEActivity.this.II) {
            AEActivity.this.mine.setVisibility(8);
            AEActivity.this.ii.This(false);
            AEActivity.this.ii.setVisibility(8);
        }

    }

    public void The() {
        AEActivity.this.Tempest.setCompoundDrawablesWithIntrinsicBounds(drawable.edit_back_button, 0, 0, 0);
        AEActivity.this.V.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        AEActivity.this.V.setText(string.export);
    }

    protected void Tempest() {
        AEActivity.this.V.setText("");
        AEActivity.this.Tempest.setCompoundDrawablesWithIntrinsicBounds(drawable.public_menu_cancel, 0, 0, 0);
        AEActivity.this.V.setCompoundDrawablesWithIntrinsicBounds(0, 0, drawable.public_menu_sure, 0);
    }

    private void This(forr var1, boolean var2) {
        AEActivity.this.This(var1, AEActivity.this.This, var2);
    }

    private void This(forr var1) {
        AEActivity.this.B = var1;
        if (AEActivity.this.e.enableAutoRepeat && var1 != null && !(var1 instanceof com.rd.veuisdk.fragment.iff)) {
            AEActivity.this.f.setAutoRepeat(true);
        } else {
            AEActivity.this.f.setAutoRepeat(false);
        }

    }

    private void This(final forr var1, boolean var2, final boolean var3) {
        if (AEActivity.this.B == var1) {
            AEActivity.this.This(var1);
        } else {
            try {
                if (!var2) {
                    FragmentTransaction var4 = AEActivity.this.getSupportFragmentManager().beginTransaction();
                    var4.replace(id.fl_fragment_container, var1);
                    var4.commit();
                    AEActivity.this.This(var1);
                    AEActivity.this.setViewVisibility(id.llEditorGroups, var3);
                } else {
                    Animation var6 = AnimationUtils.loadAnimation(AEActivity.this, anim.editor_preview_slide_out);
                    AEActivity.this.findViewById(id.rlEditorMenuAndSubLayout).startAnimation(var6);
                    var6.setAnimationListener(new AnimationListener() {
                        public void onAnimationStart(Animation var1x) {
                        }

                        public void onAnimationRepeat(Animation var1x) {
                        }

                        public void onAnimationEnd(Animation var1x) {
                            FragmentTransaction var2 = AEActivity.this.getSupportFragmentManager().beginTransaction();
                            var2.replace(id.fl_fragment_container, var1);
                            var2.commit();
                            Animation var3x = AnimationUtils.loadAnimation(AEActivity.this.getBaseContext(), anim.editor_preview_slide_in);
                            AEActivity.this.findViewById(id.rlEditorMenuAndSubLayout).startAnimation(var3x);
                            AEActivity.this.setViewVisibility(id.llEditorGroups, var3);
                            AEActivity.this.This(var1);
                        }
                    });
                }
            } catch (Exception var5) {
                var5.printStackTrace();
            }

        }
    }

    private void thing(int var1, int var2) {
        com.rd.veuisdk.utils.casee.This((double) AEActivity.this.What.getWidth(), (double) AEActivity.this.What.getHeight());
    }

    private void This(List<Scene> var1) {
        var1.addAll(AEActivity.this.in);
    }

    protected void V() {
        if (AEActivity.this.getSupportFragmentManager().getBackStackEntryCount() <= 0) {
            if (!AEActivity.this.Hamlet) {
                int var1 = AEActivity.this.Though.getCheckedRadioButtonId();
                if (var1 == id.rb_word) {
                    if (null != AEActivity.this.be && AEActivity.this.be.darkness()) {
                        if (AEActivity.this.be.of() == 1) {
                            AEActivity.this.D.This();
                        }

                        return;
                    }
                } else if (var1 == id.rb_filter) {
                    if (null != AEActivity.this.u) {
                        AEActivity.this.p = AEActivity.this.u.thing();
                    } else if (null != AEActivity.this.there) {
                        thing = AEActivity.this.there.of();
                    }
                }

                AEActivity.this.t();
            } else if (AEActivity.this.G != 0.0F && AEActivity.this.G < AEActivity.this.f.getDuration()) {
                AEActivity.this.onCreateDialog(2);
            } else {
                if (AEActivity.this.d.useCustomExportGuide) {
                    SdkEntryHandler.This().of(AEActivity.this);
                } else {
                    AEActivity.this.Hamlet();
                }

            }
        }
    }

    private void Hamlet() {
        if (null != AEActivity.this.h) {
            Log.e("AEActivity", "is exporting...." + AEActivity.this.of);
        } else {
            AEActivity.this.f.stop();
            AEActivity.this.E = CoreUtils.hasJELLY_BEAN_MR2();
            AEActivity.this.l = true;
            AEActivity.this.II();
        }
    }

    private void II() {
        AEActivity.this.h = new VirtualVideo();
        ArrayList var1 = new ArrayList();
        AEActivity.this.This((List) var1);
        Iterator var2 = var1.iterator();

        while (var2.hasNext()) {
            Scene var3 = (Scene) var2.next();
            AEActivity.this.h.addScene(var3);
        }

        if (AEActivity.this.k != null && AEActivity.this.k.The() != null) {
            try {
                AEActivity.this.h.addMusic(AEActivity.this.k.Though());
            } catch (InvalidArgumentException var6) {
            }

            var2 = AEActivity.this.k.thisss().iterator();

            while (var2.hasNext()) {
                BackgroundMedia var8 = (BackgroundMedia) var2.next();
                MediaObject var4 = var8.This();
                if (var4 != null) {
                    AEActivity.this.h.addBackgroundMedia(var4);
                }
            }

            var2 = AEActivity.this.k.acknowledge().iterator();

            while (var2.hasNext()) {
                BlendEffectObject var10 = (BlendEffectObject) var2.next();
                AEActivity.this.h.addMVEffect(var10);
            }

            AEActivity.this.h.addAEFragment(AEActivity.this.k.The());
        } else {
            AEActivity.this.h.setMV(AEActivity.this.a);
        }

        AEActivity.this.h.setEnableTitlingAndSpEffectOuter(AEActivity.this.e.enableTitlingAndSpecialEffectOuter);
        AEActivity.this.This(AEActivity.this.h);
        if (AEActivity.this.d.trailerPath != null) {
            Trailer var7 = new Trailer(AEActivity.this.d.trailerPath, AEActivity.this.d.trailerDuration, AEActivity.this.d.trailerFadeDuration);
            AEActivity.this.h.setTrailer(var7);
        }

        if (AEActivity.this.S) {
            if (AEActivity.this.d.enableTextWatermark) {
                AEActivity.this.F = importt.This(AEActivity.this.d.saveDir, "png");
                TextWatermarkBuilder var9 = new TextWatermarkBuilder(AEActivity.this, AEActivity.this.F);
                var9.setWatermarkContent(AEActivity.this.d.textWatermarkContent);
                var9.setTextSize(AEActivity.this.d.textWatermarkSize);
                var9.setTextColor(AEActivity.this.d.textWatermarkColor);
                var9.setShowRect(AEActivity.this.d.watermarkShowRectF);
                var9.setTextShadowColor(AEActivity.this.d.textWatermarkShadowColor);
                AEActivity.this.h.setWatermark(var9);
            } else if (voidd.isExist(AEActivity.this, AEActivity.this.d.watermarkPath)) {
                Watermark var11 = new Watermark(AEActivity.this.d.watermarkPath);
                if (AEActivity.this.d.watermarkShowRectF != null) {
                    var11.setShowRect(AEActivity.this.d.watermarkShowRectF);
                    var11.setUseLayoutRect(false);
                }

                if ((float) AEActivity.this.f.getVideoWidth() / (float) AEActivity.this.f.getVideoHeight() > 1.0F) {
                    if (AEActivity.this.d.watermarkLandLayoutRectF != null) {
                        var11.setShowRect(AEActivity.this.d.watermarkLandLayoutRectF);
                        var11.setUseLayoutRect(true);
                    } else if (AEActivity.this.d.watermarkPortLayoutRectF != null) {
                        var11.setShowRect(AEActivity.this.d.watermarkPortLayoutRectF);
                        var11.setUseLayoutRect(true);
                    }
                } else if (AEActivity.this.d.watermarkPortLayoutRectF != null) {
                    var11.setShowRect(AEActivity.this.d.watermarkPortLayoutRectF);
                    var11.setUseLayoutRect(true);
                } else if (AEActivity.this.d.watermarkLandLayoutRectF != null) {
                    var11.setShowRect(AEActivity.this.d.watermarkLandLayoutRectF);
                    var11.setUseLayoutRect(true);
                }

                var11.setShowMode(AEActivity.this.d.watermarkShowMode);
                AEActivity.this.h.setWatermark(var11);
            }
        }

        if (null != AEActivity.this.p) {
            try {
                AEActivity.this.h.changeFilter(AEActivity.this.p);
            } catch (InvalidArgumentException var5) {
                var5.printStackTrace();
            }
        } else {
            AEActivity.this.h.changeFilter(thing);
        }

        VideoConfig var12 = new VideoConfig();
        var12.setVideoEncodingBitRate(SdkEntry.getSdkService().thing().getVideoBitratebps());
        var12.setVideoFrameRate(SdkEntry.getSdkService().thing().exportVideoFrameRate);
        var12.enableHWEncoder(AEActivity.this.E);
        var12.enableHWDecoder(AEActivity.this.E);
        var12.setAspectRatio(640, AEActivity.this.f.getPreviewAspectRatio());
        AEActivity.this.of = importt.thing(AEActivity.this.and);
        if (AEActivity.this.G != 0.0F) {
            AEActivity.this.h.setExportDuration(AEActivity.this.G);
        }

        AEActivity.this.h.export(AEActivity.this, AEActivity.this.of, var12, AEActivity.this.J);
    }

    private void ii() {
        AEActivity.this.rose = new Handler(AEActivity.this.getMainLooper()) {
            @SuppressLint("WrongConstant")
            public void handleMessage(Message var1) {
                if (var1.what == 6) {
                    AEActivity.this.Q = true;
                    AEActivity.this.M = returnn.This(AEActivity.this, AEActivity.this.getString(string.canceling), false, new OnCancelListener() {
                        public void onCancel(DialogInterface var1) {
                            AEActivity.this.M = null;
                            if (AEActivity.this.Q) {
                                AEActivity.this.finish();
                            }

                        }
                    });
                    AEActivity.this.rose.postDelayed(new Runnable() {
                        public void run() {
                            if (null != AEActivity.this.M) {
                                AEActivity.this.M.setCancelable(true);
                            }

                        }
                    }, 5000L);
                } else if (var1.what == 55) {
                    AEActivity.this.y = true;
                    AEActivity.this.o = false;
                    AEActivity.this.mine.setVisibility(8);
                    AEActivity.this.t();
                    AEActivity.this.setViewVisibility(id.edit_video_layout, true);
                    AEActivity.this.This(false);
                    AEActivity.this.This();
                    AEActivity.this.getWindow().clearFlags(128);
                } else if (var1.what == 7) {
                    if (AEActivity.this.other.getVisibility() == 0) {
                        AEActivity.this.other.setVisibility(4);
                        if (AEActivity.this.Romeo.getVisibility() != 0 && CoreUtils.hasIceCreamSandwich()) {
                            AEActivity.this.b.setSystemUiVisibility(5894);
                        }
                    }
                } else if (var1.what == AEActivity.this.O) {
                    AEActivity.this.recreate();
                } else if (var1.what == AEActivity.this.P) {
                    AEActivity.this.This(false);
                    AEActivity.this.This();
                }

            }
        };
    }

    private String acknowledge(int var1) {
        return com.rd.veuisdk.utils.charr.This((long) var1, true, true);
    }

    public void i() {
        returnn.This();
    }

    public VirtualVideoView Though() {
        return AEActivity.this.f != null ? AEActivity.this.f : null;
    }

    public VirtualVideo thisss() {
        return AEActivity.this.g != null ? AEActivity.this.g : null;
    }

    public FrameLayout be() {
        return AEActivity.this.What;
    }

    private void What() {
        AEActivity.this.R = new VirtualVideo();
        Iterator var1 = AEActivity.this.in.iterator();

        while (var1.hasNext()) {
            Scene var2 = (Scene) var1.next();
            AEActivity.this.R.addScene(var2);
        }

    }

    public VirtualVideo madness() {
        if (AEActivity.this.R == null) {
            AEActivity.this.What();
        }

        return AEActivity.this.R;
    }

    protected void onActivityResult(int var1, int var2, Intent var3) {
        super.onActivityResult(var1, var2, var3);
        if (var1 == 2 && var2 == -1) {
            AEActivity.this.yet.onActivityResult(var1, var2, var3);
        }

    }

    private void This(ArrayList<com.rd.veuisdk.model.floatt> var1) {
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
        AEActivity.this.a = var1;
        returnn.This(AEActivity.this, AEActivity.this.getString(string.isloading), false, (OnCancelListener) null);
    }

    public void This(AETemplateInfo var1) {
        AEActivity.this.k = var1;
        if (AEActivity.this.k != null) {
            ArrayList<MediaObject> var2 = new ArrayList();
            Iterator var3 = AEActivity.this.in.iterator();

            while (var3.hasNext()) {
                Scene var4 = (Scene) var3.next();
                Iterator var5 = var4.getAllMedia().iterator();

                while (var5.hasNext()) {
                    MediaObject var6 = (MediaObject) var5.next();
                    var2.add(var6);
                }
            }

            AEActivity.this.k.This(var2);

            try {
                AEFragmentUtils.load(var1.i(), new AEFragmentListener() {
                    public void onLoadComplete(AEFragmentInfo var1) {
                        if (var1 != null) {
                            AEActivity.this.k.This(false, var1);
                        }

                        AEActivity.this.This(false);
                    }

                    public void onLoadFailed(int var1, String var2) {
                        Log.e("AEActivity", var2);
                    }
                });
            } catch (InvalidArgumentException var7) {
                var7.printStackTrace();
            }
        } else {
            AEActivity.this.This(false);
        }

    }

    @SuppressLint("WrongConstant")
    protected Dialog onCreateDialog(int var1) {
        Dialog var2 = null;
        String var3 = null;
        if (var1 == 1) {
            AEActivity.this.setRequestedOrientation(1);
            var3 = AEActivity.this.getString(string.quit_edit);
            var2 = returnn.This(AEActivity.this, "", var3, AEActivity.this.getString(string.cancel), new android.content.DialogInterface.OnClickListener() {
                public void onClick(DialogInterface var1, int var2) {
                }
            }, AEActivity.this.getString(string.sure), new android.content.DialogInterface.OnClickListener() {
                public void onClick(DialogInterface var1, int var2) {
                    AEActivity.this.setResult(0);
                    AEActivity.this.finish();
                }
            });
        } else if (var1 == 2) {
            AEActivity.this.setRequestedOrientation(1);
            var3 = AEActivity.this.getString(string.export_duration_limit, new Object[]{(int) AEActivity.this.G});
            var2 = returnn.This(AEActivity.this, "", var3, AEActivity.this.getString(string.close), new android.content.DialogInterface.OnClickListener() {
                public void onClick(DialogInterface var1, int var2) {
                }
            }, AEActivity.this.getString(string.continue_txt), new android.content.DialogInterface.OnClickListener() {
                public void onClick(DialogInterface var1, int var2) {
                    if (AEActivity.this.d.useCustomExportGuide) {
                        SdkEntryHandler.This().of(AEActivity.this);
                    } else {
                        AEActivity.this.Hamlet();
                    }

                }
            });
        }

        return var2;
    }

    public boolean yet() {
        return AEActivity.this.Juliet;
    }

    public void of(boolean var1) {
        AEActivity.this.H = var1;
        VirtualVideo var2;
        if (null != (var2 = AEActivity.this.thisss())) {
            var2.removeMVMusic(var1);
        }

    }
}
