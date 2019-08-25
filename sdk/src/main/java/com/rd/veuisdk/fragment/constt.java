package com.rd.veuisdk.fragment;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.SeekBar;
import android.widget.SeekBar.OnSeekBarChangeListener;

import com.rd.downfile.utils.DownLoadUtils;
import com.rd.downfile.utils.IDownListener;
import com.rd.http.MD5;
import com.rd.http.NameValuePair;
import com.rd.lib.utils.CoreUtils;
//import com.rd.lib.utils.//LogUtil;
import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.net.RdHttpClient;
import com.rd.vecore.Music;
import com.rd.vecore.VirtualVideo;
import com.rd.veuisdk.MoreMusicActivity;
import com.rd.veuisdk.R;
import com.rd.veuisdk.elsee;
import com.rd.veuisdk.newww.AppConfig;
import com.rd.veuisdk.tryy;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.model.AudioMusicInfo;
import com.rd.veuisdk.model.CloudAuthorizationInfo;
import com.rd.veuisdk.model.neww;
import com.rd.veuisdk.ui.HorizontalListViewFresco;
import com.rd.veuisdk.ui.HorizontalListViewFresco.iff;
import com.rd.veuisdk.utils.finall;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.shortt;
import com.rd.veuisdk.utils.superr;
import com.rd.veuisdk.utils.switchh;
import com.rd.veuisdk.utils.voidd;

import java.io.File;
import java.io.FilenameFilter;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class constt extends forr {
    private View acknowledge;
    private String mine;
    private boolean From = true;
    private tryy The;
    private int Tempest = 0;
    private float V;
    private String i = null;
    private CloudAuthorizationInfo Though = null;
    private boolean thiss = false;
    private SeekBar be;
    private int madness = 1;
    private constt.doo yet;
    private boolean there = true;
    private boolean is = false;
    private boolean method = false;
    private finall in;
    private HorizontalListViewFresco t;
    private int Hamlet = 0;
    private String II = "";
    private iff ii = null;
    private ArrayList<Long> What = null;
    private boolean s = false;
    private ArrayList<neww> a = new ArrayList();
    private final int name = 51;
    private final int That = 53;
    private final int which = 54;
    private final int we = 55;
    private final int call = 56;
    private final int rose = -58;
    private Handler By = null;
    private final int any = 510;

    public static constt This() {
        Bundle var0 = new Bundle();
        constt var1 = new constt();
        var1.setArguments(var0);
        return var1;
    }

    public constt() {
    }

    public void This(boolean var1, float var2, String var3, int var4, constt.doo var5, String var6, boolean var7, boolean var8, boolean var9, CloudAuthorizationInfo var10) {
        constt.this.method = var1;
        constt.this.V = var2;
        constt.this.yet = var5;
        constt.this.madness = var4;
        constt.this.there = var8;
        constt.this.is = var9;
        constt.this.mine = TextUtils.isEmpty(var3) ? "" : var3.trim();
        constt.this.thiss = var7;
        constt.this.i = TextUtils.isEmpty(var6) ? "" : var6.trim();
        constt.this.Though = var10;
    }

    public void onAttach(Activity var1) {
        super.onAttach(var1);
        constt.this.darkness = var1;
        constt.this.The = (tryy) var1;
        constt.this.in = ((shortt) var1).What();
        constt.this.Tempest = constt.this.in.acknowledge();
        constt.this.Hamlet = constt.this.Tempest;
    }

    private void This(boolean var1) {
        constt.this.The.This(var1);
        constt.this.The.thing(0);
        constt.this.The.This();
        constt.this.The.thisss().setOriginalMixFactor(constt.this.be.getProgress());
    }

    @SuppressLint("WrongConstant")
    public View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
        constt.this.of = var1.inflate(R.layout.music_fragment, (ViewGroup) null);
        constt.this.be = (SeekBar) constt.this.This(id.musicfactor);
        Music var4 = elsee.This().Though();
        if (var4 == null) {
            constt.this.Hamlet = 1;
        }

        constt.this.II = constt.this.in.mine();
        constt.this.be.setProgress(100 - constt.this.in.From());
        constt.this.be.setOnSeekBarChangeListener(new OnSeekBarChangeListener() {
            Music This;
            int thing;

            {
                this.thing = constt.this.in.The();
            }

            public void onStopTrackingTouch(SeekBar var1) {
                if (null != this.This) {
                    int var2 = 100 - constt.this.be.getProgress();
                    constt.this.in.I(var2);
                    if (constt.this.in.acknowledge() != 1 && constt.this.be.isEnabled()) {
                        this.thing = constt.this.be.getProgress();
                    }

                    this.This.setMixFactor(var2);
                }

                constt.this.The.thisss().setOriginalMixFactor(constt.this.be.getProgress());
            }

            public void onStartTrackingTouch(SeekBar var1) {
                this.This = elsee.This().Though();
            }

            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                if (null != this.This) {
                    int var4 = 100 - var2;
                    constt.this.in.I(var4);
                    this.This.setMixFactor(var4);
                }

                constt.this.The.thisss().setOriginalMixFactor(var2);
            }
        });
        constt.this.acknowledge = constt.this.This(id.btnVoice2);
        if (constt.this.is) {
            constt.this.acknowledge.setVisibility(8);
        } else if (constt.this.madness == 2) {
            constt.this.acknowledge.setVisibility(0);
            constt.this.acknowledge.setOnClickListener(new OnClickListener() {
                public void onClick(View var1) {
                    if (null != constt.this.yet) {
                        constt.this.yet.This(var1);
                    }

                }
            });
        } else {
            constt.this.acknowledge.setVisibility(8);
        }

        constt.this.Tempest();
        constt.this.thing();
        constt.this.t = (HorizontalListViewFresco) constt.this.This(R.id.lvListView);
        constt.this.t.darkness();
        constt.this.t.This(constt.this.ii);
        constt.this.t.This(true);
        constt.this.t.thing(true);
        constt.this.acknowledge();
        return constt.this.of;
    }

    public void onActivityResult(int var1, int var2, Intent var3) {
        super.onActivityResult(var1, var2, var3);
        if (var1 == 1000) {
            constt.this.I();
            if (var2 == -1) {
                AudioMusicInfo var4 = (AudioMusicInfo) var3.getParcelableExtra("musicinfo.....");
                boolean var5 = constt.this.The.yet();
                if (!var5) {
                    constt.this.be.setEnabled(true);
                }

                int var6 = constt.this.be.getProgress();
                if (var6 > 50) {
                    constt.this.be.setProgress(50);
                    constt.this.The.thisss().setOriginalMixFactor(constt.this.be.getProgress());
                    constt.this.in.I(100 - constt.this.be.getProgress());
                }

                constt.this.II = var4.thing();
                constt.this.t.This(constt.this.II);
                /*if (constt.this.Tempest == 2) {
                    constt.this.t.This(3, constt.this.getString(string.music_yun));
                } else */

                if (constt.this.Tempest == 3) {
                    constt.this.t.This(2, constt.this.getString(string.local));
                }

                constt.this.in.This(constt.this.Tempest, constt.this.II);
                constt.this.Hamlet = constt.this.Tempest;
                com.rd.veuisdk.ifff.neww.This().This(var4.This(), constt.this.II, (long) var4.I());
                Music var7 = VirtualVideo.createMusic(var4.This());
                var7.setTimeRange(switchh.This(var4.of()), switchh.This(var4.darkness()));
                var7.setMixFactor(constt.this.in.From());
                constt.this.This(var7, false);
            } else if (constt.this.Hamlet != 0) {
                if (constt.this.Hamlet != constt.this.Tempest) {
                    constt.this.t.This(constt.this.Hamlet, false);
                }

                constt.this.Hamlet = constt.this.Tempest;
                constt.this.The.This(false);
                constt.this.The.thing(0);
                constt.this.The.This();
            }

            constt.this.be.setProgress(100 - constt.this.in.From());
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
        if (null != constt.this.What) {
            DownLoadUtils.forceCancelAll();
            constt.this.What.clear();
        }

        if (null != constt.this.t) {
            constt.this.t.thing();
        }

        constt.this.By = null;
        constt.this.ii = null;
        constt.this.of = null;
    }

    public void onDestroy() {
        super.onDestroy();
        constt.this.From = true;
        constt.this.t = null;
    }

    private void thing() {
        constt.this.ii = new iff() {
            public void This(View var1, int var2, boolean var3) {
                constt.this.This(var2, var3);
            }

            public boolean This(View var1, int var2) {
                return false;
            }
        };
    }

    private void of() {
        com.rd.veuisdk.ifff.neww.This().This(constt.this.darkness);
        MoreMusicActivity.This(constt.this.getActivity(), 1000);
    }

    private void darkness() {
        com.rd.veuisdk.ifff.neww.This().This(constt.this.darkness);
        MoreMusicActivity.This(constt.this.getActivity(), constt.this.thiss, constt.this.i, constt.this.Though);
    }

    private void This(Music var1, boolean var2) {
        constt.this.The.of(true);

        try {
            if (constt.this.V > 0.0F) {
                var1.setFadeInOut(constt.this.V, constt.this.V);
            } else {
                var1.setFadeInOut(switchh.This(800), switchh.This(800));
            }

            elsee.This().This(var1);
        } catch (Exception var4) {
            var4.printStackTrace();
            Log.e("onclick", "audio not exists");
        }

        constt.this.This(var2);
    }

    private void This(int var1, boolean var2) {
        constt.this.Tempest = var1;
        constt.this.be.setEnabled(true);
        boolean var3;
        int var9;
        if (var1 == 0) {
            if (var2) {
                var3 = constt.this.The.yet();
                constt.this.t.This(var1, var3 ? R.drawable.video_origin_n : R.drawable.video_origin_p, var3 ? string.video_voice_n : string.video_voice_p);
                boolean var4 = true;
                if (var3) {
                    var9 = 100 - constt.this.in.From();
                    if (null != constt.this.be) {
                        if (constt.this.in.acknowledge() == 1) {
                            constt.this.be.setProgress(100);
                        } else {
                            constt.this.be.setProgress(constt.this.in.The());
                        }

                        constt.this.be.setEnabled(true);
                    }
                } else {
                    constt.this.in.I(100);
                    var9 = constt.this.in.From();
                    if (null != constt.this.be) {
                        constt.this.be.setProgress(0);
                        constt.this.be.setEnabled(false);
                    }
                }

                Music var5 = elsee.This().Though();
                if (null != var5) {
                    var5.setMixFactor(var9);
                } else if (null != constt.this.be) {
                    constt.this.be.setEnabled(false);
                }

                if (null != constt.this.yet) {
                    constt.this.yet.This(var3);
                }
            }
        } else if (var1 == 1) {
            constt.this.in.This(var1, "");
            if (var2) {
                try {
                    constt.this.t.This(2, constt.this.getString(string.local));
                    //constt.this.t.This(3, constt.this.getString(string.music_yun));
                } catch (Exception var7) {
                    var7.printStackTrace();
                }

                var3 = constt.this.The.yet();
                var9 = var3 ? 100 : 0;
                constt.this.in.I(var9);
                constt.this.be.setProgress(100 - var9);
                elsee.This().i();
                constt.this.This(true);
                constt.this.t.of(var1);
                if (constt.this.From) {
                    constt.this.From = false;
                }
            }

            constt.this.be.setEnabled(false);
            constt.this.Hamlet = var1;
        } else if (var1 == 2) {
            if (var2) {
                constt.this.of();
            }
        /*} else if (var1 == 3) {
            if (var2) {
                constt.this.darkness();
            }*/
        } else if (var2) {
            constt.this.I();
            neww var8 = (neww) constt.this.a.get(var1 - 3);
            if (var8.Tempest()) {
                try {
                    constt.this.t.This(2, constt.this.getString(string.local));
                    //constt.this.t.This(3, constt.this.getString(string.music_yun));
                } catch (Exception var6) {
                    var6.printStackTrace();
                }

                constt.this.in.This(var1, var8.darkness());
                if (null != constt.this.yet) {
                    Music var10 = VirtualVideo.createMusic(var8.From());
                    var10.setMixFactor(100 - constt.this.in.The());
                    constt.this.This(var10, true);
                }

                constt.this.Hamlet = var1;
            } else if (CoreUtils.checkNetworkInfo(constt.this.darkness) == 0) {
                constt.this.t.thing(var1);
                constt.this.t.This(constt.this.Hamlet, true);
                constt.this.This(constt.this.getString(string.please_open_wifi));
            } else {
                constt.this.This(var1, var8);
            }
        }

    }

    private void I() {
        boolean var1 = constt.this.The.yet();
        if (var1) {
            if (null != constt.this.be) {
                constt.this.be.setEnabled(false);
            }
        } else if (null != constt.this.be) {
            constt.this.be.setEnabled(true);
            constt.this.be.setProgress(constt.this.in.The());
        }

    }

    private void This(int var1, neww var2) {
        if (null == constt.this.What) {
            constt.this.What = new ArrayList();
        }

        if (!constt.this.What.contains((long) var1)) {
            String var3 = var2.From();
            DownLoadUtils var4 = new DownLoadUtils(constt.this.getContext(), (long) var1, var2.of(), var3);
            var4.setConfig(0L, 50, 100);
            var4.DownFile(new IDownListener() {
                public void onFailed(long var1, int var3) {
                    Log.e(constt.this.thing, "onFailed: " + var1 + ">>" + var3);
                    if (constt.this.I && null != constt.this.By) {
                        constt.this.By.obtainMessage(-58, (int) var1, 0).sendToTarget();
                    }

                    if (null != constt.this.What) {
                        constt.this.What.remove(var1);
                    }

                }

                public void onProgress(long var1, int var3) {
                    if (null != constt.this.By) {
                        constt.this.By.obtainMessage(54, (int) var1, var3).sendToTarget();
                    }

                }

                public void Finished(long var1, String var3) {
                    //LogUtil.i(constt.this.thing, "Finished : " + var1 + " >" + var3);
                    if (constt.this.I && null != constt.this.By) {
                        constt.this.By.obtainMessage(56, (int) var1, 0).sendToTarget();
                    }

                    if (null != constt.this.What) {
                        constt.this.What.remove(var1);
                    }

                }

                public void Canceled(long var1) {
                    Log.e(constt.this.thing, "Canceled: " + var1);
                    if (constt.this.I && null != constt.this.By) {
                        constt.this.By.obtainMessage(-58, (int) var1, 0).sendToTarget();
                    }

                    if (null != constt.this.What) {
                        constt.this.What.remove(var1);
                    }

                }
            });
            constt.this.What.add((long) var1);
            if (constt.this.I && null != constt.this.By) {
                constt.this.By.obtainMessage(55, var1, 0).sendToTarget();
            }
        } else {
            Log.e(constt.this.thing, "download " + var2.of() + "  is downloading");
        }

    }

    private void acknowledge() {
        if (null != constt.this.By) {
            constt.this.By.obtainMessage(510).sendToTarget();
        }

        ThreadPoolUtils.execute(new Runnable() {
            public void run() {
                if (constt.this.method) {
                    constt.this.mine();
                } else {
                    constt.this.The();
                }

                if (null != constt.this.By) {
                    constt.this.By.obtainMessage(53).sendToTarget();
                }

            }
        });
    }

    private void mine() {
        if (TextUtils.isEmpty(constt.this.mine)) {
            Log.i(constt.this.thing, "mMusicUrl is null " + constt.this.method);
        } else {
            File var1 = constt.this.darkness.getCacheDir();
            File var2 = new File(var1, MD5.getMD5("rd_new_bgMusic.url"));
            if (!constt.this.s) {
                int var3 = CoreUtils.checkNetworkInfo(constt.this.darkness);
                String var4;
                if (var3 == 0) {
                    var4 = null;
                    if (null != var2 && var2.exists() && !TextUtils.isEmpty(var4 = voidd.readTxtFile(var2.getAbsolutePath()))) {
                        try {
                            var4 = URLDecoder.decode(var4, "UTF-8");
                            if (!TextUtils.isEmpty(var4)) {
                                constt.this.of(var4);
                            }
                        } catch (UnsupportedEncodingException var7) {
                            var7.printStackTrace();
                        }
                    } else {
                        constt.this.This(constt.this.getString(string.please_open_wifi));
                    }
                } else {
                    var4 = superr.This(constt.this.mine, "bk_music");
                    if (!TextUtils.isEmpty(var4)) {
                        constt.this.of(var4);

                        try {
                            String var5 = URLEncoder.encode(var4, "UTF-8");
                            voidd.writeText2File(var5, var2.getAbsolutePath());
                            constt.this.s = true;
                        } catch (UnsupportedEncodingException var6) {
                            var6.printStackTrace();
                        }
                    }
                }
            }
        }

    }

    /**
     * @deprecated
     */
    @Deprecated
    private void The() {
        if (TextUtils.isEmpty(constt.this.mine)) {
            Log.i(constt.this.thing, "mMusicUrl is null");
        } else {
            File var1 = constt.this.darkness.getCacheDir();
            File var2 = new File(var1, MD5.getMD5("music_data.json"));
            if (!constt.this.s) {
                int var3 = CoreUtils.checkNetworkInfo(constt.this.darkness);
                String var4;
                if (var3 == 0) {
                    var4 = null;
                    if (null != var2 && var2.exists() && !TextUtils.isEmpty(var4 = voidd.readTxtFile(var2.getAbsolutePath()))) {
                        try {
                            var4 = URLDecoder.decode(var4, "UTF-8");
                            if (!TextUtils.isEmpty(var4)) {
                                constt.this.thing(var4);
                            }
                        } catch (UnsupportedEncodingException var7) {
                            var7.printStackTrace();
                        }
                    } else {
                        constt.this.This(constt.this.getString(string.please_open_wifi));
                    }
                } else {
                    var4 = RdHttpClient.PostJson(constt.this.mine, new NameValuePair[]{new NameValuePair("type", "android")});
                    AppConfig.setGetBgMusic_Music_Url(constt.this.mine + "", var4.toString() + "");

                    if (!TextUtils.isEmpty(var4)) {
                        constt.this.thing(var4);

                        try {
                            String var5 = URLEncoder.encode(var4, "UTF-8");
                            voidd.writeText2File(var5, var2.getAbsolutePath());
                            constt.this.s = true;
                        } catch (UnsupportedEncodingException var6) {
                            var6.printStackTrace();
                        }
                    }
                }
            }
        }

    }

    private void This(String var1) {
        returnn.This(constt.this.darkness, "", var1, 0);
    }

    private void thing(String var1) {
        try {
            JSONObject var2 = new JSONObject(var1);
            JSONObject var3 = var2.optJSONObject("result");
            if (null != var3) {
                JSONArray var4 = var3.optJSONArray("bgmusic");
                if (null != var4) {
                    int var5 = var4.length();
                    constt.this.a.clear();

                    for (int var7 = 0; var7 < var5; ++var7) {
                        JSONObject var6 = var4.getJSONObject(var7);
                        if (null != var6) {
                            String var8 = var6.getString("url");
                            String var9 = var6.getString("name");
                            String var10 = (importt.Though() + "/" + MD5.getMD5(var8) + ".mp3").trim();
                            constt.this.a.add(new neww(var9, var8, var6.getString("icon"), var10, 0L));
                        }
                    }
                }
            }
        } catch (JSONException var11) {
            var11.printStackTrace();
        }

    }

    private void of(String var1) {
        try {
            JSONObject var2 = new JSONObject(var1);
            if (null != var2 && var2.optInt("code", -1) == 0) {
                JSONArray var3 = var2.optJSONArray("data");
                if (null != var3) {
                    int var4 = var3.length();
                    constt.this.a.clear();
                    String[] var6 = (new File(importt.Though())).list(new FilenameFilter() {
                        public boolean accept(File var1, String var2) {
                            return var2.endsWith(".mp3");
                        }
                    });

                    for (int var7 = 0; var7 < var4; ++var7) {
                        JSONObject var5 = var3.getJSONObject(var7);
                        if (null != var5) {
                            String var8 = var5.getString("file");
                            String var9 = var5.getString("name");
                            long var10 = var5.optLong("updatetime");
                            String var12 = MD5.getMD5(var8) + "_";
                            constt.this.This(var12, var6, var10);
                            String var13 = (importt.Though() + "/" + var12 + var10 + ".mp3").trim();
                            constt.this.a.add(new neww(var9, var8, var5.getString("cover"), var13, var10));
                        }
                    }
                }
            }
        } catch (JSONException var14) {
            var14.printStackTrace();
        }

    }

    private void Tempest() {
        constt.this.By = new Handler(Looper.getMainLooper()) {
            int This = 0;

            public void handleMessage(Message var1) {
                int var5;
                switch (var1.what) {
                    case -58:
                        var5 = var1.arg1;
                        if (null != constt.this.t) {
                            if (constt.this.I) {
                                constt.this.This(constt.this.getString(string.please_open_wifi));
                            }

                            constt.this.t.mine(var5);
                            constt.this.t.This(constt.this.Hamlet, true);
                        }
                        break;
                    case 51:
                        returnn.This(constt.this.darkness.getApplicationContext(), string.isloading);
                        break;
                    case 53:
                        returnn.This();
                        if (null != constt.this.t) {
                            var5 = constt.this.a.size();

                            for (int var3 = 0; var3 < var5; ++var3) {
                                neww var4 = (neww) constt.this.a.get(var3);
                                constt.this.t.This(this.This, var4.acknowledge(), var4.darkness());
                                constt.this.t.thing(this.This, var4.Tempest());
                                ++this.This;
                            }

                            Music var6 = elsee.This().Though();
                            if (null == var6) {
                                constt.this.Hamlet = 1;
                            }

                            constt.this.t.This(constt.this.Hamlet, constt.this.Hamlet > 3);
                            if ((constt.this.Hamlet == 2 || constt.this.Hamlet == 3) && !TextUtils.isEmpty(constt.this.II)) {
                                constt.this.t.This(constt.this.II);
                            }
                        }
                        break;
                    case 54:
                        var5 = var1.arg1;
                        if (null != constt.this.t) {
                            constt.this.t.This(var5, var1.arg2);
                        }
                        break;
                    case 55:
                        var5 = var1.arg1;
                        if (null != constt.this.t) {
                            constt.this.t.darkness(var5);
                        }
                        break;
                    case 56:
                        var5 = var1.arg1;
                        if (null != constt.this.t) {
                            constt.this.t.I(var5);
                            if (constt.this.in.acknowledge() == var5) {
                                constt.this.t.thing(var5);
                            } else {
                                constt.this.t.This(var5, true);
                            }
                        }
                        break;
                    case 510:
                        if (null != constt.this.t) {
                            constt.this.t.This();
                            this.This = 0;
                            boolean var2 = constt.this.The.yet();
                            if (var2) {
                                constt.this.t.This(this.This, drawable.video_origin_p, constt.this.getString(string.video_voice_p));
                            } else {
                                constt.this.t.This(this.This, drawable.video_origin_n, constt.this.getString(string.video_voice_n));
                            }

                            ++this.This;
                            constt.this.t.This(this.This, drawable.music_none, constt.this.getString(string.music_none));
                            ++this.This;
                            if (constt.this.there) {
                                constt.this.t.This(this.This, R.drawable.music_local, constt.this.getString(string.local));
                            }

                            /*++this.This;
                            if (!TextUtils.isEmpty(constt.this.i)) {
                                constt.this.t.This(this.This, R.drawable.music_yun, constt.this.getString(string.music_yun));
                            }*/

                            ++this.This;
                        }
                }

            }
        };
    }

    private boolean This(String var1, String[] var2, long var3) {
        boolean var5 = false;
        if (null != var2) {
            int var6 = var2.length;

            for (int var7 = 0; var7 < var6; ++var7) {
                String var8 = var2[var7];
                if (var8.contains(var1)) {
                    if (!var8.contains(Long.toString(var3))) {
                        var5 = true;
                        voidd.deleteAll(var8);
                    }
                    break;
                }
            }
        }

        return var5;
    }

    public interface doo {
        void This(boolean var1);

        void This(View var1);
    }
}
