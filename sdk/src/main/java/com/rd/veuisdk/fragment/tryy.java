package com.rd.veuisdk.fragment;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.LinearLayout.LayoutParams;
import android.widget.RadioGroup.OnCheckedChangeListener;

import com.rd.lib.utils.CoreUtils;
import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.VirtualVideoView;
import com.rd.vecore.models.EffectInfo;
import com.rd.vecore.models.EffectType;
import com.rd.vecore.models.MediaObject;
import com.rd.veuisdk.R;
import com.rd.veuisdk.neww;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.model.iff;
import com.rd.veuisdk.model.throww;
import com.rd.veuisdk.ui.CircleAnimationView;
import com.rd.veuisdk.ui.VideoThumbNailView2;
import com.rd.veuisdk.ui.casee;
import com.rd.veuisdk.utils.elsee;
import com.rd.veuisdk.utils.superr;
import com.rd.veuisdk.utils.switchh;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class tryy extends forr {
    private String acknowledge;
    private neww mine;
    private ArrayList<com.rd.veuisdk.model.forr> From = new ArrayList<>();
    private ArrayList<EffectInfo> The;
    private throww Tempest;
    private float V;
    private float i;
    private float Though;
    private float thiss;
    private List<EffectInfo> be = new ArrayList<>();
    private RadioGroup madness;
    private LinearLayout yet;
    private LinearLayout there;
    private RadioButton is;
    private RadioButton method;
    private CircleAnimationView in;
    private CircleAnimationView t;
    private CircleAnimationView Hamlet;
    private LinearLayout II;
    private LinearLayout ii;
    private LinearLayout What;
    private VideoThumbNailView2 s;
    private TextView a;
    private RecyclerView name;
    private com.rd.veuisdk.dooo.tryy That;
    private OnClickListener which;
    private ImageView we;
    private boolean call;
    private List<iff> rose;
    private Handler By;
    private boolean any;
    private com.rd.veuisdk.ui.VideoThumbNailView2.doo other;
    private boolean word;
    private OnClickListener would;
    private tryy.doo smell;

    @SuppressLint("HandlerLeak")
    public tryy() {
        tryy.this.which = new OnClickListener() {
            public void onClick(View var1) {
                if (tryy.this.mine.I()) {
                    tryy.this.The();
                } else {
                    if (Math.abs(tryy.this.mine.of() - tryy.this.mine.mine()) < 300) {
                        tryy.this.mine.thing(0);
                    }

                    tryy.this.mine();
                }

            }
        };
        tryy.this.call = false;
        tryy.this.rose = null;
        tryy.this.By = new Handler() {
            public void handleMessage(Message var1) {
                super.handleMessage(var1);
                switch (var1.what) {
                    case 400:
                        tryy.this.i();
                        if (var1.arg1 == 1) {
                            tryy.this.That.This(tryy.this.rose, var1.arg2);
                        } else {
                            tryy.this.That.This((List) null, var1.arg2);
                        }
                    default:
                }
            }
        };
        tryy.this.any = false;
        tryy.this.other = new com.rd.veuisdk.ui.VideoThumbNailView2.doo() {
            public void This(float var1) {
                tryy.this.mine.thing(switchh.This(var1));
                if (tryy.this.mine.I()) {
                    tryy.this.mine.thing();
                }

            }

            public void This() {
                tryy.this.madness();
                tryy.this.smell.This(tryy.this.The, switchh.This(tryy.this.Tempest.darkness()));
            }
        };
        tryy.this.word = false;
        tryy.this.would = new OnClickListener() {
            public void onClick(View var1) {
                int var2 = var1.getId();
                tryy.this.yet();
                EffectType var3 = EffectType.NONE;
                if (var2 == id.ll_effect_slow) {
                    var3 = EffectType.SLOW;
                    tryy.this.t.This(true);
                } else if (var2 == id.ll_effect_repeat) {
                    var3 = EffectType.REPEAT;
                    tryy.this.Hamlet.This(true);
                } else {
                    tryy.this.in.This(true);
                }

                if (tryy.this.Tempest.This() == var3) {
                    tryy.this.mine.thing(switchh.This(tryy.this.Tempest.darkness()));
                } else {
                    tryy.this.Tempest.This(var3);
                    if (tryy.this.Tempest.This() != EffectType.NONE) {
                        if (tryy.this.Tempest.This() == EffectType.REVERSE) {
                            tryy.this.s.This(tryy.this.Though, tryy.this.thiss);
                        } else {
                            tryy.this.s.This(tryy.this.V, tryy.this.i);
                        }
                    }

                    tryy.this.madness();
                    tryy.this.smell.This(tryy.this.The, switchh.This(tryy.this.Tempest.darkness()));
                    tryy.this.s.This(tryy.this.Tempest.darkness());
                }
            }
        };
    }

    public static tryy This(String var0) {
        Bundle var1 = new Bundle();
        var1.putString("param_url", var0);
        tryy var2 = new tryy();
        var2.setArguments(var1);
        return var2;
    }

    public void onCreate(Bundle var1) {
        super.onCreate(var1);
        Bundle var2 = tryy.this.getArguments();
        if (null != var2) {
            tryy.this.acknowledge = var2.getString("param_url");
        }

    }

    private void mine() {
        tryy.this.we.setImageResource(drawable.edit_music_play);
        tryy.this.mine.This();
        tryy.this.call = false;
    }

    private void The() {
        tryy.this.we.setImageResource(drawable.edit_music_pause);
        tryy.this.mine.thing();
    }

    @SuppressLint("WrongConstant")
    private void Tempest() {
        tryy.this.name = (RecyclerView) tryy.this.This(R.id.recyclerViewFilter);
        tryy.this.name.setLayoutManager(new LinearLayoutManager(tryy.this.getContext(), 0, false));
        tryy.this.name.setItemAnimator(new DefaultItemAnimator());
        tryy.this.That = new com.rd.veuisdk.dooo.tryy(tryy.this.getContext());
        tryy.this.That.This(tryy.this.smell.V(), new com.rd.veuisdk.dooo.tryy.iff() {
            float This = 0.0F;

            public void This(int var1) {
                tryy.this.thing(var1);
            }

            public void This(iff var1) {
                tryy.this.word = true;
                com.rd.veuisdk.model.forr var2 = new com.rd.veuisdk.model.forr(var1.This(), 0.0F, 0.0F, var1.thing());
                tryy.this.From.add(var2);
                float var3 = switchh.This(tryy.this.mine.of());
                float var4 = switchh.This(tryy.this.mine.mine());
                if (var3 >= var4) {
                    var3 = 0.0F;
                }

                tryy.this.s.This(var3, var2);
                EffectInfo var5 = new EffectInfo(var1.This());
                var5.setTimeRange(var3, var4);
                tryy.this.The.add(var5);
                tryy.this.smell.This(tryy.this.The);
                tryy.this.mine();
            }

            public void thing() {
                tryy.this.word = false;
                float var1 = 0.0F;
                if (tryy.this.call) {
                    var1 = switchh.This(tryy.this.mine.mine());
                }

                tryy.this.The();
                if (!tryy.this.call) {
                    var1 = switchh.This(tryy.this.mine.of());
                }

                float var2 = tryy.this.s.darkness(var1);
                tryy.this.This(var1);
                tryy.this.be();
                int var3 = tryy.this.The.size() - 1;
                if (var3 >= 0) {
                    ((EffectInfo) tryy.this.The.get(var3)).setTimeRange(var2, var1);
                    tryy.this.smell.This(tryy.this.The);
                }

            }

            public void of() {
                tryy.this.smell.This((ArrayList) null);
                this.This = tryy.this.s.thing();
                tryy.this.s.thing(this.This);
                tryy.this.mine();
            }

            public void darkness() {
                tryy.this.The();
                float var1 = tryy.this.s.thing();
                tryy.this.s.of(var1);
                if (tryy.this.From.size() > 0) {
                    ArrayList var2 = new ArrayList();
                    int var3 = tryy.this.From.size();

                    for (int var4 = 0; var4 < var3; ++var4) {
                        com.rd.veuisdk.model.forr var5 = (com.rd.veuisdk.model.forr) tryy.this.From.get(var4);
                        float var6 = var5.I();
                        float var7 = var5.acknowledge();
                        if (this.This > var6 || var7 > var1) {
                            if (var6 < var1 && this.This < var7) {
                                com.rd.veuisdk.model.forr var8;
                                if (var6 < this.This && this.This < var7) {
                                    var8 = new com.rd.veuisdk.model.forr(var5.This(), var6, this.This, var5.thing());
                                    tryy.this.s.This(var8);
                                    var2.add(var8);
                                }

                                if (var7 > var1) {
                                    var8 = new com.rd.veuisdk.model.forr(var5.This(), var1, var7, var5.thing());
                                    tryy.this.s.This(var8);
                                    var2.add(var8);
                                }
                            } else {
                                var2.add(var5);
                            }
                        }
                    }

                    tryy.this.From.clear();
                    tryy.this.From.addAll(var2);
                    tryy.this.madness();
                    tryy.this.s.thing(tryy.this.From);
                    tryy.this.smell.This(tryy.this.The, switchh.This(var1));
                    tryy.this.s.This(var1);
                }

            }

            public void I() {
                tryy.this.acknowledge();
            }

            public VirtualVideoView This() {
                return tryy.this.smell.darkness();
            }
        });
        tryy.this.we = (ImageView) tryy.this.This(id.ivPlayerState);
        tryy.this.a = (TextView) tryy.this.This(id.tvEffectHint);
        tryy.this.s = (VideoThumbNailView2) tryy.this.This(id.view_thumbnail);
        tryy.this.madness = (RadioGroup) tryy.this.This(id.rgEffect);
        tryy.this.yet = (LinearLayout) tryy.this.This(id.ll_time_effect);
        tryy.this.there = (LinearLayout) tryy.this.This(id.ll_filter_effect);
        tryy.this.is = (RadioButton) tryy.this.This(id.btn_effect_time);
        tryy.this.method = (RadioButton) tryy.this.This(id.btn_effect_filter);
        tryy.this.in = (CircleAnimationView) tryy.this.This(id.rb_effect_null);
        tryy.this.t = (CircleAnimationView) tryy.this.This(id.rb_effect_slow);
        tryy.this.Hamlet = (CircleAnimationView) tryy.this.This(id.rb_effect_repeat);
        tryy.this.II = (LinearLayout) tryy.this.This(R.id.ll_effect_null);
        tryy.this.ii = (LinearLayout) tryy.this.This(id.ll_effect_slow);
        tryy.this.What = (LinearLayout) tryy.this.This(id.ll_effect_repeat);
    }

    private void thing(int var1) {
        for (int var2 = 0; var2 < tryy.this.The.size(); ++var2) {
            EffectInfo var3 = (EffectInfo) tryy.this.The.get(var2);
            if (var3.getFilterId() != -1) {
                tryy.this.The.remove(var3);
            }
        }

        tryy.this.From.clear();
        if (var1 > 0) {
            iff var5 = tryy.this.That.This(var1);
            com.rd.veuisdk.model.forr var6 = new com.rd.veuisdk.model.forr(var5.This(), 0.0F, switchh.This(tryy.this.mine.mine()), var5.thing());
            tryy.this.s.This(var6);
            tryy.this.From.add(var6);
            EffectInfo var4 = new EffectInfo(var5.This());
            tryy.this.The.add(var4);
        }

        tryy.this.s.thing(tryy.this.From);
        tryy.this.smell.This(tryy.this.The, 0);
        tryy.this.mine();
    }

    public void onAttach(Context var1) {
        super.onAttach(var1);
        tryy.this.mine = (neww) var1;
        tryy.this.smell = (tryy.doo) var1;
    }

    @SuppressLint("WrongConstant")
    @Nullable
    public View onCreateView(LayoutInflater var1, @Nullable ViewGroup var2, Bundle var3) {
        tryy.this.of = var1.inflate(R.layout.fragment_effect, var2, false);
        tryy.this.any = false;
        tryy.this.Tempest();
        tryy.this.V();
        tryy.this.Though();
        MediaObject var4 = tryy.this.smell.Tempest();
        if (var4 != null) {
            tryy.this.This(id.btn_effect_time).setVisibility(0);
        } else {
            tryy.this.This(R.id.btn_effect_time).setVisibility(8);
        }

        return tryy.this.of;
    }

    public void This() {
        tryy.this.call = true;
    }

    public void onViewCreated(View var1, @Nullable Bundle var2) {
        super.onViewCreated(var1, var2);
        tryy.this.That.This(true);
        tryy.this.thing();
        tryy.this.thisss();
        tryy.this.we.setOnClickListener(tryy.this.which);
        tryy.this.madness.setOnCheckedChangeListener(new OnCheckedChangeListener() {
            public void onCheckedChanged(RadioGroup var1, int var2) {
                if (var2 == id.btn_effect_time) {
                    tryy.this.darkness();
                } else {
                    tryy.this.I();
                }

            }
        });
        tryy.this.This(id.btnLeft).setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                tryy.this.smell.The();
            }
        });
        tryy.this.This(id.btnRight).setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                tryy.this.is.setChecked(false);
                tryy.this.method.setChecked(true);
                tryy.this.smell.thing(tryy.this.The);
            }
        });
    }

    public void onDestroyView() {
        super.onDestroyView();
        tryy.this.That.This(false);
        tryy.this.s.of();
    }

    private int This(List<iff> var1, int var2) {
        int var3 = -1;
        int var4 = var1.size();

        for (int var5 = 0; var5 < var4; ++var5) {
            iff var6 = (iff) var1.get(var5);
            if (var6.This() == var2) {
                var3 = var5;
                break;
            }
        }

        return var3;
    }

    private void V() {
        tryy.this.method.setChecked(true);
        tryy.this.Though = 0.0F;
        float var1 = switchh.This(tryy.this.mine.mine());
        tryy.this.thiss = var1;
        float var2 = var1 / 5.0F;
        tryy.this.V = (var1 - var2) / 2.0F;
        tryy.this.i = (var1 + var2) / 2.0F;
        tryy.this.From.clear();
        tryy.this.The = tryy.this.smell.b_();
        tryy.this.be.clear();
        tryy.this.be.addAll(tryy.this.The);
        tryy.this.Tempest = new throww(tryy.this.getContext());
        tryy.this.name.setAdapter(tryy.this.That);
        Iterator var3 = tryy.this.The.iterator();

        while (true) {
            float var5;
            float var6;
            EffectType var7;
            do {
                if (!var3.hasNext()) {
                    ThreadPoolUtils.executeEx(new Runnable() {
                        public void run() {
                            List var1 = superr.This(tryy.this.getContext(), tryy.this.acknowledge, "specialeffects");
                            List<iff> var2 = com.rd.veuisdk.ifff.forr.This().thing();
                            if (null != var1) {
                                tryy.this.rose = var1;
                                int var3 = tryy.this.rose.size();

                                int var4;
                                for (var4 = 0; var4 < var3; ++var4) {
                                    iff var5 = (iff) tryy.this.rose.get(var4);
                                    iff var6 = tryy.this.This(var2, var5.I());
                                    if (null != var6 && var5.mine() <= var6.mine()) {
                                        var5.of(var6.From());
                                        int var7 = elsee.This().This(var5.I());
                                        if (0 != var7) {
                                            var5.This(var7);
                                            var5.thing(elsee.This().thing(var7));
                                        } else {
                                            elsee.This().This(tryy.this.getContext(), var5, tryy.this.smell.darkness());
                                            elsee.This().This(var5.I(), var5.This());
                                        }
                                    }
                                }

                                var4 = 0;
                                if (tryy.this.The.size() > 0 && !tryy.this.smell.V()) {
                                    var4 = 1 + tryy.this.This(tryy.this.rose, ((EffectInfo) tryy.this.The.get(0)).getFilterId());
                                }
                                elsee.This().This(tryy.this.rose);
                                tryy.this.By.obtainMessage(400, 1, var4).sendToTarget();
                            } else {
                                tryy.this.By.obtainMessage(400, 0, 0).sendToTarget();
                            }

                        }
                    });
                    return;
                }

                EffectInfo var4 = (EffectInfo) var3.next();
                var5 = var4.getStartTime();
                var6 = var4.getEndTime();
                var7 = var4.getEffectType();
            } while (var7 != EffectType.REPEAT && var7 != EffectType.REVERSE && var7 != EffectType.SLOW);

            tryy.this.Tempest.This(var7);
            if (var7 == EffectType.REVERSE) {
                tryy.this.Though = var5;
                tryy.this.thiss = var6;
            } else {
                tryy.this.V = var5;
                tryy.this.i = var6;
            }

            tryy.this.Tempest.This(var5);
            tryy.this.Tempest.thing(var6);
        }
    }

    private iff This(List<iff> var1, String var2) {
        iff var3 = null;
        if (null != var1) {
            int var4 = var1.size();

            for (int var5 = 0; var5 < var4; ++var5) {
                iff var6 = (iff) var1.get(var5);
                if (var6.I().equals(var2)) {
                    var3 = var6;
                    break;
                }
            }
        }

        return var3;
    }

    private void i() {
        Iterator var1 = tryy.this.The.iterator();

        while (true) {
            EffectInfo var2;
            float var3;
            float var4;
            do {
                if (!var1.hasNext()) {
                    tryy.this.s.This(tryy.this.From);
                    var1 = tryy.this.From.iterator();

                    while (var1.hasNext()) {
                        com.rd.veuisdk.model.forr var7 = (com.rd.veuisdk.model.forr) var1.next();
                        tryy.this.s.This(var7);
                    }

                    return;
                }

                var2 = (EffectInfo) var1.next();
                var3 = var2.getStartTime();
                var4 = var2.getEndTime();
            } while (var2.getFilterId() == -1);

            com.rd.veuisdk.model.forr var5 = null;
            int var6 = elsee.This().thing(var2.getFilterId());
            if (var3 == var4 && var3 == 0.0F) {
                var5 = new com.rd.veuisdk.model.forr(var2.getFilterId(), var3, switchh.This(tryy.this.mine.mine()), var6);
            } else {
                var5 = new com.rd.veuisdk.model.forr(var2.getFilterId(), var3, var4, var6);
            }

            tryy.this.From.add(var5);
        }
    }

    private void Though() {
        tryy.this.s.This(tryy.this.other);
        tryy.this.II.setOnClickListener(tryy.this.would);
        tryy.this.ii.setOnClickListener(tryy.this.would);
        tryy.this.What.setOnClickListener(tryy.this.would);
        tryy.this.s.This(tryy.this.Tempest);
        tryy.this.of();
        tryy.this.mine.thing(0);
        tryy.this.mine.thing();
    }

    private void thisss() {
        casee.This(tryy.this.in, drawable.effect_time_none);
        casee.This(tryy.this.t, drawable.effect_time_slow);
        casee.This(tryy.this.Hamlet, drawable.effect_time_repeat);
    }

    public void thing() {
        byte var1 = 0;
        int var2 = tryy.this.mine.mine();
        if (null != tryy.this.s && !tryy.this.any) {
            tryy.this.any = true;
            int var3 = CoreUtils.getMetrics().widthPixels - tryy.this.getResources().getDimensionPixelSize(dimen.add_sub_play_state_size);
            int[] var4 = tryy.this.s.This(tryy.this.smell.From(), var3, var1, switchh.This(var2));
            LayoutParams var5 = (LayoutParams) tryy.this.s.getLayoutParams();
            var5.width = var4[0];
            var5.height = var4[1];
            tryy.this.s.setLayoutParams(var5);
            tryy.this.s.This();
            Iterator var6 = tryy.this.From.iterator();

            while (var6.hasNext()) {
                com.rd.veuisdk.model.forr var7 = (com.rd.veuisdk.model.forr) var6.next();
                tryy.this.s.This(var7);
            }

            tryy.this.s.This(tryy.this.Tempest.darkness(), tryy.this.Tempest.I());
            tryy.this.This(0.0F);
        }

    }

    public void of() {
        tryy.this.yet();
        if (tryy.this.Tempest.This() == EffectType.SLOW) {
            tryy.this.t.This(true);
        } else if (tryy.this.Tempest.This() == EffectType.REPEAT) {
            tryy.this.Hamlet.This(true);
        } else {
            tryy.this.in.This(true);
        }

    }

    public int From() {
        if (tryy.this.I) {
            tryy.this.V = 0.0F;
            tryy.this.i = 0.0F;
            tryy.this.Though = 0.0F;
            tryy.this.thiss = 0.0F;
            tryy.this.The.clear();
            tryy.this.The.addAll(tryy.this.be);
            tryy.this.smell.This(tryy.this.The);
            tryy.this.is.setChecked(false);
            tryy.this.method.setChecked(true);
            return 1;
        } else {
            return super.From();
        }
    }

    @SuppressLint("WrongConstant")
    public void darkness() {
        tryy.this.a.setText(string.effect_hint_time);
        tryy.this.there.setVisibility(4);
        tryy.this.yet.setVisibility(0);
        tryy.this.s.This(true);
        tryy.this.is.setChecked(true);
        tryy.this.method.setChecked(false);
        tryy.this.mine.thing(0);
    }

    @SuppressLint("WrongConstant")
    public void I() {
        tryy.this.a.setText(string.effect_hint_filter);
        tryy.this.there.setVisibility(0);
        tryy.this.yet.setVisibility(4);
        tryy.this.s.This(false);
        tryy.this.is.setChecked(false);
        tryy.this.method.setChecked(true);
        tryy.this.mine.thing(0);
    }

    public void acknowledge() {
        tryy.this.The();
        if (tryy.this.From.size() > 0) {
            com.rd.veuisdk.model.forr var1 = (com.rd.veuisdk.model.forr) tryy.this.From.remove(tryy.this.From.size() - 1);
            tryy.this.madness();
            if (tryy.this.From.size() == 0) {
                tryy.this.mine.thing(0);
                tryy.this.This(0.0F);
            } else {
                tryy.this.mine.thing(switchh.This(var1.I()));
                tryy.this.This(var1.I());
            }

            tryy.this.smell.This(tryy.this.The);
            tryy.this.s.invalidate();
        }

        tryy.this.The();
    }

    private void be() {
    }

    private void madness() {
        tryy.this.The.clear();
        EffectInfo var1 = new EffectInfo();
        if (tryy.this.Tempest.This() != EffectType.NONE) {
            float var2 = tryy.this.Tempest.darkness();
            float var3 = tryy.this.Tempest.I();
            if (tryy.this.Tempest.This() == EffectType.REVERSE) {
                tryy.this.Though = var2;
                tryy.this.thiss = var3;
            } else {
                tryy.this.V = var2;
                tryy.this.i = var3;
            }

            var1.setEffectType(tryy.this.Tempest.This());
            var1.setTimeRange(tryy.this.Tempest.darkness(), tryy.this.Tempest.I());
            tryy.this.The.add(var1);
        }

        Iterator var5 = tryy.this.From.iterator();

        while (var5.hasNext()) {
            com.rd.veuisdk.model.forr var6 = (com.rd.veuisdk.model.forr) var5.next();
            EffectInfo var4 = new EffectInfo();
            var4.setEffectType(var6.of());
            var4.setFilterId(var6.This());
            var4.setTimeRange(var6.I(), var6.acknowledge());
            tryy.this.The.add(var4);
        }

    }

    private void yet() {
        tryy.this.in.This(false);
        tryy.this.t.This(false);
        tryy.this.Hamlet.This(false);
    }

    public void This(float var1) {
        if (tryy.this.s != null) {
            tryy.this.s.This(var1);
            if (!tryy.this.word && var1 >= switchh.This(tryy.this.mine.mine())) {
                tryy.this.s.This(0.0F);
            }
        }

    }

    public interface doo {
        VirtualVideoView darkness();

        ArrayList<EffectInfo> b_();

        void This(ArrayList<EffectInfo> var1);

        void This(ArrayList<EffectInfo> var1, int var2);

        VirtualVideo From();

        void The();

        void thing(ArrayList<EffectInfo> var1);

        MediaObject Tempest();

        boolean V();
    }
}
