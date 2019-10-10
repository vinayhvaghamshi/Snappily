package com.rd.veuisdk.fragment;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.DialogInterface.OnCancelListener;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Bitmap.CompressFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import androidx.annotation.Nullable;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.LinearLayout.LayoutParams;
import android.widget.SeekBar.OnSeekBarChangeListener;

import com.rd.cache.HttpImageFetcher;
import com.rd.cache.ImageCache.ImageCacheParams;
import com.rd.downfile.utils.DownLoadUtils;
import com.rd.downfile.utils.IDownFileListener;
import com.rd.http.MD5;
import com.rd.lib.ui.ExtButton;
import com.rd.lib.utils.CoreUtils;
import com.rd.lib.utils.InputUtls;
import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.net.JSONObjectEx;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.VirtualVideoView;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.models.caption.CaptionAnimation;
import com.rd.vecore.models.caption.CaptionObject;
import com.rd.vecore.models.caption.CaptionObject.CaptionType;
import com.rd.veuisdk.R;
import com.rd.veuisdk.charr;
import com.rd.veuisdk.elsee;
import com.rd.veuisdk.tryy;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.dooo.voidd;
import com.rd.veuisdk.ifff.gotoo;
import com.rd.veuisdk.model.WordInfo;
import com.rd.veuisdk.model.floatt;
import com.rd.veuisdk.ui.CaptionDrawRect;
import com.rd.veuisdk.ui.CircleProgressBarView;
import com.rd.veuisdk.ui.ColorPicker;
import com.rd.veuisdk.ui.ExtImageView;
import com.rd.veuisdk.ui.SubInfo;
import com.rd.veuisdk.ui.ThumbNailLine;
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
import java.util.List;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class doublee extends com.rd.veuisdk.fragment.forr {
    private final String acknowledge = "text_sample";
    private Context mine;
    private tryy From;
    private View The;
    private VirtualVideo Tempest;
    private String V = null;
    private String i = null;
    private IntentFilter Though;
    private IntentFilter thiss;
    private View be;
    private View madness;
    private EditText yet;
    private RadioGroup there;
    private ImageView is;
    private TimelineHorizontalScrollView method;
    private LinearLayout in;
    private ThumbNailLine t;
    private ArrayList<WordInfo> Hamlet = new ArrayList();
    private ArrayList<WordInfo> II = new ArrayList();
    private FrameLayout ii;
    private VirtualVideoView What;
    private GridView s;
    private GridView a;
    private HttpImageFetcher name;
    private ColorPicker That;
    private ColorPicker which;
    private View we;
    private View call;
    private View rose;
    private View By;
    private View any;
    private View other;
    private View word;
    private View would;
    private View smell;
    private View as;
    private Button sweet;
    private ExtImageView Romeo;
    private TextView and;
    private TextView Juliet;
    private WordInfo b;
    private ImageView c;
    private boolean d = false;
    private int e = 1024;
    private int f = 1024;
    private doublee.forr g;
    private ExtButton subtitle_save;
    private int j = 0;
    private CaptionDrawRect k;
    private TextView l;
    private TextView m;
    private CheckBox n;
    private SeekBar o;
    private SeekBar p;
    private SeekBar q;
    private SeekBar r;
    private CheckBox u;
    private CheckBox v;
    private CheckBox w;
    private ImageView x;
    private ImageView y;
    private TextView z;
    private TextView A;
    private TextView B;
    private final int C = 0;
    private final int D = 1;
    private final int E = 2;
    private final int F = 3;
    private final int G = 4;
    private final int H = 5;
    private final int J = 6;
    private int K = 0;
    private boolean L;
    private boolean M;
    private boolean N;
    private boolean O;
    private boolean P;
    private boolean Q;
    private boolean Rr;
    private com.rd.veuisdk.fragment.dooo.doo S;
    private com.rd.veuisdk.fragment.dooo.iff T;
    private int U = 0;
    private float W = 1.7777778F;
    private final int X = -1;
    private int Y = -1;
    private com.rd.veuisdk.fragment.dooo.iff.doo Z;
    private com.rd.veuisdk.charr.doo aa;
    private OnClickListener ab;
    private com.rd.veuisdk.videoeditor.widgets.doo ac;
    private BroadcastReceiver ad;
    private OnItemClickListener ae;
    private neww af;
    private com.rd.veuisdk.ui.ColorPicker.doo ag;
    private com.rd.veuisdk.ui.ColorPicker.doo ah;
    private charr ai;
    private DisplayMetrics aj;
    private int ak;
    private com.rd.veuisdk.ui.CaptionDrawRect.forr al;
    private OnGlobalLayoutListener am;
    private com.rd.veuisdk.tryy.doo an;
    private int[] ao;
    private int ap;
    private boolean aq;
    private boolean ar;
    private Runnable at;
    private com.rd.veuisdk.videoeditor.widgets.iff au;
    private boolean av;
    private boolean aw;
    private OnClickListener ax;
    private OnClickListener ay;
    private boolean aA;
    private boolean aB;
    private TextWatcher aC;
    private OnSeekBarChangeListener aD;
    private OnSeekBarChangeListener aE;
    private OnSeekBarChangeListener aF;
    private OnSeekBarChangeListener aG;
    private OnCheckedChangeListener aH;
    private OnCheckedChangeListener aI;
    private OnClickListener aJ;
    private OnClickListener aK;
    private OnClickListener aL;
    private OnClickListener aM;
    private OnClickListener aN;
    private android.widget.RadioGroup.OnCheckedChangeListener aO;
    private voidd aP;
    private boolean aQ;
    private int aR;
    private int aS;
    private int aT;
    private int aU;
    private int aV;
    private int aW;
    private int aX;
    private Handler aY;
    private BroadcastReceiver aZ;
    private BroadcastReceiver ba;
    private boolean bb;
    private View bc;
    private doublee.iff bd;

    public static doublee This(String var0, String var1) {
        doublee var2 = new doublee();
        Bundle var3 = new Bundle();
        var3.putString("param_subUrl", var0);
        var3.putString("param_subUrl", var1);
        var2.setArguments(var3);
        return var2;
    }

    @SuppressLint("HandlerLeak")
    public doublee() {
        doublee.this.Z = new com.rd.veuisdk.fragment.dooo.iff.doo() {
            public void This(int var1) {
                if (null != doublee.this.b) {
                    doublee.this.Y = var1;
                    PointF var2 = doublee.this.T.This(doublee.this.b.there().getCaptionDisplayRectF(), doublee.this.Y);
                    if (null != var2) {
                        doublee.this.b.there().setCenter(var2);
                        doublee.this.V();
                    }
                }

            }
        };
        doublee.this.aa = new com.rd.veuisdk.charr.doo() {
            public void This(String var1, int var2) {
                if (null != doublee.this.b) {
                    if (var1.equals(doublee.this.mine.getString(string.default_ttf))) {
                        if (null != doublee.this.b) {
                            doublee.this.b.darkness((String) null);
                            doublee.this.V();
                        }

                        doublee.this.ai.This();
                    } else if (null != doublee.this.b) {
                        doublee.this.b.darkness(var1);
                        doublee.this.V();
                    }
                }

            }
        };
        doublee.this.ab = new OnClickListener() {
            public void onClick(View var1) {
                int var2 = doublee.this.method.of();
                doublee.this.b = doublee.this.thing(var2);
                if (null != doublee.this.b) {
                    doublee.this.V(doublee.this.b.V());
                    doublee.this.b = null;
                }

                doublee.this.mine(var2);
            }
        };
        doublee.this.ac = new com.rd.veuisdk.videoeditor.widgets.doo() {
            public void This() {
                if (doublee.this.darkness()) {
                    doublee.this.From.thing();
                    if (doublee.this.av) {
                        doublee.this.yet();
                    } else {
                        int var1 = doublee.this.method.of();
                        doublee.this.From.thing(var1);
                        doublee.this.acknowledge(var1);
                        doublee.this.mine(var1);
                    }
                }

            }

            public void thing() {
                if (doublee.this.darkness()) {
                    int var1 = doublee.this.method.of();
                    doublee.this.From.thing(var1);
                    doublee.this.acknowledge(var1);
                    doublee.this.mine(var1);
                }

            }

            public void of() {
                if (doublee.this.darkness()) {
                    doublee.this.method.thing();
                    int var1 = doublee.this.method.of();
                    doublee.this.acknowledge(var1);
                    doublee.this.mine(var1);
                }

            }
        };
        doublee.this.ad = new BroadcastReceiver() {
            public void onReceive(Context var1, Intent var2) {
                String var3 = var2.getAction();
                if (TextUtils.equals(var3, "action_show_right_btn")) {
                    boolean var4 = var2.getBooleanExtra("item_is_downloading", true);
                    doublee.this.The(var4);
                }

            }
        };

        doublee.this.ae = new OnItemClickListener() {
            public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
                doublee.this.This(var3, doublee.this.b);
            }
        };

        doublee.this.af = new neww() {
            private int thing;
            private int of;
            private int darkness;

            public void This() {
                int var1 = doublee.this.Tempest(this.thing);
                if (var1 >= 0) {
                    WordInfo var2 = (WordInfo) doublee.this.Hamlet.get(var1);
                    if (null != var2 && this.thing == var2.V()) {
                        if (doublee.this.From != null) {
                            doublee.this.From.thing();
                        }

                        var2.there().setTimelineRange(switchh.This(this.of), switchh.This(this.darkness));
                        doublee.this.What.refresh();
                        doublee.this.Hamlet.set(var1, var2);
                    }
                }

                this.thing = 0;
            }

            public void This(int var1, int var2, int var3) {
                doublee.this.d = true;
                if (doublee.this.From != null) {
                    doublee.this.From.thing();
                }

                this.thing = var1;
                this.of = var2;
                this.darkness = var3;
            }

            public void This(boolean var1, int var2) {
                if (doublee.this.From != null) {
                    doublee.this.From.thing();
                }

                if (intt.V()) {
                    int[] var3 = doublee.this.t.I(var2);
                    if (null != var3) {
                        com.rd.veuisdk.ui.tryy.This(doublee.this.t, true, true, 120, true, (double) ((var3[0] + var3[1]) / 2), new com.rd.veuisdk.ui.tryy.doo() {
                            public void This() {
                                intt.i();
                            }
                        }, string.drag_for_sub, 0.5D);
                    }
                } else {
                    int var7 = doublee.this.Tempest(var2);
                    if (var7 >= 0 && var7 < doublee.this.Hamlet.size() - 1) {
                        WordInfo var4 = (WordInfo) doublee.this.Hamlet.get(var7);
                        doublee.this.b = new WordInfo(var4);

                        try {
                            doublee.this.b.there().setVirtualVideo(doublee.this.Tempest, doublee.this.What);
                        } catch (InvalidArgumentException var6) {
                            var6.printStackTrace();
                        }

                        doublee.this.thing(doublee.this.b);
                        if (var1) {
                            doublee.this.Hamlet();
                        }
                    }
                }

            }
        };
        doublee.this.ag = new com.rd.veuisdk.ui.ColorPicker.doo() {
            public void This(int var1, int var2) {
                if (null != doublee.this.b) {
                    doublee.this.b.acknowledge(var1);
                    doublee.this.V();
                }

            }
        };
        doublee.this.ah = new com.rd.veuisdk.ui.ColorPicker.doo() {
            public void This(int var1, int var2) {
                doublee.this.darkness(var1);
            }
        };
        doublee.this.ak = 1000;
        doublee.this.al = new com.rd.veuisdk.ui.CaptionDrawRect.forr() {
            public void This(float var1, float var2) {
                WordInfo var3 = doublee.this.mine(doublee.this.From.of());
                if (null != var3) {
                    boolean var4 = doublee.this.This(var3.is(), var1, var2);
                    if (var4) {
                        doublee.this.madness();
                    } else {
                        Log.e(doublee.this.thing, "onCheckItem: " + var4);
                    }
                }

            }
        };
        doublee.this.am = new OnGlobalLayoutListener() {
            public void onGlobalLayout() {
                Rect var1 = new Rect();
                doublee.this.madness.getWindowVisibleDisplayFrame(var1);
            }
        };
        doublee.this.an = new com.rd.veuisdk.tryy.doo() {
            public void thing() {
                doublee.this.That();
            }

            public void This() {
                if (null != doublee.this.From) {
                    doublee.this.From.i();
                }

                if (!doublee.this.aq) {
                    doublee.this.This(doublee.this.From.madness());
                }

            }

            public void This(int var1, int var2) {
                doublee.this.Though(var1);
                if (doublee.this.av && doublee.this.b.From() < (long) var1 && !doublee.this.t.This(var1, doublee.this.ak, doublee.this.ao[0], -1, -1)) {
                    doublee.this.This((long) var1);
                }

            }
        };
        doublee.this.ap = 0;
        doublee.this.aq = false;
        doublee.this.ar = false;
        doublee.this.at = new Runnable() {
            public void run() {
                ArrayList var1 = new ArrayList();
                int var2 = doublee.this.Hamlet.size();

                for (int var5 = 0; var5 < var2; ++var5) {
                    WordInfo var4 = (WordInfo) doublee.this.Hamlet.get(var5);
                    SubInfo var3 = new SubInfo(var4);
                    var4.t();
                    floatt var6 = doublee.this.aP.thing(doublee.this.aP.This(var4.Tempest()));
                    if (null != var6) {
                        var4.there().setShowRectF(var6.call);
                    }

                    var3.This(var4.Hamlet());
                    var1.add(var3);
                }

                doublee.this.t.This(var1);
                doublee.this.mine(0);
                doublee.this.t.The(doublee.this.method.getScrollX());
                if (intt.I()) {
                    com.rd.veuisdk.ui.tryy.This(doublee.this.t, true, true, 120, true, (double) doublee.this.t.mine(), new com.rd.veuisdk.ui.tryy.doo() {
                        public void This() {
                            intt.acknowledge();
                        }
                    }, string.drag_thumb_for_insert_sub, 0.5D);
                }

                doublee.this.aq = true;
            }
        };
        doublee.this.au = new com.rd.veuisdk.videoeditor.widgets.iff() {
            public void This(View var1, int var2, int var3, boolean var4) {
                if (doublee.this.darkness()) {
                    doublee.this.t.The(doublee.this.method.getScrollX());
                    int var5 = doublee.this.method.of();
                    if (!var4) {
                        if (doublee.this.From != null) {
                            doublee.this.From.thing(var5);
                        }

                        doublee.this.acknowledge(var5);
                    }

                    doublee.this.mine(var5);
                }

            }

            public void thing(View var1, int var2, int var3, boolean var4) {
                if (doublee.this.darkness()) {
                    int var5 = doublee.this.method.of();
                    doublee.this.t.The(doublee.this.method.getScrollX());
                    if (!var4 && doublee.this.From != null) {
                        doublee.this.From.thing(var5);
                    }

                    doublee.this.acknowledge(var5);
                    doublee.this.mine(var5);
                }

            }

            public void of(View var1, int var2, int var3, boolean var4) {
                if (doublee.this.darkness()) {
                    int var5 = doublee.this.method.of();
                    doublee.this.t.The(doublee.this.method.getScrollX());
                    if (!var4) {
                        if (doublee.this.From != null) {
                            doublee.this.From.thing();
                            doublee.this.From.thing(var5);
                        }

                        doublee.this.acknowledge(var5);
                    }

                    doublee.this.mine(var5);
                }

            }
        };
        doublee.this.av = false;
        doublee.this.aw = false;
        doublee.this.ax = new OnClickListener() {
            public void onClick(View var1) {
                if (!doublee.this.aq) {
                    Log.e(doublee.this.thing, "onAddListener: recovering sub data ...");
                } else {
                    if (doublee.this.From != null && doublee.this.From.I()) {
                        doublee.this.is();
                    }

                    if (doublee.this.aP.getCount() == 0) {
                        int var2 = CoreUtils.checkNetworkInfo(doublee.this.mine);
                        if (var2 == 0) {
                            doublee.this.From(string.please_check_network);
                        } else {
                            returnn.This(doublee.this.mine, doublee.this.mine.getString(string.isloading));
                            doublee.this.acknowledge(true);
                        }
                    } else {
                        String var9 = doublee.this.and.getText().toString();
                        if (var9.equals(doublee.this.mine.getString(string.add_subtitle))) {
                            int var3 = doublee.this.method.of();
                            int var4 = elsee.This().of();
                            if (var3 < var4) {
                                doublee.this.From(string.addsub_video_head_failed);
                                return;
                            }

                            int var5 = elsee.This().darkness();
                            if (var3 > doublee.this.ak - var5) {
                                doublee.this.From(string.addsub_video_end_failed);
                                return;
                            }

                            if (!doublee.this.t.This(var3, doublee.this.ak, doublee.this.ao[0], var4, var5)) {
                                doublee.this.From(string.addsub_video_between_failed);
                                return;
                            }

                            doublee.this.g.This(false);
                            doublee.this.av = true;
                            doublee.this.b = new WordInfo();

                            try {
                                doublee.this.b.there().setVirtualVideo(doublee.this.Tempest, doublee.this.What);
                            } catch (InvalidArgumentException var8) {
                                var8.printStackTrace();
                            }

                            doublee.this.b.This((long) var3);
                            doublee.this.b.I(switchh.This());
                            doublee.this.b.thing((long) switchh.This(doublee.this.What.getDuration()));
                            doublee.this.t.This(var3, var3 + 4000, "", doublee.this.b.V());
                            doublee.this.and.setText(string.sure);
                            doublee.this.yet.setText("");
                            floatt var7 = doublee.this.aP.thing(0);
                            if (var7.mine) {
                                doublee.this.b.darkness(var7.i);
                            }

                            doublee.this.I(var7.mine);
                            doublee.this.aY.removeMessages(5692);
                            doublee.this.aY.sendEmptyMessageDelayed(5692, 500L);
                        } else if (var9.equals(doublee.this.mine.getString(string.sure))) {
                            doublee.this.yet();
                        } else {
                            doublee.this.madness();
                        }
                    }

                }
            }
        };
        doublee.this.ay = new OnClickListener() {
            public void onClick(View var1) {
                if (doublee.this.av) {
                    doublee.this.yet();
                    doublee.this.t.of();
                } else if (doublee.this.From.I()) {
                    doublee.this.is();
                } else {
                    if (Math.abs(doublee.this.From.of() - doublee.this.From.mine()) < 300) {
                        doublee.this.From.thing(0);
                    }

                    doublee.this.there();
                }

            }
        };

        doublee.this.aA = false;
        doublee.this.aB = true;
        doublee.this.aC = new TextWatcher() {
            public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
                if (doublee.this.aA && doublee.this.aB && null != doublee.this.b) {
                    doublee.this.b.thing(var1.toString());
                    doublee.this.V();
                }

            }

            public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
            }

            public void afterTextChanged(Editable var1) {
            }
        };
        doublee.this.aD = new OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                doublee.this.z.setText(var2 + "%");
                if (null != doublee.this.b) {
                    doublee.this.b.thing((float) var2 / 100.0F);
                }

            }

            public void onStartTrackingTouch(SeekBar var1) {
            }

            public void onStopTrackingTouch(SeekBar var1) {
            }
        };
        doublee.this.aE = new OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                doublee.this.A.setText(var2 + "%");
                if (null != doublee.this.b) {
                    doublee.this.b.of((float) var2 / 100.0F);
                }

            }

            public void onStartTrackingTouch(SeekBar var1) {
            }

            public void onStopTrackingTouch(SeekBar var1) {
            }
        };
        doublee.this.aF = new OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                if (null != doublee.this.b) {
                    float var4 = 0.08F;
                    doublee.this.b.darkness((float) var2 * var4);
                }

            }

            public void onStartTrackingTouch(SeekBar var1) {
            }

            public void onStopTrackingTouch(SeekBar var1) {
            }
        };
        doublee.this.aG = new OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                doublee.this.This(var1, var2, var3);
            }

            public void onStartTrackingTouch(SeekBar var1) {
            }

            public void onStopTrackingTouch(SeekBar var1) {
            }
        };
        doublee.this.aH = new OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton var1, boolean var2) {
                if (doublee.this.K == 0) {
                    doublee.this.L = var2;
                } else if (doublee.this.K == 1) {
                    doublee.this.M = var2;
                } else if (doublee.this.K == 2) {
                    doublee.this.N = var2;
                } else if (doublee.this.K == 3) {
                    doublee.this.O = var2;
                } else if (doublee.this.K == 4) {
                    doublee.this.P = var2;
                } else if (doublee.this.K == 5) {
                    doublee.this.Q = var2;
                } else if (doublee.this.K == 6) {
                    doublee.this.Rr = var2;
                }

            }
        };
        doublee.this.aI = new OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton var1, boolean var2) {
                if (null != doublee.this.b) {
                    int var3 = var1.getId();
                    if (var3 == id.cbSubtitleBold) {
                        doublee.this.b.This(var2);
                    } else if (var3 == id.cbSubtitleItalic) {
                        doublee.this.b.thing(var2);
                    } else if (var3 == id.cbSubtitleShadow) {
                        doublee.this.b.of(var2);
                    }

                    doublee.this.V();
                }

            }
        };
        doublee.this.aJ = new OnClickListener() {
            @SuppressLint("WrongConstant")
            public void onClick(View var1) {
                doublee.this.What();
                doublee.this.would.setVisibility(0);
            }
        };
        doublee.this.aK = new OnClickListener() {
            @SuppressLint("WrongConstant")
            public void onClick(View var1) {
                doublee.this.What();
                doublee.this.smell.setVisibility(0);
            }
        };
        doublee.this.aL = new OnClickListener() {
            @SuppressLint("WrongConstant")
            public void onClick(View var1) {
                doublee.this.What();
                doublee.this.rose.setVisibility(0);
            }
        };
        doublee.this.aM = new OnClickListener() {
            @SuppressLint("WrongConstant")
            public void onClick(View var1) {
                doublee.this.What();
                doublee.this.other.setVisibility(0);
            }
        };
        doublee.this.aN = new OnClickListener() {
            public void onClick(View var1) {
                doublee.this.yet.setText("");
            }
        };
        doublee.this.aO = new android.widget.RadioGroup.OnCheckedChangeListener() {
            public void onCheckedChanged(RadioGroup var1, int var2) {
                doublee.this.i(var2);
            }
        };
        doublee.this.aP = null;
        doublee.this.aQ = false;
        doublee.this.aR = 5665;
        doublee.this.aS = 5689;
        doublee.this.aT = 5690;
        doublee.this.aU = 5691;
        doublee.this.aV = 5692;
        doublee.this.aW = 5693;
        doublee.this.aX = 5694;
        doublee.this.aY = new Handler() {
            public void handleMessage(Message var1) {
                switch (var1.what) {
                    case 5665:
                        doublee.this.aP.This();
                        break;
                    case 5689:
                        doublee.this.acknowledge();
                        doublee.this.aP.This(doublee.this.s);
                        break;
                    case 5690:
                        doublee.this.ax.onClick(doublee.this.Romeo);
                        break;
                    case 5691:
                        if (null != var1.obj) {
                            Log.d("Hidden", "Fill");
                            doublee.this.aP.This((ArrayList) var1.obj);
                        }
                        break;
                    case 5692:
                        doublee.this.This(0, doublee.this.b);
                        break;
                    case 5693:
                        returnn.This();
                        break;
                    case 5694:
                        doublee.this.n.setChecked(false);
                        doublee.this.t();
                }

            }
        };
        doublee.this.aZ = new BroadcastReceiver() {
            @SuppressLint("WrongConstant")
            public void onReceive(Context var1, Intent var2) {
                String var3 = var2.getStringExtra("ttf_item");
                if (!TextUtils.isEmpty(var3) && null != doublee.this.b && doublee.this.call.getVisibility() == 0) {
                    doublee.this.b.of(var3);
                    doublee.this.V();
                }

            }
        };
        doublee.this.ba = new BroadcastReceiver() {
            @SuppressLint("WrongConstant")
            public void onReceive(Context var1, Intent var2) {
                int var3 = var2.getIntExtra("downloaded_item_position", -1);
                if (-1 != var3 && doublee.this.madness.getVisibility() == 0) {
                    if (null != doublee.this.b) {
                        floatt var4 = doublee.this.aP.thing(var3);
                        if (null != var4) {
                            doublee.this.b.darkness(var4.i);
                        }
                    }

                    if (null != doublee.this.b) {
                        doublee.this.Hamlet();
                        doublee.this.This(var3, doublee.this.b);
                    } else {
                        Log.e(doublee.this.thing, "onReceive: 当前没有字幕");
                    }
                }

            }
        };
        doublee.this.bb = false;
    }

    public void This(doublee.forr var1) {
        doublee.this.g = var1;
    }

    public void onCreate(Bundle var1) {
        super.onCreate(var1);
        doublee.this.thing = "SubtitleFragment";
        Bundle var2 = doublee.this.getArguments();
        doublee.this.V = var2.getString("param_subUrl");
        doublee.this.i = var2.getString("param_subUrl");

        Log.d("Hidden", doublee.this.V + " and");
    }

    public void onAttach(Activity var1) {
        super.onAttach(var1);
        doublee.this.mine = var1;
        doublee.this.From = (tryy) var1;
    }

    @Nullable
    public View onCreateView(LayoutInflater var1, @Nullable ViewGroup var2, Bundle var3) {
        doublee.this.of = var1.inflate(R.layout.fragment_subtitle_layout, (ViewGroup) null);
        doublee.this.aQ = false;
        doublee.this.I();
        doublee.this.thisss();
        doublee.this.Though = new IntentFilter("action_ttf");
        doublee.this.thiss = new IntentFilter("sub_downLoaded");
        doublee.this.getActivity().registerReceiver(doublee.this.ba, doublee.this.thiss);
        doublee.this.getActivity().registerReceiver(doublee.this.aZ, doublee.this.Though);
        doublee.this.getActivity().registerReceiver(doublee.this.ad, new IntentFilter("action_show_right_btn"));
        return doublee.this.of;
    }

    @SuppressLint("ResourceType")
    private void I() {
        doublee.this.s = (GridView) doublee.this.of.findViewById(R.id.style_sub);
        doublee.this.That = (ColorPicker) doublee.this.of.findViewById(R.id.subtitle_picker);
        doublee.this.which = (ColorPicker) doublee.this.of.findViewById(id.subtitle_stroke_picker);
        doublee.this.a = (GridView) doublee.this.of.findViewById(id.gridview_ttf);
        doublee.this.Romeo = (ExtImageView) doublee.this.of.findViewById(id.add_subtitle);
        doublee.this.and = (TextView) doublee.this.of.findViewById(id.tv_add_subtitle);
        doublee.this.sweet = (Button) doublee.this.of.findViewById(id.subtitle_del_item);
        doublee.this.Juliet = (TextView) doublee.this.of.findViewById(id.tvAddProgress);
        ImageCacheParams var1 = new ImageCacheParams(doublee.this.of.getContext(), (String) null);
        var1.compressFormat = CompressFormat.PNG;
        var1.setMemCacheSizePercent(0.1F);
        doublee.this.name = new HttpImageFetcher(doublee.this.of.getContext(), 252, 222);
        doublee.this.name.addImageCache(doublee.this.of.getContext(), var1);
        doublee.this.be = doublee.this.of.findViewById(R.id.subtitle_add_layout);
        doublee.this.madness = doublee.this.of.findViewById(id.subtitle_menu_layout);
        doublee.this.Romeo.setOnClickListener(doublee.this.ax);
        doublee.this.is = (ImageView) doublee.this.of.findViewById(R.id.ivPlayerState);
        doublee.this.j = doublee.this.mine.getResources().getDimensionPixelSize(dimen.add_sub_play_state_size);
        doublee.this.we = doublee.this.of.findViewById(R.id.subtitle_style_layout);
        doublee.this.call = doublee.this.of.findViewById(id.subtitle_ttf_layout);
        doublee.this.rose = doublee.this.of.findViewById(id.subtitle_color_layout);
        doublee.this.By = doublee.this.of.findViewById(id.subtitle_size_layout);
        doublee.this.any = doublee.this.of.findViewById(id.subtitle_anim_layout);
        doublee.this.S = new com.rd.veuisdk.fragment.dooo.doo(doublee.this.any);
        doublee.this.other = doublee.this.of.findViewById(id.subtitle_stroke_layout);
        doublee.this.word = doublee.this.of.findViewById(id.subtitle_position_layout);
        doublee.this.T = new com.rd.veuisdk.fragment.dooo.iff();
        doublee.this.would = doublee.this.of.findViewById(id.subtitle_color_edit_layout);
        doublee.this.smell = doublee.this.of.findViewById(id.subtitle_stroke_edit_layout);
        doublee.this.c = (ImageView) doublee.this.of.findViewById(R.id.ivClear);

        doublee.this.subtitle_save = (ExtButton) doublee.this.of.findViewById(id.subtitle_save);
        doublee.this.subtitle_save.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                if (doublee.this.bb) {
                    returnn.This(doublee.this.mine, "", doublee.this.mine.getString(R.string.downloading), 0);
                } else if (null != doublee.this.b) {
                    int var2 = doublee.this.b.Tempest();
                    floatt var3 = com.rd.veuisdk.newww.iff.darkness().This(var2);
                    if (null != var3 && var3.mine) {
                        doublee.this.in();
                    } else {
                        Log.e(doublee.this.thing, "onSaveChangeListener: onSaveChangeListener is error");
                        doublee.this.thing();
                    }
                } else {
                    doublee.this.thing();
                    Log.e(doublee.this.thing, "onSaveChangeListener: onSaveChangeListener is null");
                }
            }
        });


        doublee.this.yet = (EditText) doublee.this.of.findViewById(R.id.subtitle_et);
        doublee.this.there = (RadioGroup) doublee.this.of.findViewById(id.subtitle_menu_group);
        doublee.this.method = (TimelineHorizontalScrollView) doublee.this.of.findViewById(id.priview_subtitle_line);
        doublee.this.method.This(true);
        doublee.this.in = (LinearLayout) doublee.this.of.findViewById(id.subtitleline_media);
        doublee.this.t = (ThumbNailLine) doublee.this.of.findViewById(id.subline_view);
        doublee.this.That.This(doublee.this.ag);
        doublee.this.which.This(doublee.this.ah);
        doublee.this.l = (TextView) doublee.this.of.findViewById(id.tvColorEdit);
        doublee.this.m = (TextView) doublee.this.of.findViewById(R.id.tvStrokeEdit);
        doublee.this.n = (CheckBox) doublee.this.of.findViewById(R.id.cbStApplyToAll);
        doublee.this.x = (ImageView) doublee.this.of.findViewById(R.id.ivSubtitleColorEditBack);
        doublee.this.y = (ImageView) doublee.this.of.findViewById(R.id.ivSubtitleStrokeEditBack);
        doublee.this.o = (SeekBar) doublee.this.of.findViewById(id.sbSubtitleSize);
        doublee.this.p = (SeekBar) doublee.this.of.findViewById(id.sbSubtitleColorAlpha);
        doublee.this.q = (SeekBar) doublee.this.of.findViewById(id.sbStrokeAlpha);
        doublee.this.r = (SeekBar) doublee.this.of.findViewById(id.sbStrokeWdith);
        doublee.this.B = (TextView) doublee.this.of.findViewById(id.tvSubtitleSize);
        doublee.this.u = (CheckBox) doublee.this.of.findViewById(id.cbSubtitleBold);
        doublee.this.v = (CheckBox) doublee.this.of.findViewById(id.cbSubtitleItalic);
        doublee.this.w = (CheckBox) doublee.this.of.findViewById(id.cbSubtitleShadow);
        doublee.this.z = (TextView) doublee.this.of.findViewById(id.tvColorAlphaPercent);
        doublee.this.A = (TextView) doublee.this.of.findViewById(id.tvStrokeAlphaPercent);
        doublee.this.l.setOnClickListener(doublee.this.aJ);
        doublee.this.m.setOnClickListener(doublee.this.aK);
        doublee.this.n.setOnCheckedChangeListener(doublee.this.aH);
        doublee.this.o.setOnSeekBarChangeListener(doublee.this.aG);
        doublee.this.x.setOnClickListener(doublee.this.aL);
        doublee.this.y.setOnClickListener(doublee.this.aM);
        doublee.this.p.setOnSeekBarChangeListener(doublee.this.aD);
        doublee.this.q.setOnSeekBarChangeListener(doublee.this.aE);
        doublee.this.r.setOnSeekBarChangeListener(doublee.this.aF);
        doublee.this.c.setOnClickListener(doublee.this.aN);
        doublee.this.method.This(doublee.this.au);
        doublee.this.method.This(doublee.this.ac);
        doublee.this.s.setOnItemClickListener(doublee.this.ae);
        doublee.this.t.This(doublee.this.af);
        doublee.this.as = doublee.this.of.findViewById(id.word_hint_view);
        doublee.this.sweet.setOnClickListener(doublee.this.ab);
        doublee.this.The = doublee.this.getActivity().findViewById(16908290);
        doublee.this.aj = CoreUtils.getMetrics();
    }

    private void acknowledge() {
        doublee.this.U = 0;
        if (doublee.this.aY != null) {
            doublee.this.mine();
        }
    }

    private void mine() {
        doublee.this.aY.postDelayed(new Runnable() {
            @SuppressLint("WrongConstant")
            public void run() {
                int[] var1 = new int[2];
                int[] var2 = new int[2];
                RelativeLayout var3 = (RelativeLayout) doublee.this.of.findViewById(id.rlStApplyToAll);
                doublee.this.there.getLocationOnScreen(var1);
                var3.getLocationOnScreen(var2);
                int var4 = var2[1] - var1[1];
                if (var4 > 0) {
                    if (doublee.this.ai != null) {
                        doublee.this.ai.thing((var4 - CoreUtils.dpToPixel(38.0F)) / 2);
                    }

                    DisplayMetrics var5 = CoreUtils.getMetrics();
                    float var6 = (float) var5.heightPixels / ((float) var5.widthPixels + 0.0F);
                    int var7 = var6 > doublee.this.W ? 3 : 2;
                    int var8 = (var4 - doublee.this.there.getHeight()) / var7;
                    int var9 = doublee.this.aP.getCount();
                    int var10 = var9 % var7 == 0 ? var9 / var7 : var9 / var7 + 1;
                    LayoutParams var11 = new LayoutParams(var10 * (var8 + 40) - 40, -1);
                    doublee.this.s.setLayoutParams(var11);
                    doublee.this.s.setHorizontalSpacing(40);
                    doublee.this.s.setColumnWidth(var8);
                    doublee.this.s.setStretchMode(0);
                    if (var9 <= 3) {
                        doublee.this.s.setNumColumns(var9);
                    } else {
                        doublee.this.s.setNumColumns(var10);
                    }

                    doublee.this.s.setVisibility(0);
                    if (null != doublee.this.aP) {
                        doublee.this.aP.notifyDataSetChanged();
                    }
                } else {
                    if (null != doublee.this.aP) {
                        doublee.this.aP.notifyDataSetChanged();
                    }

                    if (doublee.this.U < 5) {
                        doublee.this.U++;
                        doublee.this.mine();
                    }
                }

            }
        }, 100L);
    }

    private boolean This(List<PointF> var1, float var2, float var3) {
        if (null != var1 && var1.size() == 4) {
            RectF var4 = new RectF();
            Path var5 = new Path();
            var5.moveTo(((PointF) var1.get(0)).x, ((PointF) var1.get(0)).y);
            var5.lineTo(((PointF) var1.get(1)).x, ((PointF) var1.get(1)).y);
            var5.lineTo(((PointF) var1.get(2)).x, ((PointF) var1.get(2)).y);
            var5.lineTo(((PointF) var1.get(3)).x, ((PointF) var1.get(3)).y);
            var5.close();
            var5.computeBounds(var4, true);
            Region var6 = new Region();
            var6.setPath(var5, new Region((int) var4.left, (int) var4.top, (int) var4.right, (int) var4.bottom));
            return var6.contains((int) var2, (int) var3);
        } else {
            return false;
        }
    }

    private void The() {
        doublee.this.k.This(true);
        doublee.this.k.This(new com.rd.veuisdk.ui.CaptionDrawRect.iff() {
            public void This() {
                doublee.this.g.This(true);
                if (null != doublee.this.b) {
                    doublee.this.V(doublee.this.b.V());
                }

            }

            public void This(int var1) {
                doublee.this.b.there().setTextAlignment(var1);
                doublee.this.V();
            }
        });
        doublee.this.k.This(new com.rd.veuisdk.ui.CaptionDrawRect.doo() {
            public void This(PointF var1, PointF var2) {
                if (null != var2 && null != var1 && null != doublee.this.b) {
                    doublee.this.b.there().offSetCenter((var2.x - var1.x) / (float) doublee.this.e, (var2.y - var1.y) / (float) doublee.this.f);
                    doublee.this.V();
                }

            }

            public void This(float var1, float var2) {
                if (null != doublee.this.b) {
                    if (Math.abs(var2) != 0.0F) {
                        doublee.this.b.there().rotateCaption(doublee.this.b.which() - var2);
                        doublee.this.V();
                    }

                    if (var1 != 0.0F) {
                        float var3 = doublee.this.b.rose() + doublee.this.b.rose() * var1;
                        if (var3 <= 0.8F) {
                            var3 = 0.8F;
                        } else if (var3 >= 2.8F) {
                            var3 = 2.8F;
                        }

                        doublee.this.o.setProgress((int) ((var3 - 0.8F) * 100.0F / 2.0F));
                        doublee.this.b.there().offSetScale(var1);
                        doublee.this.V();
                    }
                }

            }
        });
    }

    private void Tempest() {
        doublee.this.k.This(false);
        doublee.this.k.This((com.rd.veuisdk.ui.CaptionDrawRect.iff) null);
        doublee.this.k.This((com.rd.veuisdk.ui.CaptionDrawRect.doo) null);
    }

    private void V() {
        if (null != doublee.this.b) {
            doublee.this.k.This(doublee.this.b.there().getListPoint());
        }

    }

    public void onResume() {
        super.onResume();
        doublee.this.i();
        if (null != doublee.this.b) {
            doublee.this.b.there().onResume();
        }

    }

    public void onPause() {
        super.onPause();
        doublee.this.This();
    }

    float This() {
        if (null != doublee.this.aP) {
            doublee.this.aP.of();
        }

        if (doublee.this.darkness() && doublee.this.av) {
            return null != doublee.this.b ? doublee.this.b.there().getTimelineStart() : 0.0F;
        } else {
            return 0.0F;
        }
    }

    private void i() {
        if (null != doublee.this.aP) {
            doublee.this.aP.thing();
        }

    }

    public void onDestroyView() {
        doublee.this.there.setOnCheckedChangeListener((android.widget.RadioGroup.OnCheckedChangeListener) null);
        doublee.this.u.setOnCheckedChangeListener((OnCheckedChangeListener) null);
        doublee.this.v.setOnCheckedChangeListener((OnCheckedChangeListener) null);
        doublee.this.w.setOnCheckedChangeListener((OnCheckedChangeListener) null);
        super.onDestroyView();
        doublee.this.getActivity().unregisterReceiver(doublee.this.aZ);
        doublee.this.getActivity().unregisterReceiver(doublee.this.ba);
        doublee.this.getActivity().unregisterReceiver(doublee.this.ad);
        doublee.this.which();
    }

    public void onDestroy() {
        super.onDestroy();
        doublee.this.aq = false;
        doublee.this.aY.removeCallbacks(doublee.this.at);
        if (doublee.this.t != null) {
            doublee.this.t.I(true);
        }

        doublee.this.aY.removeMessages(5689);
    }

    private void This(int var1, WordInfo var2) {
        floatt var3 = doublee.this.aP.thing(var1);
        if (null != var3) {
            int var4;
            if (var3.mine) {
                if (null == var2) {
                    Log.e(doublee.this.thing, "onStyleItem:  winfo is null");
                    return;
                }

                var2.darkness(var3.i);
                doublee.this.aP.of(var1);
                var4 = doublee.this.Tempest(var2.V());
                if (var4 >= 0) {
                    doublee.this.b.This(var2.which());
                } else {
                    doublee.this.b.This(var3.t);
                }

                doublee.this.This(var3, doublee.this.b);
                doublee.this.thing(false);
                if (var3.Though == 0) {
                    if (!TextUtils.isEmpty(var2.i())) {
                        doublee.this.yet.setText(var2.i());
                    } else {
                        if (var3.thing.contains("text_sample")) {
                            doublee.this.yet.setText("");
                        } else {
                            doublee.this.yet.setText(var3.acknowledge());
                        }

                        doublee.this.b.This(var3.acknowledge());
                    }

                    int var5 = doublee.this.b.Though() == -1 ? var3.mine() : doublee.this.b.Though();
                    doublee.this.b.mine(var5);
                } else {
                    doublee.this.b.This(var2.i());
                }

                doublee.this.thing(true);
                doublee.this.V();
            } else {
                var4 = var1 % Math.max(1, doublee.this.s.getChildCount());
                View var6 = doublee.this.s.getChildAt(var4);
                if (null != var6) {
                    doublee.this.aP.This(var1, (ImageView) var6.findViewById(R.id.ttf_state), (CircleProgressBarView) var6.findViewById(id.ttf_pbar));
                } else {
                    Log.e(doublee.this.thing, "onStyleItem: " + var4 + ">>>" + doublee.this.s.getChildCount());
                }
            }

        }
    }

    private void darkness(int var1) {
        doublee.this.b.From(var1);
        doublee.this.V();
    }

    private boolean Though() {
        return doublee.this.L || doublee.this.N || doublee.this.O || doublee.this.P || doublee.this.Q || doublee.this.Rr;
    }

    private void This(WordInfo var1) {
        Iterator var2 = doublee.this.Hamlet.iterator();

        while (true) {
            WordInfo var3;
            do {
                if (!var2.hasNext()) {
                    doublee.this.L = false;
                    doublee.this.M = false;
                    doublee.this.N = false;
                    doublee.this.O = false;
                    doublee.this.P = false;
                    doublee.this.Q = false;
                    doublee.this.Rr = false;
                    doublee.this.Y = -1;
                    return;
                }

                var3 = (WordInfo) var2.next();
            } while (null != var3 && var3.V() == var1.V());

            boolean var4 = false;
            int var5;
            if (doublee.this.L) {
                var4 = true;
                var5 = doublee.this.aP.This(var1.Tempest());
                floatt var6 = doublee.this.aP.thing(var5);
                if (null == var6) {
                    return;
                }

                var3.darkness(var6.i);
                SparseArray var7 = new SparseArray();
                ArrayList var8 = new ArrayList();
                com.rd.veuisdk.forrr.forr.This(var6.which, var6.we, var7, var8);

                try {
                    var3.there().setFrameArray(var6.Though, var6.call, var6.From(), var7, var8, var6.thiss, var6.The(), var6.be, var6.yet);
                } catch (InvalidArgumentException var11) {
                    var11.printStackTrace();
                }
            }

            if (doublee.this.N) {
                var4 = true;
                var3.acknowledge(var1.Though());
                var3.thing(var1.II());
            }

            if (doublee.this.O) {
                var4 = true;
                var3.From(var1.in());
                var3.of(var1.ii());
                var3.darkness(var1.What());
            }

            if (doublee.this.P) {
                var4 = true;
                var3.This(var1.s());
                var3.thing(var1.a());
                var3.of(var1.name());
                var3.darkness(var1.call());
            }

            if (doublee.this.Q) {
                var4 = true;
                var3.From(var1.rose());
            }

            if (doublee.this.Rr && doublee.this.Y != -1) {
                var4 = true;
                RectF var12 = var3.there().getCaptionDisplayRectF();
                PointF var14 = doublee.this.T.This(var12, doublee.this.Y);
                Log.e(doublee.this.thing, "applyToAll: mPositionApplyToAll" + var12 + ">>>" + var14 + ">>>" + var3.Hamlet());
                var3.there().setCenter(var14);
            }

            if (var4) {
                try {
                    boolean var13 = true;
                    if (doublee.this.M) {
                        var13 = false;
                    } else {
                        var13 = true;
                        if (doublee.this.Rr) {
                            var13 = false;
                        }
                    }

                    var3.there().apply(var13);
                } catch (InvalidArgumentException var10) {
                    var10.printStackTrace();
                }
            }

            if (doublee.this.M) {
                CaptionAnimation var16 = doublee.this.S.This(var3.there().getCaptionDisplayRectF());
                var3.This(var16, doublee.this.S.This());
                var3.there().updateCaption(doublee.this.Tempest);
            } else if (doublee.this.Rr) {
                var5 = var3.t();
                CaptionAnimation var15 = doublee.this.S.This(var3.there().getCaptionDisplayRectF(), var5);
                var3.This(var15, var5);
                var3.there().updateCaption(doublee.this.Tempest);
            }
        }
    }

    private void I(int var1) {
        int var2 = doublee.this.Tempest(var1);
        if (var2 > -1 && var2 <= doublee.this.Hamlet.size() - 1) {
            doublee.this.Hamlet.remove(var2);
        }

    }

    private void of(boolean var1) {
        doublee.this.Hamlet.clear();
        if (var1) {
            doublee.this.II.clear();
        }

        ArrayList var2 = elsee.This().acknowledge();
        doublee.this.Hamlet.clear();
        int var3 = var2.size();

        for (int var5 = 0; var5 < var3; ++var5) {
            WordInfo var4 = (WordInfo) var2.get(var5);
            var4.yet();
            doublee.this.Hamlet.add(var4);
            if (var1) {
                doublee.this.II.add(var4.method());
            }
        }

    }

    @SuppressLint("WrongConstant")
    private void thisss() {
        doublee.this.T.This(doublee.this.word, doublee.this.Z);
        doublee.this.Tempest = doublee.this.From.thisss();
        doublee.this.aw = true;
        doublee.this.ii = doublee.this.From.be();
        doublee.this.What = doublee.this.From.Though();
        doublee.this.ak = doublee.this.From.mine();
        doublee.this.av = false;
        doublee.this.e = doublee.this.ii.getWidth();
        doublee.this.f = doublee.this.ii.getHeight();
        doublee.this.k = new CaptionDrawRect(doublee.this.mine, (AttributeSet) null);
        android.widget.FrameLayout.LayoutParams var1 = new android.widget.FrameLayout.LayoutParams(-1, -1);
        doublee.this.k.setLayoutParams(var1);
        doublee.this.k.of();
        doublee.this.k.This(doublee.this.al);
        doublee.this.ii.addView(doublee.this.k);
        doublee.this.as.setVisibility(0);
        doublee.this.Y = -1;
        doublee.this.madness.setVisibility(8);
        doublee.this.be.setVisibility(0);
        com.rd.veuisdk.newww.iff.darkness().acknowledge();
        doublee.this.of(true);
        doublee.this.be();
        doublee.this.of(R.drawable.edit_music_play);
        doublee.this.and.setText(R.string.add_subtitle);
        doublee.this.aP = new voidd(doublee.this.mine, true, !TextUtils.isEmpty(doublee.this.V));
        doublee.this.s.setAdapter(doublee.this.aP);
        if (null != doublee.this.From) {
            doublee.this.From.This(doublee.this.an);
            doublee.this.From.This(false);
            doublee.this.From.thing(0);
        }

        doublee.this.t.thing(true);
        doublee.this.t.of(true);
        doublee.this.is.setOnClickListener(doublee.this.ay);
        doublee.this.madness.getViewTreeObserver().addOnGlobalLayoutListener(doublee.this.am);
        doublee.this.Romeo.setImageResource(drawable.add_subtitle_btn);
        doublee.this.acknowledge(false);
        doublee.this.ai = new charr(doublee.this.a, doublee.this.aa, true, doublee.this.i);
        doublee.this.i();
        WordInfo var2 = doublee.this.mine(doublee.this.From.of());
        doublee.this.k.This(false);
        if (null != var2) {
            doublee.this.k.This(var2.is());
        }

    }

    @SuppressLint("WrongConstant")
    private void be() {
        doublee.this.ap = doublee.this.aj.widthPixels / 2;
        doublee.this.method.This(doublee.this.ap - doublee.this.j);
        doublee.this.ao = doublee.this.t.This(doublee.this.ak, doublee.this.method.This());
        doublee.this.method.darkness(doublee.this.ao[0]);
        doublee.this.method.thing(doublee.this.ak);
        LayoutParams var1 = new LayoutParams(doublee.this.ao[0] + 2 * doublee.this.t.mine(), doublee.this.ao[1]);
        var1.setMargins(doublee.this.method.This() - doublee.this.t.mine(), 0, doublee.this.ap - doublee.this.t.mine(), 0);
        doublee.this.t.setLayoutParams(var1);
        android.widget.FrameLayout.LayoutParams var2 = new android.widget.FrameLayout.LayoutParams(var1.width + var1.leftMargin + var1.rightMargin, var1.height);
        var2.setMargins(0, 0, 0, 0);
        doublee.this.in.setLayoutParams(var2);
        doublee.this.as.setVisibility(8);
    }

    public void This(boolean var1) {
        doublee.this.ar = var1;
    }

    private void This(VirtualVideo var1) {
        doublee.this.t.This(var1, doublee.this.ar);
        doublee.this.t.From(doublee.this.method.This() + doublee.this.ap);
        doublee.this.Though(0);
        doublee.this.aY.postDelayed(doublee.this.at, 100L);
    }

    private void This(float var1) {
        if (null != doublee.this.b) {
            doublee.this.b.From(var1);
            doublee.this.V();
        }

    }

    private void acknowledge(int var1) {
        doublee.this.Juliet.setText(com.rd.veuisdk.utils.charr.thing((long) var1));
    }

    private WordInfo mine(int var1) {
        WordInfo var2 = doublee.this.thing(var1);
        doublee.this.thing(var2);
        return var2;
    }

    @SuppressLint("WrongConstant")
    private void thing(WordInfo var1) {
        if (!doublee.this.av) {
            if (null != var1) {
                doublee.this.Romeo.setImageResource(drawable.subtitle_edit);
                doublee.this.sweet.setVisibility(0);
                doublee.this.and.setText(string.edit_subtitle);
                doublee.this.t.This(var1.V());
            } else {
                doublee.this.and.setText(string.add_subtitle);
                doublee.this.Romeo.setImageResource(drawable.add_subtitle_btn);
                doublee.this.sweet.setVisibility(8);
                doublee.this.t.This();
            }
        }

    }

    private void This(String var1) {
        switchh.thing(doublee.this.mine, var1);
    }

    private void From(int var1) {
        switchh.This(doublee.this.mine, var1);
    }

    private void madness() {
        doublee.this.av = false;
        WordInfo var1 = doublee.this.mine(doublee.this.method.of());
        if (null != var1) {
            try {
                var1.there().setVirtualVideo(doublee.this.Tempest, doublee.this.What);
            } catch (InvalidArgumentException var4) {
                var4.printStackTrace();
            }

            var1.there().removeCaption();
            doublee.this.What.refresh();
            doublee.this.b = new WordInfo(var1);

            try {
                doublee.this.b.there().setVirtualVideo(doublee.this.Tempest, doublee.this.What);
            } catch (InvalidArgumentException var3) {
                var3.printStackTrace();
            }

            doublee.this.I(true);
        }

    }

    private void yet() {
        doublee.this.This(-1L);
    }

    private void This(long var1) {
        if (null != doublee.this.b) {
            doublee.this.av = false;
            doublee.this.t.darkness(doublee.this.av);
            doublee.this.is();
            if (-1L == var1) {
                int[] var3 = doublee.this.t.darkness(doublee.this.b.V());
                if (null != var3) {
                    doublee.this.b.This((long) var3[0], (long) var3[1]);
                }
            } else {
                doublee.this.b.thing(var1 < 0L ? (long) doublee.this.From.of() : var1);
            }

            doublee.this.From(false);
            int var5 = (int) doublee.this.b.The();
            doublee.this.t.This(doublee.this.b.V(), (int) doublee.this.b.From(), var5);
            boolean var4 = doublee.this.The(doublee.this.b.V());
            if (var4) {
                doublee.this.t.This(doublee.this.b.V(), doublee.this.b.Hamlet());
            } else {
                doublee.this.t.mine(doublee.this.b.V());
            }

            var5 += 0;
            if (var5 >= doublee.this.From.mine()) {
                var5 = doublee.this.From.mine() - 20;
            }

            doublee.this.b = null;
        }
    }

    private void there() {
        doublee.this.From.This();
        if (null != doublee.this.b) {
            doublee.this.b.This(doublee.this.k.This());
            doublee.this.k.This(false);
            doublee.this.b.there().quitEditCaptionMode(false);
        }

        doublee.this.of(drawable.edit_music_pause);
    }

    private void is() {
        doublee.this.From.thing();
        doublee.this.of(drawable.edit_music_play);
    }

    private void method() {
        InputUtls.hideKeyboard(doublee.this.yet);
    }

    private boolean The(int var1) {
        boolean var3 = false;

        for (int var4 = 0; var4 < doublee.this.Hamlet.size(); ++var4) {
            WordInfo var2 = (WordInfo) doublee.this.Hamlet.get(var4);
            if (var2.V() == var1) {
                var3 = true;
                break;
            }
        }

        return var3;
    }

    private void in() {
        doublee.this.which();
        returnn.This(doublee.this.mine, string.isloading);
        doublee.this.g.This(true);
        doublee.this.aA = false;
        doublee.this.t.This(doublee.this.b.V(), doublee.this.b.Hamlet());
        if (!doublee.this.Though() && !doublee.this.M) {
            doublee.this.t();
        } else {
            ThreadPoolUtils.executeEx(new Runnable() {
                public void run() {
                    doublee.this.This(doublee.this.b);
                    doublee.this.aY.removeMessages(5694);
                    doublee.this.aY.sendEmptyMessage(5694);
                }
            });
        }

    }

    private void t() {
        if (doublee.this.av) {
            int var1 = (int) doublee.this.b.From();
            doublee.this.yet();
            doublee.this.From(false);
            doublee.this.What.refresh();
            doublee.this.From.thing(var1);
            doublee.this.Romeo.setImageResource(drawable.subtitle_edit);
            doublee.this.and.setText(string.edit_subtitle);
        } else {
            doublee.this.From(false);
            doublee.this.What.refresh();
        }

        doublee.this.a();
        returnn.This();
    }

    private void darkness(boolean var1) {
        if (null != doublee.this.b) {
            doublee.this.k.This(false);
            doublee.this.b.This(doublee.this.k.This());
            RectF var2 = doublee.this.b.there().getCaptionDisplayRectF();
            doublee.this.b.This(doublee.this.S.This(var2), doublee.this.S.This());
            doublee.this.b.there().quitEditCaptionMode(true);
            doublee.this.Tempest();
            if (var1 && doublee.this.From != null) {
                doublee.this.From.a_();
                doublee.this.From.This();
            }

            int var3 = doublee.this.Tempest(doublee.this.b.V());
            if (var3 > -1) {
                doublee.this.Hamlet.set(var3, doublee.this.b);
            } else {
                doublee.this.Hamlet.add(doublee.this.b);
            }

            doublee.this.thing(doublee.this.b);
        }

        if (null != doublee.this.That) {
            doublee.this.That.This();
        }

        if (null != doublee.this.which) {
            doublee.this.which.This();
        }

        if (null != doublee.this.ai) {
            doublee.this.ai.This();
        }

    }

    private int Tempest(int var1) {
        int var2 = -1;

        for (int var3 = 0; var3 < doublee.this.Hamlet.size(); ++var3) {
            if (var1 == ((WordInfo) doublee.this.Hamlet.get(var3)).V()) {
                var2 = var3;
                break;
            }
        }

        return var2;
    }

    public void This(int var1, int var2) {
        int var3 = doublee.this.Hamlet.size();

        for (int var4 = 0; var4 < var3; ++var4) {
            WordInfo var5 = (WordInfo) doublee.this.Hamlet.get(var4);
            CaptionObject var6 = var5.there();
            floatt var7 = com.rd.veuisdk.newww.iff.darkness().This(var5.Tempest());
            var6.updateStyleDisf(var7.yet);
            var6.setParentSize(var1, var2);

            try {
                var6.apply(false);
            } catch (InvalidArgumentException var9) {
                var9.printStackTrace();
            }
        }

    }

    @SuppressLint("WrongConstant")
    private void V(int var1) {
        doublee.this.is();
        if (null != doublee.this.b) {
            doublee.this.t.mine(doublee.this.b.V());
            doublee.this.I(doublee.this.b.V());
            doublee.this.b.This((List) null);
            doublee.this.k.This(false);
            doublee.this.b.there().quitEditCaptionMode(false);
            doublee.this.b.there().removeCaption();
            doublee.this.What.refresh();
        } else {
            doublee.this.t.mine(var1);
            doublee.this.I(var1);
        }

        doublee.this.Tempest();
        if (doublee.this.madness.getVisibility() == 0) {
            doublee.this.madness.setVisibility(8);
        }

        if (doublee.this.be.getVisibility() != 0) {
            doublee.this.be.setVisibility(0);
        }

        doublee.this.av = false;
        doublee.this.mine(doublee.this.method.of());
        doublee.this.b.By();
        doublee.this.b = null;
    }

    private void of(WordInfo var1) {
        if (doublee.this.aP.getCount() > 0) {
            doublee.this.aP.of(doublee.this.aP.This(var1.Tempest()));
        }

    }

    private void Hamlet() {
        doublee.this.darkness(doublee.this.b);
        doublee.this.of(doublee.this.b);
    }

    @SuppressLint("WrongConstant")
    private void I(boolean var1) {
        doublee.this.aw = true;
        doublee.this.This(doublee.this.The, doublee.this.of.findViewById(R.id.thelocation));
        doublee.this.g.This(false);
        doublee.this.aA = true;
        if (doublee.this.From != null) {
            doublee.this.From.thing();
        }

        doublee.this.there.setOnCheckedChangeListener(doublee.this.aO);
        if (null != doublee.this.b && null != doublee.this.S) {
            doublee.this.S.This(doublee.this.b.t());
        }

        doublee.this.be.setVisibility(8);
        doublee.this.madness.setVisibility(0);
        doublee.this.aY.removeMessages(5689);
        doublee.this.aY.sendEmptyMessage(5689);
        if (var1) {
            doublee.this.Hamlet();
        }

        doublee.this.i();
        doublee.this.yet.addTextChangedListener(doublee.this.aC);
        ((RadioButton) doublee.this.of.findViewById(R.id.subtitle_style)).setChecked(true);
    }

    public void thing(boolean var1) {
        doublee.this.aB = var1;
    }

    public WordInfo thing(int var1) {
        WordInfo var2 = null;

        for (Iterator var3 = doublee.this.Hamlet.iterator(); var3.hasNext(); var2 = null) {
            WordInfo var4 = (WordInfo) var3.next();
            if (var4.From() - 5L <= (long) var1 && (long) var1 < var4.The() + 5L) {
                var2 = var4;
                break;
            }
        }

        return var2;
    }

    private void darkness(WordInfo var1) {
        floatt var2 = com.rd.veuisdk.newww.iff.darkness().This(var1.Tempest());
        int var3 = -1;
        String var4 = "";
        if (null != var2) {
            var4 = TextUtils.isEmpty(var1.i()) ? var2.acknowledge() : var1.i();
            var3 = var1.Though() == -1 ? var2.mine() : var1.thisss();
        }

        doublee.this.thing(false);
        if (!TextUtils.isEmpty(var1.i()) && null != var2) {
            doublee.this.yet.setText(var1.i());
        }

        String var5 = gotoo.This().This(var2.That);
        if (!TextUtils.isEmpty(var1.we())) {
            var5 = var1.we();
        }

        if (null == doublee.this.mine(doublee.this.From.of())) {
            var1.there().setCaptionType(CaptionType.sub);
            var1.mine(var3);
            var1.This(var4);
            var1.there().setFontByFilePath(var5);
            doublee.this.This(var2, var1);
        }

        if (!var1.there().isEditing()) {
            doublee.this.k.This(true);

            try {
                var1.there().editCaptionMode();
            } catch (InvalidArgumentException var7) {
                var7.printStackTrace();
            }
        }

        doublee.this.V();
        doublee.this.The();
        doublee.this.thing(true);
    }

    private void This(floatt var1, WordInfo var2) {
        SparseArray var3 = new SparseArray();
        ArrayList var4 = new ArrayList();
        com.rd.veuisdk.forrr.forr.This(var1.which, var1.we, var3, var4);

        try {
            var2.there().setFrameArray(var1.Though, var1.call, var1.From(), var3, var4, var1.thiss, var1.The(), var1.be, var1.yet);
            var2.From(var1.yet);
        } catch (InvalidArgumentException var6) {
            var6.printStackTrace();
        }

    }

    private void This(SeekBar var1, int var2, boolean var3) {
        float var4 = 50.0F;
        float var5 = 5.263158F;
        int var6 = (int) (16.0F + (float) var2 / var5);
        doublee.this.B.setText(Integer.toString(var6));
        doublee.this.This(var1);
        if (var3) {
            doublee.this.This(0.8F + (float) var2 / var4);
        }

    }

    private void This(final SeekBar var1) {
        var1.getViewTreeObserver().addOnGlobalLayoutListener(new OnGlobalLayoutListener() {
            public void onGlobalLayout() {
                int var1x = var1.getProgressDrawable().getBounds().width();
                int var2 = var1.getThumb().getBounds().left;
                doublee.this.B.setTranslationX((float) (var2 - var1x / 2));
            }
        });
    }

    private void acknowledge(boolean var1) {
        int var2 = doublee.this.aP.getCount();
        if (!doublee.this.aQ && var2 == 0) {
            doublee.this.aQ = true;
            doublee.doo var3 = new doublee.doo(var1);
            ThreadPoolUtils.execute(var3);
        } else {
            Log.e(doublee.this.thing, "getData: isWebing:" + doublee.this.aQ + " count:" + var2);
        }

    }

    private boolean II() {
        String var1 = null;
        if (CoreUtils.checkNetworkInfo(doublee.this.mine) != 0) {
            var1 = superr.This(doublee.this.V, "sub_title");
        }

        if (null != doublee.this.aY) {
            doublee.this.aY.removeMessages(5693);
            doublee.this.aY.sendEmptyMessage(5693);
        }

        boolean var2 = false;
        if (!TextUtils.isEmpty(var1)) {
            try {
                JSONObjectEx var3 = new JSONObjectEx(var1);
                if (doublee.this.darkness() && null != var3 && var3.optInt("code", -1) == 0) {
                    var2 = true;
                    ArrayList<floatt> var4 = com.rd.veuisdk.ifff.elsee.This().This(true);
                    floatt var5 = null;
                    JSONObject var6 = null;
                    JSONArray var7 = var3.getJSONArray("data");
                    int var8 = var7.length();

                    for (int var9 = 0; var9 < var8; ++var9) {
                        var6 = var7.getJSONObject(var9);
                        var5 = new floatt(true, true);
                        var5.thing = var6.optString("name");
                        var5.of = var6.optString("file");
                        var5.darkness = var6.getString("cover");
                        var5.i = var5.thing.hashCode();
                        var5.This = var9;
                        var5.acknowledge = var6.getLong("updatetime");
                        floatt var10 = doublee.this.This(var4, var5);
                        if (null != var10) {
                            if (com.rd.veuisdk.ifff.elsee.This().This(var5, var10)) {
                                var5.mine = false;
                            } else {
                                var5.mine = true;
                                var5.mine = var10.mine;
                                if (var5.mine) {
                                    var5.I = var10.I;
                                    File var11 = new File(var5.I);
                                    casee.thing(var11, var5);
                                }
                            }
                        }

                        com.rd.veuisdk.newww.iff.darkness().This(var5);
                    }

                    if (null != var4) {
                        var4.clear();
                    }

                    ArrayList var13 = com.rd.veuisdk.newww.iff.darkness().thing();
                    com.rd.veuisdk.ifff.elsee.This().This(var13);
                    if (null != doublee.this.aY) {
                        doublee.this.aY.obtainMessage(5691, var13).sendToTarget();
                    }
                }
            } catch (JSONException var12) {
                var12.printStackTrace();
                Log.e(doublee.this.thing, "run: data error: " + var1);
                var2 = false;
            }
        }

        return var2;
    }

    /**
     * @deprecated
     */
    @Deprecated
    private boolean ii() {
        String var1 = null;
        if (CoreUtils.checkNetworkInfo(doublee.this.mine) != 0) {
            var1 = com.rd.veuisdk.newww.iff.darkness().This();
        }

        if (null != doublee.this.aY) {
            doublee.this.aY.removeMessages(5693);
            doublee.this.aY.sendEmptyMessage(5693);
        }

        boolean var2 = false;
        if (!TextUtils.isEmpty(var1)) {
            try {
                JSONObjectEx var3 = new JSONObjectEx(var1);
                if (doublee.this.darkness() && null != var3 && var3.getInt("code") == 200) {
                    var2 = true;
                    ArrayList var4 = com.rd.veuisdk.ifff.elsee.This().This(false);
                    floatt var5 = null;
                    JSONObject var6 = null;
                    JSONArray var7 = var3.getJSONArray("data");
                    JSONObject var8 = var3.getJSONObject("icon");
                    String var9 = var8.getString("timeunix");
                    if (!intt.thing(var9)) {
                        doublee.this.This(var9, var8);
                    }

                    int var10 = var7.length();

                    for (int var11 = 0; var11 < var10; ++var11) {
                        var6 = var7.getJSONObject(var11);
                        var5 = new floatt(false, true);
                        var5.thing = var6.optString("name");
                        var5.of = var6.optString("zimu");
                        var5.i = var5.thing.hashCode();
                        var5.This = var11;
                        var5.acknowledge = var6.getLong("timeunix");
                        floatt var12 = doublee.this.This(var4, var5);
                        if (null != var12) {
                            if (com.rd.veuisdk.ifff.elsee.This().This(var5, var12)) {
                                var5.mine = false;
                            } else {
                                var5.mine = true;
                                var5.mine = var12.mine;
                                if (var5.mine) {
                                    var5.I = var12.I;
                                    File var13 = new File(var5.I);
                                    casee.thing(var13, var5);
                                }
                            }
                        }

                        com.rd.veuisdk.newww.iff.darkness().This(var5);
                    }

                    if (null != var4) {
                        var4.clear();
                    }

                    ArrayList var15 = com.rd.veuisdk.newww.iff.darkness().thing();
                    com.rd.veuisdk.ifff.elsee.This().This(var15);
                    if (null != doublee.this.aY) {
                        doublee.this.aY.obtainMessage(5691, var15).sendToTarget();
                    }
                }
            } catch (JSONException var14) {
                var14.printStackTrace();
                Log.e(doublee.this.thing, "run: data error: " + var1);
                var2 = false;
            }
        }

        return var2;
    }

    /**
     * @deprecated
     */
    @Deprecated
    private void This(final String var1, JSONObject var2) {
        String var3 = var2.optString("zimu");
        String var4 = importt.This("temp" + MD5.getMD5(var3), "zip");
        DownLoadUtils var5 = new DownLoadUtils(doublee.this.mine, (long) var2.optString("name").hashCode(), var3, var4);
        var5.DownFile(new IDownFileListener() {
            public void onProgress(long var1x, int var3) {
            }

            public void Canceled(long var1x) {
            }

            public void Finished(long var1x, String var3) {
                if ((new File(var3)).exists()) {
                    com.rd.veuisdk.utils.voidd.deleteAll(new File(importt.From(), "icon"));

                    try {
                        String var4 = com.rd.veuisdk.utils.voidd.unzip(var3, importt.From());
                        if (!TextUtils.isEmpty(var4)) {
                            if (null != doublee.this.aY) {
                                doublee.this.aY.sendEmptyMessage(5665);
                            }

                            String[] var5 = (new File(var4)).list(new FilenameFilter() {
                                public boolean accept(File var1x, String var2) {
                                    return var2.endsWith(".png");
                                }
                            });
                            intt.thing(var1, var4, null != var5 ? var5.length : 0);
                        }

                        com.rd.veuisdk.utils.voidd.deleteAll(var3);
                    } catch (IOException var6) {
                        var6.printStackTrace();
                        if (null != doublee.this.aY) {
                            doublee.this.aY.sendEmptyMessage(5665);
                        }
                    }
                }
            }
        });
    }

    private floatt This(ArrayList<floatt> var1, floatt var2) {
        int var3 = var1.size();
        floatt var4 = null;

        for (int var5 = 0; var5 < var3; ++var5) {
            floatt var6 = (floatt) var1.get(var5);
            if (var6.of.equals(var2.of)) {
                var4 = var6;
                break;
            }
        }

        return var4;
    }

    @SuppressLint("WrongConstant")
    private void i(int var1) {
        doublee.this.What();
        if (var1 == id.subtitle_style) {
            doublee.this.K = 0;
            doublee.this.n.setText(string.st_style_apply_to_all);
            doublee.this.n.setChecked(doublee.this.L);
            if (null != doublee.this.ai) {
                doublee.this.ai.of();
            }

            doublee.this.we.setVisibility(0);
            doublee.this.acknowledge(false);
        } else if (var1 == id.subtitle_font) {
            doublee.this.K = 4;
            doublee.this.u.setOnCheckedChangeListener(doublee.this.aI);
            doublee.this.v.setOnCheckedChangeListener(doublee.this.aI);
            doublee.this.w.setOnCheckedChangeListener(doublee.this.aI);
            doublee.this.n.setText(string.st_font_apply_to_all);
            doublee.this.n.setChecked(doublee.this.P);
            doublee.this.method();
            doublee.this.call.setVisibility(0);
            doublee.this.ai.thing();
            if (doublee.this.b != null) {
                String var2 = doublee.this.b.call();
                doublee.this.u.setChecked(doublee.this.b.s());
                doublee.this.v.setChecked(doublee.this.b.a());
                doublee.this.w.setChecked(doublee.this.b.name());
                if (!TextUtils.isEmpty(var2)) {
                    int var3 = doublee.this.ai.This.getCount();

                    for (int var4 = 0; var4 < var3; ++var4) {
                        String var5 = doublee.this.ai.This.thing(var4).of;
                        if (var5 != null && var5.equals(var2)) {
                            doublee.this.ai.This.This(var4);
                            break;
                        }
                    }
                } else {
                    doublee.this.ai.This();
                }
            }
        } else if (var1 == id.subtitle_color) {
            doublee.this.K = 2;
            doublee.this.n.setText(string.st_color_apply_to_all);
            doublee.this.n.setChecked(doublee.this.N);
            doublee.this.method();
            doublee.this.ai.of();
            doublee.this.rose.setVisibility(0);
            if (null != doublee.this.b) {
                doublee.this.That.thing(doublee.this.b.thisss());
                doublee.this.p.setProgress((int) (doublee.this.b.II() * 100.0F));
            }

            doublee.this.That.invalidate();
        } else {
            float var6;
            if (var1 == id.subtitle_size) {
                doublee.this.K = 5;
                doublee.this.n.setText(string.st_size_apply_to_all);
                doublee.this.n.setChecked(doublee.this.Q);
                var6 = 0.02F;
                if (null != doublee.this.b) {
                    doublee.this.o.setProgress((int) ((doublee.this.b.rose() - 0.8F) / var6));
                }

                doublee.this.method();
                doublee.this.ai.of();
                doublee.this.By.setVisibility(0);
            } else if (var1 == id.subtitle_anim) {
                doublee.this.K = 1;
                doublee.this.n.setText(string.st_anim_apply_to_all);
                doublee.this.n.setChecked(doublee.this.M);
                doublee.this.method();
                doublee.this.ai.of();
                doublee.this.any.setVisibility(0);
                if (null != doublee.this.b) {
                    doublee.this.S.This(doublee.this.b.t());
                }
            } else if (var1 == id.subtitle_stroke) {
                doublee.this.K = 3;
                doublee.this.n.setText(string.st_stroke_apply_to_all);
                doublee.this.n.setChecked(doublee.this.O);
                doublee.this.other.setVisibility(0);
                if (doublee.this.b != null) {
                    doublee.this.which.thing(doublee.this.b.in());
                    doublee.this.q.setProgress((int) (doublee.this.b.ii() * 100.0F));
                    var6 = 0.08F;
                    doublee.this.r.setProgress((int) (doublee.this.b.What() / var6));
                }

                doublee.this.which.invalidate();
            } else if (var1 == id.subtitle_position) {
                doublee.this.K = 6;
                doublee.this.n.setText(string.st_position_apply_to_all);
                doublee.this.n.setChecked(doublee.this.Rr);
                doublee.this.word.setVisibility(0);
            }
        }

    }

    @SuppressLint("WrongConstant")
    private void What() {
        doublee.this.we.setVisibility(8);
        doublee.this.call.setVisibility(8);
        doublee.this.rose.setVisibility(8);
        doublee.this.By.setVisibility(8);
        doublee.this.any.setVisibility(8);
        doublee.this.other.setVisibility(8);
        doublee.this.word.setVisibility(8);
        doublee.this.would.setVisibility(8);
        doublee.this.smell.setVisibility(8);
    }

    public void of(int var1) {
        if (doublee.this.darkness()) {
            doublee.this.is.setImageResource(var1);
        }

    }

    @SuppressLint("WrongConstant")
    public int thing() {
        if (doublee.this.madness.getVisibility() == 0) {
            if (doublee.this.av) {
                doublee.this.Romeo.setImageResource(drawable.add_subtitle_btn);
                doublee.this.sweet.setVisibility(4);
                doublee.this.and.setText(string.add_subtitle);
            }

            doublee.this.s();
            if (null != doublee.this.aP) {
                doublee.this.aP.acknowledge();
            }

            WordInfo var1 = doublee.this.mine(doublee.this.method.of());
            if (null != var1) {
                var1.there().updateCaption(doublee.this.Tempest);
            }

            doublee.this.av = false;
            return -1;
        } else if (casee.This(doublee.this.Hamlet, elsee.This().acknowledge()) && !doublee.this.d) {
            doublee.this.mine(false);
            return 1;
        } else {
            doublee.this.name();
            return 0;
        }
    }

    private void s() {
        doublee.this.g.This(true);
        if (null != doublee.this.b) {
            boolean var1 = doublee.this.The(doublee.this.b.V());
            if (var1) {
                doublee.this.t.This(doublee.this.b.V(), TextUtils.isEmpty(doublee.this.b.i()) ? doublee.this.b.Hamlet() : doublee.this.b.i());
            } else {
                doublee.this.t.mine(doublee.this.b.V());
            }

            doublee.this.b.there().quitEditCaptionMode(false);
        }

        doublee.this.b = null;
        doublee.this.a();
        doublee.this.ac.of();
        doublee.this.Tempest();
        doublee.this.which();
    }

    @SuppressLint("WrongConstant")
    private void a() {
        doublee.this.aY.removeMessages(5692);
        doublee.this.aY.removeMessages(5690);
        doublee.this.aY.removeMessages(5691);
        doublee.this.yet.setText("");
        if (doublee.this.madness.getVisibility() == 0) {
            doublee.this.madness.setVisibility(8);
        }

        doublee.this.ai.of();
        if (doublee.this.be.getVisibility() != 0) {
            doublee.this.be.setVisibility(0);
        }

        InputUtls.hideKeyboard(doublee.this.yet);
    }

    private void name() {
        returnn.This(doublee.this.mine, doublee.this.mine.getString(string.dialog_tips), doublee.this.mine.getString(string.cancel_all_changed), doublee.this.mine.getString(string.cancel), new android.content.DialogInterface.OnClickListener() {
            public void onClick(DialogInterface var1, int var2) {
            }
        }, doublee.this.mine.getString(string.sure), new android.content.DialogInterface.OnClickListener() {
            public void onClick(DialogInterface var1, int var2) {
                doublee.this.of(false);
                doublee.this.mine(false);
                var1.dismiss();
                doublee.this.g.This();
            }
        }, false, (OnCancelListener) null).show();
    }

    @SuppressLint("WrongConstant")
    private void mine(boolean var1) {
        doublee.this.d = false;
        if (doublee.this.av) {
            doublee.this.yet();
        }

        if (var1) {
            doublee.this.From(true);
            if (null != doublee.this.b) {
                doublee.this.b.there().quitEditCaptionMode(true);
            }
        } else {
            if (null != doublee.this.b) {
                doublee.this.b.there().quitEditCaptionMode(false);
            }

            for (int var2 = 0; var2 < doublee.this.Hamlet.size(); ++var2) {
                ((WordInfo) doublee.this.Hamlet.get(var2)).This((WordInfo) doublee.this.II.get(var2));
            }
        }

        doublee.this.aY.removeMessages(5665);
        doublee.this.aY.removeMessages(5689);
        doublee.this.aY.removeMessages(5690);
        doublee.this.be.setVisibility(8);
        if (null != doublee.this.t) {
            doublee.this.t.I();
        }

        doublee.this.thisss(0);
        doublee.this.acknowledge(0);
        doublee.this.aw = false;
        if (null != doublee.this.aP) {
            doublee.this.aP.I();
        }

        doublee.this.ai.darkness();
        doublee.this.ai = null;
        doublee.this.From.thing(doublee.this.an);
        doublee.this.t.darkness();
        doublee.this.aq = false;
        doublee.this.k.thing();
    }

    private void From(boolean var1) {
        doublee.this.Tempest();
        doublee.this.darkness(var1);
        if (var1) {
            doublee.this.t.of();
        }

    }

    public int of() {
        doublee.this.mine(true);
        elsee.This().This(doublee.this.Hamlet);
        return 1;
    }

    public boolean darkness() {
        return doublee.this.aw;
    }

    private void Though(int var1) {
        doublee.this.thisss(doublee.this.thing((long) var1));
        doublee.this.acknowledge(var1);
    }

    private int thing(long var1) {
        return (int) ((double) var1 * (doublee.this.t.acknowledge() / (double) doublee.this.ak));
    }

    private void That() {
        doublee.this.thisss((int) doublee.this.t.acknowledge());
        doublee.this.acknowledge(doublee.this.ak);
        doublee.this.is.setImageResource(drawable.edit_music_play);
    }

    private void thisss(int var1) {
        doublee.this.method.This(var1, true);
    }

    private void The(boolean var1) {
        if (doublee.this.darkness()) {
            doublee.this.bb = var1;
            doublee.this.aP.notifyDataSetChanged();
        }

    }

    public doublee This(View var1) {
        doublee.this.bc = var1;
        return doublee.this;
    }

    private void This(View var1, View var2) {
        doublee.this.which();
        if (null != var1 && null != doublee.this.bc) {
            doublee.this.bd = new doublee.iff(var1, var2);
            var1.getViewTreeObserver().addOnGlobalLayoutListener(doublee.this.bd);
        }

    }

    private void which() {
        if (null != doublee.this.The && null != doublee.this.bd) {
            doublee.this.The.getViewTreeObserver().removeOnGlobalLayoutListener(doublee.this.bd);
            doublee.this.bd = null;
        }

    }

    public int From() {
        return 1;
    }

    private class iff implements OnGlobalLayoutListener {
        private View thing;
        private View of;
        private Rect darkness = new Rect();

        public iff(View var2, View var3) {
            this.thing = var2;
            this.of = var3;
            this.thing.getGlobalVisibleRect(this.darkness);
        }

        public void onGlobalLayout() {
            Rect var1 = new Rect();
            this.thing.getWindowVisibleDisplayFrame(var1);
            int var2 = this.thing.getRootView().getHeight();
            int var3 = var2 - var1.height();
            if (var3 > 100) {
                int[] var4 = new int[2];
                this.of.getLocationInWindow(var4);
                int var5 = this.darkness.bottom - var3 - this.of.getHeight();
                if (var4[1] > var5) {
                    doublee.this.bc.setY((float) var5);
                }
            } else {
                int var6 = this.darkness.bottom - doublee.this.bc.getHeight();
                doublee.this.bc.setY((float) var6);
            }

        }
    }

    private class doo implements Runnable {
        boolean This = false;

        public doo(boolean var2) {
            this.This = var2;
        }

        public void run() {
            boolean var1 = !TextUtils.isEmpty(doublee.this.V);

            Log.d("Hidden", var1 + " and " + doublee.this.V);

            ArrayList var2 = com.rd.veuisdk.newww.iff.darkness().This(doublee.this.mine, var1);
            if (null != var2 && var2.size() > 0) {
                doublee.this.aY.obtainMessage(5691, var2).sendToTarget();
            }

            com.rd.veuisdk.newww.iff.darkness().I();
            boolean var3 = false;
            if (var1) {
                var3 = doublee.this.II();
            } else {
                var3 = doublee.this.ii();
            }

            doublee.this.aQ = false;
            if (this.This) {
                if (var3) {
                    if (null != doublee.this.aY) {
                        doublee.this.aY.removeMessages(5690);
                        doublee.this.aY.sendEmptyMessageDelayed(5690, 600L);
                    }
                } else {
                    doublee.this.This(doublee.this.mine.getString(string.timeout));
                }
            }

        }
    }

    public interface forr {
        void This();

        void This(boolean var1);
    }
}
