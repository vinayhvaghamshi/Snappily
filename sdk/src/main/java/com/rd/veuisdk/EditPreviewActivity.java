package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface.OnDismissListener;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.SeekBar.OnSeekBarChangeListener;

import com.rd.lib.ui.ExtButton;
import com.rd.lib.ui.PreviewFrameLayout;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.VirtualVideoView;
import com.rd.vecore.VirtualVideo.OnInfoListener;
import com.rd.vecore.VirtualVideoView.VideoViewListener;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.exception.InvalidStateException;
import com.rd.vecore.listener.ExportListener;
import com.rd.vecore.models.AspectRatioFitMode;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MediaType;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.Transition;
import com.rd.vecore.models.TransitionType;
import com.rd.vecore.models.VideoConfig;
import com.rd.vecore.utils.ExportUtils;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.casee.doo;
import com.rd.veuisdk.dooo.neww;
import com.rd.veuisdk.manager.UIConfiguration;
import com.rd.veuisdk.model.ClipInfo;
import com.rd.veuisdk.model.ExtPicInfo;
import com.rd.veuisdk.model.MixInfo;
import com.rd.veuisdk.model.ShortVideoInfoImp;
import com.rd.veuisdk.model.VideoOb;
import com.rd.veuisdk.model.VideoObjectPack;
import com.rd.veuisdk.ui.DraggableAddGridView;
import com.rd.veuisdk.ui.DraggedTrashLayout;
import com.rd.veuisdk.ui.DraggedView;
import com.rd.veuisdk.ui.ExtListItemView;
import com.rd.veuisdk.ui.PriviewLayout;
import com.rd.veuisdk.ui.PriviewLinearLayout;
import com.rd.veuisdk.ui.RdSeekBar;
import com.rd.veuisdk.ui.bytee;
import com.rd.veuisdk.ui.DraggableGridView.intt;
import com.rd.veuisdk.ui.DraggedView.iff;
import com.rd.veuisdk.utils.IMediaParamImp;
import com.rd.veuisdk.utils.charr;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.switchh;
import com.rd.veuisdk.utils.throwss;
import com.rd.veuisdk.utils.tryy;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class EditPreviewActivity extends BaseActivity {
    private final String thing = "EditPreviewActivity";
    public static float This;
    private casee of;
    private neww darkness;
    private String I = null;
    private bytee acknowledge;
    private float mine;
    private boolean From;
    private boolean The;
    private boolean Tempest = false;
    private boolean V = false;
    private boolean i = false;
    private ArrayList<Scene> Though = new ArrayList();
    private int thiss;
    private VirtualVideo be;
    private Scene madness;
    private VirtualVideoView yet;
    private PreviewFrameLayout there;
    private ImageView is;
    private TextView method;
    private RdSeekBar in;
    private RelativeLayout t;
    private DraggableAddGridView Hamlet;
    private View II;
    private View ii;
    private int What = 0;
    private UIConfiguration s;
    private ShortVideoInfoImp a;
    private ViewGroup name;
    private int That = 0;
    private OnItemClickListener which;
    private int we;
    private intt call;
    private iff rose;
//    private ExtButton By;
//    private ExtButton any;
    private ExtButton other;
    private ExtButton word;
    private ExtButton would;
    private ExtButton smell;
//    private ExtButton as;
    private ExtButton sweet;
    private ExtButton Romeo;
    private ExtButton and;
    private ExtButton Juliet;
//    private ExtButton b;
    private ExtButton c;
    private TextView d;
    private ExtButton e;
    private ExtButton f;
    private ImageView g;
    private PriviewLayout h;
    private DraggedTrashLayout j;
    private DraggedView k;
    private PriviewLinearLayout l;
    private LinearLayout m;
    private OnClickListener n;
    private doo o;
    private boolean p;
    private OnInfoListener q;
    private VideoViewListener r;
    private boolean u;
    private int v;
    private int w;
    private int x;
    private int y;
    private int z;
    private int A;
    private int B;
    private int C;
    private int D;
    private int E;
    private int F;
    private int G;
    private int H;
    private int J;
    private int K;
    private int L;
    private boolean M;
    private float N;
    private boolean O;
    private boolean P;
    private OnSeekBarChangeListener Q;
    private com.rd.veuisdk.dooo.neww.doo Rr;
    private com.rd.veuisdk.ui.DraggableAddGridView.iff S;
    private boolean T;
    private BroadcastReceiver U;

    public EditPreviewActivity() {
        EditPreviewActivity.this.which = new OnItemClickListener() {
            private long thing;

            public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
                if (SystemClock.uptimeMillis() - this.thing >= 1000L) {
                    this.thing = SystemClock.uptimeMillis();
                    if (!EditPreviewActivity.this.The) {
                        EditPreviewActivity.this.thing(var3);
                    }

                    EditPreviewActivity.this.The = false;
                    EditPreviewActivity.this.This(var3, false);
                    EditPreviewActivity.this.V();
                }
            }
        };
        EditPreviewActivity.this.we = -1;
        EditPreviewActivity.this.call = new intt() {
            @SuppressLint("WrongConstant")
            public void This(int var1, final View var2) {
                EditPreviewActivity.this.k.This((iff) null);
                EditPreviewActivity.this.k.This((com.rd.veuisdk.ui.DraggedView.doo) null);
                EditPreviewActivity.this.The = true;
                EditPreviewActivity.this.thing(var1);
                EditPreviewActivity.this.Tempest = true;
                if (null != EditPreviewActivity.this.yet && EditPreviewActivity.this.yet.isPlaying()) {
                    EditPreviewActivity.this.yet.pause();
                }

                ExtListItemView var3 = (ExtListItemView) var2.findViewById(id.ivItemExt);
                if (null != var3) {
                    EditPreviewActivity.this.we = var1;
                    final Bitmap var4 = tryy.This(var3.This(), var3.getWidth() + 16, var3.getHeight() + 9);
                    EditPreviewActivity.this.l.This(false);
                    EditPreviewActivity.this.h.This(true);
                    if (null != var4) {
                        EditPreviewActivity.this.k.This(EditPreviewActivity.this.rose);
                        EditPreviewActivity.this.j.setVisibility(0);
                        final int[] var5 = new int[2];
                        var2.getLocationOnScreen(var5);
                        int[] var6 = new int[2];
                        View var7 = EditPreviewActivity.this.h.findViewById(id.rlPreview);
                        var7.getLocationOnScreen(var6);
                        final int var8 = var5[1] - var6[1];
                        final int var9 = var7.getHeight() / 2;
                        EditPreviewActivity.this.k.postDelayed(new Runnable() {
                            public void run() {
                                EditPreviewActivity.this.k.This(var9);
                                EditPreviewActivity.this.k.This(var4, var5[0], var8, var5[0] + var4.getWidth(), var8 + var4.getHeight());
                            }
                        }, 50L);
                        EditPreviewActivity.this.k.This(new com.rd.veuisdk.ui.DraggedView.doo() {
                            public void This(int var1, int var2x) {
                                if (var2x - var9 > 0 && var2x < var8 + var2.getHeight()) {
                                    EditPreviewActivity.this.Hamlet.darkness(var1, var2x - var8);
                                }

                            }
                        });
                    }
                }

            }

            public void This() {
            }
        };
        EditPreviewActivity.this.rose = new iff() {
            @SuppressLint("WrongConstant")
            public void This() {
                if (EditPreviewActivity.this.we != -1) {
                    if (EditPreviewActivity.this.j.getVisibility() == 0) {
                        EditPreviewActivity.this.j.setVisibility(8);
                    }

                    EditPreviewActivity.this.h.This(false);
                    EditPreviewActivity.this.l.This(true);
                    EditPreviewActivity.this.v = EditPreviewActivity.this.we;
                    EditPreviewActivity.this.Hamlet.Tempest();
                    EditPreviewActivity.this.h.post(new Runnable() {
                        public void run() {
                            EditPreviewActivity.this.we = -1;
                            EditPreviewActivity.this.mine();
                        }
                    });
                }

            }

            @SuppressLint("WrongConstant")
            public void thing() {
                if (EditPreviewActivity.this.j.getVisibility() == 0) {
                    EditPreviewActivity.this.j.setVisibility(8);
                }

                EditPreviewActivity.this.h.This(false);
                EditPreviewActivity.this.l.This(true);
                EditPreviewActivity.this.h.post(new Runnable() {
                    public void run() {
                        EditPreviewActivity.this.Hamlet.V();
                        EditPreviewActivity.this.Though();
                    }
                });
            }
        };
        EditPreviewActivity.this.n = new OnClickListener() {
            public void onClick(View var1) {
                if (EditPreviewActivity.this.yet.isPlaying()) {
                    EditPreviewActivity.this.V();
                } else {
                    EditPreviewActivity.this.Tempest();
                }

            }
        };
        EditPreviewActivity.this.o = new doo() {
            public void This(int var1) {
                EditPreviewActivity.this.V();
                if (var1 >= 0) {
                    EditPreviewActivity.this.yet.seekTo(switchh.This(var1));
                }

            }

            public void thing(int var1) {
                if (var1 >= 0) {
                    EditPreviewActivity.this.yet.seekTo(switchh.This(var1));
                }

            }

            @SuppressLint("WrongConstant")
            public void This(ArrayList<MediaObject> var1) {
                EditPreviewActivity.this.Tempest = true;
                EditPreviewActivity.this.i();
                EditPreviewActivity.this.t.setVisibility(8);
                EditPreviewActivity.this.in.setVisibility(0);
                EditPreviewActivity.this.is.setVisibility(0);
                EditPreviewActivity.this.II.setVisibility(0);
                EditPreviewActivity.this.ii.setVisibility(8);
                EditPreviewActivity.this.e.setVisibility(0);
                EditPreviewActivity.this.f.setVisibility(0);
                Scene var2 = (Scene) EditPreviewActivity.this.Though.remove(EditPreviewActivity.this.v);
                EditPreviewActivity.this.darkness.of(var2);
                MediaObject var3 = (MediaObject) var2.getAllMedia().get(0);
                if (var3 != null && var3.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                    VideoOb var4 = (VideoOb) var3.getTag();
                    if (var4 != null) {
                        int var5 = var4.From;

                        for (int var6 = 0; var6 < var1.size(); ++var6) {
                            MediaObject var7 = (MediaObject) var1.get(var6);
                            Scene var8 = VirtualVideo.createScene();
                            var8.addMedia(var7);
                            EditPreviewActivity.this.darkness.This(var6 + EditPreviewActivity.this.v, var8);
                            EditPreviewActivity.this.Though.add(var6 + EditPreviewActivity.this.v, var8);
                            var7.setTag(new VideoOb(var7.getTrimStart(), var7.getTrimEnd(), 0.0F, var7.getDuration(), 0.0F, var7.getDuration(), var5, var4.of(), var4.darkness()));
                        }
                    }
                }

                if (null != var2) {
                    var2.getAllMedia().clear();
                }

                if (null != var1) {
                    var1.clear();
                }

                EditPreviewActivity.this.V = false;
                EditPreviewActivity.this.darkness(EditPreviewActivity.this.v);
                EditPreviewActivity.this.k.This(false);
                EditPreviewActivity.this.Though();
                EditPreviewActivity.this.thing(true);
                EditPreviewActivity.this.This(EditPreviewActivity.this.v, false);
            }

            public void This() {
                EditPreviewActivity.this.onBackPressed();
                EditPreviewActivity.this.I();
            }

            public void This(ArrayList<MediaObject> var1, int var2) {
                EditPreviewActivity.this.V = true;
                boolean var3 = EditPreviewActivity.this.yet.isPlaying();
                EditPreviewActivity.this.of.This(false);
                EditPreviewActivity.this.yet.reset();
                EditPreviewActivity.this.be.reset();
                int var4 = var1.size();

                for (int var5 = 0; var5 < var4; ++var5) {
                    Scene var6 = VirtualVideo.createScene();
                    var6.addMedia((MediaObject) var1.get(var5));
                    EditPreviewActivity.this.be.addScene(var6);
                }

                EditPreviewActivity.this.This(AspectRatioFitMode.KEEP_ASPECTRATIO);

                try {
                    EditPreviewActivity.this.be.build(EditPreviewActivity.this.yet);
                } catch (InvalidStateException var7) {
                    var7.printStackTrace();
                }

                EditPreviewActivity.this.yet.seekTo(switchh.This(var2));
                if (var3) {
                    EditPreviewActivity.this.Tempest();
                } else {
                    EditPreviewActivity.this.V();
                }

                EditPreviewActivity.this.p = true;
                if (null != var1) {
                    var1.clear();
                }

            }

            public void of(int var1) {
                if (EditPreviewActivity.this.yet.isPlaying()) {
                    EditPreviewActivity.this.yet.pause();
                }

                if (var1 >= 0) {
                    EditPreviewActivity.this.yet.seekTo(switchh.This(var1));
                }

            }

            public void thing() {
                EditPreviewActivity.this.V();
            }
        };
        EditPreviewActivity.this.p = false;
        EditPreviewActivity.this.q = new OnInfoListener() {
            public boolean onInfo(int var1, int var2, Object var3) {
                if (var1 == 2) {
                    returnn.This(EditPreviewActivity.this, string.isloading, false, (OnCancelListener) null);
                } else if (var1 == VirtualVideo.INFO_WHAT_GET_VIDEO_HIGHTLIGHTS) {
                    int[] var4 = (int[]) ((int[]) var3);
                    EditPreviewActivity.this.in.This(var4);
                }

                return false;
            }
        };
        EditPreviewActivity.this.r = new VideoViewListener() {
            public void onPlayerPrepared() {
                returnn.This();
                EditPreviewActivity.this.This(EditPreviewActivity.this.yet.getWidth(), EditPreviewActivity.this.yet.getHeight());
                EditPreviewActivity.this.darkness.notifyDataSetChanged();
                EditPreviewActivity.this.yet.setFilterType(0);
                EditPreviewActivity.this.What = switchh.This(EditPreviewActivity.this.yet.getDuration());
                EditPreviewActivity.this.method.setText(EditPreviewActivity.this.I(switchh.This(EditPreviewActivity.this.yet.getCurrentPosition())) + "/" + EditPreviewActivity.this.I(EditPreviewActivity.this.What));
                if (EditPreviewActivity.this.of.of()) {
                    EditPreviewActivity.this.of.This(true);
                } else {
                    EditPreviewActivity.this.in.setMax(EditPreviewActivity.this.What);
                }

                if (EditPreviewActivity.this.O && EditPreviewActivity.this.yet != null) {
                    EditPreviewActivity.this.thing(false);
                }

            }

            public boolean onPlayerError(int var1, int var2) {
                returnn.This();
                returnn.This(EditPreviewActivity.this, "", EditPreviewActivity.this.getString(string.error_preview_crop), EditPreviewActivity.this.getString(string.sure), (android.content.DialogInterface.OnClickListener) null, (String) null, (android.content.DialogInterface.OnClickListener) null);
                return false;
            }

            @SuppressLint("WrongConstant")
            public void onPlayerCompletion() {
                EditPreviewActivity.this.is.setImageResource(drawable.btn_play);
                if (!EditPreviewActivity.this.of.of()) {
                    EditPreviewActivity.this.is.setVisibility(0);
                }

                EditPreviewActivity.this.yet.seekTo(0.0F);
                EditPreviewActivity.this.in.setProgress(0);
                EditPreviewActivity.this.method.setText(EditPreviewActivity.this.I(0) + "/" + EditPreviewActivity.this.I(EditPreviewActivity.this.What));
                if (EditPreviewActivity.this.of.of()) {
                    EditPreviewActivity.this.of.darkness();
                }

            }

            public void onGetCurrentPosition(float var1) {
                if (var1 != 0.0F) {
                    int var2 = switchh.This(var1);
                    EditPreviewActivity.this.method.setText(EditPreviewActivity.this.I(var2) + "/" + EditPreviewActivity.this.I(EditPreviewActivity.this.What));
                    EditPreviewActivity.this.in.setProgress(var2);
                    if (EditPreviewActivity.this.V) {
                        if (EditPreviewActivity.this.of.of()) {
                            EditPreviewActivity.this.of.This(var2);
                        }
                    } else if (EditPreviewActivity.this.of.of()) {
                        EditPreviewActivity.this.of.This(var2);
                    }

                }
            }
        };
        EditPreviewActivity.this.u = false;
        EditPreviewActivity.this.v = 0;
        EditPreviewActivity.this.w = -1;
        EditPreviewActivity.this.x = 7;
        EditPreviewActivity.this.y = 10;
        EditPreviewActivity.this.z = 11;
        EditPreviewActivity.this.A = 12;
        EditPreviewActivity.this.B = 13;
        EditPreviewActivity.this.C = 14;
        EditPreviewActivity.this.D = 15;
        EditPreviewActivity.this.E = 16;
        EditPreviewActivity.this.F = 17;
        EditPreviewActivity.this.G = 18;
        EditPreviewActivity.this.H = 19;
        EditPreviewActivity.this.J = 20;
        EditPreviewActivity.this.K = 21;
        EditPreviewActivity.this.L = 22;
        EditPreviewActivity.this.M = false;
        EditPreviewActivity.this.N = 0.5F;
        EditPreviewActivity.this.O = false;
        EditPreviewActivity.this.P = false;
        EditPreviewActivity.this.Q = new OnSeekBarChangeListener() {
            private boolean thing;

            public void onStopTrackingTouch(SeekBar var1) {
                if (this.thing) {
                    EditPreviewActivity.this.Tempest();
                }

            }

            public void onStartTrackingTouch(SeekBar var1) {
                if (EditPreviewActivity.this.yet.isPlaying()) {
                    EditPreviewActivity.this.V();
                    this.thing = true;
                } else {
                    this.thing = false;
                }

            }

            @SuppressLint("SetTextI18n")
            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                if (var3) {
                    EditPreviewActivity.this.method.setText(EditPreviewActivity.this.I(var2) + "/" + EditPreviewActivity.this.I(switchh.This(EditPreviewActivity.this.yet.getDuration())));
                    EditPreviewActivity.this.yet.seekTo(switchh.This(var2));
                }

            }
        };
        EditPreviewActivity.this.Rr = new com.rd.veuisdk.dooo.neww.doo() {
            public void This(int var1) {
                if (EditPreviewActivity.this.darkness.getCount() == 1) {
                    int var2 = string.just_only_one_scene;

                    try {
                        Scene var3 = EditPreviewActivity.this.darkness.of(0);
                        if (null != var3) {
                            List var4 = var3.getAllMedia();
                            if (null != var4 && var4.size() >= 1) {
                                MediaType var5 = ((MediaObject) var4.get(0)).getMediaType();
                                if (var5 == MediaType.MEDIA_VIDEO_TYPE) {
                                    var2 = string.just_only_one_video;
                                } else if (var5 == MediaType.MEDIA_IMAGE_TYPE) {
                                    var2 = string.just_only_one_image;
                                }
                            }
                        }
                    } catch (Exception var6) {
                        var6.printStackTrace();
                    }

                    returnn.This(EditPreviewActivity.this, (String) null, EditPreviewActivity.this.getString(var2), 0);
                } else {
                    EditPreviewActivity.this.onCreateDialog(3).show();
                }

            }

            public boolean thing(int var1) {
                if (var1 >= EditPreviewActivity.this.Though.size()) {
                    return false;
                } else {
                    MediaObject var2 = (MediaObject) ((Scene) EditPreviewActivity.this.Though.get(var1)).getAllMedia().get(0);
                    VideoOb var3 = (VideoOb) var2.getTag();
                    if (var3 == null) {
                        return false;
                    } else {
                        return var3.From == 1;
                    }
                }
            }
        };
        EditPreviewActivity.this.S = new com.rd.veuisdk.ui.DraggableAddGridView.iff() {
            @SuppressLint("WrongConstant")
            public void This(int var1) {
                EditPreviewActivity.this.w = var1 + 1;
                EditPreviewActivity.this.name.setVisibility(8);
                EditPreviewActivity.this.of(true);
                EditPreviewActivity.this.darkness.thing(-1);
                EditPreviewActivity.this.This(var1, true);
                EditPreviewActivity.this.V();
            }

            public void thing(int var1) {
                if (var1 == 1) {
                    EditPreviewActivity.this.w = -1;
                    if (EditPreviewActivity.this.i) {
                        SdkEntryHandler.This().thing(EditPreviewActivity.this);
                    } else {
                        int var2 = EditPreviewActivity.this.madness();
                        if (var2 == 0) {
                            EditPreviewActivity.this.onToast(EditPreviewActivity.this.getString(string.media_un_exceed_num, new Object[]{EditPreviewActivity.this.s.mediaCountLimit}));
                        } else {
                            SelectMediaActivity.This(EditPreviewActivity.this, true, EditPreviewActivity.this.getIntent().getBooleanExtra("lottie_image", false), var2, 10);
                        }
                    }
                } else if (var1 == 2) {
                    EditPreviewActivity.this.T = false;
                    EditPreviewActivity.this.be();
                }

            }

            public void This(ArrayList<Scene> var1, int var2) {
                EditPreviewActivity.this.Though = var1;
                EditPreviewActivity.this.thing(var2);
            }
        };
        EditPreviewActivity.this.T = true;
        EditPreviewActivity.this.U = new BroadcastReceiver() {
            public void onReceive(Context var1, Intent var2) {
                if (EditPreviewActivity.this.T) {
                    String var3 = var2.getAction();
                    if (TextUtils.equals(var3, "album_customize")) {
                        EditPreviewActivity.this.This(var2);
                    }
                }

            }
        };
    }

    private float This(int var1) {
        if (var1 == 2) {
            return 1.7777778F;
        } else if (var1 == 1) {
            return 1.0F;
        } else {
            return var1 == 3 ? 0.5625F : 0.0F;
        }
    }

    protected void onCreate(Bundle var1) {
        super.onCreate(var1);
        EditPreviewActivity.this.setContentView(R.layout.activity_edit_preview);
        int var2 = EditPreviewActivity.this.getIntent().getIntExtra("intent_extra_short_id", -1);
        Intent var3 = EditPreviewActivity.this.getIntent();
        EditPreviewActivity.this.s = SdkEntry.getSdkService().of();
        if (var2 != -1) {
            com.rd.veuisdk.ifff.iff.This().This(EditPreviewActivity.this);
            EditPreviewActivity.this.a = com.rd.veuisdk.ifff.iff.This().This(var2);
            if (null == EditPreviewActivity.this.a) {
                EditPreviewActivity.this.finish();
                return;
            }

            EditPreviewActivity.this.Though = EditPreviewActivity.this.a.mine();
            EditPreviewActivity.this.thiss = EditPreviewActivity.this.a.thing();
        } else {
            EditPreviewActivity.this.Though = var3.getParcelableArrayListExtra("intent_extra_scene");
            EditPreviewActivity.this.thiss = var3.getIntExtra("edit_proportion_status", 0);
            if (EditPreviewActivity.this.s.isEnableWizard()) {
                if (EditPreviewActivity.this.s.videoProportion == 0) {
                    EditPreviewActivity.this.thiss = 0;
                } else if (EditPreviewActivity.this.s.videoProportion == 1) {
                    EditPreviewActivity.this.thiss = 1;
                } else {
                    EditPreviewActivity.this.thiss = 2;
                }
            }
        }

        EditPreviewActivity.this.That = EditPreviewActivity.this.thiss;
        com.rd.veuisdk.utils.intt.thing(EditPreviewActivity.this);
        EditPreviewActivity.this.i = EditPreviewActivity.this.s.useCustomAlbum;
        EditPreviewActivity.this.mine = 0.0F;
        EditPreviewActivity.this.darkness = new neww(EditPreviewActivity.this, EditPreviewActivity.this.getLayoutInflater());
        EditPreviewActivity.this.darkness.This(EditPreviewActivity.this.Rr);
        IntentFilter var4 = new IntentFilter();
        var4.addAction("album_customize");
        EditPreviewActivity.this.registerReceiver(EditPreviewActivity.this.U, var4);
        Iterator var5 = EditPreviewActivity.this.Though.iterator();

        while (var5.hasNext()) {
            Scene var6 = (Scene) var5.next();
            EditPreviewActivity.this.This((MediaObject) var6.getAllMedia().get(0), 0, (ExtPicInfo) null);
            EditPreviewActivity.this.darkness.thing(var6);
        }

        EditPreviewActivity.this.I = var3.getStringExtra("temp_file");
        EditPreviewActivity.this.darkness();
        EditPreviewActivity.this.acknowledge = new bytee(EditPreviewActivity.this);
        EditPreviewActivity.this.acknowledge.setOnDismissListener(new OnDismissListener() {
            public void onDismiss(DialogInterface var1) {
                EditPreviewActivity.this.thisss();
            }
        });
        EditPreviewActivity.this.Hamlet.This(EditPreviewActivity.this.Though);
        if (EditPreviewActivity.this.s.isHideSort()) {
            EditPreviewActivity.this.Hamlet.of(true);
        }

        EditPreviewActivity.this.darkness(EditPreviewActivity.this.v);
        EditPreviewActivity.this.Though();
        EditPreviewActivity.this.Tempest();
    }

    protected void onNewIntent(Intent var1) {
        super.onNewIntent(var1);
        Intent var2 = new Intent();
        var2.setAction(var1.getStringExtra("action"));
        var2.putExtra("intent_key_video_path", var1.getStringExtra("intent_key_video_path"));
        EditPreviewActivity.this.sendBroadcast(var2);
        EditPreviewActivity.this.finish();
    }

    private void This(int var1, boolean var2) {
        float var3 = 0.0F;
        if (var2) {
            ++var1;
        }

        for (int var4 = 0; var4 < var1; ++var4) {
            Scene var5 = (Scene) EditPreviewActivity.this.Though.get(var4);
            Transition var6 = var5.getTransition();
            var3 += var5.getDuration();
            if (var6 != null && EditPreviewActivity.this.of(var4 + 1)) {
                if (var6.getType() != TransitionType.TRANSITION_NULL && var6.getType() != TransitionType.TRANSITION_BLINK_BLACK && var6.getType() != TransitionType.TRANSITION_BLINK_WHITE) {
                    var3 -= var6.getDuration();
                    if (!var2 && var4 == var1 - 1) {
                        var3 += var6.getDuration();
                    }
                } else if (var4 == var1 - 1) {
                    if (var2) {
                        var3 -= var6.getDuration();
                    } else {
                        var3 += var6.getDuration();
                    }
                }
            }
        }

        if (var2) {
            var3 -= 0.1F;
        } else {
            var3 += 0.1F;
        }

        if (var3 < 0.0F) {
            var3 = 0.0F;
        }

        if (var1 == 0) {
            var3 = 0.0F;
        }

        EditPreviewActivity.this.This(var3);
    }

    private void This(float var1) {
        if (null != EditPreviewActivity.this.yet) {
            EditPreviewActivity.this.yet.seekTo(var1);
            EditPreviewActivity.this.in.setProgress(switchh.This(var1));
            EditPreviewActivity.this.method.setText(EditPreviewActivity.this.I(switchh.This(EditPreviewActivity.this.yet.getCurrentPosition())) + "/" + EditPreviewActivity.this.I(EditPreviewActivity.this.What));
        }

    }

    private void thing(int var1) {
        EditPreviewActivity.this.v = var1;
        EditPreviewActivity.this.w = -1;
        EditPreviewActivity.this.Hamlet.The();
        EditPreviewActivity.this.darkness.thing(EditPreviewActivity.this.v);
        EditPreviewActivity.this.thing();
        EditPreviewActivity.this.This();
    }

    private void This(AspectRatioFitMode var1) {
        Iterator var2 = EditPreviewActivity.this.Though.iterator();

        while (var2.hasNext()) {
            Scene var3 = (Scene) var2.next();
            Iterator var4 = var3.getAllMedia().iterator();

            while (var4.hasNext()) {
                MediaObject var5 = (MediaObject) var4.next();
                var5.setAspectRatioFitMode(var1);
            }
        }

    }

    private void This() {
        EditPreviewActivity.this.d.setText(string.partedit);
        EditPreviewActivity.this.The();
    }

    @SuppressLint("WrongConstant")
    private void thing() {
        EditPreviewActivity.this.madness = EditPreviewActivity.this.darkness.of(EditPreviewActivity.this.v);
        if (null == EditPreviewActivity.this.madness) {
            Log.e("EditPreviewActivity", "onListViewItemSelected:  mCurrentScene is null");
        } else {
            MediaObject var1 = (MediaObject) EditPreviewActivity.this.madness.getAllMedia().get(0);
            EditPreviewActivity.this.name.setVisibility(0);
            EditPreviewActivity.this.of(false);
            EditPreviewActivity.this.sweet.setVisibility(!EditPreviewActivity.this.s.isHideTransition() && EditPreviewActivity.this.v < EditPreviewActivity.this.darkness.thing() - 1 ? 0 : 8);
            if (var1.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                EditPreviewActivity.this.of();
            } else {
                VideoOb var2 = (VideoOb) var1.getTag();
                EditPreviewActivity.this.This(var2.From == 1);
            }

        }
    }

    @SuppressLint("WrongConstant")
    private void of() {
        EditPreviewActivity.this.word.setVisibility(8);
        EditPreviewActivity.this.c.setVisibility(EditPreviewActivity.this.s.isHideMix() ? 8 : 0);
        EditPreviewActivity.this.Romeo.setVisibility(EditPreviewActivity.this.s.isHideFilter() ? 8 : 0);
//        EditPreviewActivity.this.b.setVisibility(EditPreviewActivity.this.s.isHideEffects() ? 8 : 0);
        EditPreviewActivity.this.Juliet.setVisibility(EditPreviewActivity.this.s.isHideFilter() ? 8 : 0);
        EditPreviewActivity.this.other.setVisibility(EditPreviewActivity.this.s.isHideSpeed() ? 8 : 0);
        EditPreviewActivity.this.smell.setVisibility(EditPreviewActivity.this.s.isHideEdit() ? 8 : 0);
//        EditPreviewActivity.this.By.setVisibility(EditPreviewActivity.this.s.isHideTrim() ? 8 : 0);
//        EditPreviewActivity.this.any.setVisibility(EditPreviewActivity.this.s.isHideSplit() ? 8 : 0);
//        EditPreviewActivity.this.as.setVisibility(EditPreviewActivity.this.s.isHideReverse() ? 8 : 0);
        EditPreviewActivity.this.and.setVisibility(EditPreviewActivity.this.s.isHideCopy() ? 8 : 0);
    }

    @SuppressLint("WrongConstant")
    private void This(boolean var1) {
//        EditPreviewActivity.this.any.setVisibility(8);
        EditPreviewActivity.this.other.setVisibility(8);
        EditPreviewActivity.this.c.setVisibility(EditPreviewActivity.this.s.isHideMix() ? 8 : 0);
//        EditPreviewActivity.this.b.setVisibility(EditPreviewActivity.this.s.isHideEffects() ? 8 : 0);
//        EditPreviewActivity.this.as.setVisibility(8);
        EditPreviewActivity.this.would.setVisibility(var1 ? 0 : 8);
//        EditPreviewActivity.this.By.setVisibility(8);
        if (var1) {
            EditPreviewActivity.this.smell.setVisibility(8);
            EditPreviewActivity.this.word.setVisibility(8);
            EditPreviewActivity.this.Romeo.setVisibility(8);
            EditPreviewActivity.this.Juliet.setVisibility(8);
        } else {
            EditPreviewActivity.this.smell.setVisibility(EditPreviewActivity.this.s.isHideEdit() ? 8 : 0);
            EditPreviewActivity.this.word.setVisibility(EditPreviewActivity.this.s.isHideDuration() ? 8 : 0);
            EditPreviewActivity.this.Romeo.setVisibility(EditPreviewActivity.this.s.isHideFilter() ? 8 : 0);
            EditPreviewActivity.this.Juliet.setVisibility(EditPreviewActivity.this.s.isHideFilter() ? 8 : 0);
        }

        EditPreviewActivity.this.and.setVisibility(EditPreviewActivity.this.s.isHideCopy() ? 8 : 0);
    }

    @SuppressLint("WrongConstant")
    private void darkness() {
        EditPreviewActivity.this.yet = (VirtualVideoView) EditPreviewActivity.this.findViewById(id.vvMediaPlayer);
        EditPreviewActivity.this.there = (PreviewFrameLayout) EditPreviewActivity.this.findViewById(id.rlPreview);
        EditPreviewActivity.this.is = (ImageView) EditPreviewActivity.this.findViewById(id.ivPlayerState);
        EditPreviewActivity.this.method = (TextView) EditPreviewActivity.this.findViewById(id.tvEditorDuration);
        EditPreviewActivity.this.in = (RdSeekBar) EditPreviewActivity.this.findViewById(id.sbPreview);
        EditPreviewActivity.this.t = (RelativeLayout) EditPreviewActivity.this.findViewById(id.rlSplitView);
        EditPreviewActivity.this.Hamlet = (DraggableAddGridView) EditPreviewActivity.this.findViewById(id.gridVideosDstArray);
        EditPreviewActivity.this.II = EditPreviewActivity.this.findViewById(R.id.preview_edit_layout);
        EditPreviewActivity.this.ii = EditPreviewActivity.this.findViewById(id.split_layout);
//        EditPreviewActivity.this.By = (ExtButton) EditPreviewActivity.this.findViewById(id.preview_trim);
        EditPreviewActivity.this.Romeo = (ExtButton) EditPreviewActivity.this.findViewById(R.id.preview_filter);
//        EditPreviewActivity.this.b = (ExtButton) EditPreviewActivity.this.findViewById(id.preview_effect);
        EditPreviewActivity.this.c = (ExtButton) EditPreviewActivity.this.findViewById(id.preview_mix);
//        EditPreviewActivity.this.any = (ExtButton) EditPreviewActivity.this.findViewById(id.preview_spilt);
        EditPreviewActivity.this.other = (ExtButton) EditPreviewActivity.this.findViewById(id.preview_speed);
        EditPreviewActivity.this.word = (ExtButton) EditPreviewActivity.this.findViewById(id.preview_duration);
        EditPreviewActivity.this.would = (ExtButton) EditPreviewActivity.this.findViewById(id.preview_text);
        EditPreviewActivity.this.smell = (ExtButton) EditPreviewActivity.this.findViewById(id.preview_edit);
//        EditPreviewActivity.this.as = (ExtButton) EditPreviewActivity.this.findViewById(id.preview_reverse);
        EditPreviewActivity.this.sweet = (ExtButton) EditPreviewActivity.this.findViewById(R.id.preview_transition_menu);
        EditPreviewActivity.this.and = (ExtButton) EditPreviewActivity.this.findViewById(id.preview_copy);
        EditPreviewActivity.this.Juliet = (ExtButton) EditPreviewActivity.this.findViewById(id.preview_toning);
        EditPreviewActivity.this.d = (TextView) EditPreviewActivity.this.findViewById(id.tvTitle);
        EditPreviewActivity.this.e = (ExtButton) EditPreviewActivity.this.findViewById(id.btnLeft);
        EditPreviewActivity.this.f = (ExtButton) EditPreviewActivity.this.findViewById(id.btnRight);
        EditPreviewActivity.this.g = (ImageView) EditPreviewActivity.this.findViewById(id.ivProportion);
        EditPreviewActivity.this.h = (PriviewLayout) EditPreviewActivity.this.findViewById(id.mroot_priview_layout);
        EditPreviewActivity.this.j = (DraggedTrashLayout) EditPreviewActivity.this.findViewById(id.thelinearDraggedLayout);
        EditPreviewActivity.this.k = (DraggedView) EditPreviewActivity.this.findViewById(id.dragged_info_trash_View);
        EditPreviewActivity.this.l = (PriviewLinearLayout) EditPreviewActivity.this.findViewById(id.the_priview_layout_content);
        EditPreviewActivity.this.name = (ViewGroup) EditPreviewActivity.this.findViewById(id.clip_part_menu_layout);
        EditPreviewActivity.this.m = (LinearLayout) EditPreviewActivity.this.findViewById(id.addmenus);
        EditPreviewActivity.this.be = new VirtualVideo();
        EditPreviewActivity.this.there.setClickable(true);
        EditPreviewActivity.this.there.setAspectRatio((double) com.rd.veuisdk.utils.intt.This);
        if (EditPreviewActivity.this.getIntent().getBooleanExtra("lottie_image", false)) {
            EditPreviewActivity.this.findViewById(id.preview_addvideo).setVisibility(8);
        } else if (EditPreviewActivity.this.s.albumSupportFormatType == 2) {
            EditPreviewActivity.this.findViewById(id.preview_addvideo).setVisibility(8);
        } else if (EditPreviewActivity.this.s.albumSupportFormatType == 1) {
            EditPreviewActivity.this.findViewById(id.preview_addimage).setVisibility(8);
        }

        EditPreviewActivity.this.e.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                if (EditPreviewActivity.this.s.isEnableWizard()) {
                    EditPreviewActivity.this.onCreateDialog(5).show();
                } else {
                    if (EditPreviewActivity.this.Tempest) {
                        EditPreviewActivity.this.onCreateDialog(1).show();
                    } else {
                        EditPreviewActivity.this.setResult(0);
                        EditPreviewActivity.this.finish();
                        EditPreviewActivity.this.overridePendingTransition(0, 0);
                    }

                }
            }
        });
        EditPreviewActivity.this.e.setPadding(25, 0, 0, 0);
        EditPreviewActivity.this.d.setText(string.partedit);
        EditPreviewActivity.this.e.setCompoundDrawablesWithIntrinsicBounds(drawable.public_menu_cancel, 0, 0, 0);
        EditPreviewActivity.this.f.setVisibility(0);
        EditPreviewActivity.this.f.setText("");
        if (EditPreviewActivity.this.s.isEnableWizard()) {
            EditPreviewActivity.this.f.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            EditPreviewActivity.this.f.setText(R.string.next_step);
            EditPreviewActivity.this.f.setTextColor(EditPreviewActivity.this.getResources().getColor(color.main_orange));
        } else {
            EditPreviewActivity.this.f.setCompoundDrawablesWithIntrinsicBounds(drawable.public_menu_sure, 0, 0, 0);
        }

        EditPreviewActivity.this.f.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                EditPreviewActivity.this.acknowledge();
            }
        });
        EditPreviewActivity.this.t.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                EditPreviewActivity.this.clickView((View) null);
            }
        });
        EditPreviewActivity.this.in.setOnSeekBarChangeListener(EditPreviewActivity.this.Q);
        EditPreviewActivity.this.in.setMax(100);
        EditPreviewActivity.this.The();
        if (!EditPreviewActivity.this.s.enableMV) {
            EditPreviewActivity.this.g.setOnClickListener(new OnClickListener() {
                public void onClick(View var1) {
                    EditPreviewActivity.this.acknowledge.show();
                    EditPreviewActivity.this.acknowledge.This = EditPreviewActivity.this.thiss;
                    EditPreviewActivity.this.acknowledge.This();
                }
            });
        }

        EditPreviewActivity.this.of = new casee(EditPreviewActivity.this, EditPreviewActivity.this.h, EditPreviewActivity.this.o);
        EditPreviewActivity.this.mine = -1.0F;
        EditPreviewActivity.this.yet.setOnPlaybackListener(EditPreviewActivity.this.r);
        EditPreviewActivity.this.yet.setOnInfoListener(EditPreviewActivity.this.q);
        EditPreviewActivity.this.yet.setOnClickListener(EditPreviewActivity.this.n);
        EditPreviewActivity.this.is.setOnClickListener(EditPreviewActivity.this.n);
        EditPreviewActivity.this.Hamlet.This(EditPreviewActivity.this.call);
        EditPreviewActivity.this.Hamlet.This(EditPreviewActivity.this.which);
        EditPreviewActivity.this.Hamlet.This(EditPreviewActivity.this.S);
        EditPreviewActivity.this.Hamlet.This(dimen.priview_item_width_plus, dimen.priview_item_height_plus);
        EditPreviewActivity.this.Hamlet.This(EditPreviewActivity.this.s.isHideTransition());
    }

    @SuppressLint("WrongConstant")
    private void I() {
        EditPreviewActivity.this.k.This(false);
        EditPreviewActivity.this.in.setVisibility(0);
        EditPreviewActivity.this.t.setVisibility(8);
        EditPreviewActivity.this.V = false;
        EditPreviewActivity.this.Though();
        EditPreviewActivity.this.thing(true);
        EditPreviewActivity.this.This(EditPreviewActivity.this.v, false);
    }

    private void acknowledge() {
        EditPreviewActivity.this.u = true;
        int var1 = (int) SdkEntry.getSdkService().thing().importVideoDuration;
        if (var1 != 0 && EditPreviewActivity.this.yet.getDuration() >= (float) var1) {
            returnn.This(EditPreviewActivity.this, "", EditPreviewActivity.this.getString(string.import_duration_limit, new Object[]{var1}), 2500);
        } else {
            Intent var2 = new Intent();
            var2.putExtra("intent_extra_scene", EditPreviewActivity.this.Though);
            if (null != EditPreviewActivity.this.a) {
                var2.putExtra("intent_extra_short_id", EditPreviewActivity.this.a.getId());
            }

            var2.putExtra("extra_media_proportion", EditPreviewActivity.this.This(EditPreviewActivity.this.thiss));
            var2.putExtra("edit_proportion_status", EditPreviewActivity.this.thiss);
            var2.putExtra("extra_player_width", EditPreviewActivity.this.yet.getWordLayout().getWidth());
            var2.putExtra("extra_player_height", EditPreviewActivity.this.yet.getWordLayout().getHeight());
            var2.putExtra("extra_last_duration", EditPreviewActivity.this.What);
            var2.putExtra("extra_is_edit_part", EditPreviewActivity.this.Tempest);
            if (EditPreviewActivity.this.s.isEnableWizard()) {
                var2.setClass(EditPreviewActivity.this, VideoEditActivity.class);
                EditPreviewActivity.this.startActivityForResult(var2, 18);
            } else {
                EditPreviewActivity.this.setResult(-1, var2);
                EditPreviewActivity.this.finish();
            }

            EditPreviewActivity.this.overridePendingTransition(0, 0);
        }
    }

    @SuppressLint("WrongConstant")
    public void onPreviewOptionClick(View var1) {
        int var2 = var1.getId();
        if (EditPreviewActivity.this.v >= 0) {
            EditPreviewActivity.this.i();
            Scene var3 = EditPreviewActivity.this.darkness.of(EditPreviewActivity.this.v);
            if (var2 != id.preview_mix) {
                if (var2 == id.preview_toning) {
                    MediaFilterConfigActivity.This(EditPreviewActivity.this, var3, 20);
                } else if (var2 == id.preview_filter) {
                    MediaFilterActivity.This(EditPreviewActivity.this, var3, 19);
                } else {
                    MediaObject var4;
                    if (var2 == id.preview_effect) {
                        var4 = (MediaObject) var3.getAllMedia().get(0);
                        MediaEffectActivity.This(EditPreviewActivity.this, var4, 21);
                    } else if (var2 == id.preview_spilt) {
                        var4 = (MediaObject) var3.getAllMedia().get(0);
                        if (var4.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                            float var5 = 0.5F;
                            EditPreviewActivity.this.madness = EditPreviewActivity.this.darkness.of(EditPreviewActivity.this.v);
                            if (EditPreviewActivity.this.madness.getDuration() <= 0.5F) {
                                switchh.thing(EditPreviewActivity.this, EditPreviewActivity.this.getString(string.video_duration_too_short_to_split, new Object[]{0.5F}));
                            } else {
                                EditPreviewActivity.this.k.This(true);
                                EditPreviewActivity.this.in.setVisibility(8);
                                EditPreviewActivity.this.yet.stop();
                                EditPreviewActivity.this.yet.reset();
                                EditPreviewActivity.this.be.reset();
                                EditPreviewActivity.this.be.addScene(EditPreviewActivity.this.madness);

                                try {
                                    EditPreviewActivity.this.be.build(EditPreviewActivity.this.yet);
                                } catch (InvalidStateException var10) {
                                    var10.printStackTrace();
                                }

                                EditPreviewActivity.this.of.This(EditPreviewActivity.this.madness);
                                EditPreviewActivity.this.is.setVisibility(4);
                                EditPreviewActivity.this.t.setVisibility(0);
                                EditPreviewActivity.this.II.setVisibility(4);
                                EditPreviewActivity.this.ii.setVisibility(0);
                                EditPreviewActivity.this.d.setText(string.preview_spilt);
                                EditPreviewActivity.this.d.setVisibility(0);
                                EditPreviewActivity.this.e.setVisibility(4);
                                EditPreviewActivity.this.f.setVisibility(4);
                                EditPreviewActivity.this.g.setVisibility(8);
                                EditPreviewActivity.this.yet.start();
                            }
                        }
                    } else {
                        Intent var11;
                        if (var2 == R.id.preview_edit) {
                            var11 = new Intent();
                            var11.setClass(EditPreviewActivity.this, CropRotateMirrorActivity.class);
                            var11.putExtra("intent_extra_scene", var3);
                            EditPreviewActivity.this.startActivityForResult(var11, 16);
                            EditPreviewActivity.this.overridePendingTransition(0, 0);
                        } else if (var2 == id.preview_speed) {
                            var4 = (MediaObject) var3.getAllMedia().get(0);
                            if (null != var4 && var4.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                                Intent var13 = new Intent(EditPreviewActivity.this, SpeedPreviewActivity.class);
                                var13.putExtra("intent_extra_scene", var3);
                                var13.putExtra("xpk_all_media_mute", EditPreviewActivity.this.getIntent().getBooleanExtra("xpk_all_media_mute", false));
                                EditPreviewActivity.this.startActivityForResult(var13, 7);
                            } else {
                                returnn.This(EditPreviewActivity.this, "", EditPreviewActivity.this.getString(string.fix_video), 0);
                            }
                        } else if (var2 == id.preview_copy) {
                            EditPreviewActivity.this.Tempest = true;
                            Scene var12 = VirtualVideo.createScene();
                            Iterator var14 = var3.getAllMedia().iterator();

                            while (var14.hasNext()) {
                                MediaObject var6 = (MediaObject) var14.next();
                                var12.addMedia(var6);
                            }

                            ArrayList var15 = EditPreviewActivity.this.darkness.of();
                            ArrayList var16 = new ArrayList();

                            int var7;
                            for (var7 = 0; var7 < EditPreviewActivity.this.v; ++var7) {
                                var16.add(var15.get(var7));
                            }

                            var16.add(var12);

                            for (var7 = EditPreviewActivity.this.v; var7 < EditPreviewActivity.this.Though.size(); ++var7) {
                                var16.add(var15.get(var7));
                            }

                            var15.clear();
                            var15.addAll(var16);
                            EditPreviewActivity.this.Though.clear();
                            EditPreviewActivity.this.Though.addAll(var16);
                            var16.clear();
                            EditPreviewActivity.this.darkness.darkness();
                            EditPreviewActivity.this.darkness(EditPreviewActivity.this.v);
                            EditPreviewActivity.this.Though();
                            EditPreviewActivity.this.thing(true);
                            EditPreviewActivity.this.This(EditPreviewActivity.this.v, false);
                            EditPreviewActivity.this.Tempest();
                            EditPreviewActivity.this.This();
                        } else {
                            VideoOb var17;
                            if (var2 == id.preview_reverse) {
                                var4 = (MediaObject) var3.getAllMedia().get(0);
                                if (var4.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                                    var17 = (VideoOb) var4.getTag();
                                    if (var17.thing() == null) {
                                        EditPreviewActivity.this.This(var4);
                                    } else {
                                        VideoObjectPack var18 = var17.thing();
                                        VideoOb var23 = (VideoOb) var18.This.getTag();
                                        if (var18.thing) {
                                            var23.of = var18.darkness - var17.darkness;
                                            var23.darkness = var18.darkness - var17.of;
                                        } else {
                                            if (var17.of < var18.of || var17.darkness > var18.darkness) {
                                                EditPreviewActivity.this.This(var4);
                                                return;
                                            }

                                            var23.of = var18.darkness - var17.darkness;
                                            var23.darkness = var18.darkness - var17.of;
                                        }

                                        MediaObject var8 = var4.clone();
                                        ((VideoOb) var8.getTag()).This((VideoObjectPack) null);
                                        var18.This.setSpeed(var4.getSpeed());
                                        var23.This = (float) ((int) (var23.of / var18.This.getSpeed()));
                                        var23.thing = (float) ((int) (var23.darkness / var18.This.getSpeed()));
                                        var23.This(var17.darkness());
                                        var23.This(new VideoObjectPack(var8, !var18.thing, var18.of, var18.darkness));
                                        var18.This.setTimeRange(var23.of + var23.I, var23.darkness + var23.I);
                                        EditPreviewActivity.this.This(var18.This, var8);
                                        Scene var9 = new Scene();
                                        var9.addMedia(var18.This);
                                        EditPreviewActivity.this.darkness.of().set(EditPreviewActivity.this.v, var9);
                                        EditPreviewActivity.this.darkness.notifyDataSetChanged();
                                        EditPreviewActivity.this.Though.set(EditPreviewActivity.this.v, var9);
                                        EditPreviewActivity.this.Though();
                                        EditPreviewActivity.this.thing(true);
                                        EditPreviewActivity.this.This(EditPreviewActivity.this.v, false);
                                    }
                                } else {
                                    returnn.This(EditPreviewActivity.this, "", EditPreviewActivity.this.getString(string.fix_video), 0);
                                }
                            } else if (var2 == id.preview_duration) {
                                var11 = new Intent(EditPreviewActivity.this, ImageDurationActivity.class);
                                var11.putExtra("intent_extra_scene", var3);
                                EditPreviewActivity.this.startActivityForResult(var11, 11);
                            } else if (var2 == id.preview_text) {
                                var4 = (MediaObject) var3.getAllMedia().get(0);
                                var17 = (VideoOb) var4.getTag();
                                ExtPhotoActivity.This(EditPreviewActivity.this, var17.of(), 12);
                                EditPreviewActivity.this.This();
                            } else if (var2 == id.preview_trim) {
                                float var19 = 1.0F;
                                MediaObject var20 = (MediaObject) var3.getAllMedia().get(0);
                                if (var20.getDuration() < 1.0F) {
                                    switchh.thing(EditPreviewActivity.this, EditPreviewActivity.this.getString(string.video_duration_too_short_to_trim, new Object[]{1.0F}));
                                } else {
                                    Intent var21 = new Intent(EditPreviewActivity.this, TrimMediaActivity.class);
                                    var21.putExtra("intent_extra_scene", var3);
                                    var21.putExtra("intercept_from_edit", true);
                                    EditPreviewActivity.this.startActivityForResult(var21, 14);
                                    EditPreviewActivity.this.overridePendingTransition(0, 0);
                                }
                            } else {
                                int var22;
                                if (var2 == id.preview_addimage) {
                                    if (EditPreviewActivity.this.i) {
                                        SdkEntryHandler.This().This(EditPreviewActivity.this);
                                    } else {
                                        var22 = EditPreviewActivity.this.madness();
                                        if (var22 == 0) {
                                            EditPreviewActivity.this.onToast(EditPreviewActivity.this.getString(string.media_un_exceed_num, new Object[]{EditPreviewActivity.this.s.mediaCountLimit}));
                                        } else {
                                            SelectMediaActivity.This(EditPreviewActivity.this, true, EditPreviewActivity.this.getIntent().getBooleanExtra("lottie_image", false), var22, 10);
                                        }
                                    }
                                } else if (var2 == id.preview_addvideo) {
                                    if (EditPreviewActivity.this.i) {
                                        SdkEntryHandler.This().thing(EditPreviewActivity.this);
                                    } else {
                                        var22 = EditPreviewActivity.this.madness();
                                        if (var22 == 0) {
                                            EditPreviewActivity.this.onToast(EditPreviewActivity.this.getString(string.media_un_exceed_num, new Object[]{EditPreviewActivity.this.s.mediaCountLimit}));
                                        } else {
                                            SelectMediaActivity.This(EditPreviewActivity.this, false, var22, 10);
                                        }
                                    }
                                } else if (var2 == id.preview_addtext) {
                                    var11 = new Intent(EditPreviewActivity.this, ExtPhotoActivity.class);
                                    EditPreviewActivity.this.startActivityForResult(var11, 10);
                                } else if (var2 == id.preview_transition_menu || var2 == id.preview_transition) {
                                    if (var2 == id.preview_transition_menu) {
                                        EditPreviewActivity.this.w = EditPreviewActivity.this.v + 1;
                                    }

                                    if (EditPreviewActivity.this.of(EditPreviewActivity.this.w)) {
                                        var11 = new Intent(EditPreviewActivity.this, TransitionActivity.class);
                                        var11.putExtra("intent_extra_transition", var3.getTransition());
                                        var11.putExtra("intent_transition_count", EditPreviewActivity.this.Though.size());
                                        EditPreviewActivity.this.startActivityForResult(var11, 15);
                                    } else {
                                        switchh.thing(EditPreviewActivity.this, EditPreviewActivity.this.getString(string.video_duration_too_short_to_transition, new Object[]{0.5F}));
                                    }
                                }
                            }
                        }
                    }
                }
            }

        }
    }

    private void This(final MediaObject var1) {
        EditPreviewActivity.this.M = true;
        VideoConfig var2 = new VideoConfig();
        var2.setVideoFrameRate(24);
        final String var3 = importt.This("reverse", "mp4");
        ExportUtils.reverseSave(EditPreviewActivity.this, var1, var3, var2, new ExportListener() {
            private com.rd.veuisdk.ui.intt darkness = null;
            private Dialog I = null;
            private boolean acknowledge = false;

            public void onExportStart() {
                if (this.darkness == null) {
                    this.darkness = returnn.This(EditPreviewActivity.this, EditPreviewActivity.this.getString(string.reversing), false, true, new OnCancelListener() {
                        public void onCancel(DialogInterface var1x) {
                            darkness = null;
                        }
                    });
                    this.darkness.setCanceledOnTouchOutside(false);
                    this.darkness.This(new com.rd.veuisdk.ui.intt.doo() {
                        public void This() {
                            I = returnn.This(EditPreviewActivity.this, "", EditPreviewActivity.this.getString(string.reverse_cancel), EditPreviewActivity.this.getString(string.no), (android.content.DialogInterface.OnClickListener) null, EditPreviewActivity.this.getString(string.yes), new android.content.DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface var1x, int var2) {
                                    if (darkness != null) {
                                        darkness.dismiss();
                                    }

                                    acknowledge = true;
                                }
                            });
                        }
                    });
                }

                EditPreviewActivity.this.getWindow().addFlags(128);
            }

            public boolean onExporting(int var1x, int var2) {
                if (null != this.darkness) {
                    this.darkness.thing(var1x);
                    this.darkness.This(var2);
                }

                return !this.acknowledge;
            }

            public void onExportEnd(int var1x) {
                if (null != this.darkness) {
                    this.darkness.dismiss();
                    this.darkness = null;
                    EditPreviewActivity.this.M = false;
                }

                if (var1x >= VirtualVideo.RESULT_SUCCESS) {
                    Scene var2 = VirtualVideo.createScene();
                    MediaObject var3x = null;

                    try {
                        var3x = var2.addMedia(var3);
                        EditPreviewActivity.this.This(var3x, var1);
                        VideoOb var4 = (VideoOb) var1.getTag();
                        var4.This((VideoObjectPack) null);
                        VideoOb var5 = new VideoOb(0.0F, var3x.getTrimEnd(), 0.0F, var3x.getTrimEnd(), 0.0F, var3x.getTrimEnd(), 0, (ExtPicInfo) null, var4.darkness());
                        var1.setTag(var4);
                        var5.This(new VideoObjectPack(var1, true, var4.of, var4.of + var3x.getTrimEnd()));
                        var3x.setTag(var5);
                        EditPreviewActivity.this.darkness.of().set(EditPreviewActivity.this.v, var2);
                        EditPreviewActivity.this.darkness.notifyDataSetChanged();
                        EditPreviewActivity.this.Though.set(EditPreviewActivity.this.v, var2);
                    } catch (InvalidArgumentException var6) {
                        var6.printStackTrace();
                    }

                    EditPreviewActivity.this.darkness(EditPreviewActivity.this.v);
                    EditPreviewActivity.this.Though();
                }

                EditPreviewActivity.this.thing(true);
                EditPreviewActivity.this.This(EditPreviewActivity.this.v, false);
                EditPreviewActivity.this.Tempest();
            }
        });
    }

    private void This(MediaObject var1, MediaObject var2) {
        int var3 = var1.getWidth();
        int var4 = var1.getHeight();
        int var5 = var2.getWidth();
        int var6 = var2.getHeight();
        int var7 = var2.getAngle();
        RectF var8 = var2.getClipRectF();
        RectF var9 = var2.getShowRectF();
        if (var8.left == 0.0F & var8.right == 0.0F & var8.top == 0.0F & var8.bottom == 0.0F) {
            var8.right = (float) var5;
            var8.bottom = (float) var6;
        }

        RectF var10 = new RectF();
        var10.left = (float) ((int) Math.ceil((double) (var8.left * (float) var3 / (float) var5)));
        var10.right = (float) ((int) Math.ceil((double) (var8.right * (float) var3 / (float) var5)));
        var10.top = (float) ((int) Math.ceil((double) (var8.top * (float) var4 / (float) var6)));
        var10.bottom = (float) ((int) Math.ceil((double) (var8.bottom * (float) var4 / (float) var6)));
        var1.setAngle(var7);
        var1.setAudioMute(var2.isAudioMute());
        var1.setMixFactor(var2.getMixFactor());
        var1.setSpeed(var2.getSpeed());
        var1.setFlipType(var2.getFlipType());
        var1.setShowRectF(var9);
        var1.setClipRectF(var10);
    }

    private boolean of(int var1) {
        if (var1 >= 1 && var1 <= EditPreviewActivity.this.Though.size() - 1) {
            Scene var2 = (Scene) EditPreviewActivity.this.Though.get(var1 - 1);
            Scene var3 = (Scene) EditPreviewActivity.this.Though.get(var1);
            return var2.getDuration() >= 0.5F && var3.getDuration() >= 0.5F;
        } else {
            return false;
        }
    }

    private void mine() {
        EditPreviewActivity.this.Tempest = true;
        Scene var1 = EditPreviewActivity.this.darkness.of(EditPreviewActivity.this.v);
        EditPreviewActivity.this.i();
        EditPreviewActivity.this.darkness.of(var1);
        EditPreviewActivity.this.Though.remove(EditPreviewActivity.this.v);
        int var2 = EditPreviewActivity.this.Though.size();
        if (EditPreviewActivity.this.v >= var2) {
            EditPreviewActivity.this.v = var2 - 1;
        }

        EditPreviewActivity.this.darkness(EditPreviewActivity.this.v);
        EditPreviewActivity.this.This();
        EditPreviewActivity.this.Though();
        EditPreviewActivity.this.Tempest();
    }

    protected Dialog onCreateDialog(int var1) {
        Dialog var2 = null;
        String var3 = null;
        if (var1 == 3) {
            var3 = EditPreviewActivity.this.getString(string.remove_item);
            var2 = returnn.This(EditPreviewActivity.this, "", var3, EditPreviewActivity.this.getString(string.no), new android.content.DialogInterface.OnClickListener() {
                public void onClick(DialogInterface var1, int var2) {
                }
            }, EditPreviewActivity.this.getString(string.yes), new android.content.DialogInterface.OnClickListener() {
                public void onClick(DialogInterface var1, int var2) {
                    EditPreviewActivity.this.mine();
                }
            });
        } else if (var1 == 5) {
            var3 = EditPreviewActivity.this.getString(string.quit_edit);
            var2 = returnn.This(EditPreviewActivity.this, "", var3, EditPreviewActivity.this.getString(string.cancel), new android.content.DialogInterface.OnClickListener() {
                public void onClick(DialogInterface var1, int var2) {
                }
            }, EditPreviewActivity.this.getString(string.sure), new android.content.DialogInterface.OnClickListener() {
                public void onClick(DialogInterface var1, int var2) {
                    EditPreviewActivity.this.finish();
                    EditPreviewActivity.this.overridePendingTransition(0, 0);
                }
            });
        } else if (var1 == 1) {
            var3 = EditPreviewActivity.this.getString(string.quit_partedit);
            var2 = returnn.This(EditPreviewActivity.this, "", var3, EditPreviewActivity.this.getString(string.cancel), new android.content.DialogInterface.OnClickListener() {
                public void onClick(DialogInterface var1, int var2) {
                }
            }, EditPreviewActivity.this.getString(string.sure), new android.content.DialogInterface.OnClickListener() {
                public void onClick(DialogInterface var1, int var2) {
                    EditPreviewActivity.this.setResult(0);
                    EditPreviewActivity.this.finish();
                    EditPreviewActivity.this.overridePendingTransition(0, 0);
                }
            });
        }

        return var2;
    }

    private void thing(boolean var1) {
        EditPreviewActivity.this.O = var1;
    }

    private void This(MediaObject var1, IMediaParamImp var2, boolean var3) {
        if (null != var2 && null != var1) {
            Object var4 = var1.getTag();
            VideoOb var5 = null;
            IMediaParamImp var6 = null;
            if (var4 instanceof VideoOb) {
                var5 = (VideoOb) var4;
                IMediaParamImp var7 = var5.This();
                if (var3) {
                    if (null != var7) {
                        var6 = var7.i();
                        var6.thing(var2.thing());
                        var6.This(var2.This());
                        var6.This(var2.of());
                    } else {
                        var6 = var2.i();
                    }
                } else {
                    var6 = var2.i();
                    if (null != var7) {
                        var6.thing(var7.thing());
                        var6.This(var7.This());
                        var6.This(var7.of());
                    }
                }
            } else {
                var6 = var2.i();
                var5 = new VideoOb(var1);
            }

            var5.This(var6);

            try {
                ArrayList var9 = switchh.This(var6);
                var1.changeFilterList(var9);
            } catch (InvalidArgumentException var8) {
                var8.printStackTrace();
            }

            var1.setTag(var5);
        }

    }

    private boolean From() {
        boolean var1 = false;
        Iterator var2 = EditPreviewActivity.this.darkness.of().iterator();

        while (var2.hasNext()) {
            Scene var3 = (Scene) var2.next();
            if (var1 = var3.getTag() instanceof ClipInfo && var3.getAllMedia().size() > 1) {
                break;
            }
        }

        return var1;
    }

    @SuppressLint("WrongConstant")
    private void The() {
        if (EditPreviewActivity.this.s.isHideProportion()) {
            EditPreviewActivity.this.g.setVisibility(8);
        } else if (!EditPreviewActivity.this.s.enableMV) {
            boolean var1 = EditPreviewActivity.this.From();
            EditPreviewActivity.this.g.setVisibility(var1 ? 8 : 0);
            if (!var1) {
                EditPreviewActivity.this.thiss = EditPreviewActivity.this.That;
            }
        } else {
            EditPreviewActivity.this.g.setVisibility(8);
        }

    }

    protected void onActivityResult(int var1, int var2, Intent var3) {
        super.onActivityResult(var1, var2, var3);
        EditPreviewActivity.this.in.This((int[]) null);
        if (var2 == -1) {
            EditPreviewActivity.this.Tempest = true;
            EditPreviewActivity.this.thing(true);
            MediaObject var23;
            Scene var26;
            if (var1 == 21) {
                var23 = (MediaObject) var3.getParcelableExtra("intent_media_object");
                if (null != var23) {
                    var26 = VirtualVideo.createScene();
                    var26.addMedia(var23);
                    EditPreviewActivity.this.darkness.of().set(EditPreviewActivity.this.v, var26);
                    EditPreviewActivity.this.darkness.notifyDataSetChanged();
                    EditPreviewActivity.this.Though.set(EditPreviewActivity.this.v, var26);
                    EditPreviewActivity.this.thing();
                    EditPreviewActivity.this.Though();
                }
            } else {
                Scene var4;
                VideoOb var8;
                if (var1 != 20 && var1 != 19) {
                    if (var1 == 7) {
                        var4 = (Scene) var3.getParcelableExtra("intent_extra_scene");
                        EditPreviewActivity.this.darkness.of().set(EditPreviewActivity.this.v, var4);
                        EditPreviewActivity.this.darkness.notifyDataSetChanged();
                        EditPreviewActivity.this.Though.set(EditPreviewActivity.this.v, var4);
                        EditPreviewActivity.this.thing();
                        EditPreviewActivity.this.Though();
                    } else if (var1 == 16) {
                        var4 = (Scene) var3.getParcelableExtra("intent_extra_scene");
                        var26 = EditPreviewActivity.this.darkness.of(EditPreviewActivity.this.v);
                        EditPreviewActivity.this.darkness.This(var26);
                        EditPreviewActivity.this.Though.set(EditPreviewActivity.this.v, var4);
                        EditPreviewActivity.this.darkness.of().set(EditPreviewActivity.this.v, var4);
                        EditPreviewActivity.this.Hamlet.post(new Runnable() {
                            public void run() {
                                EditPreviewActivity.this.darkness(EditPreviewActivity.this.v);
                            }
                        });
                        EditPreviewActivity.this.Though();
                    } else {
                        ArrayList var22;
                        int var25;
                        int var29;
                        if (var1 == 10) {
                            var22 = var3.getParcelableArrayListExtra("extra_media_list");
                            var25 = var3.getIntExtra("extra_media_objects_ext_isextpic", 0);
                            var29 = var22.size();

                            for (int var33 = 0; var33 < var29; ++var33) {
                                MediaObject var34 = (MediaObject) var22.get(var33);
                                int var35;
                                if (EditPreviewActivity.this.w != -1) {
                                    var35 = EditPreviewActivity.this.w + var33;
                                } else {
                                    var35 = EditPreviewActivity.this.Though.size();
                                }

                                Scene var36 = VirtualVideo.createScene();
                                var36.addMedia(var34);
                                EditPreviewActivity.this.darkness.This(var35, var36);
                                EditPreviewActivity.this.Though.add(var35, var36);
                                if (var25 == 1) {
                                    EditPreviewActivity.this.This(var34, var25, (ExtPicInfo) var3.getParcelableExtra("extra_ext_pic_info"));
                                } else {
                                    EditPreviewActivity.this.This(var34, var25, (ExtPicInfo) null);
                                }
                            }

                            EditPreviewActivity.this.Though();
                            EditPreviewActivity.this.Hamlet.post(new Runnable() {
                                public void run() {
                                    EditPreviewActivity.this.darkness(EditPreviewActivity.this.v);
                                }
                            });
                        } else if (var1 == 11) {
                            int var27 = var3.getIntExtra("extra_media_objects_ext_applytoall", 0);
                            if (var27 != 0) {
                                for (var25 = 0; var25 < EditPreviewActivity.this.Though.size(); ++var25) {
                                    Iterator var31 = ((Scene) EditPreviewActivity.this.Though.get(var25)).getAllMedia().iterator();

                                    while (var31.hasNext()) {
                                        MediaObject var32 = (MediaObject) var31.next();
                                        if (var32.getMediaType() == MediaType.MEDIA_IMAGE_TYPE) {
                                            var8 = (VideoOb) var32.getTag();
                                            if (var8.From == 0) {
                                                var32.setIntrinsicDuration((float) var27);
                                                var32.setTimeRange(0.0F, (float) var27);
                                                var8.This = var32.getTrimStart();
                                                var8.thing = var32.getIntrinsicDuration();
                                                var8.of = var8.This;
                                                var8.darkness = var8.thing;
                                                var8.I = var8.This;
                                                var8.acknowledge = var8.thing;
                                                EditPreviewActivity.this.darkness.of().set(var25, EditPreviewActivity.this.Though.get(var25));
                                                EditPreviewActivity.this.Though.set(var25, EditPreviewActivity.this.Though.get(var25));
                                            }
                                        }
                                    }
                                }
                            } else {
                                var26 = (Scene) var3.getParcelableExtra("intent_extra_scene");
                                EditPreviewActivity.this.darkness.of().set(EditPreviewActivity.this.v, var26);
                                EditPreviewActivity.this.Though.set(EditPreviewActivity.this.v, var26);
                            }

                            EditPreviewActivity.this.Though();
                            EditPreviewActivity.this.darkness.notifyDataSetChanged();
                            EditPreviewActivity.this.thing();
                            EditPreviewActivity.this.Tempest();
                        } else if (var1 == 12) {
                            var23 = (MediaObject) var3.getParcelableExtra("extra_media_objects");
                            VideoOb var28 = new VideoOb(var23.getTrimStart(), var23.getTrimEnd(), var23.getTrimStart(), var23.getTrimEnd(), var23.getTrimStart(), var23.getTrimEnd(), 1, (ExtPicInfo) var3.getParcelableExtra("extra_ext_pic_info"), 0);
                            Scene var30 = VirtualVideo.createScene();
                            var23.setTag(var28);
                            var30.addMedia(var23);
                            EditPreviewActivity.this.darkness.of().set(EditPreviewActivity.this.v, var30);
                            EditPreviewActivity.this.Though.set(EditPreviewActivity.this.v, var30);
                            EditPreviewActivity.this.madness = EditPreviewActivity.this.darkness.of(EditPreviewActivity.this.v);
                            EditPreviewActivity.this.Hamlet.post(new Runnable() {
                                public void run() {
                                    EditPreviewActivity.this.darkness(EditPreviewActivity.this.v);
                                }
                            });
                            EditPreviewActivity.this.Though();
                        } else if (var1 == 13) {
                            EditPreviewActivity.this.darkness.I();
                            EditPreviewActivity.this.Though = var3.getParcelableArrayListExtra("intent_extra_scene");
                            Iterator var24 = EditPreviewActivity.this.Though.iterator();

                            while (var24.hasNext()) {
                                var26 = (Scene) var24.next();
                                EditPreviewActivity.this.darkness.thing(var26);
                            }

                            EditPreviewActivity.this.Hamlet.This(EditPreviewActivity.this.Though);
                            EditPreviewActivity.this.v = 0;
                            EditPreviewActivity.this.w = -1;
                            EditPreviewActivity.this.Though();
                            EditPreviewActivity.this.Hamlet.post(new Runnable() {
                                public void run() {
                                    EditPreviewActivity.this.darkness(EditPreviewActivity.this.v);
                                }
                            });
                        } else if (var1 == 14) {
                            var4 = (Scene) var3.getParcelableExtra("intent_extra_scene");
                            EditPreviewActivity.this.Though.set(EditPreviewActivity.this.v, var4);
                            EditPreviewActivity.this.darkness.of().set(EditPreviewActivity.this.v, var4);
                            EditPreviewActivity.this.Though();
                            EditPreviewActivity.this.darkness.notifyDataSetChanged();
                            EditPreviewActivity.this.thing();
                        } else if (var1 != 15) {
                            if (var1 == 17) {
                                var23 = (MediaObject) var3.getParcelableExtra("edit_camera_media");
                                var26 = VirtualVideo.createScene();
                                var26.addMedia(var23);
                                EditPreviewActivity.this.Though.add(EditPreviewActivity.this.v + 1, var26);
                                EditPreviewActivity.this.Though();
                                EditPreviewActivity.this.Hamlet.post(new Runnable() {
                                    public void run() {
                                        EditPreviewActivity.this.darkness(EditPreviewActivity.this.v);
                                    }
                                });
                            } else if (var1 == 18) {
                                EditPreviewActivity.this.Though();
                            }
                        } else {
                            var22 = var3.getParcelableArrayListExtra("intent_extra_transition");
                            if (var3.getBooleanExtra("transition_apply_to_all", false)) {
                                var25 = var22.size();

                                for (var29 = 0; var29 < var25; ++var29) {
                                    ((Scene) EditPreviewActivity.this.Though.get(var29)).setTransition((Transition) var22.get(var29));
                                }
                            } else {
                                ((Scene) EditPreviewActivity.this.Though.get(EditPreviewActivity.this.w - 1)).setTransition((Transition) var22.get(0));
                            }

                            EditPreviewActivity.this.P = true;
                            EditPreviewActivity.this.Though();
                        }
                    }
                } else {
                    var4 = (Scene) var3.getParcelableExtra("intent_extra_scene");
                    boolean var5 = var3.getBooleanExtra("intent_to_all_part", false);
                    if (null != var4) {
                        if (var5) {
                            MediaObject var6 = (MediaObject) var4.getAllMedia().get(0);
                            Object var7 = var6.getTag();
                            if (var7 instanceof VideoOb) {
                                var8 = (VideoOb) var7;
                                IMediaParamImp var9 = var8.This();
                                if (null != var9) {
                                    boolean var10 = var1 == 19;
                                    int var11 = EditPreviewActivity.this.darkness.of().size();

                                    for (int var12 = 0; var12 < var11; ++var12) {
                                        if (var12 != EditPreviewActivity.this.v) {
                                            Scene var13 = (Scene) EditPreviewActivity.this.darkness.of().get(var12);
                                            MediaObject var14 = (MediaObject) var13.getAllMedia().get(0);
                                            EditPreviewActivity.this.This(var14, var9, var10);
                                            Scene var15 = VirtualVideo.createScene();
                                            var15.addMedia(var14);
                                            Object var16 = var13.getTag();
                                            if (var16 instanceof ClipInfo) {
                                                ClipInfo var17 = (ClipInfo) var16;
                                                int var18 = var17.This().size();
                                                ClipInfo var19 = new ClipInfo(var14);

                                                for (int var20 = 0; var20 < var18; ++var20) {
                                                    MixInfo var21 = (MixInfo) var17.This().get(var20);
                                                    var15.addMedia(var21.This());
                                                    var19.This(var21);
                                                }

                                                var15.setTag(var19);
                                            }

                                            EditPreviewActivity.this.darkness.of().set(var12, var15);
                                            EditPreviewActivity.this.Though.set(var12, var15);
                                        }
                                    }
                                }
                            }
                        }

                        EditPreviewActivity.this.darkness.of().set(EditPreviewActivity.this.v, var4);
                        EditPreviewActivity.this.darkness.notifyDataSetChanged();
                        EditPreviewActivity.this.Though.set(EditPreviewActivity.this.v, var4);
                        EditPreviewActivity.this.thing();
                        EditPreviewActivity.this.Though();
                    }
                }
            }

            if (!EditPreviewActivity.this.P) {
                if (EditPreviewActivity.this.w == -1) {
                    EditPreviewActivity.this.This(EditPreviewActivity.this.v, false);
                } else {
                    EditPreviewActivity.this.This(EditPreviewActivity.this.w, true);
                }
            }
        } else {
            if (var1 == 18) {
                if (null != EditPreviewActivity.this.a) {
                    EditPreviewActivity.this.setResult(0);
                } else {
                    EditPreviewActivity.this.setResult(-1, var3);
                }

                EditPreviewActivity.this.finish();
                return;
            }

            EditPreviewActivity.this.Tempest();
            EditPreviewActivity.this.thing(false);
        }

        EditPreviewActivity.this.This();
    }

    private void This(MediaObject var1, int var2, ExtPicInfo var3) {
        if (var1.getTag() == null) {
            var1.setTag(new VideoOb(var1.getTrimStart(), var1.getTrimEnd(), var1.getTrimStart(), var1.getTrimEnd(), var1.getTrimStart(), var1.getTrimEnd(), var2, var3, 0));
        }

    }

    @SuppressLint("WrongConstant")
    private void darkness(int var1) {
        EditPreviewActivity.this.Hamlet.This(EditPreviewActivity.this.darkness);
        EditPreviewActivity.this.madness = EditPreviewActivity.this.darkness.of(EditPreviewActivity.this.v);
        int var2 = EditPreviewActivity.this.Though.size();
        if (EditPreviewActivity.this.w >= var2) {
            EditPreviewActivity.this.w = var2 - 1;
        }

        if (EditPreviewActivity.this.w != -1 && EditPreviewActivity.this.w != 0) {
            EditPreviewActivity.this.Hamlet.acknowledge(EditPreviewActivity.this.w - 1);
            EditPreviewActivity.this.name.setVisibility(8);
            EditPreviewActivity.this.of(true);
            EditPreviewActivity.this.darkness.thing(-1);
        } else {
            EditPreviewActivity.this.thing(var1);
        }

    }

    private String I(int var1) {
        return charr.This((long) var1, true, true);
    }

    private void This(int var1, int var2) {
        if (EditPreviewActivity.this.there != null) {
            This = (float) ((double) var1 / ((double) var2 + 0.0D));
        }

    }

    @SuppressLint("WrongConstant")
    public void onBackPressed() {
        EditPreviewActivity.this.i();
        if (EditPreviewActivity.this.of.of()) {
            if (EditPreviewActivity.this.of.thing()) {
                EditPreviewActivity.this.I();
                EditPreviewActivity.this.is.setVisibility(0);
                EditPreviewActivity.this.II.setVisibility(0);
                EditPreviewActivity.this.This();
                EditPreviewActivity.this.e.setVisibility(0);
                EditPreviewActivity.this.f.setVisibility(0);
                EditPreviewActivity.this.V = false;
                EditPreviewActivity.this.thing();
            }
        } else {
            if (EditPreviewActivity.this.s.isEnableWizard()) {
                EditPreviewActivity.this.onCreateDialog(5).show();
                return;
            }

            if (EditPreviewActivity.this.Tempest) {
                EditPreviewActivity.this.onCreateDialog(1).show();
            } else {
                EditPreviewActivity.this.setResult(0);
                EditPreviewActivity.this.finish();
                EditPreviewActivity.this.overridePendingTransition(0, 0);
            }
        }

    }

    public void clickView(View var1) {
        if (var1 == null) {
            if (EditPreviewActivity.this.yet.isPlaying()) {
                EditPreviewActivity.this.V();
            } else {
                EditPreviewActivity.this.Tempest();
            }
        }

    }

    protected void onDestroy() {
        if (!EditPreviewActivity.this.u) {
            returnn.This();
        }

        if (null != EditPreviewActivity.this.yet) {
            EditPreviewActivity.this.yet.cleanUp();
            EditPreviewActivity.this.yet = null;
        }

        if (EditPreviewActivity.this.darkness != null) {
            EditPreviewActivity.this.darkness.This();
            EditPreviewActivity.this.darkness = null;
        }

        EditPreviewActivity.this.unregisterReceiver(EditPreviewActivity.this.U);
        if (null != elsee.This() && EditPreviewActivity.this.s.isEnableWizard()) {
            importt.darkness("reverse");
            elsee.This().Tempest();
        }

        if (!TextUtils.isEmpty(EditPreviewActivity.this.I)) {
            try {
                (new File(EditPreviewActivity.this.I)).delete();
            } catch (Exception var2) {
                var2.printStackTrace();
            }

            EditPreviewActivity.this.I = null;
        }

        EditPreviewActivity.this.be.release();
        super.onDestroy();
    }

    public void finish() {
        returnn.This();
        super.finish();
    }

    protected void onPause() {
        super.onPause();
        if (null != EditPreviewActivity.this.yet) {
            EditPreviewActivity.this.mine = EditPreviewActivity.this.yet.getCurrentPosition();
            EditPreviewActivity.this.From = EditPreviewActivity.this.yet.isPlaying();
            EditPreviewActivity.this.V();
        }

    }

    protected void onResume() {
        super.onResume();
        EditPreviewActivity.this.T = true;
        if (EditPreviewActivity.this.of.of()) {
            EditPreviewActivity.this.yet.seekTo(EditPreviewActivity.this.mine);
        } else if (!EditPreviewActivity.this.O) {
            if (EditPreviewActivity.this.mine == 0.0F) {
                EditPreviewActivity.this.yet.seekTo(0.0F);
            }

            if (EditPreviewActivity.this.mine > 0.0F) {
                EditPreviewActivity.this.This(EditPreviewActivity.this.mine);
                EditPreviewActivity.this.mine = -1.0F;
            }

            if (EditPreviewActivity.this.From) {
                EditPreviewActivity.this.Tempest();
            }
        }

    }

    private void Tempest() {
        if (EditPreviewActivity.this.yet != null) {
            if (!EditPreviewActivity.this.M) {
                EditPreviewActivity.this.yet.start();
                EditPreviewActivity.this.is.setImageResource(drawable.btn_pause);
                if (EditPreviewActivity.this.of.of()) {
                    EditPreviewActivity.this.is.setImageResource(drawable.btn_pause);
                }

                throwss.This(EditPreviewActivity.this, EditPreviewActivity.this.is);
            }
        }
    }

    @SuppressLint("WrongConstant")
    private void V() {
        if (EditPreviewActivity.this.p) {
            EditPreviewActivity.this.p = false;
        } else if (EditPreviewActivity.this.yet != null) {
            EditPreviewActivity.this.yet.pause();
            EditPreviewActivity.this.is.setImageResource(drawable.btn_play);
            if (EditPreviewActivity.this.of.of()) {
                EditPreviewActivity.this.is.setVisibility(0);
            } else {
                EditPreviewActivity.this.is.setVisibility(0);
            }

        }
    }

    @SuppressLint("WrongConstant")
    private void i() {
        if (EditPreviewActivity.this.yet != null) {
            if (EditPreviewActivity.this.yet.isPlaying()) {
                EditPreviewActivity.this.yet.stop();
            }

            EditPreviewActivity.this.is.setImageResource(drawable.btn_play);
            if (EditPreviewActivity.this.of.of()) {
                EditPreviewActivity.this.is.setVisibility(0);
            } else {
                EditPreviewActivity.this.is.setVisibility(0);
            }

        }
    }

    private void Though() {
        Iterator var1;
        Scene var2;
        if (EditPreviewActivity.this.getIntent().getBooleanExtra("xpk_all_media_mute", false)) {
            var1 = EditPreviewActivity.this.darkness.of().iterator();

            while (var1.hasNext()) {
                var2 = (Scene) var1.next();
                Iterator var3 = var2.getAllMedia().iterator();

                while (var3.hasNext()) {
                    MediaObject var4 = (MediaObject) var3.next();
                    var4.setAudioMute(true);
                }
            }
        }

        EditPreviewActivity.this.yet.reset();
        EditPreviewActivity.this.be.reset();
        EditPreviewActivity.this.in.This((int[]) null);
        var1 = EditPreviewActivity.this.darkness.of().iterator();

        while (var1.hasNext()) {
            var2 = (Scene) var1.next();
            EditPreviewActivity.this.be.addScene(var2);
        }

        EditPreviewActivity.this.yet.setPreviewAspectRatio(EditPreviewActivity.this.This(EditPreviewActivity.this.thiss));

        try {
            EditPreviewActivity.this.be.build(EditPreviewActivity.this.yet);
        } catch (InvalidStateException var5) {
            var5.printStackTrace();
        }

        EditPreviewActivity.this.Tempest();
    }

    private void thisss() {
        if (EditPreviewActivity.this.acknowledge.This != -1) {
            if (EditPreviewActivity.this.acknowledge.This == 1) {
                EditPreviewActivity.this.thiss = 1;
            } else if (EditPreviewActivity.this.acknowledge.This == 2) {
                EditPreviewActivity.this.thiss = 2;
            } else if (EditPreviewActivity.this.acknowledge.This == 3) {
                EditPreviewActivity.this.thiss = 3;
                Iterator var1 = EditPreviewActivity.this.Though.iterator();

                while (var1.hasNext()) {
                    Scene var2 = (Scene) var1.next();
                    List var3 = var2.getAllMedia();
                    if (null != var3 && var3.size() > 0) {
                        MediaObject var4 = (MediaObject) var3.get(0);
                        int var5;
                        int var6;
                        if (var4.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                            var5 = var4.getHeight();
                            var6 = var4.getWidth();
                        } else {
                            var5 = var4.getHeight();
                            var6 = var4.getWidth();
                        }

                        if (var6 > var5) {
                            returnn.This(EditPreviewActivity.this, (String) null, EditPreviewActivity.this.getString(string.proportion_change_to_auto), 1);
                            EditPreviewActivity.this.acknowledge.This = 0;
                            break;
                        }
                    }
                }
            } else {
                EditPreviewActivity.this.thiss = 0;
            }

            EditPreviewActivity.this.That = EditPreviewActivity.this.thiss;
            EditPreviewActivity.this.Though();
            EditPreviewActivity.this.Tempest();
            EditPreviewActivity.this.acknowledge.This();
        }
    }

    @SuppressLint("WrongConstant")
    private void of(boolean var1) {
        if (null != EditPreviewActivity.this.m) {
            if (var1) {
                EditPreviewActivity.this.m.setVisibility(0);
                if (EditPreviewActivity.this.s.isHideText()) {
                    EditPreviewActivity.this.findViewById(id.preview_addtext).setVisibility(8);
                }
            } else {
                EditPreviewActivity.this.m.setVisibility(8);
            }
        }

    }

    private void be() {
        Intent var1 = new Intent(EditPreviewActivity.this, SortMediaActivity.class);
        var1.putExtra("intent_extra_scene", EditPreviewActivity.this.darkness.of());
        EditPreviewActivity.this.startActivityForResult(var1, 13);
        EditPreviewActivity.this.overridePendingTransition(0, 0);
    }

    private int madness() {
        return EditPreviewActivity.this.s.mediaCountLimit > 0 ? EditPreviewActivity.this.s.mediaCountLimit - EditPreviewActivity.this.Though.size() : -1;
    }

    private void This(Intent var1) {
        final ArrayList var2 = var1.getStringArrayListExtra("media_path_list");
        final ArrayList var3 = new ArrayList();
        EditPreviewActivity.this.Hamlet.post(new Runnable() {
            public void run() {
                EditPreviewActivity.this.Tempest = true;
                Iterator var1 = var2.iterator();

                Scene var3x;
                while (var1.hasNext()) {
                    String var2x = (String) var1.next();
                    if (null != var2x) {
                        var3x = VirtualVideo.createScene();
                        MediaObject var4 = null;

                        try {
                            var4 = var3x.addMedia(var2x);
                            if (var3x != null && var4 != null) {
                                var4.setTag(VideoOb.This(var4.getMediaPath()));
                                var3.add(var3x);
                            }
                        } catch (InvalidArgumentException var6) {
                            var6.printStackTrace();
                            EditPreviewActivity.this.onToast(EditPreviewActivity.this.getString(string.media_exception));
                        }
                    }
                }

                if (var3.size() == 0) {
                    Log.e("EditPreviewActivity", EditPreviewActivity.this.getString(string.select_medias));
                } else {
                    int var7 = var3.size();

                    for (int var8 = 0; var8 < var7; ++var8) {
                        var3x = (Scene) var3.get(var8);
                        int var9;
                        if (EditPreviewActivity.this.w != -1) {
                            var9 = EditPreviewActivity.this.w + var8;
                        } else {
                            var9 = EditPreviewActivity.this.Though.size();
                        }

                        EditPreviewActivity.this.darkness.This(var9, var3x);
                        EditPreviewActivity.this.Though.add(var9, var3x);
                    }

                    EditPreviewActivity.this.Though();
                    EditPreviewActivity.this.Tempest();
                    EditPreviewActivity.this.darkness(EditPreviewActivity.this.v);
                }
            }
        });
    }
}
