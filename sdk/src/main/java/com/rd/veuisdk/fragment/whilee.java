package com.rd.veuisdk.fragment;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.DialogInterface.OnCancelListener;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import androidx.annotation.Nullable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.LinearLayout.LayoutParams;
import android.widget.RadioGroup.OnCheckedChangeListener;

import com.rd.downfile.utils.DownLoadUtils;
import com.rd.downfile.utils.IDownFileListener;
import com.rd.http.MD5;
import com.rd.lib.ui.ExtButton;
import com.rd.lib.utils.CoreUtils;
import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.net.JSONObjectEx;
import com.rd.vecore.VirtualVideo;
import com.rd.veuisdk.R;
import com.rd.veuisdk.elsee;
import com.rd.veuisdk.tryy;
import com.rd.veuisdk.R.anim;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.dooo.voidd;
import com.rd.veuisdk.model.ISubStickerInfo;
import com.rd.veuisdk.model.StickerInfo;
import com.rd.veuisdk.model.floatt;
import com.rd.veuisdk.ui.CircleProgressBarView;
import com.rd.veuisdk.ui.ExtImageView;
import com.rd.veuisdk.ui.SizePicker;
import com.rd.veuisdk.ui.SubInfo;
import com.rd.veuisdk.ui.ThumbNailLine;
import com.rd.veuisdk.ui.TimeLine;
import com.rd.veuisdk.ui.charr;
import com.rd.veuisdk.ui.neww;
import com.rd.veuisdk.utils.casee;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.intt;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.superr;
import com.rd.veuisdk.utils.switchh;
import com.rd.veuisdk.videoeditor.widgets.TimelineHorizontalScrollView;

import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class whilee extends forr {
    private View acknowledge;
    private tryy mine;
    private Context From;
    private ImageView The;
    private TimelineHorizontalScrollView Tempest;
    private LinearLayout V;
    private LinearLayout i;
    private ThumbNailLine Though;
    private ArrayList<StickerInfo> thiss = new ArrayList();
    private ArrayList<StickerInfo> be = new ArrayList();
    private FrameLayout madness;
    private GridView yet;
    private View there;
    private View is;
    private Button method;
    private ExtImageView in;
    private TextView t;
    private whilee.iff Hamlet;
    private SizePicker II;
    private TextView ii;
    private ExtButton What;
    private StickerInfo s;
    private boolean a = false;
    private int name = 0;
    private TimeLine That;
    private int which = 0;
    private boolean we = false;
    private String call;
    private IntentFilter rose;
    private OnClickListener By;
    private OnClickListener any;
    private com.rd.veuisdk.videoeditor.widgets.doo other;
    private OnItemClickListener word;
    private neww would;
    private int smell;
    private com.rd.veuisdk.tryy.doo as;
    private Runnable sweet;
    private com.rd.veuisdk.videoeditor.widgets.iff Romeo;
    private boolean and;
    private boolean Juliet;
    private boolean b;
    private OnClickListener c;
    private OnClickListener d;
    private charr e;
    private int f;
    private int g;
    private int h;
    private OnCheckedChangeListener j;
    private voidd k;
    private Runnable l;
    private int m;
    private int n;
    private int o;
    private int p;
    private Handler q;
    private boolean r;
    private boolean u;
    private BroadcastReceiver v;
    private com.rd.veuisdk.videoeditor.widgets.iff w;

    public whilee() {
        whilee.this.By = new OnClickListener() {
            public void onClick(View var1) {
                if (whilee.this.we) {
                    returnn.This(whilee.this.From, whilee.this.From.getString(string.isloading));
                } else if (null != whilee.this.s) {
                    int var2 = whilee.this.s.Tempest();
                    floatt var3 = com.rd.veuisdk.newww.doo.darkness().This(var2);
                    if (null != var3 && var3.mine) {
                        returnn.This();
                        whilee.this.t();
                    } else {
//                        Log.e(whilee.this.thing, "onSaveListener : error");
                        whilee.this.This();
                    }
                } else {
//                    Log.e(whilee.this.thing, "onSaveListener is null ");
                    whilee.this.This();
                }

            }
        };
        whilee.this.any = new OnClickListener() {
            public void onClick(View var1) {
                whilee.this.s = whilee.this.thing(whilee.this.Tempest.of());
                if (null != whilee.this.s) {
                    View var2 = whilee.this.madness.findViewById(whilee.this.s.V());
                    if (null != var2) {
                        whilee.this.madness.removeView(var2);
                        ((charr) var2).i();
                    }

                    whilee.this.i(whilee.this.s.V());
                }

                whilee.this.s = null;
            }
        };
        whilee.this.other = new com.rd.veuisdk.videoeditor.widgets.doo() {
            public void This() {
                if (whilee.this.of()) {
                    if (whilee.this.Juliet) {
                        whilee.this.Tempest();
                    } else {
                        whilee.this.mine.thing();
                        int var1 = whilee.this.Tempest.of();
                        whilee.this.mine.thing(var1);
                        whilee.this.thisss(var1);
                        whilee.this.Though(var1);
                        whilee.this.I(var1);
                        whilee.this.Tempest(var1);
                    }
                }

            }

            public void thing() {
                if (whilee.this.of()) {
                    int var1 = whilee.this.Tempest.of();
                    whilee.this.mine.thing(var1);
                    whilee.this.thisss(var1);
                    whilee.this.Though(var1);
                    whilee.this.I(var1);
                    whilee.this.Tempest(var1);
                }

            }

            public void of() {
                if (whilee.this.of()) {
                    whilee.this.Tempest.thing();
                    int var1 = whilee.this.Tempest.of();
                    whilee.this.thisss(var1);
                    whilee.this.Though(var1);
                    whilee.this.I(var1);
                    whilee.this.Tempest(var1);
                }

            }
        };
        whilee.this.word = new OnItemClickListener() {
            public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
                whilee.this.mine(var3);
            }
        };
        whilee.this.would = new neww() {
            public void This() {
                whilee.this.other.of();
            }

            public void This(int var1, int var2, int var3) {
                whilee.this.a = true;
                if (whilee.this.mine != null) {
                    whilee.this.mine.thing();
                }

                int var4 = whilee.this.V(var1);
                if (var4 >= 0) {
                    StickerInfo var5 = (StickerInfo) whilee.this.thiss.get(var4);
                    if (null != var5 && var1 == var5.V()) {
                        var5.This((long) var2);
                        var5.thing((long) var3);
                        whilee.this.thiss.set(var4, var5);
                        whilee.this.This(var5);
                    }
                }

            }

            public void This(boolean var1, int var2) {
                if (whilee.this.mine != null) {
                    whilee.this.mine.thing();
                }

                if (intt.The()) {
                    int[] var3 = whilee.this.Though.I(var2);
                    if (null != var3) {
                        com.rd.veuisdk.ui.tryy.This(whilee.this.Though, true, true, 120, true, (double) ((var3[0] + var3[1]) / 2), new com.rd.veuisdk.ui.tryy.doo() {
                            public void This() {
                                intt.Tempest();
                            }
                        }, string.drag_for_sticker, 0.5D);
                    }
                } else {
                    int var5 = whilee.this.V(var2);
                    if (var5 >= 0) {
                        StickerInfo var4 = (StickerInfo) whilee.this.thiss.get(var5);
                        whilee.this.s = new StickerInfo(var4);
                        whilee.this.thing(whilee.this.s);
                        if (var1) {
                            whilee.this.madness.removeAllViews();
                            if (null != whilee.this.e) {
                                whilee.this.e.i();
                                whilee.this.e = null;
                            }

                            whilee.this.Though();
                        }
                    }
                }

            }
        };
        whilee.this.as = new com.rd.veuisdk.tryy.doo() {
            public void thing() {
                whilee.this.II();
                if (whilee.this.Juliet) {
                    whilee.this.Tempest();
                }

            }

            public void This() {
                if (null != whilee.this.mine) {
                    whilee.this.mine.i();
                }

                if (!whilee.this.b) {
                    whilee.this.This(whilee.this.mine.madness());
                }

            }

            public void This(int var1, int var2) {
                whilee.this.madness(var1);
                if (whilee.this.Juliet) {
                    int var3 = whilee.this.Though.thing();
                    if (-1 != var3) {
                        int var4 = whilee.this.Though.thing(var3);
                        if (var1 >= var4) {
                            whilee.this.Tempest();
                        }
                    }
                }

            }
        };
        whilee.this.sweet = new Runnable() {
            public void run() {
                ArrayList var1 = new ArrayList();
                int var2 = whilee.this.thiss.size();

                for (int var3 = 0; var3 < var2; ++var3) {
                    var1.add(new SubInfo((ISubStickerInfo) whilee.this.thiss.get(var3)));
                }

                whilee.this.Though.This(var1);
                whilee.this.Tempest(0);
                whilee.this.Though.The(whilee.this.Tempest.getScrollX());
                if (intt.mine()) {
                    com.rd.veuisdk.ui.tryy.This(whilee.this.Though, true, true, 120, true, (double) whilee.this.Though.mine(), new com.rd.veuisdk.ui.tryy.doo() {
                        public void This() {
                            intt.From();
                        }
                    }, string.drag_thumb_for_insert_sticker, 0.5D);
                }

                whilee.this.b = true;
            }
        };
        whilee.this.Romeo = new com.rd.veuisdk.videoeditor.widgets.iff() {
            public void This(View var1, int var2, int var3, boolean var4) {
                if (whilee.this.of()) {
                    whilee.this.Though.The(whilee.this.Tempest.getScrollX());
                    int var5 = whilee.this.Tempest.of();
                    if (!var4) {
                        if (whilee.this.mine != null) {
                            whilee.this.mine.thing(var5);
                        }

                        whilee.this.thisss(var5);
                        whilee.this.Though(var5);
                        whilee.this.I(var5);
                    }

                    whilee.this.Tempest(var5);
                }

            }

            public void thing(View var1, int var2, int var3, boolean var4) {
                if (whilee.this.of()) {
                    int var5 = whilee.this.Tempest.of();
                    whilee.this.Though.The(whilee.this.Tempest.getScrollX());
                    if (!var4 && whilee.this.mine != null) {
                        whilee.this.mine.thing();
                        whilee.this.mine.thing(var5);
                    }

                    whilee.this.thisss(var5);
                    whilee.this.Though(var5);
                    whilee.this.I(var5);
                    whilee.this.Tempest(var5);
                }

            }

            public void of(View var1, int var2, int var3, boolean var4) {
                if (whilee.this.of()) {
                    int var5 = whilee.this.Tempest.of();
                    whilee.this.Though.The(whilee.this.Tempest.getScrollX());
                    if (!var4) {
                        if (whilee.this.mine != null) {
                            whilee.this.mine.thing();
                            whilee.this.mine.thing(var5);
                        }

                        whilee.this.thisss(var5);
                        whilee.this.I(var5);
                    }

                    whilee.this.Tempest(var5);
                }

            }
        };
        whilee.this.and = false;
        whilee.this.Juliet = false;
        whilee.this.b = false;
        whilee.this.c = new OnClickListener() {
            public void onClick(View var1) {
                if (!whilee.this.b) {
//                    Log.e(whilee.this.thing, "onAddListener: recovering special data ...");
                } else {
                    if (whilee.this.mine != null && whilee.this.mine.I()) {
                        whilee.this.i();
                    }

                    if (whilee.this.e != null) {
                        whilee.this.Though.of();
                        whilee.this.e.i();
                        whilee.this.e = null;
                    }

                    if (whilee.this.k.getCount() == 0) {
                        int var2 = CoreUtils.checkNetworkInfo(var1.getContext().getApplicationContext());
                        if (var2 == 0) {
                            switchh.This(var1.getContext(), string.please_check_network);
                        } else {
                            returnn.This(whilee.this.From, whilee.this.From.getString(string.isloading));
                        }

                        whilee.this.there();
                    } else if (whilee.this.u) {
                        String var11 = whilee.this.t.getText().toString();
                        if (var11.equals(whilee.this.From.getString(string.add_special))) {
                            int var3 = whilee.this.Tempest.of();
                            int var4 = elsee.This().of();
                            if (var3 < var4) {
                                whilee.this.thing(var1.getContext().getString(string.addspecial_video_head_failed));
                                return;
                            }

                            int var5 = elsee.This().darkness();
                            int var6 = whilee.this.smell - var5 - var4;
                            if (var3 > var6) {
                                whilee.this.thing(var1.getContext().getString(string.addspecial_video_end_failed));
                                return;
                            }

                            if (var3 > var4 + var6 - Math.min(var6 / 20, 500)) {
                                whilee.this.thing(var1.getContext().getString(string.addspecial_video_between_failed));
                                return;
                            }

                            whilee.this.Juliet = true;
                            int var7 = casee.This(var6);
                            int var8 = var3 + var7;
                            var8 = Math.min(var8, var4 + var6);
                            whilee.this.s = new StickerInfo();
                            whilee.this.s.This((long) var3, (long) var8);
                            whilee.this.s.I(switchh.This());
                            whilee.this.Though.This(var3, var8, "", whilee.this.s.V());
                            int var9 = whilee.this.k.darkness();
                            floatt var10 = whilee.this.k.thing(var9);
                            if (var10.mine) {
                                whilee.this.s.darkness(var10.i);
                                whilee.this.darkness(true);
                            } else {
                                whilee.this.darkness(false);
                            }

                            var1.postDelayed(new Runnable() {
                                public void run() {
                                    whilee.this.mine(whilee.this.k.darkness());
                                }
                            }, 100L);
                        } else if (var11.equals(whilee.this.From.getString(string.sure))) {
                            whilee.this.Tempest();
                        } else {
                            whilee.this.Juliet = false;
                            StickerInfo var12 = whilee.this.Tempest(whilee.this.Tempest.of());
                            if (null != var12) {
                                whilee.this.s = new StickerInfo(var12);
                            }

                            if (null != whilee.this.s) {
                                whilee.this.mine(whilee.this.k.This(whilee.this.s.Tempest()));
                                whilee.this.darkness(true);
                            }
                        }
                    } else {
//                        Log.e(whilee.this.thing, "onAddListener: bDataPrepared is " + whilee.this.u);
                    }

                }
            }
        };
        whilee.this.d = new OnClickListener() {
            public void onClick(View var1) {
                if (whilee.this.Juliet) {
                    whilee.this.Tempest();
                    whilee.this.Though.of();
                } else if (whilee.this.mine.I()) {
                    whilee.this.i();
                } else {
                    if (Math.abs(whilee.this.mine.of() - whilee.this.mine.mine()) < 300) {
                        whilee.this.mine.thing(0);
                    }

                    whilee.this.V();
                }

            }
        };
        whilee.this.f = 1024;
        whilee.this.g = 1024;
        whilee.this.h = 0;
        whilee.this.j = new OnCheckedChangeListener() {
            public void onCheckedChanged(RadioGroup var1, int var2) {
                whilee.this.be(var2);
            }
        };
        whilee.this.k = null;
        whilee.this.l = new Runnable() {
            public void run() {
                boolean var1 = !TextUtils.isEmpty(whilee.this.call);
                ArrayList var2 = com.rd.veuisdk.newww.doo.darkness().This(var1);
                if (null != var2 && var2.size() > 0 && null != whilee.this.q) {
                    whilee.this.q.removeMessages(1565);
                    whilee.this.q.obtainMessage(1565, var2).sendToTarget();
                    whilee.this.q.removeMessages(45745);
                    whilee.this.q.sendEmptyMessageDelayed(45745, 200L);
                }

                if (var1) {
                    whilee.this.be();
                } else {
                    whilee.this.madness();
                }

                whilee.this.u = true;
                whilee.this.r = false;
                if (null != whilee.this.q) {
                    whilee.this.q.removeMessages(300);
                    whilee.this.q.sendEmptyMessage(300);
                }

            }
        };
        whilee.this.m = 568;
        whilee.this.n = 45745;
        whilee.this.o = 1565;
        whilee.this.p = 300;
        whilee.this.r = false;
        whilee.this.u = false;
        whilee.this.v = new BroadcastReceiver() {
            @SuppressLint("WrongConstant")
            public void onReceive(Context var1, Intent var2) {
                int var3 = var2.getIntExtra("downloaded_item_position", -1);
                if (-1 != var3 && whilee.this.acknowledge.getVisibility() == 0) {
                    if (null != whilee.this.s) {
                        floatt var4 = whilee.this.k.thing(var3);
                        if (null != var4) {
                            whilee.this.s.darkness(var4.i);
                        }

                        whilee.this.Though();
                        whilee.this.mine(var3);
                    }

                    if (null != whilee.this.k) {
                        whilee.this.k.notifyDataSetChanged();
                    }
                }

            }
        };
        whilee.this.w = new com.rd.veuisdk.videoeditor.widgets.iff() {
            public void This(View var1, int var2, int var3, boolean var4) {
                if (!var4) {
                    whilee.this.there(var2);
                }

            }

            public void thing(View var1, int var2, int var3, boolean var4) {
                if (!var4) {
                    whilee.this.there(var2);
                }

            }

            public void of(View var1, int var2, int var3, boolean var4) {
                if (!var4) {
                    whilee.this.there(var2);
                }

            }
        };
    }

    public static whilee This(String var0) {
        whilee var1 = new whilee();
        Bundle var2 = new Bundle();
        var2.putString("param_spUrl", var0);
        var1.setArguments(var2);
        return var1;
    }

    public void onCreate(Bundle var1) {
        super.onCreate(var1);
        whilee.this.thing = "StickerFragment";
        Bundle var2 = whilee.this.getArguments();
        String var3 = var2.getString("param_spUrl");
        whilee.this.call = TextUtils.isEmpty(var3) ? null : var3.trim();
    }

    public void onAttach(Context var1) {
        super.onAttach(var1);
        if (whilee.this.getActivity() instanceof tryy) {
            whilee.this.mine = (tryy) whilee.this.getActivity();
        }

    }

    @Nullable
    public View onCreateView(LayoutInflater var1, @Nullable ViewGroup var2, Bundle var3) {
        whilee.this.of = var1.inflate(R.layout.fragment_sticker_layout, (ViewGroup) null);
        whilee.this.u = false;
        whilee.this.rose = new IntentFilter("special_downLoaded");
        whilee.this.getActivity().registerReceiver(whilee.this.v, whilee.this.rose);
        whilee.this.yet();
        return whilee.this.of;
    }

    public void onViewCreated(View var1, @Nullable Bundle var2) {
        super.onViewCreated(var1, var2);
        whilee.this.darkness();
        whilee.this.mine();
    }

    private void darkness() {
        whilee.this.From = whilee.this.of.getContext();
        whilee.this.yet = (GridView) whilee.this.of.findViewById(id.sticker_style_gridview);
        whilee.this.in = (ExtImageView) whilee.this.of.findViewById(id.add_subtitle);
        whilee.this.t = (TextView) whilee.this.of.findViewById(id.tv_add_subtitle);
        whilee.this.method = (Button) whilee.this.of.findViewById(id.subtitle_del_item);
        whilee.this.ii = (TextView) whilee.this.of.findViewById(id.tvAddProgress);
        whilee.this.acknowledge = whilee.this.of.findViewById(id.special_menu_layout);
        whilee.this.in.setOnClickListener(whilee.this.c);
        whilee.this.The = (ImageView) whilee.this.of.findViewById(id.ivPlayerState);
        whilee.this.is = whilee.this.of.findViewById(id.sticker_add_layout);
        whilee.this.Tempest = (TimelineHorizontalScrollView) whilee.this.of.findViewById(id.priview_sticker_line);
        whilee.this.Tempest.This(true);
        whilee.this.V = (LinearLayout) whilee.this.of.findViewById(id.subtitleline_media);
        whilee.this.Though = (ThumbNailLine) whilee.this.of.findViewById(id.subline_view);
        whilee.this.Tempest.This(whilee.this.Romeo);
        whilee.this.Tempest.This(whilee.this.other);
        whilee.this.yet.setOnItemClickListener(whilee.this.word);
        whilee.this.Though.This(whilee.this.would);
        whilee.this.there = whilee.this.of.findViewById(id.word_hint_view);
        whilee.this.What = (ExtButton) whilee.this.of.findViewById(id.save_sticker);
        whilee.this.What.setOnClickListener(whilee.this.By);
        whilee.this.method.setOnClickListener(whilee.this.any);
        whilee.this.II = (SizePicker) whilee.this.of.findViewById(id.sticker_sizepicker);
        whilee.this.That = (TimeLine) whilee.this.of.findViewById(id.timeline_size);
        whilee.this.i = (LinearLayout) whilee.this.of.findViewById(id.sticker_size_linearlayout);
        whilee.this.That.This(whilee.this.w);
        ((RadioGroup) whilee.this.of.findViewById(id.sp_rg)).setOnCheckedChangeListener(whilee.this.j);
        whilee.this.name = CoreUtils.getMetrics().widthPixels / 2;
        whilee.this.which = whilee.this.From.getResources().getDimensionPixelSize(dimen.add_sub_play_state_size);
    }

    public void This(FrameLayout var1, whilee.iff var2) {
        whilee.this.madness = var1;
        whilee.this.Hamlet = var2;
    }

    public void onResume() {
        super.onResume();
        whilee.this.I();
    }

    private void I() {
        if (null != whilee.this.k) {
            whilee.this.k.thing();
        }

        if (null != whilee.this.e) {
            whilee.this.e.of();
        }

    }

    public void onPause() {
        super.onPause();
        whilee.this.acknowledge();
    }

    private float acknowledge() {
        if (null != whilee.this.k) {
            whilee.this.k.of();
        }

        if (null != whilee.this.e) {
            whilee.this.e.thing();
        }

        if (whilee.this.of() && whilee.this.Juliet) {
            return null != whilee.this.s ? (float) whilee.this.s.From() / 1000.0F : 0.0F;
        } else {
            return 0.0F;
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
        whilee.this.q.removeCallbacks(whilee.this.sweet);
        whilee.this.getActivity().unregisterReceiver(whilee.this.v);
    }

    public void onDestroy() {
        super.onDestroy();
        whilee.this.b = false;
        whilee.this.q.removeCallbacks(whilee.this.sweet);
        whilee.this.Though.I(true);
        if (null != whilee.this.k) {
            whilee.this.k.I();
            whilee.this.k = null;
        }

        whilee.this.Tempest.thing(whilee.this.Romeo);
        whilee.this.Tempest.This((com.rd.veuisdk.videoeditor.widgets.doo) null);
        whilee.this.That.thing(whilee.this.w);
        whilee.this.yet.setOnItemClickListener((OnItemClickListener) null);
        whilee.this.Though.This((neww) null);
        whilee.this.q.removeMessages(45745);
        whilee.this.q = null;
    }

    private void I(int var1) {
        whilee.this.ii.setText(com.rd.veuisdk.utils.charr.thing((long) var1));
    }

    private float acknowledge(int var1) {
        float var2 = whilee.this.II.thing(var1);
        whilee.this.II.This(var2);
        return var2;
    }

    private void mine(int var1) {
        floatt var2 = whilee.this.k.thing(var1);
        if (null == var2) {
//            com.rd.vecore.utils.Log.e(whilee.this.thing, "onStyleItem->info==null");
        } else {
            int var6;
            if (var2.mine) {
                whilee.this.s.darkness(var2.i);
                if (whilee.this.s.II() == 1.0F) {
                    float var3 = 1.4F;
                    if ((double) CoreUtils.getMetrics().density >= 3.0D) {
                        var3 = whilee.this.acknowledge(22);
                    } else {
                        var3 = whilee.this.acknowledge(17);
                    }

                    whilee.this.s.thing(var3);
                }

                whilee.this.k.of(var1);
                if (whilee.this.e != null) {
                    var6 = whilee.this.V(whilee.this.s.V());
                    if (var6 >= 0) {
                        whilee.this.e.This(whilee.this.s.t());
                    } else {
                        whilee.this.e.This(var2.t);
                    }

                    if (var2.which.size() > 0) {
                        whilee.this.e.This(true, var2, (int) (whilee.this.s.The() - whilee.this.s.From()), true, whilee.this.s.II());
                    }

                    boolean var4 = false;
                    boolean var5 = false;
                    int var7;
                    int var9;
                    if ((double) whilee.this.s.mine()[0] != 0.5D && (double) whilee.this.s.mine()[1] != 0.5D) {
                        var7 = (int) ((float) whilee.this.f * whilee.this.s.mine()[0]);
                        var9 = (int) ((float) whilee.this.g * whilee.this.s.mine()[1]);
                    } else {
                        var7 = (int) ((float) whilee.this.f * var2.word[0]);
                        var9 = (int) ((float) whilee.this.g * var2.word[1]);
                    }

                    whilee.this.e.This(new Point(var7, var9));
                    if (var2.Though == 0) {
                        whilee.this.e.thing(var2.acknowledge());
                        whilee.this.e.This(var2);
                    } else {
                        whilee.this.e.thing("");
                    }
                }
            } else {
                var6 = var1 % whilee.this.yet.getChildCount();
                View var8 = whilee.this.yet.getChildAt(var6);
                if (null != var8) {
                    whilee.this.k.This(var1, (ImageView) var8.findViewById(id.ttf_state), (CircleProgressBarView) var8.findViewById(id.ttf_pbar));
                }
            }

        }
    }

    private void This(StickerInfo var1) {
        if (null != var1) {
            int var2 = (int) ((var1.The() - var1.From()) / 2L + var1.From());
            whilee.this.Though(var2);
            whilee.this.thisss(var2);
        }

    }

    private StickerInfo From(int var1) {
        int var2 = whilee.this.V(var1);
        return var2 != -1 ? (StickerInfo) whilee.this.thiss.get(var2) : null;
    }

    private void The(int var1) {
        int var2 = whilee.this.V(var1);
        if (var2 > -1 && var2 <= whilee.this.thiss.size() - 1) {
            whilee.this.thiss.remove(var2);
        }

    }

    private void thing(boolean var1) {
        whilee.this.thiss.clear();
        if (var1) {
            whilee.this.be.clear();
        }

        ArrayList var2 = elsee.This().mine();
        int var3 = var2.size();

        for (int var5 = 0; var5 < var3; ++var5) {
            StickerInfo var4 = (StickerInfo) var2.get(var5);
            var4.yet();
            whilee.this.thiss.add(var4);
            if (var1) {
                whilee.this.be.add(var4.there());
            }
        }

    }

    @SuppressLint("WrongConstant")
    private void mine() {
        whilee.this.and = true;
        whilee.this.Juliet = false;
        whilee.this.smell = whilee.this.mine.mine();
        whilee.this.f = whilee.this.madness.getWidth();
        whilee.this.g = whilee.this.madness.getHeight();
        whilee.this.thing(true);
        whilee.this.there.setVisibility(0);
        whilee.this.acknowledge.setVisibility(8);
        whilee.this.is.startAnimation(AnimationUtils.loadAnimation(whilee.this.From, anim.editor_preview_slide_in));
        whilee.this.is.setVisibility(0);
        whilee.this.The();
        whilee.this.darkness(drawable.edit_music_play);
        whilee.this.t.setText(string.add_special);
        if (null != whilee.this.mine) {
            whilee.this.mine.This(whilee.this.as);
            whilee.this.mine.This(false);
            whilee.this.mine.thing(0);
        }

        whilee.this.Though.thing(true);
        whilee.this.Though.of(true);
        whilee.this.The.setOnClickListener(whilee.this.d);
        whilee.this.in.setImageResource(drawable.add_special_btn);
        whilee.this.k = new voidd(whilee.this.From, false, !TextUtils.isEmpty(whilee.this.call));
        com.rd.veuisdk.newww.doo.darkness().I();
        whilee.this.yet.setAdapter(whilee.this.k);
        if (null != whilee.this.k && whilee.this.k.getCount() == 0) {
            whilee.this.there();
        }

    }

    private void This(VirtualVideo var1) {
        whilee.this.Though.This(var1);
        whilee.this.Though.From(whilee.this.Tempest.This() + whilee.this.name);
        whilee.this.madness(0);
        whilee.this.q.postDelayed(whilee.this.sweet, 100L);
    }

    @SuppressLint("WrongConstant")
    private void The() {
        whilee.this.Tempest.This(whilee.this.name - whilee.this.which);
        int[] var1 = whilee.this.Though.This(whilee.this.smell, whilee.this.Tempest.This());
        whilee.this.Tempest.darkness(var1[0]);
        whilee.this.Tempest.thing(whilee.this.smell);
        LayoutParams var2 = new LayoutParams(var1[0] + 2 * whilee.this.Though.mine(), var1[1]);
        var2.setMargins(whilee.this.Tempest.This() - whilee.this.Though.mine(), 0, whilee.this.name - whilee.this.Though.mine(), 0);
        whilee.this.Though.setLayoutParams(var2);
        android.widget.FrameLayout.LayoutParams var3 = new android.widget.FrameLayout.LayoutParams(var2.width + var2.leftMargin + var2.rightMargin, var2.height);
        var3.setMargins(0, 0, 0, 0);
        whilee.this.V.setLayoutParams(var3);
        whilee.this.Though.From(whilee.this.Tempest.This() + whilee.this.name);
        whilee.this.there.setVisibility(8);
    }

    private StickerInfo Tempest(int var1) {
        StickerInfo var2 = whilee.this.thing(var1);
        whilee.this.thing(var2);
        return var2;
    }

    @SuppressLint("WrongConstant")
    private void thing(StickerInfo var1) {
        if (!whilee.this.Juliet) {
            if (null != var1) {
                whilee.this.in.setImageResource(drawable.subtitle_edit_p);
                whilee.this.method.setVisibility(0);
                whilee.this.t.setText(string.special_edit);
                whilee.this.What.setText(string.complete);
                whilee.this.Though.This(var1.V());
            } else {
                whilee.this.What.setText(string.add);
                whilee.this.t.setText(string.add_special);
                whilee.this.in.setImageResource(drawable.add_special_btn);
                whilee.this.method.setVisibility(8);
                whilee.this.Though.This();
            }
        }

    }

    private void thing(String var1) {
        switchh.thing(whilee.this.From, var1);
    }

    private void Tempest() {
        if (null != whilee.this.s) {
            whilee.this.Juliet = false;
            whilee.this.Though.darkness(whilee.this.Juliet);
            whilee.this.i();
            whilee.this.s.thing((long) whilee.this.mine.of());
            whilee.this.I(false);
            int var1 = (int) whilee.this.s.The();
            whilee.this.Though.This(whilee.this.s.V(), (int) whilee.this.s.From(), var1);
            if (null != whilee.this.e) {
                boolean var2 = null != whilee.this.of(whilee.this.e.getId());
                if (var2) {
                    whilee.this.Though.This(whilee.this.s.V(), whilee.this.s.method());
                } else {
                    whilee.this.Though.mine(whilee.this.e.getId());
                    whilee.this.Though.of();
                }

                whilee.this.e.i();
                whilee.this.e = null;
            }

            var1 += 0;
            if (var1 >= whilee.this.mine.mine()) {
                var1 = whilee.this.mine.mine() - 20;
            }

            whilee.this.s = null;
            whilee.this.madness(var1);
        }
    }

    private void V() {
        whilee.this.mine.This();
        whilee.this.darkness(drawable.edit_music_pause);
    }

    private void i() {
        whilee.this.mine.thing();
        whilee.this.darkness(drawable.edit_music_play);
    }

    private void of(boolean var1) {
        int[] var2 = whilee.this.Though.darkness(whilee.this.e.getId());
        if (null != var2) {
            whilee.this.s.This((long) var2[0]);
            whilee.this.s.thing((long) var2[1]);
        }

        if (null != whilee.this.e) {
            double var3 = (double) whilee.this.f + 0.0D;
            double var5 = (double) whilee.this.g + 0.0D;
            Double var7 = (double) whilee.this.e.getLeft() / var3;
            Double var8 = (double) whilee.this.e.getTop() / var5;
            float var9 = (float) ((double) whilee.this.e.The().x / var3);
            float var10 = (float) ((double) whilee.this.e.The().y / var5);
            float[] var11 = new float[]{var9, var10};
            whilee.this.s.This(var7);
            whilee.this.s.thing(var8);
            whilee.this.s.The((int) whilee.this.e.I());
            whilee.this.s.This(whilee.this.e.acknowledge());
            whilee.this.s.of(whilee.this.e.mine());
            whilee.this.s.mine(whilee.this.e.From());
            whilee.this.s.This((double) whilee.this.e.getWidth() / var3);
            whilee.this.s.thing((double) whilee.this.e.getHeight() / var5);
            whilee.this.s.This(var11);
            whilee.this.s.thing(whilee.this.e.Tempest());
            whilee.this.s.From(whilee.this.e.V());
        }

        whilee.this.Though.This(whilee.this.s.V(), (int) whilee.this.s.From(), (int) whilee.this.s.The());
        int var12 = whilee.this.V(whilee.this.s.V());
        if (var12 > -1) {
            whilee.this.thiss.set(var12, whilee.this.s);
        } else {
            whilee.this.thiss.add(whilee.this.s);
        }

        whilee.this.h = 0;
        whilee.this.thing(whilee.this.s);
        if (var1 && whilee.this.mine != null) {
            whilee.this.mine.a_();
            whilee.this.mine.This();
        }

    }

    private synchronized int V(int var1) {
        int var2 = -1;

        for (int var3 = 0; var3 < whilee.this.thiss.size(); ++var3) {
            if (var1 == ((StickerInfo) whilee.this.thiss.get(var3)).V()) {
                var2 = var3;
                break;
            }
        }

        return var2;
    }

    public void This(int var1, int var2, com.rd.veuisdk.forrr.doo var3) {
        com.rd.veuisdk.forrr.iff var4 = new com.rd.veuisdk.forrr.iff(whilee.this.From, whilee.this.thiss, var1, var2);
        var4.This(var3);
    }

    public void This(int var1, int var2, final whilee.doo var3) {
        if (var1 == 0 || var2 == 0 || var2 == whilee.this.g && var1 == whilee.this.f) {
            var3.This();
        } else {
            Iterator var4 = whilee.this.thiss.iterator();

            while (var4.hasNext()) {
                StickerInfo var5 = (StickerInfo) var4.next();
                var5.be();
            }

            com.rd.veuisdk.forrr.iff var6 = new com.rd.veuisdk.forrr.iff(whilee.this.From, whilee.this.thiss, var1, var2);
            var6.This(new com.rd.veuisdk.forrr.doo() {
                public void This() {
                    whilee.this.f = whilee.this.madness.getWidth();
                    whilee.this.g = whilee.this.madness.getHeight();
                    var3.This();
                }
            });
        }

    }

    @SuppressLint("WrongConstant")
    private void i(int var1) {
        whilee.this.Though.mine(var1);
        whilee.this.Though.of();
        whilee.this.The(var1);
        whilee.this.h = 0;
        if (whilee.this.acknowledge.getVisibility() == 0) {
            whilee.this.acknowledge.setVisibility(8);
        }

        whilee.this.s = null;
        whilee.this.e = null;
        whilee.this.Tempest(whilee.this.Tempest.of());
    }

    @SuppressLint("WrongConstant")
    private void Though() {
        if (null != whilee.this.s) {
            whilee.this.e = (charr) whilee.this.madness.findViewById(whilee.this.s.V());
            if (null == whilee.this.e) {
                whilee.this.e = whilee.this.darkness(whilee.this.s);
                whilee.this.madness.postDelayed(new Runnable() {
                    public void run() {
                        if (null != whilee.this.e) {
                            whilee.this.madness.addView(whilee.this.e);
                        }

                    }
                }, 100L);
            } else {
                whilee.this.e.setVisibility(0);
                whilee.this.e.This();
            }

            whilee.this.of(whilee.this.s);
            whilee.this.e.This(new com.rd.veuisdk.ui.charr.iff() {
                public void This(charr var1) {
                    whilee.this.i(var1.getId());
                    whilee.this.madness.removeView(var1);
                    whilee.this.thisss();
                    whilee.this.Hamlet.This(true);
                    whilee.this.Juliet = false;
                }
            });
            whilee.this.e.This(true);
            if (!TextUtils.isEmpty(whilee.this.s.Hamlet())) {
                whilee.this.e.of(whilee.this.s.Hamlet());
            }
        }

    }

    @SuppressLint("WrongConstant")
    private void thisss() {
        if (whilee.this.is.getVisibility() != 0) {
            whilee.this.is.setVisibility(0);
        }

    }

    private void of(StickerInfo var1) {
        if (whilee.this.k.getCount() > 0) {
            whilee.this.k.of(whilee.this.k.This(var1.Tempest()));
        }

    }

    @SuppressLint("WrongConstant")
    private void darkness(boolean var1) {
        whilee.this.and = true;
        if (null != whilee.this.mine) {
            whilee.this.mine.thing();
        }

        whilee.this.acknowledge.setVisibility(0);
        whilee.this.Hamlet.This(false);
        whilee.this.is.setVisibility(8);
        if (var1) {
            whilee.this.Though();
            whilee.this.I();
        }

        if (null != whilee.this.s) {
            int var2 = whilee.this.k.This(whilee.this.s.Tempest());
            whilee.this.k.of(var2);
        } else {
            whilee.this.k.of(-1);
        }

        ((RadioButton) whilee.this.of.findViewById(id.sp_style)).setChecked(true);
    }

    private void Though(int var1) {
        int var2 = whilee.this.thiss.size();

        for (int var3 = 0; var3 < var2; ++var3) {
            StickerInfo var4 = (StickerInfo) whilee.this.thiss.get(var3);
            int var5 = var4.V();
            charr var6 = (charr) whilee.this.madness.findViewById(var5);
            if (var4.From() <= (long) var1 && (long) var1 <= var4.The()) {
                if (whilee.this.u) {
                    if (null == var6) {
                        var6 = whilee.this.darkness(var4);
                        whilee.this.madness.addView(var6);
                    }

                    floatt var7 = com.rd.veuisdk.newww.doo.darkness().This(var4.Tempest());
                    if (null != var7.which && var7.which.size() > 0) {
                        int var8 = var7.darkness();
                        int var9 = (int) ((long) var1 - var4.From());
                        int var10 = var9;
                        int var11 = var7.we.size();
                        boolean var12 = null != whilee.this.s && whilee.this.s.V() == var4.V();
                        com.rd.veuisdk.model.intt var13;
                        if (var11 != 2 && var11 != 3) {
                            if (var7.which.size() >= 2) {
                                if (var9 > var7.Hamlet) {
                                    int var15 = 1;
                                    int var10000 = var7.Hamlet + var8;

                                    while (true) {
                                        int var14 = var9 - var7.Hamlet * var15;
                                        if (var14 <= var7.Hamlet) {
                                            var10 = var14;
                                            break;
                                        }

                                        ++var15;
                                    }
                                }

                                var13 = casee.This(var10, var7.darkness(), var7.which, var7.we, var12, (int) (var4.The() - var4.From()));
                                if (null != var13) {
                                    var6.This(var13.stickerPicture, true);
                                } else {
//                                    com.rd.vecore.utils.Log.e(whilee.this.thing, "initword  st is null");
                                }
                            }
                        } else {
                            var13 = casee.This(var9, var7.darkness(), var7.which, var7.we, var12, (int) (var4.The() - var4.From()));
                            if (null != var13) {
                                var6.This(var13.stickerPicture, true);
                            } else {
//                                com.rd.vecore.utils.Log.e(whilee.this.thing, "initword  st is null");
                            }
                        }
                    }
                } else {
//                    Log.e(whilee.this.thing, "initWords: bDataPrepared is  " + whilee.this.u + ", current progress " + var1);
                }
            } else if (null != var6 && var5 != whilee.this.h) {
                whilee.this.madness.removeView(var6);
                var6.i();
                var6 = null;
            }
        }

    }

    private void thisss(int var1) {
        for (int var2 = 0; var2 < whilee.this.madness.getChildCount(); ++var2) {
            View var3 = whilee.this.madness.getChildAt(var2);
            if (null != whilee.this.thiss && null != var3) {
                for (int var4 = 0; var4 < whilee.this.thiss.size(); ++var4) {
                    StickerInfo var5 = (StickerInfo) whilee.this.thiss.get(var4);
                    if (var3.getId() == var5.V() && (var5.From() > (long) var1 || (long) var1 > var5.The()) && var3.getId() != whilee.this.h) {
                        whilee.this.madness.removeView(var3);
                        ((charr) var3).i();
                    }
                }
            } else {
                whilee.this.madness.removeAllViews();
            }
        }

    }

    public StickerInfo thing(int var1) {
        StickerInfo var2 = null;

        for (Iterator var3 = whilee.this.thiss.iterator(); var3.hasNext(); var2 = null) {
            StickerInfo var4 = (StickerInfo) var3.next();
            if (var4.From() - 5L <= (long) var1 && (long) var1 < var4.The() + 5L) {
                var2 = var4;
                break;
            }
        }

        return var2;
    }

    public StickerInfo of(int var1) {
        StickerInfo var2 = null;

        for (Iterator var3 = whilee.this.thiss.iterator(); var3.hasNext(); var2 = null) {
            StickerInfo var4 = (StickerInfo) var3.next();
            if (var4.V() == var1) {
                var2 = var4;
                break;
            }
        }

        return var2;
    }

    private charr darkness(StickerInfo var1) {
        int var2 = (int) (var1.mine()[0] * (float) whilee.this.f);
        int var3 = (int) (var1.mine()[1] * (float) whilee.this.g);
        floatt var4 = com.rd.veuisdk.newww.doo.darkness().This(var1.Tempest());
        String var5 = "";
        int var6 = -1;
        if (null != var4) {
            var5 = TextUtils.isEmpty(var1.method()) ? var4.acknowledge() : var1.method();
            var6 = var1.thisss() == -1 ? var4.mine() : var1.thisss();
        }

        String var7 = null;
        if (var4.which.size() > 0) {
            var7 = ((com.rd.veuisdk.model.intt) var4.which.valueAt(0)).stickerPicture;
        }

        charr var8 = new charr(whilee.this.madness.getContext(), var1.t(), var5, var6, var1.Hamlet(), var1.II(), new Point(whilee.this.f, whilee.this.g), new Point(var2, var3), var1.in(), var1.is(), var4, var7);
        var8.This(new com.rd.veuisdk.ui.charr.doo() {
            @SuppressLint("WrongConstant")
            public void This(charr var1) {
                if (whilee.this.acknowledge.getVisibility() != 0) {
                    if (whilee.this.mine != null) {
                        whilee.this.mine.thing();
                    }

                    int var2 = var1.getId();
                    StickerInfo var3 = whilee.this.From(var2);
                    if (null != var3) {
                        whilee.this.Though.acknowledge(var2);
                        whilee.this.s = new StickerInfo(var3);
                        whilee.this.darkness(true);
                    }
                }

            }
        });
        Double var9 = (double) whilee.this.f * var1.This();
        Double var10 = (double) whilee.this.g * var1.thing();
        int var11 = var9.intValue();
        int var12 = var10.intValue();
        var8.setId(var1.V());
        var8.layout(var11, var12, var11 + var8.getWidth(), var8.getHeight() + var12);
        return var8;
    }

    private void be() {
        String var1 = null;
        if (CoreUtils.checkNetworkInfo(whilee.this.From.getApplicationContext()) != 0) {
            var1 = superr.This(whilee.this.call, "effects");
        }

        whilee.this.yet.post(new Runnable() {
            public void run() {
                returnn.This();
            }
        });
        if (!TextUtils.isEmpty(var1)) {
            try {
                JSONObjectEx var2 = new JSONObjectEx(var1);
                if (null != var2 && var2.optInt("code", -1) == 0) {
                    ArrayList var3 = com.rd.veuisdk.ifff.charr.This().This(true);
                    floatt var4 = null;
                    JSONObject var5 = null;
                    JSONArray var6 = var2.getJSONArray("data");
                    int var7 = var6.length();
                    com.rd.veuisdk.newww.doo.darkness().of();

                    for (int var8 = 0; var8 < var7; ++var8) {
                        var5 = var6.getJSONObject(var8);
                        var4 = new floatt(true, false);
                        var4.thing = var5.optString("name");
                        var4.of = var5.optString("file");
                        var4.darkness = var5.optString("cover");
                        var4.i = var4.thing.hashCode();
                        var4.acknowledge = var5.getLong("updatetime");
                        var4.would = com.rd.veuisdk.utils.casee.doo.thing;
                        var4.This = var8;
                        floatt var9 = whilee.this.This(var3, var4);
                        if (null != var9) {
                            if (com.rd.veuisdk.ifff.charr.This().This(var4, var9)) {
                                var4.mine = false;
                            } else {
                                var4.mine = var9.mine;
                                if (var4.mine) {
                                    var4.I = var9.I;
                                    File var10 = new File(var4.I);
                                    casee.thing(var10, var4);
                                }
                            }
                        }

                        com.rd.veuisdk.newww.doo.darkness().This(var4);
                    }

                    ArrayList var12 = com.rd.veuisdk.newww.doo.darkness().This();
                    com.rd.veuisdk.ifff.charr.This().This(var12);
                    if (null != var3) {
                        var3.clear();
                    }

                    if (null != whilee.this.q) {
                        whilee.this.q.removeMessages(1565);
                        whilee.this.q.obtainMessage(1565, var12).sendToTarget();
                        whilee.this.q.removeMessages(45745);
                        whilee.this.q.sendEmptyMessageDelayed(45745, 200L);
                    }
                }
            } catch (JSONException var11) {
                var11.printStackTrace();
            }
        }

    }

    /**
     * @deprecated
     */
    @Deprecated
    private void madness() {
        String var1 = null;
        if (CoreUtils.checkNetworkInfo(whilee.this.From) != 0) {
            var1 = com.rd.veuisdk.newww.doo.darkness().acknowledge();
        }

        whilee.this.yet.post(new Runnable() {
            public void run() {
                returnn.This();
            }
        });
        if (!TextUtils.isEmpty(var1)) {
            try {
                JSONObjectEx var2 = new JSONObjectEx(var1);
                if (null != var2 && var2.getInt("code") == 200) {
                    ArrayList var3 = com.rd.veuisdk.ifff.charr.This().This(false);
                    floatt var4 = null;
                    JSONObject var5 = null;
                    JSONArray var6 = var2.getJSONArray("data");
                    JSONObject var7 = var2.getJSONObject("icon");
                    String var8 = var7.getString("timeunix");
                    if (!intt.of(var8)) {
                        whilee.this.This(var8, var7);
                    }

                    int var9 = var6.length();
                    com.rd.veuisdk.newww.doo.darkness().of();

                    for (int var10 = 0; var10 < var9; ++var10) {
                        var5 = var6.getJSONObject(var10);
                        var4 = new floatt(false, false);
                        var4.thing = var5.optString("name");
                        var4.of = var5.optString("caption");
                        var4.i = var4.thing.hashCode();
                        var4.acknowledge = var5.getLong("timeunix");
                        var4.would = com.rd.veuisdk.utils.casee.doo.thing;
                        var4.This = var10;
                        floatt var11 = whilee.this.This(var3, var4);
                        if (null != var11) {
                            if (com.rd.veuisdk.ifff.charr.This().This(var4, var11)) {
                                var4.mine = false;
                            } else {
                                var4.mine = var11.mine;
                                if (var4.mine) {
                                    var4.I = var11.I;
                                    File var12 = new File(var4.I);
                                    casee.thing(var12, var4);
                                }
                            }
                        }

                        com.rd.veuisdk.newww.doo.darkness().This(var4);
                    }

                    ArrayList var14 = com.rd.veuisdk.newww.doo.darkness().This();
                    com.rd.veuisdk.ifff.charr.This().This(var14);
                    if (null != var3) {
                        var3.clear();
                    }

                    if (null != whilee.this.q) {
                        whilee.this.q.removeMessages(1565);
                        whilee.this.q.obtainMessage(1565, var14).sendToTarget();
                        whilee.this.q.removeMessages(45745);
                        whilee.this.q.sendEmptyMessageDelayed(45745, 200L);
                    }
                }
            } catch (JSONException var13) {
                var13.printStackTrace();
            }
        }

    }

    /**
     * @deprecated
     */
    @Deprecated
    private void This(final String var1, JSONObject var2) {
        String var3 = var2.optString("caption");
        String var4 = importt.This("temp" + MD5.getMD5(var3), "zip");
        DownLoadUtils var5 = new DownLoadUtils(whilee.this.From, (long) var2.optString("name").hashCode(), var3, var4);
        var5.DownFile(new IDownFileListener() {
            public void onProgress(long var1x, int var3) {
            }

            public void Canceled(long var1x) {
            }

            public void Finished(long var1x, String var3) {
                if ((new File(var3)).exists()) {
                    try {
                        com.rd.veuisdk.utils.voidd.deleteAll(new File(importt.mine(), "icon"));
                        String var4 = com.rd.veuisdk.utils.voidd.unzip(var3, importt.mine());
                        if (!TextUtils.isEmpty(var4)) {
                            String[] var5 = (new File(var4)).list(new FilenameFilter() {
                                public boolean accept(File var1x, String var2) {
                                    return var2.endsWith(".png");
                                }
                            });
                            intt.of(var1, var4, null != var5 ? var5.length : 0);
                        }

                        com.rd.veuisdk.utils.voidd.deleteAll(var3);
                    } catch (IOException var6) {
                        var6.printStackTrace();
                    }
                }

                if (null != whilee.this.q) {
                    whilee.this.q.obtainMessage(568).sendToTarget();
                }

            }
        });
    }

    @SuppressLint("HandlerLeak")
    private void yet() {
        whilee.this.q = new Handler() {
            public void handleMessage(Message var1) {
                switch (var1.what) {
                    case 300:
                        try {
                            whilee.this.madness(whilee.this.mine.of());
                        } catch (Exception ignored) {

                        }
                        break;
                    case 568:
                        try {
                            whilee.this.k.notifyDataSetChanged();
                        } catch (Exception ignored) {

                        }
                        break;
                    case 1565:
                        try {
                            whilee.this.k.This((ArrayList<floatt>) var1.obj);
                        } catch (Exception ignored) {

                        }
                        break;
                    case 45745:
                        try {
                            whilee.this.k.This(whilee.this.yet);
                        } catch (Exception ignored) {

                        }
                }

            }
        };
    }

    private floatt This(ArrayList<floatt> var1, floatt var2) {
        floatt var3 = null;
        if (null != var1) {
            int var4 = var1.size();

            for (int var5 = 0; var5 < var4; ++var5) {
                floatt var6 = (floatt) var1.get(var5);
                if (var6.of.equals(var2.of) && var6.thing() == var2.thing()) {
                    var3 = var6;
                    break;
                }
            }
        }
        return var3;
    }

    private void there() {
        if (!whilee.this.r) {
            whilee.this.r = true;
            ThreadPoolUtils.execute(whilee.this.l);
        } else {
//            Log.e(whilee.this.thing, "getSpecialData: repeat post ...");
        }
    }

    @SuppressLint("WrongConstant")
    private void be(int var1) {
        if (var1 == id.sp_style) {
            whilee.this.yet.setVisibility(0);
            whilee.this.That.setVisibility(8);
        } else if (var1 == id.sp_size) {
            whilee.this.That.setVisibility(0);
            whilee.this.yet.setVisibility(8);
            whilee.this.is();
            if (null != whilee.this.e) {
                whilee.this.II.postDelayed(new Runnable() {
                    public void run() {
                        int var1 = whilee.this.II.This(whilee.this.e.Tempest());
                        whilee.this.That.This(var1, true);
                        double[] var2 = whilee.this.II.This(var1);
                        whilee.this.This(var2[1]);
                    }
                }, 200L);
            }
        }
    }

    private void is() {
        LayoutParams var1 = new LayoutParams(whilee.this.II.This(), -1);
        var1.setMargins(whilee.this.That.This(), 0, whilee.this.That.This(), 0);
        whilee.this.II.setLayoutParams(var1);
        android.widget.FrameLayout.LayoutParams var2 = new android.widget.FrameLayout.LayoutParams(var1.width + var1.leftMargin + var1.rightMargin, var1.height);
        var2.setMargins(0, 0, 0, 0);
        whilee.this.i.setLayoutParams(var2);
    }

    public void darkness(int var1) {
        if (whilee.this.of()) {
            whilee.this.The.setImageResource(var1);
        }
    }

    @SuppressLint("WrongConstant")
    public int This() {
        if (null != whilee.this.acknowledge && whilee.this.acknowledge.getVisibility() == 0) {
            if (null != whilee.this.e) {
                if (null == whilee.this.of(whilee.this.e.getId())) {
                    whilee.this.Though.mine(whilee.this.e.getId());
                }

                whilee.this.e.i();
                whilee.this.e = null;
                whilee.this.madness.removeAllViews();
            }

            whilee.this.s = null;
            whilee.this.Hamlet();
            if (null != whilee.this.k) {
                whilee.this.k.acknowledge();
            }

            whilee.this.Juliet = false;
            return -1;
        } else if (whilee.this.of.getVisibility() == 0) {
            if (casee.thing(whilee.this.thiss, elsee.This().mine()) && !whilee.this.a) {
                whilee.this.in();
                return 1;
            } else {
                whilee.this.method();
                return 0;
            }
        } else {
            whilee.this.and = false;
            return 0;
        }
    }

    private void method() {
        returnn.This(whilee.this.From, whilee.this.From.getString(string.dialog_tips), whilee.this.From.getString(string.cancel_all_changed), whilee.this.From.getString(string.cancel), new android.content.DialogInterface.OnClickListener() {
            public void onClick(DialogInterface var1, int var2) {
            }
        }, whilee.this.From.getString(string.sure), new android.content.DialogInterface.OnClickListener() {
            public void onClick(DialogInterface var1, int var2) {
                whilee.this.thing(false);
                int var3 = whilee.this.thiss.size();

                for (int var4 = 0; var4 < var3; ++var4) {
                    ((StickerInfo) whilee.this.thiss.get(var4)).This((StickerInfo) whilee.this.be.get(var4));
                }

                whilee.this.in();
                var1.dismiss();
                whilee.this.Hamlet.This();
            }
        }, false, (OnCancelListener) null).show();
    }

    @SuppressLint("WrongConstant")
    private void in() {
        whilee.this.a = false;
        if (whilee.this.Juliet) {
            whilee.this.Tempest();
        }

        if (null != whilee.this.e && null == whilee.this.of(whilee.this.e.getId())) {
            whilee.this.Though.mine(whilee.this.e.getId());
        }

        whilee.this.I(0);
        whilee.this.yet(0);
        whilee.this.Though.of();
        whilee.this.madness.removeAllViews();
        whilee.this.is.startAnimation(AnimationUtils.loadAnimation(whilee.this.From, anim.editor_preview_slide_out));
        whilee.this.is.setVisibility(8);
        whilee.this.Though.I();
        whilee.this.and = false;
        if (null != whilee.this.k) {
            whilee.this.k.I();
        }

        whilee.this.mine.thing(whilee.this.as);
        whilee.this.Though.darkness();
        whilee.this.b = false;
    }

    public void thing() {
        if (whilee.this.of()) {
            whilee.this.I(false);
            whilee.this.in();
            ArrayList var1 = elsee.This().The();
            boolean var2 = true;
            if (null != var1) {
                int var3 = var1.size();
                int var4 = whilee.this.thiss.size();
                if (var4 == var3) {
                    for (int var5 = 0; var5 < var4; ++var5) {
                        if (!whilee.this.This((StickerInfo) whilee.this.thiss.get(var5), var1)) {
                            var2 = true;
                            break;
                        }

                        var2 = false;
                    }
                } else {
                    var2 = true;
                }
            }

            if (var2) {
                elsee.This().thing(whilee.this.thiss);
            }
        }

    }

    private boolean This(StickerInfo var1, ArrayList<StickerInfo> var2) {
        boolean var3 = false;
        int var4 = var2.size();

        for (int var5 = 0; var5 < var4; ++var5) {
            if (((StickerInfo) var2.get(var5)).equals(var1)) {
                var3 = true;
                break;
            }
        }

        return var3;
    }

    private void t() {
        whilee.this.I(false);
        whilee.this.Hamlet();
        if (whilee.this.Juliet) {
            if (null != whilee.this.e) {
                whilee.this.madness.removeView(whilee.this.e);
                whilee.this.e.i();
                whilee.this.e = null;
            }

            whilee.this.mine.thing((int) whilee.this.s.From());
            whilee.this.V();
            whilee.this.in.setImageResource(drawable.moremusic_save);
            whilee.this.t.setText(string.sure);
        }

        if (whilee.this.e != null) {
            whilee.this.e.This(false);
        }

    }

    @SuppressLint("WrongConstant")
    private void Hamlet() {
        if (whilee.this.acknowledge.getVisibility() == 0) {
            whilee.this.acknowledge.setVisibility(8);
            whilee.this.thisss();
            whilee.this.other.of();
        }

        whilee.this.Hamlet.This(true);
    }

    private void I(boolean var1) {
        if (whilee.this.e != null) {
            whilee.this.of(var1);
        }

        if (var1) {
            whilee.this.Though.of();
        }

    }

    public boolean of() {
        return whilee.this.and;
    }

    private void madness(int var1) {
        if (null != whilee.this.s && whilee.this.Juliet) {
            whilee.this.s.thing((long) var1);
            whilee.this.Though.thing(whilee.this.s.V(), (int) whilee.this.s.From(), var1);
        }

        whilee.this.Though(var1);
        whilee.this.yet(whilee.this.This((long) var1));
        whilee.this.I(var1);
    }

    private int This(long var1) {
        return (int) ((double) var1 * (whilee.this.Though.acknowledge() / (double) whilee.this.smell));
    }

    private void II() {
        whilee.this.I(whilee.this.smell);
        whilee.this.yet((int) whilee.this.Though.acknowledge());
        whilee.this.The.setImageResource(drawable.edit_music_play);
    }

    private void yet(int var1) {
        whilee.this.Tempest.This(var1, true);
    }

    private void there(int var1) {
        if (null != whilee.this.e) {
            double[] var2 = whilee.this.II.This(var1);
            whilee.this.e.thing((float) var2[0]);
            whilee.this.This(var2[1]);
        }

    }

    private void This(double var1) {
        whilee.this.That.This(String.format("%.2f", var1));
    }

    public void This(boolean var1) {
        if (whilee.this.of()) {
            whilee.this.we = var1;
            if (!var1) {
                returnn.This();
            }
        }

    }

    public interface iff {
        void This(boolean var1);

        void This();
    }

    public interface doo {
        void This();
    }
}
