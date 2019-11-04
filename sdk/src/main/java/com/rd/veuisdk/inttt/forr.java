package com.rd.veuisdk.inttt;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap.CompressFormat;
import android.os.Handler;
import android.os.Message;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.LinearLayout.LayoutParams;
import android.widget.RadioGroup.OnCheckedChangeListener;
import android.widget.SeekBar.OnSeekBarChangeListener;

import com.rd.cache.GalleryImageFetcher;
import com.rd.cache.HttpImageFetcher;
import com.rd.cache.ImageResizer;
import com.rd.cache.ImageCache.ImageCacheParams;
import com.rd.downfile.utils.DownLoadUtils;
import com.rd.downfile.utils.IDownFileListener;
import com.rd.http.MD5;
import com.rd.http.NameValuePair;
import com.rd.lib.utils.CoreUtils;
import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.net.RdHttpClient;
import com.rd.recorder.api.RecorderCore;
//import com.rd.vecore.utils.Log;
import com.rd.veuisdk.R;
import com.rd.veuisdk.R.anim;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.dooo.bytee;
import com.rd.veuisdk.dooo.longg;
import com.rd.veuisdk.manager.FaceInfo;
import com.rd.veuisdk.manager.FaceuConfig;
import com.rd.veuisdk.newww.AppConfig;
import com.rd.veuisdk.ui.HorizontalListViewFuSticker;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.voidd;

import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

class forr {
    private RecyclerView This;
    private RadioGroup thing;
    private RadioGroup of;
    private RadioButton darkness;
    private RadioButton I;
    private RadioButton acknowledge;
    private RadioButton mine;
    private RadioButton From;
    private RadioButton The;
    private RadioButton Tempest;
    private RadioButton V;
    private RadioButton i;
    private SeekBar Though;
    private SeekBar thiss;
    private SeekBar be;
    private View madness;
    private boolean yet = false;
    private LinearLayout there;
    private ImageResizer is;
    private FaceuConfig method;
    private iff in;
    private LinearLayout t;
    private LayoutInflater Hamlet;
    private LinearLayout II;
    private intt ii;
    private int What;
    private int s = -1;
    private View a;
    private View name;
    private HorizontalListViewFuSticker That;
    private boolean which = true;
    private String we = "FaceuHandler";
    private OnCheckedChangeListener call;
    private OnSeekBarChangeListener rose;
    private OnSeekBarChangeListener By;
    private OnSeekBarChangeListener any;
    private Runnable other;
    private ArrayList<bytee> word;
    private int would;
    private int smell;
    private List<View> as;
    private ImageView[] sweet;
    private int Romeo;
    private ArrayList<FaceInfo> and;
    private LinearLayout Juliet;
    private ViewPager b;
    private float c;
    private float d;
    private float e;
    private float f;
    private float g;
    private float h;
    private float j;
    private float k;
    private File l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private Handler u;
    private ArrayList<String> v;

    boolean This() {
        return forr.this.yet;
    }

    @SuppressLint({"HandlerLeak", "WrongConstant"})
    forr(RadioGroup var1, RecyclerView var2, View var3, boolean var4, FaceuConfig var5, View var6, iff var7, LinearLayout var8, LinearLayout var9, LinearLayout var10, intt var11) {
        forr.this.call = new OnCheckedChangeListener() {
            public void onCheckedChanged(RadioGroup var1, int var2) {
                if (var2 == id.fu_blue_1) {
                    forr.this.h = 1.0F;
                } else if (var2 == id.fu_blue_2) {
                    forr.this.h = 2.0F;
                } else if (var2 == id.fu_blue_3) {
                    forr.this.h = 3.0F;
                } else if (var2 == id.fu_blue_5) {
                    forr.this.h = 5.0F;
                } else if (var2 == id.fu_blue_6) {
                    forr.this.h = 6.0F;
                } else {
                    forr.this.h = 4.0F;
                }

            }
        };
        forr.this.rose = new OnSeekBarChangeListener() {
            public void onStopTrackingTouch(SeekBar var1) {
            }

            public void onStartTrackingTouch(SeekBar var1) {
            }

            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                if (var3) {
                    forr.this.k = 1.0F * (float) var2 / (float) var1.getMax();
                }

            }
        };
        forr.this.By = new OnSeekBarChangeListener() {
            public void onStopTrackingTouch(SeekBar var1) {
            }

            public void onStartTrackingTouch(SeekBar var1) {
            }

            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                if (var3) {
                    forr.this.g = 2.0F * (float) var2 / (float) var1.getMax();
                }

            }
        };
        forr.this.any = new OnSeekBarChangeListener() {
            public void onStopTrackingTouch(SeekBar var1) {
            }

            public void onStartTrackingTouch(SeekBar var1) {
            }

            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                if (var3) {
                    forr.this.j = 4.0F * (float) var2 / (float) var1.getMax();
                }

            }
        };
        forr.this.other = new Runnable() {
            public void run() {
                forr.this.there.removeAllViews();
                forr.this.there.addView(forr.this.a, new LayoutParams(-1, -1));
                forr.this.II.startAnimation(AnimationUtils.loadAnimation(forr.this.II.getContext(), anim.alpha_in));
                forr.this.II.setVisibility(0);
            }
        };
        forr.this.word = new ArrayList<>();
        forr.this.would = 1;
        forr.this.smell = 8;
        forr.this.Romeo = 0;
        forr.this.and = new ArrayList<>();
        forr.this.c = 4.0F;
        forr.this.d = 1.0F;
        forr.this.e = 2.0F;
        forr.this.f = 4.0F;
        forr.this.g = 0.1F;
        forr.this.h = 0.1F;
        forr.this.j = 0.1F;
        forr.this.k = 0.1F;
        forr.this.m = 5;
        forr.this.n = 102;
        forr.this.o = 101;
        forr.this.p = 2;
        forr.this.q = 3;
        forr.this.r = 4;
        forr.this.u = new Handler() {
            public void handleMessage(Message var1) {
                switch (var1.what) {
                    case 2:
                        if (!forr.this.which && null != forr.this.That) {
                            forr.this.That.thing(var1.arg1, var1.arg2);
                        }
                        break;
                    case 3:
                        if (!forr.this.which && null != forr.this.That) {
                            forr.this.That.thing(var1.arg1);
                            forr.this.thing(var1.arg1);
                        }
                        break;
                    case 4:
                        if (!forr.this.which && null != forr.this.That) {
                            forr.this.That.of(var1.arg1);
                        }
                        break;
                    case 5:
                        if (var1.arg1 == 102) {
                            if (forr.this.which) {
                                forr.this.thing(forr.this.method.getWebInfos());
                            } else {
                                forr.this.This(forr.this.method.getWebInfos());
                            }
                        } else if (var1.arg1 == 101) {
                            if (forr.this.which) {
                                forr.this.thing(forr.this.method.getLists());
                            } else {
                                forr.this.This(forr.this.method.getLists());
                            }
                        }
                }

            }
        };
        forr.this.v = new ArrayList<>();
        forr.this.ii = var11;
        forr.this.Hamlet = LayoutInflater.from(var1.getContext());
        forr.this.II = var10;
        forr.this.there = var9;
        forr.this.t = var8;
        forr.this.in = var7;
        forr.this.method = var5;
        ImageCacheParams var12 = new ImageCacheParams(var2.getContext(), (String) null);
        var12.compressFormat = CompressFormat.PNG;
        var12.setMemCacheSizePercent(0.05F);
        if (forr.this.method.isEnableNetFaceu()) {
            forr.this.is = new HttpImageFetcher(var2.getContext(), 150, 150);
        } else {
            forr.this.is = new GalleryImageFetcher(var2.getContext(), 150, 150);
        }

        forr.this.is.addImageCache(var2.getContext(), var12);
        forr.this.thing = var1;
        forr.this.madness = var3;
        forr.this.yet = RecorderCore.isSupportFaceU() && var4 && null != forr.this.method;
        if (forr.this.This()) {
            forr.this.madness.setVisibility(0);
        } else {
            forr.this.madness.setVisibility(8);
        }

        forr.this.darkness = (RadioButton) forr.this.thing.findViewById(id.camare_filter);
        forr.this.I = (RadioButton) forr.this.thing.findViewById(id.camare_face_filter);
        forr.this.acknowledge = (RadioButton) forr.this.thing.findViewById(id.camare_face_beauty);
        forr.this.This = var2;
        forr.this.thing.setOnCheckedChangeListener(new OnCheckedChangeListener() {
            public void onCheckedChanged(RadioGroup var1, int var2) {
                if (var2 == id.camare_filter) {
                    forr.this.t.setVisibility(4);
                    forr.this.This.setVisibility(0);
                    forr.this.there.setVisibility(4);
                } else if (var2 == id.camare_face_filter) {
                    forr.this.This.setVisibility(4);
                    forr.this.there.setVisibility(4);
                    forr.this.t.setVisibility(0);
                } else if (var2 == id.camare_face_beauty) {
                    forr.this.there.setVisibility(0);
                    forr.this.This((ViewGroup) forr.this.there, forr.this.What);
                    forr.this.t.setVisibility(4);
                    forr.this.This.setVisibility(4);
                }

            }
        });
    }

    void This(int var1) {
        forr.this.This((ViewGroup) forr.this.there, var1);
    }

    private void thing(boolean var1) {
        if (null != forr.this.This) {
        }

        if (null != forr.this.ii) {
            forr.this.ii.This(var1);
        }

    }

    public boolean thing() {
        return forr.this.which;
    }

    @SuppressLint("WrongConstant")
    private void This(ViewGroup var1, int var2) {
        forr.this.What = var2;
        if (forr.this.s != forr.this.What) {
            var1.removeAllViews();
            boolean var3 = false;
            forr.this.II.setVisibility(4);
            Resources var4 = forr.this.II.getResources();
            int var5;
            if (0 != var2 && var2 != 180) {
                forr.this.which = false;
                if (forr.this.This()) {
                    var5 = var4.getDimensionPixelSize(dimen.record_filter_parent_layout_height_horizontal);
                } else {
                    var5 = var4.getDimensionPixelSize(dimen.record_filter_parent_layout_height_horizontal) - var4.getDimensionPixelSize(dimen.camera_radiogroup_height);
                }

                forr.this.thing(forr.this.which);
                forr.this.II.setLayoutParams(new android.widget.RelativeLayout.LayoutParams(-1, var5));
                forr.this.a = forr.this.Hamlet.inflate(R.layout.fu_beauty_layout_land, (ViewGroup) null);
                forr.this.name = forr.this.Hamlet.inflate(R.layout.fu_stickers_layout_land, (ViewGroup) null);
                forr.this.That = (HorizontalListViewFuSticker) forr.this.name.findViewById(R.id.lvFuList);
            } else {
                forr.this.which = true;
                if (forr.this.This()) {
                    var5 = var4.getDimensionPixelSize(dimen.record_filter_parent_layout_height_vertical);
                } else {
                    var5 = var4.getDimensionPixelSize(dimen.record_filter_parent_layout_height_vertical) - var4.getDimensionPixelSize(dimen.camera_radiogroup_height);
                }

                forr.this.thing(forr.this.which);
                forr.this.II.setLayoutParams(new android.widget.RelativeLayout.LayoutParams(-1, var5));
                forr.this.a = forr.this.Hamlet.inflate(layout.fu_beauty_layout, (ViewGroup) null);
                forr.this.name = forr.this.Hamlet.inflate(layout.fu_stickers_layout, (ViewGroup) null);
                forr.this.b = (ViewPager) forr.this.name.findViewById(id.fuViewpager);
                forr.this.b.removeAllViews();
                forr.this.Juliet = (LinearLayout) forr.this.name.findViewById(id.fuPoints);
                forr.this.Juliet.removeAllViews();
            }

            if (forr.this.yet) {
                forr.this.From();
            }

            forr.this.t.removeAllViews();
            forr.this.t.addView(forr.this.name);
            forr.this.s = forr.this.What;
            forr.this.Though = (SeekBar) forr.this.a.findViewById(id.sbFuThinbar);
            forr.this.thiss = (SeekBar) forr.this.a.findViewById(id.sbFuEyebar);
            forr.this.be = (SeekBar) forr.this.a.findViewById(id.sbFuColorbar);
            forr.this.of = (RadioGroup) forr.this.a.findViewById(id.fu_blue_level);
            forr.this.mine = (RadioButton) forr.this.of.findViewById(id.fu_blue_1);
            forr.this.From = (RadioButton) forr.this.of.findViewById(R.id.fu_blue_2);
            forr.this.The = (RadioButton) forr.this.of.findViewById(id.fu_blue_3);
            forr.this.Tempest = (RadioButton) forr.this.of.findViewById(id.fu_blue_4);
            forr.this.V = (RadioButton) forr.this.of.findViewById(id.fu_blue_5);
            forr.this.i = (RadioButton) forr.this.of.findViewById(id.fu_blue_6);
            forr.this.Though.setMax(100);
            forr.this.thiss.setMax(100);
            forr.this.be.setMax(100);
            forr.this.This(forr.this.g, forr.this.k, forr.this.j, forr.this.h);
            forr.this.of.setOnCheckedChangeListener(forr.this.call);
            forr.this.Though.setOnSeekBarChangeListener(forr.this.By);
            forr.this.thiss.setOnSeekBarChangeListener(forr.this.any);
            forr.this.be.setOnSeekBarChangeListener(forr.this.rose);
            forr.this.u.removeCallbacks(forr.this.other);
            forr.this.u.postDelayed(forr.this.other, 1000L);
        }

    }

    private void This(ArrayList<FaceInfo> var1) {
        Context var2 = forr.this.t.getContext().getApplicationContext();
        forr.this.This(var2, var1);
        int var3 = forr.this.and.size();

        for (int var4 = 0; var4 < var3; ++var4) {
            FaceInfo var5 = (FaceInfo) forr.this.and.get(var4);
            if (var4 == 0) {
                forr.this.That.This(0, Integer.parseInt(var5.getIcon()));
            } else {
                forr.this.That.This(var4, var5.getIcon(), forr.this.is);
                forr.this.That.thing(var4, var5.isExists());
            }
        }

        forr.this.That.This(new com.rd.veuisdk.ui.HorizontalListViewFuSticker.iff() {
            public void This(View var1, int var2, boolean var3) {
                if (var2 >= 1) {
                    forr.this.thing(var2);
                } else {
                    if (null != forr.this.in) {
                        forr.this.in.This("", var2);
                    }

                    forr.this.Romeo = var2;
                }

            }

            public boolean This(View var1, int var2) {
                return false;
            }
        });
        forr.this.That.This(forr.this.Romeo, true);
    }

    private void This(Context var1, ArrayList<FaceInfo> var2) {
        forr.this.and.clear();
        if (forr.this.which) {
            forr.this.and.add(new FaceInfo("111", Integer.toString(drawable.camare_filter_0), var1.getString(string.none)));
        } else {
            forr.this.and.add(new FaceInfo("111", Integer.toString(drawable.none_filter_n), var1.getString(string.none)));
        }

        if (null == var2) {
            var2 = new ArrayList<>();
        }

        forr.this.and.addAll(var2);
    }

    private void thing(ArrayList<FaceInfo> var1) {
        Context var2 = forr.this.t.getContext().getApplicationContext();
        forr.this.This(var2, var1);
        forr.this.Juliet.removeAllViews();
        forr.this.as = new ArrayList<>();
        forr.this.would = (int) Math.ceil((double) forr.this.and.size() * 1.0D / (double) forr.this.smell);
        forr.this.as = new ArrayList<>();

        int var3;
        for (var3 = 0; var3 < forr.this.would; ++var3) {
            GridView var4 = (GridView) View.inflate(var2, layout.item_gridview, (ViewGroup) null);
            var4.setVerticalSpacing(8);
            bytee var5 = new bytee(var2, forr.this.is, forr.this.and, var3, forr.this.smell);
            var5.This(new iff() {
                public void This(String var1, int var2) {
                    if (null != forr.this.in) {
                        forr.this.in.This(var1, var2);

                        for (int var3 = 0; var3 < forr.this.word.size(); ++var3) {
                            ((bytee) forr.this.word.get(var3)).This();
                        }
                    }

                    forr.this.Romeo = var2;
                }
            });
            var5.This(forr.this.Romeo);
            forr.this.word.add(var5);
            var4.setAdapter(var5);
            var5.This(var4);
            forr.this.as.add(var4);
        }

        forr.this.b.setAdapter(new longg(forr.this.as));
        forr.this.sweet = new ImageView[forr.this.would];

        for (var3 = 0; var3 < forr.this.would; ++var3) {
            forr.this.sweet[var3] = new ImageView(forr.this.Juliet.getContext());
            if (var3 == 0) {
                forr.this.sweet[var3].setImageResource(drawable.page_focuese);
            } else {
                forr.this.sweet[var3].setImageResource(drawable.page_unfocused);
            }

            forr.this.sweet[var3].setPadding(8, 8, 8, 8);
            forr.this.Juliet.addView(forr.this.sweet[var3]);
        }

        forr.this.b.setOnPageChangeListener(new SimpleOnPageChangeListener() {
            public void onPageSelected(int var1) {
            }
        });
        forr.this.b.setOnPageChangeListener(new OnPageChangeListener() {
            public void onPageSelected(int var1) {
                for (int var2 = 0; var2 < forr.this.would; ++var2) {
                    if (var2 == var1) {
                        forr.this.sweet[var2].setImageResource(drawable.page_focuese);
                    } else {
                        forr.this.sweet[var2].setImageResource(drawable.page_unfocused);
                    }
                }

            }

            public void onPageScrolled(int var1, float var2, int var3) {
            }

            public void onPageScrollStateChanged(int var1) {
            }
        });
    }

    float of() {
        return forr.this.g;
    }

    float darkness() {
        return forr.this.k;
    }

    float I() {
        return forr.this.h;
    }

    void This(boolean var1) {
        float var2 = var1 ? forr.this.method.getCheek_thinning() : 0.0F;
        float var3 = var1 ? forr.this.method.getColor_level() : 0.0F;
        float var4 = var1 ? forr.this.method.getCheek_thinning() : 0.0F;
        float var5 = var1 ? forr.this.method.getBlur_level() : 1.0F;
        forr.this.This(var2, var3, var4, var5);
        forr.this.g = var2;
        forr.this.j = var4;
        forr.this.k = var3;
        forr.this.h = var5;
    }

    private void This(float var1, float var2, float var3, float var4) {
        int var5;
        if (null != forr.this.Though) {
            var5 = forr.this.This(var1, forr.this.Though.getMax(), 2.0F);
            forr.this.Though.setProgress(var5);
        }

        if (null != forr.this.thiss) {
            var5 = forr.this.This(var3, forr.this.thiss.getMax(), 4.0F);
            forr.this.thiss.setProgress(var5);
        }

        if (null != forr.this.be) {
            var5 = forr.this.This(var2, forr.this.be.getMax(), 1.0F);
            forr.this.be.setProgress(var5);
        }

        if (null != forr.this.of) {
            if (0.0F <= var4 && var4 <= 1.0F) {
                forr.this.of.check(id.fu_blue_1);
            } else if (1.0F < var4 && var4 <= 2.0F) {
                forr.this.of.check(id.fu_blue_2);
            } else if (2.0F < var4 && var4 <= 3.0F) {
                forr.this.of.check(id.fu_blue_3);
            } else if (3.0F < var4 && var4 <= 4.0F) {
                forr.this.of.check(id.fu_blue_4);
            } else if (4.0F < var4 && var4 <= 5.0F) {
                forr.this.of.check(id.fu_blue_5);
            } else {
                forr.this.of.check(id.fu_blue_6);
            }
        }

    }

    private int This(float var1, int var2, float var3) {
        return (int) (var1 * (float) var2 / 2.0F);
    }

    float acknowledge() {
        return forr.this.j;
    }

    private void From() {
        forr.this.l = forr.this.t.getContext().getCacheDir();
        if (forr.this.method.isEnableNetFaceu()) {
            ThreadPoolUtils.execute(new Runnable() {
                public void run() {
                    File var1 = new File(forr.this.l, MD5.getMD5("data.json"));
                    if (TextUtils.isEmpty(forr.this.method.getUrl())) {
//                        Log.e("config.getUrl()", "FaceuConfig.getUrl() is null");
                    } else {
                        boolean var2 = true;
                        String var3;
                        if (CoreUtils.checkNetworkInfo(forr.this.t.getContext()) != 0) {

                            var3 = RdHttpClient.PostJson(forr.this.method.getUrl(), new NameValuePair[]{new NameValuePair("type", "android")});
                            AppConfig.setGetfaceprop(forr.this.method.getUrl() + "", var3.toString() + "");

                            if (!TextUtils.isEmpty(var3)) {
                                forr.this.This(var3);

                                try {
                                    String var4 = URLEncoder.encode(var3, "UTF-8");
                                    voidd.writeText2File(var4, var1.getAbsolutePath());
                                    var2 = false;
                                } catch (UnsupportedEncodingException var6) {
                                    var6.printStackTrace();
                                }
                            }
                        }

                        if (var2 && null != var1 && var1.exists()) {
                            var3 = voidd.readTxtFile(var1.getAbsolutePath());

                            try {
                                var3 = URLDecoder.decode(var3, "UTF-8");
                                if (!TextUtils.isEmpty(var3)) {
                                    forr.this.This(var3);
                                }
                            } catch (UnsupportedEncodingException var5) {
                                var5.printStackTrace();
                            }
                        }
                    }

                    forr.this.u.obtainMessage(5, 102, 0).sendToTarget();
                }
            });
        } else {
            if (null == forr.this.method.getLists() || forr.this.method.getLists().size() == 0) {
//                Log.e("FaceuConfig.getLists()", "FaceuConfig.getLists() is null or size()==0");
            }

            forr.this.u.obtainMessage(5, 101, 0).sendToTarget();
        }

    }

    private void This(String var1) {
        try {
            JSONObject var2 = new JSONObject(var1);
            JSONObject var3 = var2.optJSONObject("result");
            if (null != var3) {
                JSONArray var4 = var3.optJSONArray("bundles");
                if (null != var4) {
                    int var5 = var4.length();
                    ArrayList<FaceInfo> var7 = new ArrayList<>();

                    for (int var8 = 0; var8 < var5; ++var8) {
                        JSONObject var6 = var4.getJSONObject(var8);
                        if (null != var6) {
                            String var9 = var6.getString("url");
                            String var10 = var6.getString("name");
                            String var11 = importt.The() + "/" + MD5.getMD5(var8 + var9);
                            var7.add(new FaceInfo(var11, var10, var6.getString("img"), var9));
                        }
                    }

                    forr.this.method.setWebInfos(var7);
                }
            }
        } catch (JSONException var12) {
            var12.printStackTrace();
        }

    }

    void mine() {
        DownLoadUtils.forceCancelAll();
        forr.this.v.clear();
        forr.this.u.removeMessages(2);
        forr.this.u.removeMessages(4);
        forr.this.u.removeMessages(3);
        forr.this.u.removeCallbacks(forr.this.other);
        if (null != forr.this.word) {
            for (int var1 = 0; var1 < forr.this.word.size(); ++var1) {
                ((bytee) forr.this.word.get(var1)).thing();
            }

            forr.this.word.clear();
        }

        if (null != forr.this.is) {
            forr.this.is.cleanUpCache();
        }

        if (null != forr.this.u) {
            forr.this.u.removeMessages(5);
        }

        if (null != forr.this.This) {
            forr.this.This = null;
        }

        if (null != forr.this.Hamlet) {
            forr.this.Hamlet = null;
        }

        if (null != forr.this.That) {
            forr.this.That.thing();
        }

        if (null != forr.this.and) {
            forr.this.and.clear();
        }

    }

    private void thing(String var1) {
        if (null != forr.this.Juliet) {
            returnn.This(forr.this.Juliet.getContext(), "", var1, 0);
        }

    }

    private void thing(int var1) {
        FaceInfo var2 = (FaceInfo) forr.this.and.get(var1);
        if (null != var2) {
            if (var2.isExists()) {
                if (null != forr.this.in) {
                    forr.this.in.This(var2.getPath(), var1);
                }

                forr.this.Romeo = var1;
            } else {
                forr.this.of(var1);
            }
        }

    }

    private void of(int var1) {
        if (forr.this.v.size() <= 3) {
            if (CoreUtils.checkNetworkInfo(forr.this.That.getContext()) == 0) {
                forr.this.thing(forr.this.That.getContext().getString(string.please_check_network));
            } else {
                final FaceInfo var2 = (FaceInfo) forr.this.and.get(var1);
                boolean var3 = false;
                Iterator var4 = forr.this.v.iterator();

                while (var4.hasNext()) {
                    String var5 = (String) var4.next();
                    if (TextUtils.equals(var5, var2.getUrl())) {
                        var3 = true;
                    }
                }

                if (!var3) {
                    forr.this.v.add(var2.getUrl());
                    DownLoadUtils var6 = new DownLoadUtils((long) var1, var2.getUrl(), "");
                    var6.setMethod(false);
                    var6.DownFile(new IDownFileListener() {
                        public void onProgress(long var1, int var3) {
                            forr.this.u.obtainMessage(2, (int) var1, var3).sendToTarget();
                        }

                        public void Canceled(long var1) {
                            forr.this.v.remove(var2.getUrl());
                            forr.this.u.obtainMessage(4, (int) var1, -1).sendToTarget();
                        }

                        public void Finished(long var1, String var3) {
                            forr.this.v.remove(var2.getUrl());
                            File var4 = new File(var3);
                            File var5 = new File(var2.getPath());
                            boolean var6 = var4.renameTo(var5);
                            if (var6) {
                                forr.this.u.obtainMessage(3, (int) var1, -1).sendToTarget();
                            } else {
                                forr.this.u.obtainMessage(4, (int) var1, -1).sendToTarget();
                            }

                        }
                    });
                    forr.this.That.This(var1);
                }

            }
        }
    }
}
