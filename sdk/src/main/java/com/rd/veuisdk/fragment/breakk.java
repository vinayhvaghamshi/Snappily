package com.rd.veuisdk.fragment;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.rd.downfile.utils.DownLoadUtils;
import com.rd.downfile.utils.IDownFileListener;
import com.rd.http.MD5;
import com.rd.http.NameValuePair;
import com.rd.lib.utils.CoreUtils;
//import com.rd.lib.utils.//LogUtil;
import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.net.RdHttpClient;
import com.rd.vecore.RdVECore;
import com.rd.vecore.models.MVInfo;
import com.rd.veuisdk.R;
import com.rd.veuisdk.newww.AppConfig;
import com.rd.veuisdk.tryy;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.ifff.bytee;
import com.rd.veuisdk.model.elsee;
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
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class breakk extends forr {
    private String acknowledge;
    private boolean mine = true;
    private Context From;
    private tryy The;
    private finall Tempest;
    //    private final String V = "http://d.56show.com/filemanage/public/filemanage/file/appData";
    private boolean i = false;
    private HorizontalListViewFresco Though;
    private int thiss = 0;
    private iff be = null;
    private File madness;
    private ArrayList<Long> yet = null;
    private boolean there = false;
    private ArrayList<elsee> is = new ArrayList<>();
    private final int method = 51;
    private final int in = 53;
    private final int t = 59;
    private final int Hamlet = 54;
    private final int II = 55;
    private final int ii = 56;
    private final int What = -58;
    private Handler s = null;

    public breakk() {
    }

    @SuppressLint({"ValidFragment"})
    public breakk(boolean var1, String var2, boolean var3) {
        breakk.this.i = var1;
        if (TextUtils.isEmpty(var2)) {
//            breakk.this.acknowledge = "http://d.56show.com/filemanage/public/filemanage/file/appData";
            breakk.this.acknowledge = AppConfig.getMV_Prop_Short_Video_Url;
            breakk.this.i = false;
        } else {
            breakk.this.acknowledge = var2.trim();
        }

        breakk.this.mine = var3;
    }

    public void onAttach(Activity var1) {
        super.onAttach(var1);
        breakk.this.From = var1;
        breakk.this.The = (tryy) var1;
        breakk.this.Tempest = ((shortt) var1).What();
    }

    public void onCreate(Bundle var1) {
        super.onCreate(var1);
        breakk.this.This = breakk.this.getString(string.mv);
        breakk.this.thing = "MVFragment";
    }

    public View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
        breakk.this.I();
        breakk.this.This();
        breakk.this.of = var1.inflate(R.layout.fragment_video_short_mv, (ViewGroup) null);
        breakk.this.Though = (HorizontalListViewFresco) breakk.this.This(id.lvListView);
        breakk.this.Though.This(breakk.this.be);
        breakk.this.Though.thing(false);
        breakk.this.Though.This(true);
        breakk.this.thing();
        return breakk.this.of;
    }

    public void onDestroyView() {
        super.onDestroyView();
        if (null != breakk.this.yet) {
            DownLoadUtils.forceCancelAll();
            breakk.this.yet.clear();
        }

        if (null != breakk.this.s) {
            breakk.this.s.removeMessages(59);
            breakk.this.s.removeMessages(54);
            breakk.this.s.removeMessages(51);
            breakk.this.s.removeMessages(53);
            breakk.this.s.removeMessages(55);
            breakk.this.s.removeMessages(56);
            breakk.this.s.removeMessages(-58);
            breakk.this.s = null;
        }

        if (null != breakk.this.Though) {
            breakk.this.Though.thing();
            breakk.this.Though = null;
        }

        breakk.this.be = null;
    }

    public void onDestroy() {
        super.onDestroy();
        breakk.this.s = null;
        breakk.this.mine = true;
    }

    private void This(int var1, boolean var2) {
        boolean var3 = true;
        com.rd.veuisdk.elsee.This().This(var1);
        if (var1 >= 1) {
            int var4 = var1 - 1;
            if (var4 >= 0 && var4 < breakk.this.is.size()) {
                elsee var5 = (elsee) breakk.this.is.get(var4);
                if (breakk.this.Tempest.I() != var5.This()) {
                    if (var5.This() != -1) {
                        com.rd.veuisdk.elsee.This().thing(var5.thing());
                        com.rd.veuisdk.elsee.This().of(var5.V());
                        breakk.this.Tempest.darkness(var5.This());
                        breakk.this.The.thisss().setMV(var5.This());
                        breakk.this.thiss = var1;
                        breakk.this.Though.of(var1);
                    } else {
                        var3 = false;
                        if (CoreUtils.checkNetworkInfo(breakk.this.From) == 0) {
                            breakk.this.Though.This(breakk.this.thiss, true);
                            breakk.this.Though.thing(var1);
                            breakk.this.This(breakk.this.getString(string.please_open_wifi));
                        } else {
                            breakk.this.This(var1, var5);
                            breakk.this.Though.of(var1);
                        }
                    }
                }
            }
        } else {
            com.rd.veuisdk.elsee.This().thing(0);
            com.rd.veuisdk.elsee.This().of(0);
            breakk.this.Tempest.darkness(0);
            breakk.this.The.thisss().setMV(0);
            breakk.this.Though.of(var1);
        }

        if (breakk.this.mine) {
            breakk.this.mine = false;
        } else {
            if (var2) {
                breakk.this.The.of(false);
                if (var1 != 0) {
                    com.rd.veuisdk.elsee.This().i();
                }
            }

            if (var3) {
                breakk.this.The.This(false);
            } else {
                breakk.this.The.thing(0);
            }

            if (!breakk.this.The.I()) {
                breakk.this.The.This();
            }
        }

    }

    private void This() {
        breakk.this.be = new iff() {
            public void This(View var1, int var2, boolean var3) {
                breakk.this.This(var2, var3);
            }

            public boolean This(View var1, int var2) {
                return false;
            }
        };
    }

    private String This(elsee var1) {
        return importt.Tempest() + "/" + MD5.getMD5(var1.of()) + ".zip";
    }

    private void This(int var1, final elsee var2) {
        if (null == breakk.this.yet) {
            breakk.this.yet = new ArrayList<>();
        }

        if (!breakk.this.yet.contains((long) var1)) {
            DownLoadUtils var3 = new DownLoadUtils(breakk.this.getContext(), (long) var1, var2.of(), breakk.this.This(var2));
            var3.setConfig(0L, 50, 100);
            var3.DownFile(new IDownFileListener() {
                public void onProgress(long var1, int var3) {
                    if (breakk.this.I && null != breakk.this.s) {
                        breakk.this.s.obtainMessage(54, (int) var1, var3).sendToTarget();
                    }

                }

                public void Finished(long var1, String var3) {
//                    //LogUtil.i(breakk.this.thing, "Finished : " + var3);
                    if (breakk.this.I && null != breakk.this.s) {
                        try {
                            MVInfo var4 = RdVECore.registerMV(var3);
                            if (null != var4) {
                                var2.This(var4.getId());
                                var2.thing(switchh.This(var4.getHeadDuration()));
                                var2.of(switchh.This(var4.getLastDuration()));
                            }

                            var2.of(var3);
                            bytee.This().This(var2);
                            breakk.this.s.obtainMessage(56, (int) var1, 0).sendToTarget();
                        } catch (JSONException var5) {
                            var5.printStackTrace();
                        } catch (IOException var6) {
                            var6.printStackTrace();
                        }

                        breakk.this.yet.remove(var1);
                    }
                }

                public void Canceled(long var1) {
                    Log.e(breakk.this.thing, "Canceled: " + var1);
                    if (breakk.this.I && null != breakk.this.s) {
                        breakk.this.s.obtainMessage(-58, (int) var1, 0).sendToTarget();
                        breakk.this.yet.remove(var1);
                    }
                }
            });
            if (breakk.this.I && null != breakk.this.s) {
                breakk.this.yet.add((long) var1);
                breakk.this.s.obtainMessage(55, var1, 0).sendToTarget();
            }
        } else {
            Log.e(breakk.this.thing, "download " + var2.of() + "  is mDownloading");
        }
    }

    private void thing() {
        breakk.this.madness = breakk.this.From.getCacheDir();
        if (null != breakk.this.s) {
            breakk.this.s.obtainMessage(59).sendToTarget();
        }

        ThreadPoolUtils.execute(new Runnable() {
            public void run() {
                if (TextUtils.isEmpty(breakk.this.acknowledge)) {
                    Log.e(breakk.this.thing, "mv  config.getUrl()  is null");
                    if (null != breakk.this.s) {
                        breakk.this.s.obtainMessage(53).sendToTarget();
                    }
                } else {
                    if (breakk.this.i) {
                        breakk.this.of();
                    } else {
                        breakk.this.darkness();
                    }

                    if (breakk.this.I && null != breakk.this.s) {
                        breakk.this.s.obtainMessage(53).sendToTarget();
                    }
                }
            }
        });
    }

    private void of() {
        List<elsee> var1 = superr.This(breakk.this.getContext(), breakk.this.acknowledge, "mv");
        breakk.this.is.clear();
        if (null != var1) {
            breakk.this.This(var1);
        }
    }

    /**
     * @deprecated
     */
    @Deprecated
    private void darkness() {
        File var1 = new File(breakk.this.madness, MD5.getMD5("mv_data.json"));
        String var2;
        if (!breakk.this.there && CoreUtils.checkNetworkInfo(breakk.this.From) != 0) {

            var2 = RdHttpClient.PostJson(breakk.this.acknowledge, new NameValuePair[]{new NameValuePair("type", "android")});
            AppConfig.setGetMV_Prop_Short_Video_Url(breakk.this.acknowledge + "", var2.toString() + "");

            if (!TextUtils.isEmpty(var2)) {
                breakk.this.thing(var2);

                try {
                    String var3 = URLEncoder.encode(var2, "UTF-8");
                    voidd.writeText2File(var3, var1.getAbsolutePath());
                    breakk.this.there = true;
                } catch (UnsupportedEncodingException var5) {
                    var5.printStackTrace();
                }
            }
        }

        if (!breakk.this.there && null != var1 && var1.exists()) {
            var2 = voidd.readTxtFile(var1.getAbsolutePath());

            try {
                var2 = URLDecoder.decode(var2, "UTF-8");
                if (!TextUtils.isEmpty(var2)) {
                    breakk.this.thing(var2);
                }
            } catch (UnsupportedEncodingException var4) {
                var4.printStackTrace();
            }
        }
    }

    private void This(String var1) {
        returnn.This(breakk.this.From, "", var1, 0);
    }

    private void This(List<elsee> var1) {
        int var2 = var1.size();

        for (int var3 = 0; var3 < var2; ++var3) {
            elsee var4 = (elsee) var1.get(var3);
            String var5 = var4.of();
            String var6 = var4.darkness();
            String var7 = var4.acknowledge();
            long var8 = var4.mine();
            String var10 = "";
            elsee var11 = bytee.This().This(var5);
            boolean var12 = false;
            if (null != var11 && var8 != var11.mine()) {
                voidd.deleteAll(var11.From());
                var12 = true;
            }

            if (var12) {
                var11.This(-1);
                var11.thing(var7);
                var11.thing(0);
                var11.of(0);
                var11.of("");
                var11.This(var4.darkness());
                var11.This(var8);
                breakk.this.is.add(var11);
                bytee.This().This(var11);
            } else if (null != var11) {
                var11.This(var8);
                var10 = var11.From();
                if (!TextUtils.isEmpty(var10)) {
                    MVInfo var13 = null;

                    try {
                        var13 = RdVECore.registerMV(var10);
                        if (null != var13) {
                            var11.thing(switchh.This(var13.getHeadDuration()));
                            var11.of(switchh.This(var13.getLastDuration()));
                            var11.This(var13.getId());
                            var11.thing(var7);
                            breakk.this.is.add(var11);
                        } else {
                            breakk.this.is.add(new elsee(-1, var5, var7, var6, var10, var8));
                        }
                    } catch (IOException var15) {
                        var15.printStackTrace();
                        breakk.this.is.add(new elsee(-1, var5, var7, var6, var10, var8));
                    } catch (JSONException var16) {
                        var16.printStackTrace();
                        breakk.this.is.add(new elsee(-1, var5, var7, var6, var10, var8));
                    }
                } else {
                    breakk.this.is.add(new elsee(-1, var5, var7, var6, var10, var8));
                }
            } else {
                elsee var17 = new elsee(-1, var5, var7, var6, var10, var8);
                breakk.this.is.add(var17);
            }
        }
    }

    /**
     * @deprecated
     */
    @Deprecated
    private void thing(String var1) {
        ArrayList<elsee> var2 = breakk.this.of(var1);
        breakk.this.is.clear();
        if (null != var2) {
            breakk.this.This((List<elsee>) var2);
        }
    }

    /**
     * @deprecated
     */
    @Deprecated
    private ArrayList<elsee> of(String var1) {
        ArrayList<elsee> var2 = null;

        try {
            JSONObject var3 = new JSONObject(var1);
            JSONObject var4 = var3.optJSONObject("result");
            if (null != var4) {
                JSONArray var5 = var4.optJSONArray("mvlist");
                if (null == var5) {
                    var5 = var4.optJSONArray("data");
                }

                if (null != var5) {
                    int var6 = var5.length();
                    var2 = new ArrayList<>();

                    for (int var8 = 0; var8 < var6; ++var8) {
                        JSONObject var7 = var5.getJSONObject(var8);
                        if (null != var7) {
                            String var9 = var7.getString("url");
                            String var10 = var7.getString("name");
                            String var11 = var7.getString("img");
                            var2.add(new elsee(-1, var9, var11, var10, ""));
                        }
                    }
                }
            }
        } catch (JSONException var12) {
            var12.printStackTrace();
        }

        return var2;
    }

    @SuppressLint("HandlerLeak")
    private void I() {
        breakk.this.s = new Handler() {
            int This = 0;

            @SuppressLint("WrongConstant")
            public void handleMessage(Message var1) {
                int var2;
                switch (var1.what) {
                    case -58:
                        var2 = var1.arg1;
                        if (null != breakk.this.Though) {
                            breakk.this.Though.acknowledge(var2);
                        }
                        break;
                    case 51:
                        returnn.This(breakk.this.From.getApplicationContext(), string.prepareMV);
                        break;
                    case 53:
                        returnn.This();
                        var2 = breakk.this.is.size();
                        if (null != breakk.this.Though) {
                            int var3 = 0;
                            int var4 = breakk.this.Tempest.I();

                            for (int var5 = 0; var5 < var2; ++var5) {
                                elsee var6 = (elsee) breakk.this.is.get(var5);
                                breakk.this.Though.This(this.This, var6.acknowledge(), var6.darkness());
                                breakk.this.Though.thing(this.This, var6.This() != -1);
                                if (var4 == var6.This()) {
                                    var3 = this.This;
                                }

                                ++this.This;
                            }

                            breakk.this.Though.This(var3);
                            breakk.this.This(id.tvLoading).setVisibility(8);
                        }
                        break;
                    case 54:
                        var2 = var1.arg1;
                        if (null != breakk.this.Though) {
                            breakk.this.Though.This(var2, var1.arg2);
                        }
                        break;
                    case 55:
                        var2 = var1.arg1;
                        if (null != breakk.this.Though) {
                            breakk.this.Though.darkness(var2);
                        }
                        break;
                    case 56:
                        var2 = var1.arg1;
                        if (null != breakk.this.Though) {
                            breakk.this.Though.I(var2);
                            breakk.this.Though.This(var2);
                            breakk.this.This(var2, false);
                        }
                        break;
                    case 59:
                        if (null != breakk.this.Though) {
                            breakk.this.Though.This();
                            this.This = 0;
                            breakk.this.Though.This(this.This, R.drawable.none_filter_n, breakk.this.getString(string.none));
                            breakk.this.This(R.id.tvLoading).setVisibility(8);
                        }
                        ++this.This;
                }
            }
        };
    }
}
