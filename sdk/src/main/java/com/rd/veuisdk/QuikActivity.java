package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.DialogInterface.OnCancelListener;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Bitmap.Config;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.fragment.app.FragmentTransaction;
import android.text.TextUtils;
import android.util.DisplayMetrics;
//import android.util.//LogUtil
import android.util.SparseArray;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.Animation.AnimationListener;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.LinearLayout.LayoutParams;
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
import com.rd.vecore.models.AEFragmentInfo;
import com.rd.vecore.models.BlendEffectObject;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MediaType;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.VideoConfig;
import com.rd.vecore.models.VisualFilterConfig;
import com.rd.vecore.models.Watermark;
import com.rd.vecore.models.AEFragmentInfo.LayerInfo;
import com.rd.vecore.models.AEFragmentInfo.TimeLine;
import com.rd.vecore.models.BlendEffectObject.EffectObjectType;
import com.rd.vecore.models.caption.CaptionObject;
import com.rd.vecore.utils.AEFragmentUtils;
import com.rd.vecore.utils.MiscUtils;
import com.rd.veuisdk.AETextActivity.AEText;
import com.rd.veuisdk.R.anim;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.ae.model.AETemplateInfo;
import com.rd.veuisdk.ae.model.AETextLayerInfo;
import com.rd.veuisdk.fragment.casee;
import com.rd.veuisdk.fragment.doublee;
import com.rd.veuisdk.fragment.elsee;
import com.rd.veuisdk.fragment.gotoo;
import com.rd.veuisdk.fragment.superr;
import com.rd.veuisdk.fragment.throww;
import com.rd.veuisdk.fragment.doublee.forr;
import com.rd.veuisdk.manager.ExportConfiguration;
import com.rd.veuisdk.manager.TextWatermarkBuilder;
import com.rd.veuisdk.manager.UIConfiguration;
import com.rd.veuisdk.model.AETextMediaInfo;
import com.rd.veuisdk.model.floatt;
import com.rd.veuisdk.tryyy.charr;
import com.rd.veuisdk.tryyy.charr.iff;
import com.rd.veuisdk.ui.RdSeekBar;
import com.rd.veuisdk.ui.intt;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.switchh;
import com.rd.veuisdk.utils.throwss;
import com.rd.veuisdk.utils.tryy;
import com.rd.veuisdk.utils.voidd;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.json.JSONException;

public class QuikActivity extends BaseActivity implements bytee {
    private com.rd.veuisdk.tryyy.charr.doo This;
    private String thing = "QuikActivity";
    private final int of = -1;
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
    private FrameLayout thiss;
    private List<MediaObject> be = new ArrayList();
    private float madness;
    private charr yet;
    private RadioGroup there;
    private UIConfiguration is;
    private PreviewFrameLayout method;
    private View in;
    private VirtualVideo t;
    private String Hamlet = null;
    private boolean II = false;
    private Runnable ii;
    private int What;
    private Runnable s;
    private forr a;
    private int name;
    private VirtualVideo That;
    private com.rd.veuisdk.tryyy.charr.doo which;
    private float we;
    private int call;
    private VisualFilterConfig rose;
    private int By;
    private SparseArray<com.rd.veuisdk.tryy.doo> any;
    private superr other;
    private doublee word;
    private boolean would;
    private elsee smell;
    private casee as;
    private OnClickListener sweet;
    private throww Romeo;
    private ArrayList<String> and;
    private int Juliet;
    private int b;
    private AETemplateInfo c;
    private Handler d;
    private boolean e;
    private boolean f;
    private float g;
    private VirtualVideo h;
    private intt j;
    private ExportConfiguration k;
    private boolean l;
    private String m;
    private BroadcastReceiver n;
    private com.rd.veuisdk.fragment.forr o;

    @SuppressLint("WrongConstant")
    public QuikActivity() {
        QuikActivity.this.ii = new Runnable() {
            public void run() {
                MediaObject var1 = (MediaObject) QuikActivity.this.be.get(0);
                if (var1.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                    Rect var2 = new Rect();
                    MiscUtils.fixZoomTarget(var1.getWidth(), var1.getHeight(), var2, 300);
                    Bitmap var3 = Bitmap.createBitmap(var2.width(), var2.height(), Config.ARGB_8888);
                    VirtualVideo var4 = new VirtualVideo();
                    Scene var5 = VirtualVideo.createScene();
                    var5.addMedia(var1);
                    var4.addScene(var5);
                    if (var4.getSnapshot(QuikActivity.this, Math.min(1.0F, var1.getIntrinsicDuration() / 10.0F), var3)) {
                        QuikActivity.this.Hamlet = importt.This("Temp", "snap_mp4.png");
                        tryy.This(var3, QuikActivity.this.Hamlet, true);
                    }

                    if (null != var3) {
                        var3.recycle();
                    }

                    var4.release();
                }

            }
        };
        QuikActivity.this.What = 265;
        QuikActivity.this.s = new Runnable() {
            public void run() {
                QuikActivity.this.darkness(false);
            }
        };
        QuikActivity.this.a = new forr() {
            public void This() {
                QuikActivity.this.thing(true);
            }

            public void This(boolean var1) {
                QuikActivity.this.I.setVisibility(var1 ? 0 : 4);
            }
        };
        QuikActivity.this.name = 55;
        QuikActivity.this.call = 0;
        QuikActivity.this.By = 0;
        QuikActivity.this.any = new SparseArray();
        QuikActivity.this.would = true;
        QuikActivity.this.sweet = new OnClickListener() {
            public void onClick(View var1) {
                int var2 = var1.getId();
                if (var2 == id.rb_quik) {
                    QuikActivity.this.darkness(true);
                    QuikActivity.this.This(false);
                } else if (var2 == id.rb_word) {
                    QuikActivity.this.mine.setText(string.subtitle);
                    QuikActivity.this.From.setAutoRepeat(false);
                    QuikActivity.this.in();
                    QuikActivity.this.a_();
                    QuikActivity.this.The.setVisibility(8);
                    QuikActivity.this.would = false;
                    QuikActivity.this.Though.setVisibility(8);
                    if (null == QuikActivity.this.word) {
                        QuikActivity.this.word = doublee.This(QuikActivity.this.is.subUrl, QuikActivity.this.is.fontUrl);
                    }

                    QuikActivity.this.word.This(true);
                    QuikActivity.this.word.This(QuikActivity.this.a);
                    QuikActivity.this.This(QuikActivity.this.word.This(QuikActivity.this.findViewById(id.theframelayout)), true, false);
                } else if (var2 == id.rb_filter) {
                    QuikActivity.this.mine.setText(string.filter);
                    QuikActivity.this.in();
                    if (!TextUtils.isEmpty(QuikActivity.this.is.filterUrl)) {
                        if (null == QuikActivity.this.smell) {
                            QuikActivity.this.smell = com.rd.veuisdk.fragment.charr.This(QuikActivity.this.is.filterUrl);
                        }

                        QuikActivity.this.This((com.rd.veuisdk.fragment.forr) QuikActivity.this.smell, true);
                    } else if (QuikActivity.this.is.filterLayoutTpye == 3) {
                        if (null == QuikActivity.this.smell) {
                            QuikActivity.this.smell = gotoo.of();
                        }

                        QuikActivity.this.This((com.rd.veuisdk.fragment.forr) QuikActivity.this.smell, true);
                    } else {
                        if (QuikActivity.this.as == null) {
                            QuikActivity.this.as = casee.This();
                        }

                        if (QuikActivity.this.is.filterLayoutTpye == 2) {
                            QuikActivity.this.as.This(true);
                            QuikActivity.this.This((com.rd.veuisdk.fragment.forr) QuikActivity.this.as, true);
                        } else {
                            QuikActivity.this.This((com.rd.veuisdk.fragment.forr) QuikActivity.this.as, false);
                        }
                    }

                    QuikActivity.this.would = false;
                    if (!QuikActivity.this.I()) {
                        QuikActivity.this.This();
                    }

                    QuikActivity.this.thing(0);
                } else {
                    QuikActivity.this.mine.setText(string.setting);
                    if (null == QuikActivity.this.Romeo) {
                        QuikActivity.this.Romeo = throww.This();
                    }

                    QuikActivity.this.This(QuikActivity.this.Romeo, true, true);
                }

            }
        };
        QuikActivity.this.and = new ArrayList();
        QuikActivity.this.d = new Handler(Looper.getMainLooper()) {
            public void handleMessage(Message var1) {
                super.handleMessage(var1);
                switch (var1.what) {
                    case 55:
                        QuikActivity.this.The.setVisibility(8);
                        QuikActivity.this.darkness(true);
                        QuikActivity.this.This(false);
                        QuikActivity.this.This();
                        QuikActivity.this.getWindow().clearFlags(128);
                    default:
                }
            }
        };
        QuikActivity.this.e = false;
        QuikActivity.this.f = false;
        QuikActivity.this.g = -1.0F;
        QuikActivity.this.l = true;
        QuikActivity.this.n = new BroadcastReceiver() {
            public void onReceive(Context var1, Intent var2) {
                String var3 = var2.getAction();
                if (TextUtils.equals(var3, "msg_export")) {
                    QuikActivity.this.l = var2.getBooleanExtra("export_with_watermark", true);
                    QuikActivity.this.ii();
                }

            }
        };
    }

    protected void onCreate(Bundle var1) {
        super.onCreate(var1);
        QuikActivity.this.and.clear();
        QuikActivity.this.is = SdkEntry.getSdkService().of();
        QuikActivity.this.k = SdkEntry.getSdkService().thing();
        QuikActivity.this.getWindow().setFlags(128, 128);
        QuikActivity.this.setContentView(layout.activity_quik_layout);
        QuikActivity.this.in = QuikActivity.this.findViewById(id.editTextLayerBtn);
        QuikActivity.this.in.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                QuikActivity.this.there();
            }
        });
        ArrayList var2 = QuikActivity.this.getIntent().getParcelableArrayListExtra("intent_extra_scene");
        QuikActivity.this.yet = new charr();
        ThreadPoolUtils.executeEx(new Runnable() {
            public void run() {
                QuikActivity.this.yet.This(QuikActivity.this);
                QuikActivity.this.d.post(QuikActivity.this.s);
            }
        });
        returnn.This(QuikActivity.this, QuikActivity.this.getString(string.isloading));
        IntentFilter var3 = new IntentFilter();
        var3.addAction("msg_export");
        QuikActivity.this.registerReceiver(QuikActivity.this.n, var3);
        Iterator var4 = var2.iterator();

        while (var4.hasNext()) {
            Scene var5 = (Scene) var4.next();
            QuikActivity.this.be.add(var5.getAllMedia().get(0));
        }

        QuikActivity.this.Hamlet = null;
        ThreadPoolUtils.executeEx(QuikActivity.this.ii);
        QuikActivity.this.method = (PreviewFrameLayout) QuikActivity.this.findViewById(id.contentFrame);
        QuikActivity.this.method.setAspectRatio(1.0D);
        com.rd.veuisdk.ifff.intt.This().This(QuikActivity.this);
        com.rd.veuisdk.ifff.elsee.This().This(QuikActivity.this);
        com.rd.veuisdk.ifff.gotoo.This().This(QuikActivity.this);
        QuikActivity.this.is();
        QuikActivity.this.mine.setText(string.temp);
        QuikActivity.this.madness = 1.7777778F;
        QuikActivity.this.darkness.setAspectRatio((double) QuikActivity.this.madness);
        QuikActivity.this.From.setPreviewAspectRatio(QuikActivity.this.madness);
        QuikActivity.this.From.setAutoRepeat(true);
        QuikActivity.this.t = new VirtualVideo();
        QuikActivity.this.From.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                if (!QuikActivity.this.f) {
                    QuikActivity.this.f = true;
                    QuikActivity.this.d.postDelayed(new Runnable() {
                        public void run() {
                            QuikActivity.this.f = false;
                        }
                    }, 500L);
                    if (QuikActivity.this.e) {
                        QuikActivity.this.thing();
                    } else {
                        QuikActivity.this.This();
                    }
                }

            }
        });
        QuikActivity.this.This(QuikActivity.this.From);
        QuikActivity.this.method.postDelayed(new Runnable() {
            public void run() {
                @SuppressLint("ResourceType") View var1 = QuikActivity.this.findViewById(16908290);
                DisplayMetrics var2 = CoreUtils.getMetrics();
                Rect var3 = new Rect();
                var1.getLocalVisibleRect(var3);
                LayoutParams var4 = new LayoutParams(var2.widthPixels, var3.bottom - QuikActivity.this.method.getBottom());
                var4.setMargins(0, QuikActivity.this.method.getBottom(), 0, var3.bottom);
                QuikActivity.this.findViewById(id.theframelayout).setLayoutParams(var4);
            }
        }, 300L);
    }

    private void there() {
        QuikActivity.this.thing();
        if (null != QuikActivity.this.c) {
            List var1 = QuikActivity.this.c.be();
            if (null != var1 && var1.size() >= 1) {
                AEFragmentInfo var2 = QuikActivity.this.c.The();
                List var3 = var2.getLayers();
                int var4 = var3.size();
                ArrayList var5 = new ArrayList();

                for (int var6 = 0; var6 < var4; ++var6) {
                    AETextMediaInfo var7 = (AETextMediaInfo) QuikActivity.this.This.This().get(var6);
                    AETextLayerInfo var8 = var7.thing();
                    if (null != var8) {
                        var5.add(var7);
                    }
                }

                if (var5.size() > 1) {
                    ArrayList var10 = new ArrayList();
                    if (QuikActivity.this.and.size() > 1) {
                        var10.addAll(QuikActivity.this.and);
                    } else if (QuikActivity.this.and.size() == 1) {
                        String[] var12 = ((String) QuikActivity.this.and.get(0)).split("\n");
                        if (null != var12) {
                            int var14 = var12.length;

                            for (int var9 = 0; var9 < var14; ++var9) {
                                var10.add(var12[var9]);
                            }
                        }
                    }

                    AETextActivity.This(QuikActivity.this, var5, var10, 265);
                } else if (var5.size() == 1) {
                    AETextMediaInfo var11 = (AETextMediaInfo) var5.get(0);
                    String var13 = null;
                    if (QuikActivity.this.and.size() > 0) {
                        var13 = QuikActivity.this.t();
                    }

                    if (TextUtils.isEmpty(var13)) {
                        var13 = var11.thing().darkness();
                    }

                    AETextActivity.This(QuikActivity.this, var11.thing(), var13, var11.I(), var11.darkness(), 265);
                }
            }
        }

    }

    protected void onActivityResult(int var1, int var2, Intent var3) {
        super.onActivityResult(var1, var2, var3);
        QuikActivity.this.g = -1.0F;
        if (var2 == -1) {
            if (var1 == 265) {
                QuikActivity.this.and.clear();
                AEText var4 = AETextActivity.This(var3);
                List var5;
                int var17;
                if (null != var4) {
                    QuikActivity.this.and.add(var4.This());
                    var5 = QuikActivity.this.This.This();
                    boolean var15 = false;
                    int var16;
                    if (null != var5 && (var16 = var5.size()) > 0) {
                        for (var17 = 0; var17 < var16; ++var17) {
                            AETextMediaInfo var18 = (AETextMediaInfo) var5.get(var17);
                            AETextLayerInfo var19 = var18.thing();
                            if (null != var19) {
                                var18.This(var4.thing(), var4.of());
                                String var20 = AETextActivity.This(var19, var4.This(), var18.darkness());

                                try {
                                    var18.This(new MediaObject(var20));
                                } catch (InvalidArgumentException var14) {
                                    var14.printStackTrace();
                                }
                            }
                        }

                        QuikActivity.this.This.This(var5);
                    }
                } else {
                    var5 = AETextActivity.thing(var3);
                    if (null != var5) {
                        List var6 = QuikActivity.this.This.This();
                        boolean var7 = false;
                        if (null != var6 && (var17 = var6.size()) > 0) {
                            for (int var8 = 0; var8 < var17; ++var8) {
                                AETextMediaInfo var9 = (AETextMediaInfo) var6.get(var8);
                                AETextLayerInfo var10 = var9.thing();
                                var4 = (AEText) var5.get(var8);
                                if (var4 == null) {
                                    if (null != var10) {
                                        var9.This("", 0);
                                        var9.This((MediaObject) null);
                                    }
                                } else {
                                    QuikActivity.this.and.add(var4.This());
                                    if (null != var10) {
                                        var9.This(var4.thing(), var4.of());
                                        String var11 = AETextActivity.This(var10, var4.This(), var9.darkness());

                                        try {
                                            var9.This(new MediaObject(var11));
                                        } catch (InvalidArgumentException var13) {
                                            var13.printStackTrace();
                                        }
                                    }
                                }
                            }

                            QuikActivity.this.This.This(var6);
                        }
                    }
                }

                QuikActivity.this.thing(QuikActivity.this.This);
                QuikActivity.this.I(true);
            }
        } else {
            QuikActivity.this.I(true);
        }

    }

    private void thing(boolean var1) {
        QuikActivity.this.a_();
        returnn.This(QuikActivity.this, QuikActivity.this.getString(string.isloading), false, (OnCancelListener) null).show();
        QuikActivity.this.getWindow().addFlags(128);
        if (var1) {
            QuikActivity.this.d.sendEmptyMessage(55);
        }

    }

    public VirtualVideoView Though() {
        return QuikActivity.this.From;
    }

    public VirtualVideo thisss() {
        return QuikActivity.this.t;
    }

    public FrameLayout be() {
        return QuikActivity.this.thiss;
    }

    public VirtualVideo madness() {
        if (QuikActivity.this.which != QuikActivity.this.This || QuikActivity.this.we != QuikActivity.this.madness) {
            QuikActivity.this.we = QuikActivity.this.madness;
            QuikActivity.this.which = QuikActivity.this.This;
            if (null != QuikActivity.this.That) {
                QuikActivity.this.That.release();
            }

            QuikActivity.this.That = new VirtualVideo();
            QuikActivity.this.thing(QuikActivity.this.That);
            QuikActivity.this.That.setPreviewAspectRatio(QuikActivity.this.we);
        }

        return QuikActivity.this.That;
    }

    public void This(boolean var1) {
        QuikActivity.this.I(true);
    }

    public void i() {
        returnn.This();
    }

    @SuppressLint("WrongConstant")
    public void This() {
        QuikActivity.this.e = true;
        QuikActivity.this.From.start();
        QuikActivity.this.The.setImageResource(drawable.btn_pause);
        throwss.This(QuikActivity.this, QuikActivity.this.The);
        QuikActivity.this.in.setVisibility(8);
    }

    @SuppressLint("WrongConstant")
    public void thing() {
        QuikActivity.this.From.pause();
        int var1 = QuikActivity.this.there.getCheckedRadioButtonId();
        if (var1 == id.rb_word) {
            if (null != QuikActivity.this.word) {
                QuikActivity.this.word.of(drawable.edit_music_play);
            }

            QuikActivity.this.in.setVisibility(8);
        } else {
            QuikActivity.this.The.clearAnimation();
            QuikActivity.this.The.setImageResource(drawable.btn_play);
            QuikActivity.this.The.setVisibility(0);
            QuikActivity.this.e = false;
            if (null != QuikActivity.this.This && QuikActivity.this.This.This != null) {
                QuikActivity.this.in.setVisibility(var1 != id.rb_filter ? 0 : 8);
            }
        }

    }

    public void thing(int var1) {
        QuikActivity.this.From.seekTo(switchh.This(var1));
        QuikActivity.this.I(var1);
    }

    @SuppressLint("WrongConstant")
    public void a_() {
        QuikActivity.this.From.stop();
        QuikActivity.this.I(0);
        int var1 = QuikActivity.this.there.getCheckedRadioButtonId();
        if (var1 == id.rb_word) {
            if (null != QuikActivity.this.word) {
                QuikActivity.this.word.of(drawable.edit_music_play);
            }
        } else {
            QuikActivity.this.The.clearAnimation();
            QuikActivity.this.The.setImageResource(drawable.btn_play);
            QuikActivity.this.The.setVisibility(0);
        }

    }

    public boolean I() {
        return QuikActivity.this.From.isPlaying();
    }

    public int mine() {
        return switchh.This(QuikActivity.this.From.getDuration());
    }

    public int of() {
        return switchh.This(QuikActivity.this.From.getCurrentPosition());
    }

    public void of(int var1) {
    }

    public void This(AETemplateInfo var1) {
    }

    public void This(int var1, int var2) {
        if (QuikActivity.this.From != null) {
            if (!QuikActivity.this.From.isPlaying()) {
                QuikActivity.this.This();
            }

            QuikActivity.this.call = var2;
            QuikActivity.this.t.changeFilter(var2);
        }

    }

    public void This(VisualFilterConfig var1, int var2) {
        QuikActivity.this.By = var2;
        if (QuikActivity.this.From != null) {
            if (!QuikActivity.this.From.isPlaying()) {
                QuikActivity.this.This();
            }

            try {
                QuikActivity.this.t.changeFilter(var1);
            } catch (InvalidArgumentException var4) {
                var4.printStackTrace();
            }
        }

    }

    public int acknowledge() {
        return QuikActivity.this.By;
    }

    public void This(com.rd.veuisdk.tryy.doo var1) {
        QuikActivity.this.any.append(var1.hashCode(), var1);
    }

    public void thing(com.rd.veuisdk.tryy.doo var1) {
        QuikActivity.this.any.remove(var1.hashCode());
    }

    private void This(int var1) {
        int var2 = switchh.This(QuikActivity.this.From.getDuration());

        for (int var3 = 0; var3 < QuikActivity.this.any.size(); ++var3) {
            ((com.rd.veuisdk.tryy.doo) QuikActivity.this.any.valueAt(var3)).This(var1, var2);
        }

    }

    public boolean yet() {
        return false;
    }

    public void of(boolean var1) {
    }

    @SuppressLint("WrongConstant")
    private void is() {
        QuikActivity.this.thiss = (FrameLayout) QuikActivity.this.findViewById(id.linear_words);
        QuikActivity.this.there = (RadioGroup) QuikActivity.this.findViewById(id.edit_groups);
        QuikActivity.this.findViewById(id.rb_quik).setOnClickListener(QuikActivity.this.sweet);
        QuikActivity.this.findViewById(id.rb_word).setOnClickListener(QuikActivity.this.sweet);
        QuikActivity.this.findViewById(id.rb_filter).setOnClickListener(QuikActivity.this.sweet);
        QuikActivity.this.findViewById(id.rb_setting).setOnClickListener(QuikActivity.this.sweet);
        QuikActivity.this.Though = (RotateRelativeLayout) QuikActivity.this.findViewById(id.rlPlayerBottomMenu);
        QuikActivity.this.Tempest = (RdSeekBar) QuikActivity.this.findViewById(id.sbEditor);
        QuikActivity.this.V = (TextView) QuikActivity.this.findViewById(id.tvCurTime);
        QuikActivity.this.i = (TextView) QuikActivity.this.findViewById(id.tvTotalTime);
        QuikActivity.this.darkness = (PreviewFrameLayout) QuikActivity.this.findViewById(id.previewFrame);
        QuikActivity.this.I = (ExtButton) QuikActivity.this.findViewById(id.btnRight);
        QuikActivity.this.acknowledge = (ExtButton) QuikActivity.this.findViewById(id.btnLeft);
        QuikActivity.this.mine = (TextView) QuikActivity.this.findViewById(id.tvTitle);
        QuikActivity.this.From = (VirtualVideoView) QuikActivity.this.findViewById(id.player);
        QuikActivity.this.The = (ImageView) QuikActivity.this.findViewById(id.ivPlayerState);
        QuikActivity.this.I.setVisibility(0);
        QuikActivity.this.I.setText(string.export);
        QuikActivity.this.I.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                QuikActivity.this.V();
            }
        });
        QuikActivity.this.acknowledge.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                QuikActivity.this.onBackPressed();
            }
        });
        QuikActivity.this.Tempest.setOnSeekBarChangeListener(new OnSeekBarChangeListener() {
            private boolean thing = false;

            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                if (var3) {
                    float var4 = switchh.This(var2);
                    QuikActivity.this.From.seekTo(var4);
                    QuikActivity.this.V.setText(QuikActivity.this.darkness(var2));
                }

            }

            public void onStartTrackingTouch(SeekBar var1) {
                if (this.thing = QuikActivity.this.From.isPlaying()) {
                    this.thing = true;
                    QuikActivity.this.From.pause();
                }

            }

            public void onStopTrackingTouch(SeekBar var1) {
                if (this.thing) {
                    QuikActivity.this.From.start();
                }

            }
        });
    }

    private void thing(com.rd.veuisdk.tryyy.charr.doo var1) {
        QuikActivity.this.yet.This(var1);
        if (null != QuikActivity.this.other) {
            QuikActivity.this.other.thing();
        }

    }

    @SuppressLint("WrongConstant")
    private void darkness(boolean var1) {
        QuikActivity.this.mine.setText(string.temp);
        QuikActivity.this.method();
        QuikActivity.this.there.check(id.rb_quik);
        QuikActivity.this.would = true;
        if (null == QuikActivity.this.other) {
            QuikActivity.this.other = superr.This();
        }

        QuikActivity.this.Though.setVisibility(0);
        QuikActivity.this.This(QuikActivity.this.other, var1, true);
    }

    private void method() {
        QuikActivity.this.acknowledge.setCompoundDrawablesWithIntrinsicBounds(drawable.edit_back_button, 0, 0, 0);
        QuikActivity.this.I.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        QuikActivity.this.I.setText(string.export);
    }

    private void in() {
        QuikActivity.this.I.setText("");
        QuikActivity.this.acknowledge.setCompoundDrawablesWithIntrinsicBounds(drawable.public_menu_cancel, 0, 0, 0);
        QuikActivity.this.I.setCompoundDrawablesWithIntrinsicBounds(0, 0, drawable.public_menu_sure, 0);
    }

    private String t() {
        StringBuffer var1 = new StringBuffer();
        int var2 = QuikActivity.this.and.size();

        for (int var3 = 0; var3 < var2; ++var3) {
            var1.append((String) QuikActivity.this.and.get(var3));
            if (var3 != var2 - 1) {
                var1.append("\n");
            }
        }

        return var1.toString();
    }

    public void This(com.rd.veuisdk.tryyy.charr.doo var1) {
        QuikActivity.this.This(var1, false);
    }

    @SuppressLint("WrongConstant")
    private void This(com.rd.veuisdk.tryyy.charr.doo var1, boolean var2) {
        QuikActivity.this.thing();
        QuikActivity.this.in.setVisibility(8);
        returnn.This(QuikActivity.this, string.isloading);
        QuikActivity.this.This = var1;
        QuikActivity.this.c = null;
        if (null != QuikActivity.this.This) {
            int var6;
            String var9;
            if (null == QuikActivity.this.This.This() || var2) {
                AETemplateInfo var3 = QuikActivity.this.of(QuikActivity.this.This);
                if (null != var3) {
                    AEFragmentInfo var4 = var3.The();
                    if (null != var4) {
                        ArrayList var5 = new ArrayList();
                        var6 = var4.getLayers().size();

                        for (int var7 = 0; var7 < var6; ++var7) {
                            LayerInfo var8 = (LayerInfo) var4.getLayers().get(var7);
                            var9 = var8.getName();
                            AETextMediaInfo var10 = new AETextMediaInfo();
                            AETextLayerInfo var11 = var3.From(var9);
                            var10.This(var11, var8);
                            if (null != var11) {
                                var10.This(var11.darkness());
                            } else {
                                var10.This((String) null);
                            }

                            var5.add(var10);
                        }

                        QuikActivity.this.This.This(var5);
                    }
                }
            }

            List var13 = QuikActivity.this.This.This();
            if (null != var13) {
                int var14 = var13.size();
                int var15 = 0;

                for (var6 = 0; var6 < var14; ++var6) {
                    AETextMediaInfo var16 = (AETextMediaInfo) var13.get(var6);
                    AETextLayerInfo var17 = var16.thing();
                    if (null != var17) {
                        var9 = null;
                        if (QuikActivity.this.This.This == iff.darkness) {
                            if (QuikActivity.this.and.size() > 1) {
                                if (var6 < QuikActivity.this.and.size()) {
                                    var9 = (String) QuikActivity.this.and.get(var6);
                                }
                            } else if (QuikActivity.this.and.size() == 1) {
                                String[] var18 = ((String) QuikActivity.this.and.get(0)).split("\n");
                                if (null != var18 && var15 < var18.length) {
                                    var9 = var18[var15];
                                }

                                ++var15;
                            } else {
                                var9 = var16.This();
                            }
                        } else {
                            var9 = QuikActivity.this.t();
                        }

                        if (!TextUtils.isEmpty(var9) && !TextUtils.isEmpty(var16.This()) && !var16.This().equals(var9)) {
                            var16.This((MediaObject) null);
                        } else {
                            var9 = var16.This();
                        }

                        if (var16.acknowledge() == null) {
                            if (!TextUtils.isEmpty(var9)) {
                                String var19 = AETextActivity.This(var17, var9, var17.there(), var16.of());

                                try {
                                    var16.This(new MediaObject(var19));
                                } catch (InvalidArgumentException var12) {
                                    var12.printStackTrace();
                                }
                            } else {
                                var16.This((MediaObject) null);
                            }
                        }
                    } else {
                        var16.This((MediaObject) null);
                    }

                    var13.set(var6, var16);
                }
            }

            QuikActivity.this.thing(QuikActivity.this.This);
        }

        QuikActivity.this.I(false);
    }

    public void This(float var1) {
        QuikActivity.this.thing();
        if (QuikActivity.this.madness != var1) {
            QuikActivity.this.madness = var1;
            returnn.This(QuikActivity.this, string.isloading);
            QuikActivity.this.darkness.setAspectRatio((double) QuikActivity.this.madness);
            QuikActivity.this.Hamlet();
            if (null != QuikActivity.this.This && QuikActivity.this.This.This != iff.This) {
                QuikActivity.this.This(QuikActivity.this.This, true);
            } else {
                QuikActivity.this.I(true);
            }
        }

    }

    public float From() {
        return QuikActivity.this.madness;
    }

    public charr The() {
        return QuikActivity.this.yet;
    }

    private void Hamlet() {
        ArrayList var1 = new ArrayList();
        Size var2 = new Size(0, CoreUtils.getMetrics().widthPixels);
        var1.add(QuikActivity.this.of((VirtualVideo) null));
        VirtualVideo.getMediaObjectOutSize(var1, QuikActivity.this.madness, var2);
        ////LogUtile(QuikActivity.this.thing, "onProportion: " + var2);
        int var3 = var2.width;
        int var4 = var2.height;
        boolean var5 = var3 != QuikActivity.this.Juliet || var4 != QuikActivity.this.b;
        if (var5) {
            com.rd.veuisdk.utils.casee.This((double) var3, (double) var4);
            QuikActivity.this.This(com.rd.veuisdk.newww.iff.darkness().of());
            QuikActivity.this.This(com.rd.veuisdk.newww.iff.darkness().thing());
            if (null != QuikActivity.this.word) {
                QuikActivity.this.word.This(var3, var4);
            }
        }

    }

    private void This(ArrayList<floatt> var1) {
        if (null != var1 && var1.size() > 0) {
            Iterator var2 = var1.iterator();

            while (var2.hasNext()) {
                floatt var3 = (floatt) var2.next();
                String var4 = var3.I;
                if (!TextUtils.isEmpty(var4) && FileUtils.isExist(var4) && var3.mine) {
                    com.rd.veuisdk.utils.casee.thing(new File(var3.I), var3);
                }
            }
        }

    }

    private AEFragmentInfo This(String var1) {
        InputStream var2 = null;
        AEFragmentInfo var3 = null;

        try {
            var2 = QuikActivity.this.getAssets().open(var1);
            var3 = AEFragmentUtils.loadSync(var2);
        } catch (IOException var15) {
            var15.printStackTrace();
        } catch (InvalidArgumentException var16) {
            var16.printStackTrace();
        } finally {
            if (null != var2) {
                try {
                    var2.close();
                } catch (IOException var14) {
                    var14.printStackTrace();
                }
            }

        }

        return var3;
    }

    private void This(VirtualVideo var1, float var2) {
        QuikActivity.this.c = null;
        AEFragmentInfo[] var3 = null;
        int var5;
        int var6;
        if (QuikActivity.this.This.This.equals(iff.V)) {
            QuikActivity.this.c = QuikActivity.this.of(QuikActivity.this.This);
            String[] var4 = com.rd.veuisdk.tryyy.tryy.This(QuikActivity.this.madness);
            if (null != var4) {
                var5 = var4.length;
                var3 = new AEFragmentInfo[var5];

                for (var6 = 0; var6 < var5; ++var6) {
                    var3[var6] = QuikActivity.this.This(var4[var6]);
                }
            }
        } else {
            QuikActivity.this.c = QuikActivity.this.of(QuikActivity.this.This);
        }

        int var9;
        if (QuikActivity.this.This.This.equals(iff.V)) {
            float var17 = var2;
            AEFragmentInfo var19 = QuikActivity.this.c.The();
            float var20 = var19.getDuration();
            var1.addAEFragment(var19);
            float var7 = var2 - var20;
            float var8 = 0.0F;
            var9 = var3.length;

            for (int var10 = 0; var10 < var9; ++var10) {
                var8 += var3[var10].getDuration();
            }

            var9 = (int) Math.ceil((double) (var7 / var8));
            float var23 = var20;

            for (int var11 = 0; var11 < var9; ++var11) {
                float var12 = var23;

                for (int var13 = 0; var13 < var3.length; ++var13) {
                    AEFragmentInfo var14 = var3[var13];
                    float var15 = var12 + (float) var11 * var8;
                    if (var15 <= var17) {
                        if (var15 + var14.getDuration() > var17) {
                            float var16 = var17 - var15;
                            var1.addAEFragment(var14, var15, var16);
                            break;
                        }

                        var1.addAEFragment(var14, var15);
                        var12 += var14.getDuration();
                    }
                }
            }
        } else if (null != QuikActivity.this.c && null != QuikActivity.this.c.The()) {
            QuikActivity.this.c.This((HashMap) null);
            ArrayList<String> var18 = new ArrayList();
            if (null != QuikActivity.this.c.The().getLayers()) {
                var5 = QuikActivity.this.c.The().getLayers().size();
                var6 = 0;

                for (int var21 = 0; var21 < var5; ++var21) {
                    MediaObject var22 = ((AETextMediaInfo) QuikActivity.this.This.This().get(var21)).acknowledge();
                    if (null != var22) {
                        var18.add(var22.getMediaPath());
                    } else {
                        var9 = Math.min(QuikActivity.this.be.size() - 1, var6);
                        var18.add(((MediaObject) QuikActivity.this.be.get(var9)).getMediaPath());
                        ++var6;
                    }
                }
            }

            QuikActivity.this.c.thing(var18);
            QuikActivity.this.c.This(false, QuikActivity.this.c.The());
            var1.addAEFragment(QuikActivity.this.c.The());
        }

    }

    private AETemplateInfo of(com.rd.veuisdk.tryyy.charr.doo var1) {
        String var2 = QuikActivity.this.yet.This(var1, QuikActivity.this.madness);
        AETemplateInfo var3 = null;
        if (!TextUtils.isEmpty(var2)) {
            try {
                var3 = com.rd.veuisdk.ae.doo.of(var2);
                if (null != var3) {
                    AEFragmentInfo var4 = AEFragmentUtils.loadSync(var3.i());
                    if (null != var4) {
                        HashMap var5 = new HashMap();
                        ArrayList<String> var6 = new ArrayList();
                        if (null != var1 && null != var1.This()) {
                            int var7 = var1.This().size();

                            for (int var8 = 0; var8 < var7; ++var8) {
                                AETextMediaInfo var9 = (AETextMediaInfo) var1.This().get(var8);
                                MediaObject var10 = var9.acknowledge();
                                var5.put(var9.of().getName(), var10);
                                if (null != var10) {
                                    var6.add(var10.getMediaPath());
                                } else {
                                    var6.add((String) null);
                                }
                            }
                        }

                        if (var1.This.equals(iff.V)) {
                            var3.thing(var6);
                            var3.This((HashMap) null);
                            var3.This(false, var4);
                        } else {
                            var3.thing((List) null);
                            var3.This(var5);
                            var3.This(false, var4);
                        }
                    }
                }
            } catch (JSONException var11) {
                var11.printStackTrace();
            } catch (InvalidArgumentException var12) {
                var12.printStackTrace();
            }
        }

        return var3;
    }

    private void I(boolean var1) {
        if (var1) {
            returnn.This(QuikActivity.this, string.isloading);
        }

        if (QuikActivity.this.From.isPlaying()) {
            QuikActivity.this.thing();
        }

        QuikActivity.this.From.reset();
        QuikActivity.this.From.setPreviewAspectRatio(QuikActivity.this.madness);
        QuikActivity.this.t.reset();
        QuikActivity.this.thing(QuikActivity.this.t);
        QuikActivity.this.darkness(QuikActivity.this.t);

        try {
            QuikActivity.this.t.build(QuikActivity.this.From);
            if (null != QuikActivity.this.rose) {
                try {
                    QuikActivity.this.t.changeFilter(QuikActivity.this.rose);
                } catch (InvalidArgumentException var3) {
                    var3.printStackTrace();
                }
            } else {
                QuikActivity.this.t.changeFilter(QuikActivity.this.call);
            }

            QuikActivity.this.I(0);
            QuikActivity.this.This();
        } catch (InvalidStateException var4) {
            var4.printStackTrace();
        }

    }

    private String darkness(int var1) {
        return com.rd.veuisdk.utils.charr.This((long) var1, true, true);
    }

    protected void Tempest() {
        com.rd.veuisdk.utils.casee.This((double) QuikActivity.this.thiss.getWidth(), (double) QuikActivity.this.thiss.getHeight());
    }

    private void This(final VirtualVideoView var1) {
        var1.setOnPlaybackListener(new VideoViewListener() {
            @SuppressLint("WrongConstant")
            public void onPlayerPrepared() {
                returnn.This();
                QuikActivity.this.Juliet = var1.getVideoWidth();
                QuikActivity.this.b = var1.getVideoHeight();
                float var1x = var1.getDuration();
                int var2 = switchh.This(var1x);
                com.rd.veuisdk.elsee.This().darkness(var2);
                QuikActivity.this.Tempest.setMax(var2);
                QuikActivity.this.i.setText(QuikActivity.this.darkness(var2));
                QuikActivity.this.I(0);
                int var3 = QuikActivity.this.there.getCheckedRadioButtonId();
                QuikActivity.this.Though.setVisibility(var3 != id.rb_word ? 0 : 8);
                var1.setBackgroundColor(-16777216);
                int var4 = QuikActivity.this.any.size();

                for (int var5 = 0; var5 < var4; ++var5) {
                    ((com.rd.veuisdk.tryy.doo) QuikActivity.this.any.valueAt(var5)).This();
                }

                QuikActivity.this.Tempest();
                if (QuikActivity.this.This != null && QuikActivity.this.This.This != iff.This) {
                    if (QuikActivity.this.This.This.equals(iff.darkness)) {
                        var1.setBackgroundColor(-1);
                    } else if (QuikActivity.this.This.This.equals(iff.Tempest)) {
                        var1.setBackgroundColor(-1);
                    }
                }

            }

            public boolean onPlayerError(int var1x, int var2) {
//                com.rd.vecore.utils.////LogUtile(QuikActivity.this.thing, "onPlayerError: " + var1x + "..." + var2);
                com.rd.veuisdk.utils.thisss.thing("onPlayerError: " + var1x + " ，，" + var2);
                if (var2 == -14) {
                    QuikActivity.this.I(false);
                }

                return false;
            }

            public void onPlayerCompletion() {
//                com.rd.vecore.utils.//LogUtili(QuikActivity.this.thing, "onPlayerCompletion:  播放完毕-->" + var1.getDuration());

                for (int var1x = 0; var1x < QuikActivity.this.any.size(); ++var1x) {
                    ((com.rd.veuisdk.tryy.doo) QuikActivity.this.any.valueAt(var1x)).thing();
                }

            }

            public void onGetCurrentPosition(float var1x) {
                int var2 = switchh.This(var1x);
                QuikActivity.this.This(var2);
                QuikActivity.this.I(var2);
            }
        });
        var1.setOnInfoListener(new OnInfoListener() {
            public boolean onInfo(int var1, int var2, Object var3) {
//                com.rd.vecore.utils.////LogUtili(QuikActivity.this.thing, "onInfo: " + var1 + "..." + var2 + "..." + var3);
                return true;
            }
        });
    }

    private void I(int var1) {
        QuikActivity.this.V.setText(QuikActivity.this.darkness(var1));
        QuikActivity.this.Tempest.setProgress(var1);
    }

    protected void onDestroy() {
        returnn.This();
        com.rd.veuisdk.newww.forr.This();
        com.rd.veuisdk.ifff.elsee.This().of();
        com.rd.veuisdk.ifff.gotoo.This().of();
        com.rd.veuisdk.elsee.This().This(0);
        com.rd.veuisdk.ifff.intt.This().thing();
        QuikActivity.this.unregisterReceiver(QuikActivity.this.n);
        if (null != QuikActivity.this.From) {
            QuikActivity.this.From.cleanUp();
            QuikActivity.this.From = null;
        }

        if (QuikActivity.this.That != null) {
            QuikActivity.this.That.release();
            QuikActivity.this.That = null;
        }

        com.rd.veuisdk.elsee.This().Tempest();
        super.onDestroy();
        QuikActivity.this.word = null;
        QuikActivity.this.Romeo = null;
    }

    protected void onStart() {
        super.onStart();
        QuikActivity.this.e = false;
    }

    protected void onResume() {
        super.onResume();
        if (!QuikActivity.this.II && QuikActivity.this.g != -1.0F) {
            QuikActivity.this.From.seekTo(QuikActivity.this.g);
            QuikActivity.this.I(switchh.This(QuikActivity.this.g));
            QuikActivity.this.This();
            QuikActivity.this.g = -1.0F;
        }

    }

    protected void onPause() {
        super.onPause();
        QuikActivity.this.g = -1.0F;
        if (null != QuikActivity.this.From) {
            if (QuikActivity.this.From.isPlaying()) {
                QuikActivity.this.From.pause();
            }

            QuikActivity.this.g = QuikActivity.this.From.getCurrentPosition();
        }

    }

    @SuppressLint("WrongConstant")
    public void onToast(String var1) {
        Toast.makeText(QuikActivity.this, var1, 0).show();
    }

    public void onBackPressed() {
        int var1 = QuikActivity.this.there.getCheckedRadioButtonId();
        if (var1 == id.rb_filter) {
            QuikActivity.this.darkness(true);
            QuikActivity.this.This(false);
        } else {
            if (QuikActivity.this.o instanceof doublee) {
                int var2 = QuikActivity.this.word.thing();
                if (var2 == 1) {
                    QuikActivity.this.a.This();
                }
            } else if (QuikActivity.this.o instanceof throww) {
                if (QuikActivity.this.o.From() != 0) {
                    QuikActivity.this.darkness(true);
                }
            } else {
                String var3 = QuikActivity.this.getString(string.quit_edit);
                returnn.This(QuikActivity.this, "", var3, QuikActivity.this.getString(string.cancel), new android.content.DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface var1, int var2) {
                        var1.dismiss();
                    }
                }, QuikActivity.this.getString(string.sure), new android.content.DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface var1, int var2) {
                        if (null != QuikActivity.this.From) {
                            QuikActivity.this.From.stop();
                        }

                        QuikActivity.this.finish();
                    }
                });
            }

        }
    }

    private void This(VirtualVideo var1) {
        String var2 = QuikActivity.this.yet.This(QuikActivity.this.This, QuikActivity.this.madness);
        if (!TextUtils.isEmpty(var2) && QuikActivity.this.This.thing()) {
            try {
                QuikActivity.this.c = com.rd.veuisdk.ae.doo.of(var2);
                if (null != QuikActivity.this.c) {
                    AEFragmentInfo var3 = AEFragmentUtils.loadSync(QuikActivity.this.c.i());
                    if (null != var3) {
                        HashMap var4 = new HashMap();
                        float var5 = var3.getDuration();
                        List var6 = QuikActivity.this.This.This();
                        if (null != var6) {
                            int var7 = var6.size();

                            for (int var8 = 0; var8 < var7; ++var8) {
                                AETextMediaInfo var9 = (AETextMediaInfo) var6.get(var8);
                                MediaObject var10 = var9.acknowledge();
                                List var11 = var9.of().getTimeLine();
                                if (null != var10) {
                                    var4.put(var9.of().getName(), var10);
                                } else if (QuikActivity.this.This.This == iff.thing) {
                                    int var12 = Math.min(QuikActivity.this.be.size() - 1, var8);
                                    MediaObject var13 = (MediaObject) QuikActivity.this.be.get(var12);
                                    if (var13.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                                        if (!TextUtils.isEmpty(QuikActivity.this.Hamlet)) {
                                            var4.put(var9.of().getName(), new MediaObject(QuikActivity.this.Hamlet));
                                        }
                                    } else {
                                        var4.put(var9.of().getName(), QuikActivity.this.be.get(var12));
                                    }

                                    var5 = 0.0F;
                                } else {
                                    var4.put(var9.of().getName(), (Object) null);
                                    var5 = QuikActivity.this.This(var5, var11);
                                }
                            }
                        }

                        QuikActivity.this.c.This(var4);
                        QuikActivity.this.c.This(false, var3);
                        Scene var16 = VirtualVideo.createScene();
                        var16.addAEFragment(var3, 0.0F, var5);
                        var1.addScene(var16);
                    }
                }
            } catch (JSONException var14) {
                var14.printStackTrace();
            } catch (InvalidArgumentException var15) {
                var15.printStackTrace();
            }
        }

    }

    private float This(float var1, List<TimeLine> var2) {
        int var3 = var2.size();

        for (int var4 = 0; var4 < var3; ++var4) {
            TimeLine var5 = (TimeLine) var2.get(var4);
            var1 = Math.min(var1, var5.getStartTime());
        }

        return var1;
    }

    private boolean thing(VirtualVideo var1) {
        if (null != QuikActivity.this.This) {
            if (QuikActivity.this.This.thing()) {
                QuikActivity.this.This(var1);
                var1.addScene(QuikActivity.this.of(var1));
            } else {
                Scene var2 = QuikActivity.this.of(var1);
                var1.addScene(var2);
                QuikActivity.this.This(var1, var2.getDuration());
            }
        } else {
            var1.addScene(QuikActivity.this.of(var1));
        }

        return true;
    }

    private Scene of(VirtualVideo var1) {
        Scene var2 = VirtualVideo.createScene();
        int var3 = QuikActivity.this.be.size();

        for (int var4 = 0; var4 < var3; ++var4) {
            MediaObject var5 = ((MediaObject) QuikActivity.this.be.get(var4)).clone();
            var2.addMedia(var5);
        }

        if (QuikActivity.this.This != null && QuikActivity.this.This.This != iff.This) {
            if (null != var1 && QuikActivity.this.This.This.equals(iff.i) && !TextUtils.isEmpty(QuikActivity.this.This.darkness)) {
                BlendEffectObject var6 = new BlendEffectObject(QuikActivity.this.This.darkness, EffectObjectType.SCREEN);
                var6.setFilterType("video");
                var6.setRepeat(true);
                var1.addMVEffect(var6);
            }

            QuikActivity.this.yet.This(var2, var1, QuikActivity.this.This.This, QuikActivity.this.madness, QuikActivity.this);
        }

        return var2;
    }

    private void darkness(VirtualVideo var1) {
        ArrayList var2 = com.rd.veuisdk.elsee.This().thisss();
        if (null != var2) {
            int var3 = var2.size();

            for (int var4 = 0; var4 < var3; ++var4) {
                CaptionObject var5 = (CaptionObject) var2.get(var4);
                var1.addCaption(var5);
            }
        }

        if (QuikActivity.this.This != null && FileUtils.isExist(QuikActivity.this.This.of)) {
            try {
                Music var8 = VirtualVideo.createMusic(QuikActivity.this.This.of);
                var8.setMixFactor(100);
                var8.setTimelineRange(0.0F, 0.0F);
                var1.addMusic(var8);
            } catch (InvalidArgumentException var7) {
                var7.printStackTrace();
            }
        }

        if (null != QuikActivity.this.rose) {
            try {
                var1.changeFilter(QuikActivity.this.rose);
            } catch (InvalidArgumentException var6) {
                var6.printStackTrace();
            }
        } else {
            var1.changeFilter(QuikActivity.this.call);
        }

    }

    protected void V() {
        if (!QuikActivity.this.would) {
            int var1 = QuikActivity.this.there.getCheckedRadioButtonId();
            if (var1 == id.rb_word) {
                if (QuikActivity.this.word.darkness()) {
                    if (QuikActivity.this.word.of() == 1) {
                        QuikActivity.this.a.This();
                    }

                    return;
                }
            } else if (var1 == id.rb_filter) {
                if (null != QuikActivity.this.smell) {
                    QuikActivity.this.rose = QuikActivity.this.smell.thing();
                }

                if (null != QuikActivity.this.as) {
                    QuikActivity.this.call = QuikActivity.this.as.of();
                }
            }

            QuikActivity.this.II();
        } else if (QuikActivity.this.k.useCustomExportGuide) {
            SdkEntryHandler.This().of(QuikActivity.this);
        } else {
            QuikActivity.this.ii();
        }

    }

    private void II() {
        QuikActivity.this.darkness(true);
    }

    private void ii() {
        QuikActivity.this.II = true;
        QuikActivity.this.onPause();
        QuikActivity.this.h = new VirtualVideo();
        QuikActivity.this.thing(QuikActivity.this.h);
        QuikActivity.this.darkness(QuikActivity.this.h);
        if (QuikActivity.this.l) {
            if (QuikActivity.this.k.enableTextWatermark) {
                QuikActivity.this.m = importt.This(QuikActivity.this.k.saveDir, "png");
                TextWatermarkBuilder var1 = new TextWatermarkBuilder(QuikActivity.this, QuikActivity.this.m);
                var1.setWatermarkContent(QuikActivity.this.k.textWatermarkContent);
                var1.setTextSize(QuikActivity.this.k.textWatermarkSize);
                var1.setTextColor(QuikActivity.this.k.textWatermarkColor);
                var1.setShowRect(QuikActivity.this.k.watermarkShowRectF);
                var1.setTextShadowColor(QuikActivity.this.k.textWatermarkShadowColor);
                QuikActivity.this.h.setWatermark(var1);
            } else if (voidd.isExist(QuikActivity.this, QuikActivity.this.k.watermarkPath)) {
                Watermark var2 = new Watermark(QuikActivity.this.k.watermarkPath);
                var2.setShowMode(QuikActivity.this.k.watermarkShowMode);
                if (QuikActivity.this.k.watermarkShowRectF != null) {
                    var2.setShowRect(QuikActivity.this.k.watermarkShowRectF);
                    var2.setUseLayoutRect(false);
                }

                if ((float) QuikActivity.this.From.getVideoWidth() / (float) QuikActivity.this.From.getVideoHeight() > 1.0F) {
                    if (QuikActivity.this.k.watermarkLandLayoutRectF != null) {
                        var2.setShowRect(QuikActivity.this.k.watermarkLandLayoutRectF);
                        var2.setUseLayoutRect(true);
                    } else if (QuikActivity.this.k.watermarkPortLayoutRectF != null) {
                        var2.setShowRect(QuikActivity.this.k.watermarkPortLayoutRectF);
                        var2.setUseLayoutRect(true);
                    }
                } else if (QuikActivity.this.k.watermarkPortLayoutRectF != null) {
                    var2.setShowRect(QuikActivity.this.k.watermarkPortLayoutRectF);
                    var2.setUseLayoutRect(true);
                } else if (QuikActivity.this.k.watermarkLandLayoutRectF != null) {
                    var2.setShowRect(QuikActivity.this.k.watermarkLandLayoutRectF);
                    var2.setUseLayoutRect(true);
                }

                QuikActivity.this.h.setWatermark(var2);
            }
        }

        QuikActivity.this.What();
    }

    private void What() {
        final String var1 = importt.thing(QuikActivity.this.k.saveDir);
        VideoConfig var2 = new VideoConfig();
        if (QuikActivity.this.madness == 0.56666666F) {
            var2.setVideoSize(544, 960);
        } else if (QuikActivity.this.madness == 1.7777778F) {
            var2.setVideoSize(544, 306);
        } else {
            var2.setVideoSize(720, 720);
        }

        if (QuikActivity.this.This != null && (QuikActivity.this.This.This == iff.darkness || QuikActivity.this.This.This == iff.Tempest)) {
            var2.setBackgroundColor(-1);
        }

        QuikActivity.this.h.export(QuikActivity.this, var1, var2, new ExportListener() {
            public void onExportStart() {
                QuikActivity.this.j = returnn.This(QuikActivity.this, QuikActivity.this.getString(string.exporting), false, false, new OnCancelListener() {
                    public void onCancel(DialogInterface var1x) {
                    }
                });
                QuikActivity.this.j.setCanceledOnTouchOutside(false);
                QuikActivity.this.j.This(new com.rd.veuisdk.ui.intt.doo() {
                    public void This() {
                        returnn.This(QuikActivity.this, "", QuikActivity.this.getString(string.cancel_export), QuikActivity.this.getString(string.no), new android.content.DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface var1x, int var2) {
                            }
                        }, QuikActivity.this.getString(string.yes), new android.content.DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface var1x, int var2) {
                                QuikActivity.this.j.cancel();
                                QuikActivity.this.j.dismiss();
                                QuikActivity.this.h.cancelExport();
                            }
                        });
                    }
                });
            }

            public boolean onExporting(int var1x, int var2) {
                if (null != QuikActivity.this.j) {
                    QuikActivity.this.j.This(var2);
                    QuikActivity.this.j.thing(var1x);
                }

                return true;
            }

            public void onExportEnd(int var1x) {
                QuikActivity.this.II = false;
                QuikActivity.this.h.release();
                if (null != QuikActivity.this.j) {
                    QuikActivity.this.j.cancel();
                    QuikActivity.this.j = null;
                }

                returnn.This();
                if (var1x >= VirtualVideo.RESULT_SUCCESS) {
                    QuikActivity.this.h = null;
                    VideoConfig var2 = new VideoConfig();
                    VirtualVideo.getMediaInfo(var1, var2);
                    QuikActivity.this.thing(var1);
                } else {
                    if (var1x == VirtualVideo.RESULT_EXPORT_CANCEL) {
                        QuikActivity.this.I(true);
                    } else {
                        QuikActivity.this.onToast(QuikActivity.this.getString(string.export_failed));
                    }

                    FileUtils.deleteAll(var1);
                    if (!TextUtils.isEmpty(QuikActivity.this.m)) {
                        try {
                            (new File(QuikActivity.this.m)).delete();
                        } catch (Exception var4) {
                            var4.printStackTrace();
                        }

                        QuikActivity.this.m = null;
                    }
                }

            }
        });
    }

    private void thing(String var1) {
        SdkEntryHandler.This().of(QuikActivity.this, var1);
        Intent var2 = new Intent();
        var2.putExtra("edit_result", var1);
        QuikActivity.this.setResult(-1, var2);
        QuikActivity.this.finish();
    }

    private void This(com.rd.veuisdk.fragment.forr var1) {
        QuikActivity.this.o = var1;
    }

    private void This(com.rd.veuisdk.fragment.forr var1, boolean var2) {
        QuikActivity.this.This(var1, true, var2);
    }

    private void This(final com.rd.veuisdk.fragment.forr var1, boolean var2, final boolean var3) {
        if (QuikActivity.this.o == var1) {
            QuikActivity.this.This(var1);
        } else {
            try {
                if (!var2) {
                    FragmentTransaction var4 = QuikActivity.this.getSupportFragmentManager().beginTransaction();
                    var4.replace(id.fl_fragment_container, var1);
                    var4.commit();
                    QuikActivity.this.This(var1);
                    QuikActivity.this.setViewVisibility(id.llEditorGroups, var3);
                } else {
                    Animation var6 = AnimationUtils.loadAnimation(QuikActivity.this, anim.editor_preview_slide_out);
                    var6.setAnimationListener(new AnimationListener() {
                        public void onAnimationStart(Animation var1x) {
                        }

                        public void onAnimationRepeat(Animation var1x) {
                        }

                        public void onAnimationEnd(Animation var1x) {
                            FragmentTransaction var2 = QuikActivity.this.getSupportFragmentManager().beginTransaction();
                            var2.replace(id.fl_fragment_container, var1);
                            var2.commit();
                            Animation var3x = AnimationUtils.loadAnimation(QuikActivity.this.getBaseContext(), anim.editor_preview_slide_in);
                            QuikActivity.this.findViewById(id.rlEditorMenuAndSubLayout).startAnimation(var3x);
                            QuikActivity.this.This(var1);
                            QuikActivity.this.setViewVisibility(id.llEditorGroups, var3);
                        }
                    });
                    QuikActivity.this.findViewById(id.rlEditorMenuAndSubLayout).startAnimation(var6);
                }
            } catch (Exception var5) {
                var5.printStackTrace();
            }

        }
    }
}
