package com.rd.veuisdk.fragment;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Build.VERSION;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.view.View.OnTouchListener;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.RelativeLayout.LayoutParams;

import com.rd.lib.utils.CoreUtils;
import com.rd.vecore.Music;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.models.VideoConfig;
import com.rd.vecore.utils.AudioRecorder;
import com.rd.veuisdk.R;
import com.rd.veuisdk.elsee;
import com.rd.veuisdk.tryy;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.tryy.doo;
import com.rd.veuisdk.ui.SubInfo;
import com.rd.veuisdk.ui.ThumbNailLine;
import com.rd.veuisdk.ui.VerticalSeekBar;
import com.rd.veuisdk.ui.neww;
import com.rd.veuisdk.utils.charr;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.intt;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.switchh;
import com.rd.veuisdk.videoeditor.widgets.TimelineHorizontalScrollView;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class iff extends forr {
    private TextView acknowledge;
    private TextView mine;
    private ImageView From;
    private TextView The;
    private AudioRecorder Tempest = null;
    private File V = null;
    private TimelineHorizontalScrollView i;
    private LinearLayout Though;
    private ThumbNailLine thiss;
    private int be = 0;
    private tryy madness;
    private boolean yet = false;
    private static int there = -1;
    private int is = 0;
    private doo method;
    private AudioInfo in = null;
    private int t = -1;
    private AudioManager Hamlet;
    private boolean II;
    private ImageView ii;
    private TextView What;
    private int[] s = null;
    private VerticalSeekBar a;
    private ArrayList<AudioInfo> name = new ArrayList();
    private ArrayList<AudioInfo> That = new ArrayList();
    private View which;
    private TextView we;
    private TextView call;
    private LinearLayout rose;
    private boolean By = false;
    private boolean any;
    private boolean other = false;
    private int word = 0;
    private neww would;
    private com.rd.veuisdk.videoeditor.widgets.iff smell;
    private boolean as;
    private ArrayList<Music> sweet;

    public iff() {
        iff.this.would = new neww() {
            public void This() {
            }

            public void This(int var1, int var2, int var3) {
            }

            public void This(boolean var1, int var2) {
                if (!iff.this.yet) {
                    iff.this.t = var2;

                    try {
                        iff.this.in = (AudioInfo) iff.this.name.get(iff.this.I(iff.this.t));
                    } catch (Exception var4) {
                        var4.printStackTrace();
                    }

                    if (iff.this.in != null) {
                        iff.this.a.This(iff.this.in.I());
                        if (iff.this.thiss != null) {
                            iff.this.thiss.acknowledge(iff.this.t);
                        }

                        iff.this.of(false);
                    } else {
                        iff.this.t = -1;
                    }

                }
            }
        };
        iff.this.smell = new com.rd.veuisdk.videoeditor.widgets.iff() {
            public void This(View var1, int var2, int var3, boolean var4) {
                if (!var4 && iff.this.madness != null && !iff.this.yet) {
                    iff.this.madness.thing(iff.this.thing(var2));
                }

                if (null != iff.this.thiss) {
                    iff.this.thiss.The(iff.this.i.getScrollX());
                }

                iff.this.This();
            }

            public void thing(View var1, int var2, int var3, boolean var4) {
                if (!var4 && iff.this.madness != null && !iff.this.yet) {
                    iff.this.madness.thing(iff.this.thing(var2));
                }

                if (null != iff.this.thiss) {
                    iff.this.thiss.The(iff.this.i.getScrollX());
                }

                iff.this.This();
            }

            public void of(View var1, int var2, int var3, boolean var4) {
                if (null != iff.this.thiss && !iff.this.yet) {
                    iff.this.thiss.The(iff.this.i.getScrollX());
                }

                iff.this.This();
            }
        };
        iff.this.as = false;
        iff.this.sweet = new ArrayList();
    }

    @SuppressLint("WrongConstant")
    public void onAttach(Context var1) {
        super.onAttach(var1);
        iff.this.madness = (tryy) var1;
        iff.this.Hamlet = (AudioManager) var1.getSystemService("audio");
    }

    public void onCreate(Bundle var1) {
        super.onCreate(var1);
        iff.this.This = iff.this.getString(string.audio);
        if (iff.this.getResources().getConfiguration().orientation == 2) {
            iff.this.any = true;
        } else {
            iff.this.any = false;
        }

        iff.this.word = iff.this.getResources().getDimensionPixelSize(dimen.add_sub_play_state_size);
        iff.this.The();
    }

    private void The() {
        iff.this.method = new doo() {
            public void This(int var1, int var2) {
                int var4 = elsee.This().darkness();
                if (var1 > var2 - var4 && iff.this.yet) {
                    iff.this.acknowledge(var1);
                }

                iff.this.of(var1);
                if (iff.this.yet && iff.this.thiss != null) {
                    iff.this.thiss.The(iff.this.i.getScrollX());
                    iff.this.thiss.thing(iff.there, iff.this.is, var1);
                }

                if (iff.this.any) {
                    iff.this.call.setText(charr.This((long) var1));
                } else {
                    iff.this.What.setText(charr.This((long) var1, true, true));
                }

            }

            public void thing() {
                if (iff.this.yet) {
                    if (iff.this.thiss != null) {
                        iff.this.thiss.thing(iff.there, iff.this.is, iff.this.be);
                    }

                    iff.this.acknowledge(iff.this.be);
                }

                iff.this.ii.setImageResource(drawable.edit_music_play);
            }

            public void This() {
                iff.this.Tempest();
            }
        };
        iff.this.madness.This(iff.this.method);
        iff.this.be = iff.this.madness.mine();
    }

    @SuppressLint({"InflateParams"})
    public View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
        iff.this.of = var1.inflate(R.layout.fragment_video_edit_audio, (ViewGroup) null);
        iff.this.This(iff.this.of);
        iff.this.other = false;
        iff.this.Tempest();
        return iff.this.of;
    }

    private void Tempest() {
        iff.this.be = iff.this.madness.mine();
        if (iff.this.be > 1 && !iff.this.other) {
            iff.this.other = true;
            iff.this.be();
        }

    }

    @SuppressLint("WrongConstant")
    private void V() {
        if (iff.this.name.size() == 0) {
            iff.this.mine.setVisibility(4);
            iff.this.acknowledge.setVisibility(4);
        } else {
            iff.this.mine.setVisibility(0);
            iff.this.acknowledge.setVisibility(0);
        }

    }

    @SuppressLint({"WrongConstant", "SetTextI18n", "ClickableViewAccessibility"})
    private void This(View var1) {
        if (iff.this.any) {
            iff.this.acknowledge = (TextView) iff.this.which.findViewById(id.tv_audio_reset);
            iff.this.mine = (TextView) iff.this.which.findViewById(id.tv_audio_audition);
            iff.this.From = (ImageView) iff.this.which.findViewById(id.iv_audio_record);
            iff.this.we = (TextView) iff.this.which.findViewById(id.tv_audio_record);
            if (iff.this.call != null) {
                iff.this.call.setVisibility(0);
            }
        } else {
            iff.this.The = (TextView) var1.findViewById(id.tv_audio_tip);
            iff.this.acknowledge = (TextView) var1.findViewById(id.tv_audio_reset);
            iff.this.mine = (TextView) var1.findViewById(R.id.tv_audio_audition);
            iff.this.From = (ImageView) var1.findViewById(id.iv_audio_record);
            iff.this.we = (TextView) var1.findViewById(id.tv_audio_record);
            iff.this.What = (TextView) var1.findViewById(id.tv_audio_current_time);
            iff.this.What.setText("00:00.0");
            if (intt.of()) {
                iff.this.From.postDelayed(new Runnable() {
                    public void run() {
                        iff.this.The.setVisibility(0);
                        int[] var1 = new int[2];
                        int[] var2 = new int[2];
                        iff.this.From.getLocationOnScreen(var1);
                        iff.this.of.getLocationOnScreen(var2);
                        DisplayMetrics var3 = CoreUtils.getMetrics();
                        int var4 = var3.widthPixels / 2;
                        int var5 = var4 - iff.this.The.getMeasuredWidth() / 2;
                        int var6 = (int) ((float) (var1[1] - var2[1] - iff.this.The.getMeasuredHeight()) - 5.0F * var3.density);
                        MarginLayoutParams var7 = new MarginLayoutParams(iff.this.The.getLayoutParams());
                        var7.setMargins(var5, var6, var5 + var7.width, var6 + var7.height);
                        LayoutParams var8 = new LayoutParams(var7);
                        iff.this.The.setLayoutParams(var8);
                    }
                }, 200L);
            } else {
                iff.this.The.setVisibility(4);
            }
        }

        iff.this.ii = (ImageView) var1.findViewById(id.ivPlayerState);
        iff.this.ii.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                if (iff.this.madness != null) {
                    if (iff.this.madness.I()) {
                        iff.this.thisss();
                    } else {
                        iff.this.Though();
                    }
                }
            }
        });
        iff.this.acknowledge.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                if (iff.this.sweet != null) {
                    iff.this.sweet.clear();
                }

                if (iff.this.thiss != null) {
                    iff.this.thiss.darkness();
                }

                iff.this.name.clear();
                iff.this.madness.This(true);
                iff.this.madness.thing(0);
                iff.this.ii.setImageResource(drawable.edit_music_play);
                iff.this.of(0);
                iff.this.V();
            }
        });
        iff.this.mine.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                iff.this.of();
                iff.this.Though();
            }
        });
        iff.this.From.setOnTouchListener(new OnTouchListener() {
            @SuppressLint({"NewApi"})
            public boolean onTouch(View var1, MotionEvent var2) {
                switch (var2.getAction()) {
                    case 0:
                        int var3;
                        if (VERSION.SDK_INT >= 23 && intt.of()) {
                            var3 = iff.this.getActivity().checkSelfPermission("android.permission.RECORD_AUDIO");
                            ArrayList<String> var4 = new ArrayList<>();
                            if (var3 != 0) {
                                var4.add("android.permission.RECORD_AUDIO");
                            }

                            if (!var4.isEmpty()) {
                                iff.this.requestPermissions((String[]) var4.toArray(new String[var4.size()]), 1);
                            }
                        }

                        var3 = iff.this.madness.of();
                        if (iff.this.This(var3, true)) {
                            iff.this.i();
                            return false;
                        } else {
                            int var7 = elsee.This().of();
                            if (var3 < var7) {
                                iff.this.This(iff.this.getString(string.addaudio_video_head_failed));
                                return false;
                            } else {
                                int var5 = elsee.This().darkness();
                                if (var3 > iff.this.be - var5) {
                                    iff.this.This(iff.this.getString(string.addaudio_video_end_failed));
                                    return false;
                                } else {
                                    int var6 = iff.this.be - var7 - var5;
                                    if (var3 > var7 + (var6 - Math.min(var6 / 20, 500))) {
                                        iff.this.This(iff.this.getString(string.addaudio_video_between_failed));
                                        return false;
                                    } else {
                                        if (!iff.this.This(var3, true)) {
                                            iff.this.there();
                                            return true;
                                        }

                                        return false;
                                    }
                                }
                            }
                        }
                    case 1:
                    case 3:
                        if (iff.this.t == -1 && iff.this.yet) {
                            iff.this.acknowledge(iff.this.madness.of());
                            return true;
                        }
                    case 2:
                    default:
                        return false;
                }
            }
        });
        iff.this.i = (TimelineHorizontalScrollView) var1.findViewById(id.audio_horizontal_scrollview);
        iff.this.i.This(true);
        iff.this.i.This(iff.this.smell);
        iff.this.Though = (LinearLayout) var1.findViewById(id.audio_subtitleline_media);
        iff.this.thiss = (ThumbNailLine) var1.findViewById(id.audio_subline_view);
        iff.this.thiss.This(iff.this.would);
        iff.this.thiss.of(false);
        iff.this.thiss.This(true);
    }

    private void i() {
        if (iff.this.t != -1) {
            iff.this.thiss.mine(iff.this.t);
            int var1 = iff.this.I(iff.this.t);
            if (var1 != -1) {
                iff.this.name.remove(var1);
            }

            iff.this.V();
            iff.this.t = -1;
            int var2 = iff.this.madness.of();
            boolean var3 = iff.this.madness.I();
            iff.this.madness.This(true);
            if (var3) {
                iff.this.Though();
            }

            iff.this.madness.thing(var2);
            iff.this.of(true);
        }
    }

    private void Though() {
        iff.this.madness.This();
        iff.this.ii.setImageResource(drawable.edit_music_pause);
    }

    private void thisss() {
        iff.this.madness.This(true);
        iff.this.madness.thing();
        iff.this.ii.setImageResource(drawable.edit_music_play);
    }

    private void be() {
        int var1;
        if (iff.this.any) {
            var1 = CoreUtils.getMetrics().widthPixels / 2;
            iff.this.i.This(var1 - iff.this.word - CoreUtils.dpToPixel(65.0F));
        } else {
            var1 = CoreUtils.getMetrics().widthPixels / 2;
            iff.this.i.This(var1 - iff.this.word);
        }

        iff.this.s = iff.this.thiss.This(iff.this.be, iff.this.i.This());
        iff.this.i.darkness(iff.this.s[0]);
        iff.this.i.thing(iff.this.be);
        iff.this.i.This(new com.rd.veuisdk.videoeditor.widgets.doo() {
            boolean This = false;

            public void This() {
                this.This = iff.this.madness.I();
                iff.this.thisss();
                iff.this.madness.thing(iff.this.thing(iff.this.i.getScrollX()));
            }

            public void thing() {
                int var1 = iff.this.i.getScrollX();
                iff.this.thiss.The(var1);
                iff.this.madness.thing(iff.this.thing(var1));
                iff.this.This();
            }

            public void of() {
                int var1 = iff.this.i.getScrollX();
                iff.this.thiss.The(var1);
                iff.this.madness.thing(iff.this.thing(var1));
                iff.this.This();
                if (this.This) {
                    this.This = false;
                }

                iff.this.i.thing();
            }
        });
        android.widget.LinearLayout.LayoutParams var2 = new android.widget.LinearLayout.LayoutParams(iff.this.s[0] + 2 * iff.this.thiss.mine(), iff.this.s[1]);
        var2.setMargins(iff.this.i.This() - iff.this.thiss.mine(), 0, var1 - iff.this.thiss.mine(), 0);
        iff.this.thiss.setLayoutParams(var2);
        android.widget.FrameLayout.LayoutParams var3 = new android.widget.FrameLayout.LayoutParams(var2.width + var2.leftMargin + var2.rightMargin, var2.height);
        var3.setMargins(0, 0, 0, 0);
        iff.this.Though.setLayoutParams(var3);
        iff.this.thiss.From(iff.this.i.This() + var1);
        iff.this.thiss.The(iff.this.i.getScrollX());
        iff.this.thiss.thing(true);
        iff.this.madness();
        iff.this.V();
        ArrayList var4 = new ArrayList();
        int var5 = iff.this.name.size();

        for (int var6 = 0; var6 < var5; ++var6) {
            AudioInfo var7 = (AudioInfo) iff.this.name.get(var6);
            var4.add(new SubInfo(var7.thing(), var7.of(), var7.darkness()));
        }

        iff.this.thiss.This(var4);
        iff.this.thiss.postDelayed(new Runnable() {
            public void run() {
                if (iff.this.madness != null) {
                    if (iff.this.name.size() > 0) {
                        iff.this.madness.thing(30);
                        iff.this.of(30);
                    } else {
                        iff.this.madness.thing(0);
                        iff.this.of(0);
                    }
                }

            }
        }, 150L);
        iff.this.thiss.This(iff.this.madness.madness());
        iff.this.thiss.The(iff.this.i.getScrollX());
    }

    @SuppressLint("WrongConstant")
    private void of(boolean var1) {
        if (var1) {
            if (!iff.this.any) {
                iff.this.The.setText(string.audio_tip);
            }

            iff.this.From.setImageResource(drawable.audio_record_record);
            iff.this.rose.setVisibility(4);
            iff.this.we.setText(string.audio_press);
        } else {
            if (!iff.this.any) {
                iff.this.The.setText(string.audio_remove_tip);
            }

            iff.this.we.setText(string.del);
            iff.this.From.setImageResource(drawable.audio_record_delete);
            if (iff.this.By) {
                iff.this.rose.setVisibility(0);
            }
        }

    }

    private boolean This(int var1, boolean var2) {
        if (iff.this.name.size() > 0) {
            if (iff.this.t >= 0 && var2 && iff.this.I(iff.this.t) != -1) {
                return true;
            }

            iff.this.t = -1;
            iff.this.thiss.of();

            for (int var3 = iff.this.name.size() - 1; var3 >= 0; --var3) {
                AudioInfo var4 = (AudioInfo) iff.this.name.get(var3);
                if (var4 != null && var1 >= var4.thing() && var1 <= var4.of()) {
                    if (iff.this.would != null) {
                        iff.this.would.This(true, var4.darkness());
                    }

                    return true;
                }
            }
        }

        return false;
    }

    protected void This() {
        if (iff.this.madness != null) {
            int var1 = iff.this.madness.of();
            if (iff.this.any) {
                iff.this.call.setText(charr.This((long) var1));
            } else {
                iff.this.What.setText(charr.This((long) var1, true, true));
            }

            if (!iff.this.yet) {
                if (iff.this.This(iff.this.madness.of(), false)) {
                    iff.this.of(false);
                } else {
                    iff.this.of(true);
                }
            }
        }

    }

    private int thing(int var1) {
        return (int) ((long) var1 * (long) iff.this.be / (long) iff.this.s[0]);
    }

    private void of(int var1) {
        iff.this.darkness(iff.this.This((long) var1));
    }

    private void darkness(int var1) {
        iff.this.i.This(var1, true);
    }

    private int This(long var1) {
        return (int) (var1 * (long) iff.this.s[0] / (long) iff.this.be);
    }

    public void onResume() {
        super.onResume();
        iff.this.as = true;
    }

    @SuppressLint("WrongConstant")
    public void onDestroyView() {
        super.onDestroyView();
        iff.this.By = false;
        if (null != iff.this.rose) {
            iff.this.rose.setVisibility(8);
        }

        iff.this.as = false;
    }

    public void onPause() {
        super.onPause();
    }

    public void onDestroy() {
        if (iff.this.madness != null && iff.this.method != null) {
            iff.this.madness.thing(iff.this.method);
            iff.this.method = null;
        }

        if (null != iff.this.thiss) {
            iff.this.thiss.I(false);
        }

        super.onDestroy();
    }

    public List<Music> thing() {
        if (iff.this.as) {
            iff.this.This(iff.this.name);
        } else {
            iff.this.This(elsee.This().V());
        }

        return iff.this.sweet;
    }

    public void off() {
        ArrayList<AudioInfo> var112 = new ArrayList<>();
        var112.addAll(iff.this.name);
        elsee.This().of(var112);
        iff.this.madness.This(true);
        iff.this.madness.thing(0);
    }

    public void of() {
        ArrayList<AudioInfo> var112 = new ArrayList<>();
        var112.addAll(iff.this.name);
        elsee.This().of(var112);
        iff.this.madness.This(false);
        iff.this.madness.thing(0);
    }

    private void madness() {
        iff.this.That.clear();
        iff.this.name.clear();
        ArrayList var1 = elsee.This().V();
        int var2 = var1.size();

        for (int var3 = 0; var3 < var2; ++var3) {
            AudioInfo var4 = (AudioInfo) var1.get(var3);
            iff.this.name.add(new AudioInfo(var4));
            iff.this.That.add(new AudioInfo(var4));
        }

    }

    private void This(ArrayList<AudioInfo> var1) {
        if (iff.this.sweet != null) {
            iff.this.sweet.clear();
            int var2 = var1.size();

            for (int var3 = 0; var3 < var2; ++var3) {
                AudioInfo var4 = (AudioInfo) var1.get(var3);
                if (var4 != null) {
                    iff.this.sweet.add(var4.acknowledge());
                }
            }
        }

    }

    private void This(String var1) {
        switchh.thing(iff.this.getActivity(), var1);
    }

    private void yet() {
        iff.this.V = new File(importt.This("recording", "mp3"));
        iff.this.Tempest = new AudioRecorder(iff.this.V);
    }

    private void there() {
        iff.this.i.thing(false);
        int var1 = iff.this.i.getScrollX();
        iff.this.i.scrollTo(var1, 0);
        iff.this.madness.thing(iff.this.thing(var1));
        iff.this.This(true);
        iff.this.t = -1;

        try {
            iff.this.yet();
            if (iff.this.Tempest != null) {
                iff.this.Tempest.start();
                iff.this.yet = true;
                System.currentTimeMillis();
            }
        } catch (Exception var3) {
            returnn.This(iff.this.getActivity(), (String) null, iff.this.getString(string.error_record_audio_retry), 0);
            return;
        }

        iff.this.is = iff.this.madness.of();
        if (!iff.this.madness.I()) {
            iff.this.Though();
        }

        if (Math.abs(iff.this.is - iff.this.be) < 100) {
            iff.this.is = 0;
        }

        ++there;
        iff.this.in = new AudioInfo(there, iff.this.V.getAbsolutePath());
        iff.this.in.This(iff.this.is);
        iff.this.thiss.This(iff.this.is, iff.this.is + 10, "", there);
    }

    private int I(int var1) {
        int var2 = iff.this.name.size();
        int var3 = -1;

        for (int var4 = 0; var4 < var2; ++var4) {
            if (((AudioInfo) iff.this.name.get(var4)).darkness() == var1) {
                var3 = var4;
                break;
            }
        }

        return var3;
    }

    @SuppressLint("WrongConstant")
    private void acknowledge(int var1) {
        intt.darkness();
        if (!iff.this.any) {
            iff.this.The.setVisibility(4);
        }

        iff.this.thisss();
        iff.this.mine(var1);
    }

    private void mine(int var1) {
        iff.this.i.thing(true);
        if (iff.this.Tempest != null) {
            try {
                iff.this.Tempest.stop();
            } catch (Exception var3) {
            }

            if (iff.this.V != null) {
                float var2 = 0.0F;
                if (iff.this.V.exists()) {
                    var2 = VirtualVideo.getMediaInfo(iff.this.V.getAbsolutePath(), (VideoConfig) null);
                }

                if (var2 <= 0.1F) {
                    returnn.This(iff.this.getActivity(), (String) null, iff.this.getString(string.record_audio_too_short_retry), 0);
                    iff.this.is();
                    iff.this.V.delete();
                } else {
                    iff.this.This(iff.this.in, var1);
                }
            }

            iff.this.Tempest = null;
            iff.this.yet = false;
        }

        iff.this.This(false);
    }

    private void is() {
        iff.this.This(false);
        iff.this.thiss.mine(there);
    }

    private void This(AudioInfo var1, int var2) {
        if (var1 != null) {
            var1.of(iff.this.a.getProgress());
            iff.this.name.add(var1);
            var2 += 25;
            var2 = Math.min(iff.this.be, var2);
            iff.this.of(var2);
            iff.this.madness.thing(var2);
            var1.thing(var2);
            iff.this.thiss.thing(there, Math.round((float) var1.thing()), Math.round((float) var1.of()));
            iff.this.V();
        }

    }

    public synchronized void This(boolean var1) {
        if (iff.this.II != var1) {
            iff.this.Hamlet.setStreamMute(3, var1);
            iff.this.II = var1;
        }

    }

    public void darkness() {
        iff.this.as = false;
        elsee.This().of(iff.this.That);
        if (iff.this.thiss != null) {
            iff.this.thiss.darkness();
        }

        iff.this.name.clear();
        iff.this.madness.This(true);
        iff.this.t = -1;
    }

    public void thing(boolean var1) {
        iff.this.By = var1;
    }

    public void This(LinearLayout var1) {
        iff.this.rose = var1;
        iff.this.a = (VerticalSeekBar) var1.findViewById(R.id.vsbAudioFactor);
        iff.this.a.This(50);
        iff.this.a.This(new com.rd.veuisdk.ui.VerticalSeekBar.doo() {
            AudioInfo This;

            public void This(int var1) {
                if (iff.this.t != -1 && this.This != null) {
                    this.This.of(var1);
                }

            }

            public void This() {
                int var1 = iff.this.I(iff.this.t);
                if (-1 != var1) {
                    this.This = (AudioInfo) iff.this.name.get(var1);
                }

            }

            public void thing() {
                this.This = null;
            }
        });
    }

    public void I() {
        iff.this.as = false;
        iff.this.This(iff.this.That);
        if (iff.this.madness != null) {
            iff.this.madness.This(true);
            iff.this.Though();
            iff.this.madness.thing(0);
        }

    }

    public boolean acknowledge() {
        int var1 = iff.this.name.size();
        if (var1 != iff.this.That.size()) {
            return true;
        } else {
            boolean var2 = false;

            for (int var3 = 0; var3 < var1; ++var3) {
                if (!((AudioInfo) iff.this.name.get(var3)).equals(iff.this.That.get(var3))) {
                    var2 = true;
                    break;
                }
            }

            return var2;
        }
    }
}
