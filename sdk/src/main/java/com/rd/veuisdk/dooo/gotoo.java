package com.rd.veuisdk.dooo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SectionIndexer;
import android.widget.TextView;
import android.widget.CompoundButton.OnCheckedChangeListener;

import com.rd.downfile.utils.DownLoadUtils;
import com.rd.downfile.utils.IDownFileListener;
import com.rd.lib.utils.CoreUtils;
import com.rd.lib.utils.FileUtils;
//import com.rd.lib.utils.//LogUtil;
import com.rd.recorder.AudioPlayer;
import com.rd.recorder.AudioPlayer.OnCompletionListener;
import com.rd.recorder.AudioPlayer.OnErrorListener;
import com.rd.recorder.AudioPlayer.OnInfoListener;
import com.rd.recorder.AudioPlayer.OnPreparedListener;
import com.rd.recorder.AudioPlayer.onProgressListener;
import com.rd.recorder.RdMediaPlayer.OnProgressListener;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.models.VideoConfig;
//import com.rd.vecore.utils.Log;
import com.rd.veuisdk.R;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.hb.views.PinnedSectionListView;
import com.rd.veuisdk.model.AudioMusicInfo;
import com.rd.veuisdk.model.breakk;
import com.rd.veuisdk.model.nativee;
import com.rd.veuisdk.newww.AdsConfig;
import com.rd.veuisdk.newww.AppConfig;
import com.rd.veuisdk.ui.CircleProgressBarView;
import com.rd.veuisdk.ui.ExpRangeSeekBar;
import com.rd.veuisdk.ui.RangeSeekBar;
import com.rd.veuisdk.utils.charr;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.switchh;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

public class gotoo extends BaseAdapter implements SectionIndexer, com.rd.veuisdk.hb.views.PinnedSectionListView.iff {
    private boolean thing = false;
    private final int of = -1;
    private ArrayList<gotoo.forr> darkness = new ArrayList<>();
    private ArrayList<gotoo.forr> I = new ArrayList<>();
    private LayoutInflater acknowledge;
    private final String mine = "mp3";
    private Context From;
    private String The = "";
    private PinnedSectionListView Tempest;
    private int V = 0;
    private int i = 10000;
    private ArrayList<String> Though = new ArrayList<>();
    private boolean thiss = false;
    private boolean be = false;
    private AudioPlayer madness;
    public int This = -1;
    private OnClickListener yet;
    private String there;
    private onProgressListener is;
    private OnPreparedListener method;
    private OnCompletionListener in;
    private OnErrorListener t;
    private OnInfoListener Hamlet;
    private com.rd.veuisdk.ui.RangeSeekBar.doo II;
    private int ii;
    private int What;
    private int s;
    private int a;
    private int name;
    private Handler That;

    public void This() {
        gotoo.this.This = -1;
        if (gotoo.this.madness != null) {
            gotoo.this.madness.stop();
        }

        gotoo.this.darkness.clear();
        gotoo.this.I.clear();
        gotoo.this.notifyDataSetChanged();
    }

    public int getItemViewType(int var1) {
        return gotoo.this.thing(var1).This;
    }

    public boolean This(int var1) {
        return var1 == 1;
    }

    public void This(gotoo.forr var1, int var2) {
        gotoo.this.I.add(var1);
    }

    public Object[] getSections() {
        return gotoo.this.I.toArray();
    }

    public int getPositionForSection(int var1) {
        if (var1 >= gotoo.this.I.size()) {
            var1 = gotoo.this.I.size() - 1;
        }

        return var1 < 0 ? 0 : ((gotoo.forr) gotoo.this.I.get(var1)).I;
    }

    public int getSectionForPosition(int var1) {
        if (var1 >= gotoo.this.getCount()) {
            var1 = gotoo.this.getCount() - 1;
        }

        return gotoo.this.thing(var1).darkness;
    }

    public int getViewTypeCount() {
        return 2;
    }

    @SuppressLint("HandlerLeak")
    public gotoo(Context var1) {
        gotoo.this.yet = new OnClickListener() {
            public void onClick(View var1) {
                View var2 = gotoo.this.V();
                if (null != var2) {
                    ExpRangeSeekBar var3 = (ExpRangeSeekBar) var2.findViewById(id.mrangseekbar);
                    if (null != var3) {
                        breakk var4 = gotoo.this.thing(gotoo.this.This).of;
                        nativee var5 = var4.This();
                        gotoo.this.This(new AudioMusicInfo(var5.darkness(), var5.thing(), (int) ((long) var3.thing()), (int) ((long) var3.of()), (int) var5.acknowledge()));
                    }
                }

            }
        };
        gotoo.this.there = "MyMusicAdapter";
        gotoo.this.is = new onProgressListener() {
            public void onProgress(int var1) {
                View var2 = gotoo.this.V();
                if (null != var2 && null != gotoo.this.madness) {
                    ExpRangeSeekBar var3 = (ExpRangeSeekBar) var2.findViewById(id.mrangseekbar);
                    var3.thing(gotoo.this.V + gotoo.this.madness.getCurrentPosition());
                }

            }
        };
        gotoo.this.method = new OnPreparedListener() {
            public void onPrepared(AudioPlayer var1) {
                gotoo.this.That.sendEmptyMessage(1);
            }
        };
        gotoo.this.in = new OnCompletionListener() {
            public void onCompletion(AudioPlayer var1) {
                gotoo.this.Tempest();
            }
        };
        gotoo.this.t = new OnErrorListener() {
            public boolean onError(AudioPlayer var1, int var2, int var3) {
                return false;
            }
        };
        gotoo.this.Hamlet = new OnInfoListener() {
            public boolean onInfo(AudioPlayer var1, int var2, int var3) {
                return false;
            }
        };
        gotoo.this.II = new com.rd.veuisdk.ui.RangeSeekBar.doo() {
            View This;
            private int of = 0;
            private int darkness = 0;

            public void This(int var1) {
                this.of = var1;
                gotoo.this.V = this.of;
                gotoo.this.thing = true;
                gotoo.this.This(this.of, this.darkness);
            }

            public void This(RangeSeekBar var1, int var2, int var3) {
                this.of = var2;
                this.darkness = var3;
                gotoo.this.V = this.of;
                gotoo.this.i = this.darkness;
            }

            public void thing(int var1) {
                this.This = gotoo.this.V();
                if (null != this.This) {
                    ImageView var2 = (ImageView) this.This.findViewById(id.iv_select_music_state);
                    var2.setImageResource(drawable.edit_music_play);
                    ExpRangeSeekBar var3 = (ExpRangeSeekBar) this.This.findViewById(id.mrangseekbar);
                    if (null != var3) {
                        var3.I();
                    }
                }

                gotoo.this.i();
            }
        };
        gotoo.this.ii = 1;
        gotoo.this.s = 2001;
        gotoo.this.a = 2002;
        gotoo.this.name = 2003;
        gotoo.this.That = new Handler() {
            @SuppressLint("WrongConstant")
            public void handleMessage(Message var1) {
                View var3;
                switch (var1.what) {
                    case 1:
                        gotoo.this.thisss();
                        if (gotoo.this.thing) {
                            gotoo.this.Though();
                        }
                        break;
                    case 2001:
                        View var2 = gotoo.this.V();
                        if (null != var2) {
                            CircleProgressBarView var4 = (CircleProgressBarView) var2.findViewById(id.music_pbar);
                            if (null != var4) {
                                var4.This(var1.arg2);
                                if (var4.getVisibility() != 0) {
                                    var4.setVisibility(0);
                                }
                            }
                        }
                        break;
                    case 2002:
                        var3 = gotoo.this.V();
                        if (null != var3) {
                            var3.findViewById(id.music_state).setVisibility(8);
                            var3.findViewById(id.music_down_layout).setVisibility(8);
                            var3.findViewById(id.music_pbar).setVisibility(8);
                        }

                        gotoo.this.notifyDataSetChanged();
                        if (!gotoo.this.be) {
                            gotoo.this.This(gotoo.this.V(), gotoo.this.This, true);
                        }
                        break;
                    case 2003:
                        var3 = gotoo.this.V();
                        if (null != var3) {
                            var3.findViewById(id.music_state).setVisibility(0);
                            var3.findViewById(id.music_down_layout).setVisibility(0);
                            var3.findViewById(id.music_pbar).setVisibility(8);
                            var3.findViewById(id.item_add).setVisibility(8);
                        }

                        gotoo.this.This = -1;
                        gotoo.this.notifyDataSetChanged();
                        if (!gotoo.this.be) {
                            gotoo.this.This(gotoo.this.V(), gotoo.this.This, true);
                        }
                }

            }
        };
        gotoo.this.From = var1;
        gotoo.this.This = -1;
        gotoo.this.acknowledge = LayoutInflater.from(gotoo.this.From);
    }

    public void This(ArrayList<gotoo.forr> var1, String var2) {
        gotoo.this.darkness.clear();

        for (int i = 0; i < var1.size(); i++) {
            if (i % 5 == 0) {
//                Log.d("Hidden", i + " value of");

                gotoo.forr forAds = new gotoo.forr();
                forAds.This = var1.get(i).This;
                forAds.thing = var1.get(i).thing;
                forAds.of = var1.get(i).of;
                forAds.darkness = var1.get(i).darkness;
                forAds.I = var1.get(i).I;
                forAds.acknowledge = var1.get(i).acknowledge;
                forAds.mine = var1.get(i).mine;
                forAds.status = AdsConfig.facebook_music_ad;
                gotoo.this.darkness.add(forAds);


                gotoo.forr gotooforr = new gotoo.forr();
                gotooforr.This = var1.get(i).This;
                gotooforr.thing = var1.get(i).thing;
                gotooforr.of = var1.get(i).of;
                gotooforr.darkness = var1.get(i).darkness;
                gotooforr.I = var1.get(i).I;
                gotooforr.acknowledge = var1.get(i).acknowledge;
                gotooforr.mine = var1.get(i).mine;
                gotooforr.status = 0;
                gotoo.this.darkness.add(gotooforr);
            } else {
                gotoo.forr gotooforr = new gotoo.forr();
                gotooforr.This = var1.get(i).This;
                gotooforr.thing = var1.get(i).thing;
                gotooforr.of = var1.get(i).of;
                gotooforr.darkness = var1.get(i).darkness;
                gotooforr.I = var1.get(i).I;
                gotooforr.acknowledge = var1.get(i).acknowledge;
                gotooforr.mine = var1.get(i).mine;
                gotooforr.status = 0;
                gotoo.this.darkness.add(gotooforr);
            }
        }

//        gotoo.this.darkness.addAll(var1);

        gotoo.this.The = var2;
        gotoo.this.This = -1;

//        Log.d("Hidden", gotoo.this.darkness.size() + " Size of darkness");

        gotoo.this.notifyDataSetChanged();
    }

    public ArrayList<gotoo.forr>

    thing() {
        return new ArrayList<>(gotoo.this.darkness);
    }

    public void This(PinnedSectionListView var1) {
        gotoo.this.Tempest = var1;
    }

    @SuppressLint("WrongConstant")
    public void This(View var1, int var2, boolean var3) {
        if (null != var1) {
            ImageView var4 = (ImageView) var1.findViewById(R.id.iv_select_music_state);
            var1.findViewById(id.artname).setVisibility(8);
            ExpRangeSeekBar var5 = (ExpRangeSeekBar) var1.findViewById(id.mrangseekbar);
            FrameLayout var6 = (FrameLayout) var1.findViewById(id.llRangeSeekBar);
            View var7 = var1.findViewById(id.item_add);
            View var8 = var1.findViewById(id.child_hintview);
            View var9 = var1.findViewById(id.cbHistoryCheck);
            breakk var11 = gotoo.this.thing(var2).of;
            if (null == var11) {
//                //LogUtil.e(gotoo.this.there, "onItemClick: " + var2);
            } else {
                nativee var12 = var11.This();
                if (gotoo.this.This != -1) {
                    if (gotoo.this.This == var2 && !var3) {
//                        Log.i(gotoo.this.there, "onItemClick repeat click...");
                        return;
                    }

                    if (gotoo.this.thiss) {
                        gotoo.this.This(true);
                    } else {
                        gotoo.this.This(false);
                    }

                    View var13 = gotoo.this.V();
                    if (null != var13) {
                        ExpRangeSeekBar var10 = (ExpRangeSeekBar) var13.findViewById(id.mrangseekbar);
                        var10.This((com.rd.veuisdk.ui.RangeSeekBar.doo) null);
                        FrameLayout var14 = (FrameLayout) var13.findViewById(id.llRangeSeekBar);
                        View var15 = var13.findViewById(id.item_add);
                        var15.setVisibility(4);
                        var14.setVisibility(8);
                        ImageView var16 = (ImageView) var13.findViewById(id.iv_select_music_state);
                        var16.setVisibility(8);
                        var13.findViewById(id.child_hintview).setVisibility(8);
                        if (((gotoo.forr) gotoo.this.darkness.get(var2)).acknowledge == 3) {
                            var13.findViewById(id.cbHistoryCheck).setVisibility(0);
                        }
                    }
                }

                if (null != gotoo.this.madness) {
                    if (gotoo.this.madness.isPlaying()) {
                        gotoo.this.madness.stop();
                    }

                    gotoo.this.madness.reset();
                }

                gotoo.this.This = var2;
                var12.From();
                if (!var12.mine()) {
                    gotoo.this.This(var2, var12);
                } else {
                    gotoo.this.What = switchh.This(VirtualVideo.getMediaInfo(var12.darkness(), (VideoConfig) null));
                    gotoo.this.i = gotoo.this.What;
                    if (null != var5) {
                        var5.This(gotoo.this.What);
                        var5.This(0, gotoo.this.What);
                        var5.I();
                        var5.darkness();
                        var5.acknowledge();
                    }

                    gotoo.this.This(0, gotoo.this.What);
                    var4.setVisibility(0);
                    var7.setVisibility(0);
                    var6.setVisibility(0);
                    var8.setVisibility(0);
                    var7.setOnClickListener(gotoo.this.yet);
                    var5.This(gotoo.this.II);
                    Intent var17 = new Intent("action_showscansd");
                    if (gotoo.this.This != gotoo.this.getCount() - 1 && gotoo.this.This != gotoo.this.getCount() - 2) {
                        var17.putExtra("bcanshowvalue", true);
                        gotoo.this.From.sendBroadcast(var17);
                    } else {
                        var17.putExtra("bcanshowvalue", false);
                        gotoo.this.From.sendBroadcast(var17);
                    }

                }
            }
        }
    }

    @SuppressLint("WrongConstant")
    private void This(final int var1, final nativee var2) {
        if (CoreUtils.checkNetworkInfo(gotoo.this.From) == 0) {
            returnn.This(gotoo.this.From, 0, string.please_check_network, 0);
        } else {
            if (null == gotoo.this.Though) {
                gotoo.this.Though = new ArrayList();
            }

            if (gotoo.this.Though.contains(var2.of())) {
                return;
            }

            DownLoadUtils var3 = new DownLoadUtils((long) var2.of().hashCode(), var2.of(), "mp3");
            var3.setMethod(false);
            View var4 = gotoo.this.V();
            if (null != var4) {
                var4.findViewById(id.music_state).setVisibility(8);
                CircleProgressBarView var5 = (CircleProgressBarView) var4.findViewById(id.music_pbar);
                if (null != var5) {
                    var5.setVisibility(0);
                    var5.This(1);
                }
            }

            var3.DownFile(new IDownFileListener() {
                public void onProgress(long var1x, int var3) {
                    if (null != gotoo.this.That) {
                        gotoo.this.That.obtainMessage(2001, (int) var1x, var3).sendToTarget();
                    }

                }

                public void Finished(long var1x, String var3) {
                    File var4 = new File(var2.darkness());
                    File var5 = new File(var3);
                    FileUtils.deleteAll(var4);
                    if (var5.renameTo(var4)) {
                        if (null != gotoo.this.That) {
                            var2.From();
                            gotoo.this.That.obtainMessage(2002, var1).sendToTarget();
                        }
                    } else {
                        this.Canceled(var1x);
                    }

                }

                public void Canceled(long var1x) {
                    if (null != gotoo.this.Though) {
                        gotoo.this.Though.remove(var2.of());
                    }

                    if (null != gotoo.this.That) {
                        gotoo.this.That.obtainMessage(2003, var1).sendToTarget();
                    }

                }
            });
            gotoo.this.Though.add(var2.of());
        }

    }

    public void of() {
        gotoo.this.thiss = true;
    }

    public void darkness() {
        gotoo.this.thiss = false;
        if (null != gotoo.this.madness) {
            gotoo.this.madness.stop();
        }

        View var1 = gotoo.this.V();
        if (null != var1) {
            ExpRangeSeekBar var2 = (ExpRangeSeekBar) var1.findViewById(id.mrangseekbar);
            if (null != var2) {
                var2.This(gotoo.this.V, gotoo.this.i);
                var2.I();
            }

            ImageView var3 = (ImageView) var1.findViewById(R.id.iv_select_music_state);
            var3.setImageResource(R.drawable.edit_music_play);
        }

    }

    public void I() {
        gotoo.this.be = false;
        gotoo.this.thiss = true;
    }

    public void acknowledge() {
        gotoo.this.be = false;
        if (gotoo.this.darkness != null && gotoo.this.darkness.size() != 0) {
            gotoo.this.notifyDataSetChanged();
        }

    }

    public void mine() {
        gotoo.this.thiss = false;
        gotoo.this.be = true;
        if (null != gotoo.this.madness) {
            gotoo.this.madness.stop();
        }

        View var1 = gotoo.this.V();
        if (null != var1) {
            ExpRangeSeekBar var2 = (ExpRangeSeekBar) var1.findViewById(id.mrangseekbar);
            if (null != var2) {
                var2.I();
            }
        }

        DownLoadUtils.forceCancelAll();
        if (null != gotoo.this.Though) {
            gotoo.this.The = "";
            gotoo.this.Though.clear();
            gotoo.this.Though = null;
        }

    }

    public void From() {
        gotoo.this.That = null;
        View var1 = gotoo.this.V();
        if (null != var1) {
            ExpRangeSeekBar var2 = (ExpRangeSeekBar) var1.findViewById(id.mrangseekbar);
            if (null != var2) {
                var2.This((com.rd.veuisdk.ui.RangeSeekBar.doo) null);
            }
        }

        if (null != gotoo.this.madness) {
            gotoo.this.madness.setOnCompletionListener((OnCompletionListener) null);
            gotoo.this.madness.setProgressListener((OnProgressListener) null);
            gotoo.this.madness.setOnPreparedListener((OnPreparedListener) null);
            gotoo.this.madness.stop();
            gotoo.this.madness.release();
            gotoo.this.madness = null;
        }

    }

    private void Tempest() {
        gotoo.this.This(false);
        if (null != gotoo.this.madness) {
            gotoo.this.madness.seekTo(0);
        }

        View var1 = gotoo.this.V();
        if (null != var1) {
            ExpRangeSeekBar var2 = (ExpRangeSeekBar) var1.findViewById(id.mrangseekbar);
            if (null != var2) {
                var2.This(gotoo.this.V, gotoo.this.i);
                var2.I();
            }

            ImageView var3 = (ImageView) var1.findViewById(id.iv_select_music_state);
            var3.setImageResource(drawable.edit_music_play);
        }

    }

    private void This(int var1, int var2) {
        if (gotoo.this.madness == null) {
            gotoo.this.madness = new AudioPlayer();
        } else {
            gotoo.this.madness.stop();
            gotoo.this.madness.reset();
        }

        gotoo.forr var3 = gotoo.this.thing(gotoo.this.This);
        if (null != var3) {
            breakk var4 = var3.of;
            if (null != var4) {
                String var5 = var4.This().darkness();
                if (!TextUtils.isEmpty(var5)) {
                    try {
                        gotoo.this.madness.setDataSource(var5);
                        gotoo.this.What = switchh.This(VirtualVideo.getMediaInfo(var5, (VideoConfig) null));
                        gotoo.this.madness.setTimeRange(var1, var2);
                        gotoo.this.V = var1;
                        gotoo.this.i = var2;
                        gotoo.this.madness.setProgressListener(gotoo.this.is);
                        gotoo.this.madness.setOnPreparedListener(gotoo.this.method);
                        gotoo.this.madness.setOnErrorListener(gotoo.this.t);
                        gotoo.this.madness.setOnInfoListener(gotoo.this.Hamlet);
                        gotoo.this.madness.setOnCompletionListener(gotoo.this.in);
                        gotoo.this.madness.prepareAsync();
                    } catch (IllegalArgumentException var7) {
                        var7.printStackTrace();
                    } catch (SecurityException var8) {
                        var8.printStackTrace();
                    } catch (IllegalStateException var9) {
                        var9.printStackTrace();
                    } catch (IOException var10) {
                        var10.printStackTrace();
                    }
                }
            }
        }

    }

    private View V() {
        if (null == gotoo.this.Tempest) {
            return null;
        } else {
            int var1 = gotoo.this.This - gotoo.this.Tempest.getFirstVisiblePosition();
            if (var1 < 0) {
                return null;
            } else {
                try {
                    return gotoo.this.Tempest.getChildAt(var1);
                } catch (Exception var3) {
                    var3.printStackTrace();
                    return null;
                }
            }
        }
    }

    private void i() {
        if (null != gotoo.this.madness && gotoo.this.madness.isPlaying()) {
            gotoo.this.madness.pause();
        }

    }

    private void Though() {
        if (null != gotoo.this.madness) {
            gotoo.this.madness.start();
        }

        View var1 = gotoo.this.V();
        if (null != var1) {
            ImageView var2 = (ImageView) var1.findViewById(id.iv_select_music_state);
            var2.setImageResource(drawable.edit_music_pause);
        }

    }

    private void thisss() {
        View var1 = gotoo.this.V();
        if (null != var1) {
            ExpRangeSeekBar var2 = (ExpRangeSeekBar) var1.findViewById(id.mrangseekbar);
            ImageView var3 = (ImageView) var1.findViewById(id.iv_select_music_state);
            var2.This(gotoo.this.What);
            var2.This(gotoo.this.V, gotoo.this.i);
            var2.darkness();
            var2.acknowledge();
            var2.I();
            var3.setImageResource(drawable.edit_music_play);
        }

    }

    @Override
    public int getCount() {
        return gotoo.this.darkness.size();
    }

    @Override
    public Object getItem(int position) {
        return position;
    }

    public gotoo.forr thing(int var1) {
        try {
            return (gotoo.forr) gotoo.this.darkness.get(var1);
        } catch (Exception var4) {
            var4.printStackTrace();
            int var3 = gotoo.this.darkness.size() - 1;
            return var3 >= 0 ? (gotoo.forr) gotoo.this.darkness.get(var3) : null;
        }
    }

    public long getItemId(int var1) {
        return (long) var1;
    }

    @SuppressLint("WrongConstant")
    @Override
    public View getView(int var1, View var2, ViewGroup var3) {
        gotoo.doo var4 = null;
        final gotoo.forr var6 = gotoo.this.thing(var1);
        /*if (var6.status == AdsConfig.facebook_music_ad) {
            View view = gotoo.this.acknowledge.inflate(R.layout.layout_facebook_ads_music, (ViewGroup) null);
            TextView textView = (TextView) view.findViewById(R.id.textView);
            textView.setText(var1 + " - All ads");

            return view;
        } else {*/
        gotoo.iff var5;
        var2 = gotoo.this.acknowledge.inflate(layout.rdveuisdk_mymusic_child, (ViewGroup) null);
        var4 = new gotoo.doo();
        var4.thing = (TextView) var2.findViewById(id.node_title);
        var4.The = (ImageView) var2.findViewById(id.iv_select_music_state);
        var4.Tempest = (CheckBox) var2.findViewById(id.cbHistoryCheck);
        var4.This = (TextView) var2.findViewById(id.songname);
        var4.of = (TextView) var2.findViewById(id.artname);
        var4.From = var2.findViewById(id.item_add);
        var4.I = var2.findViewById(id.mymusic_item_content);
        var4.acknowledge = var2.findViewById(id.mymusic_item);
        var4.V = (ExpRangeSeekBar) var2.findViewById(id.mrangseekbar);
        var4.V.acknowledge();
        var4.i = (FrameLayout) var2.findViewById(id.llRangeSeekBar);
        var4.darkness = (TextView) var2.findViewById(id.duration);
        var4.Though = (FrameLayout) var2.findViewById(id.music_down_layout);
        var5 = new gotoo.iff();
        var4.The.setOnClickListener(var5);
        var4.The.setTag(var5);
        var4.Tempest.setOnCheckedChangeListener(new OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton var1, boolean var2) {
                var6.mine = var2;
            }
        });
        var4.mine = var2.findViewById(id.child_hintview);
        var2.setTag(var4);

        View var7;
        View var8;
        if (var6.This == 1) {
            var4.I.setVisibility(8);
            var4.thing.setVisibility(0);
            var4.thing.setText(var6.thing);
            var7 = var2.findViewById(id.viewDivider);
            var7.setVisibility(8);
            var8 = var2.findViewById(id.viewTopDivider);
            var8.setVisibility(0);
            var2.setBackgroundColor(var3.getResources().getColor(color.transparent));
            if (var6.acknowledge == 2 || var6.acknowledge == 3) {
                var4.thing.setVisibility(8);
            }
        } else {
            var7 = var2.findViewById(id.viewDivider);
            var7.setVisibility(0);
            var8 = var2.findViewById(id.viewTopDivider);
            var8.setVisibility(8);
            var2.setBackgroundColor(0);
            var4.thing.setVisibility(8);
            var4.I.setVisibility(0);
            breakk var9 = var6.of;
            var4.This.setText(var9.This().thing());
            var9.This().From();
            boolean var10 = null != gotoo.this.Though && gotoo.this.Though.contains(var9.This().of());
            int var11 = !var9.This().mine() && !var10 ? 0 : 8;
            var4.Though.setVisibility(var11);
            if (var11 != 0) {
                var2.findViewById(id.music_state).setVisibility(8);
                var2.findViewById(id.music_pbar).setVisibility(8);
            } else if (var10) {
                var2.findViewById(id.music_state).setVisibility(8);
                var2.findViewById(id.music_pbar).setVisibility(0);
            } else {
                var2.findViewById(id.music_state).setVisibility(0);
                var2.findViewById(id.music_pbar).setVisibility(8);
            }

            if (var6.acknowledge != 2 && var6.acknowledge != 0) {
                var4.of.setText("");
            }

            var4.darkness.setText(charr.This(var9.This().acknowledge()));
            if (var1 == gotoo.this.This) {
                if (gotoo.this.What > 0) {
                    var4.V.This(gotoo.this.What);
                }

                var4.The.setVisibility(0);
                var4.i.setVisibility(0);
                var4.V.This(gotoo.this.V, gotoo.this.i);
                var4.V.This(gotoo.this.II);
                var4.mine.setVisibility(0);
                var4.From.setVisibility(0);
                var4.From.setOnClickListener(gotoo.this.yet);
                var4.of.setVisibility(8);
            } else {
                if (var6.acknowledge == 3) {
                    var4.Tempest.setVisibility(0);
                    var4.Tempest.setChecked(var6.mine);
                }

                var4.i.setVisibility(8);
                var4.The.setVisibility(8);
                var4.From.setVisibility(4);
                var4.mine.setVisibility(8);
                var4.From.setOnClickListener((OnClickListener) null);
                var4.V.This((com.rd.veuisdk.ui.RangeSeekBar.doo) null);
                if (TextUtils.equals(gotoo.this.The, var9.This().darkness()) && gotoo.this.This == -1) {
                    gotoo.this.This(var2, var1, true);
                }
            }
        }
//        }
        return var2;
    }

    public void This(boolean var1) {
        gotoo.this.thing = var1;
    }

    public int The() {
        return gotoo.this.This;
    }

    public void thing(boolean var1) {
        gotoo.forr var3;
        for (Iterator var2 = gotoo.this.darkness.iterator(); var2.hasNext(); var3.mine = var1) {
            var3 = (gotoo.forr) var2.next();
        }

        gotoo.this.notifyDataSetChanged();
    }

    private void This(AudioMusicInfo var1) {
        Intent var2 = new Intent("item_add");
        var2.putExtra("content_string", var1);
        gotoo.this.From.sendBroadcast(var2);
    }

    private class doo {
        TextView This;
        TextView thing;
        TextView of;
        TextView darkness;
        View I;
        View acknowledge;
        View mine;
        View From;
        ImageView The;
        CheckBox Tempest;
        ExpRangeSeekBar V;
        FrameLayout i;
        FrameLayout Though;

        private doo() {
        }
    }

    private class iff implements OnClickListener {
        private iff() {
        }

        public void onClick(View var1) {
            View var2 = gotoo.this.V();
            if (null != gotoo.this.madness) {
                ImageView var3;
                if (gotoo.this.madness.isPlaying()) {
                    gotoo.this.madness.pause();
                    if (null != var2) {
                        var3 = (ImageView) var2.findViewById(id.iv_select_music_state);
                        var3.setImageResource(drawable.edit_music_play);
                    }
                } else {
                    gotoo.this.madness.start();
                    gotoo.this.This(true);
                    if (null != var2) {
                        var3 = (ImageView) var2.findViewById(id.iv_select_music_state);
                        var3.setImageResource(drawable.edit_music_pause);
                    }
                }
            } else if (gotoo.this.thiss) {
                gotoo.this.This(true);
                gotoo.forr var6 = gotoo.this.thing(gotoo.this.This);
                if (null != var6) {
                    breakk var4 = var6.of;
                    if (null != var4) {
                        String var5 = var4.This().darkness();
                        if (!TextUtils.isEmpty(var5)) {
                            gotoo.this.What = switchh.This(VirtualVideo.getMediaInfo(var5, (VideoConfig) null));
                            if (gotoo.this.What > 10) {
                                gotoo.this.This(0, gotoo.this.What);
                            }
                        }
                    }
                }
            }

        }
    }

    public static class forr {
        public int This = 0;
        public String thing;
        public breakk of;
        public int darkness;
        public int I;
        public int acknowledge = 0;
        public boolean mine = false;
        public int status = 0;

        public forr() {
        }

        public String toString() {
            return "TreeNode [type=" + this.This + ", text=" + this.thing + ", childs=" + (null != this.of ? this.of.toString() : "null") + ", sectionPosition=" + this.darkness + ", listPosition=" + this.I + "]";
        }
    }
}
