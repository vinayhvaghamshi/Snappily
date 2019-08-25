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
import com.rd.lib.utils.CoreUtils;
//import com.rd.lib.utils.//LogUtil;
import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.vecore.RdVECore;
import com.rd.vecore.models.MVInfo;
import com.rd.veuisdk.R;
import com.rd.veuisdk.tryy;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.ae.model.AETemplateInfo;
import com.rd.veuisdk.ifff.bytee;
import com.rd.veuisdk.model.elsee;
import com.rd.veuisdk.ui.HorizontalListViewFresco;
import com.rd.veuisdk.ui.HorizontalListViewFresco.iff;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.superr;
import com.rd.veuisdk.utils.switchh;
import com.rd.veuisdk.utils.voidd;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class doo extends forr {
    private String acknowledge;
    private boolean mine = true;
    private boolean From = false;
    private boolean The = true;
    private final String Tempest = "http://d.56show.com/filemanage2/public/filemanage/file/appData";
    private Context V;
    private tryy i;
    private int Though = 0;
    private HorizontalListViewFresco thiss;
    private List<MVInfo> be = new ArrayList();
    private List<AETemplateInfo> madness = new ArrayList();
    private int yet = 0;
    private int there = 0;
    private iff is = null;
    private File method;
    private ArrayList<Long> in = null;
    private boolean t = false;
    private ArrayList<elsee> Hamlet = new ArrayList();
    private final int II = 51;
    private final int ii = 53;
    private final int What = 59;
    private final int s = 54;
    private final int a = 55;
    private final int name = 56;
    private final int That = -58;
    private final int which = 60;
    private Handler we = null;

    public doo() {
    }

    @SuppressLint({"ValidFragment"})
    public doo(String var1, boolean var2, boolean var3) {
        if (TextUtils.isEmpty(var1)) {
            doo.this.acknowledge = "http://d.56show.com/filemanage2/public/filemanage/file/appData";
        } else {
            doo.this.acknowledge = var1.trim();
        }

        doo.this.mine = var2;
        doo.this.The = var3;
    }

    public void onAttach(Activity var1) {
        super.onAttach(var1);
        doo.this.V = var1;
        doo.this.i = (tryy) var1;
    }

    public void onCreate(Bundle var1) {
        super.onCreate(var1);
        doo.this.This = doo.this.getString(string.mv);
        doo.this.thing = "AEFragment";
        doo.this.Though = com.rd.veuisdk.elsee.This().thing();
    }

    public View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
        doo.this.The();
        doo.this.I();
        doo.this.of = var1.inflate(layout.fragment_video_short_mv, (ViewGroup) null);
        doo.this.thiss = (HorizontalListViewFresco) doo.this.This(id.lvListView);
        doo.this.thiss.This(doo.this.is);
        doo.this.thiss.thing(false);
        doo.this.thiss.This(true);
        if (doo.this.From) {
            ThreadPoolUtils.executeEx(new Runnable() {
                public void run() {
                    if (doo.this.The) {
                        doo.this.of();
                    } else {
                        doo.this.darkness();
                    }

                    doo.this.we.obtainMessage(60).sendToTarget();
                }
            });
        } else {
            doo.this.acknowledge();
        }

        return doo.this.of;
    }

    @SuppressLint("WrongConstant")
    private void This() {
        int var1 = 0;
        doo.this.thiss.This(var1, R.drawable.none_filter_n, doo.this.getString(string.none));
        Iterator var2 = doo.this.be.iterator();

        while (var2.hasNext()) {
            MVInfo var3 = (MVInfo) var2.next();
            ++var1;
            doo.this.thiss.This(var1, var3.getIcon(), var3.getName());
        }

        doo.this.This(id.tvLoading).setVisibility(8);
    }

    @SuppressLint("WrongConstant")
    private void thing() {
        int var1 = 0;
        doo.this.thiss.This(var1, drawable.none_filter_n, doo.this.getString(string.none));
        Iterator var2 = doo.this.madness.iterator();

        while (var2.hasNext()) {
            AETemplateInfo var3 = (AETemplateInfo) var2.next();
            ++var1;
            doo.this.thiss.This(var1, drawable.none_filter_n, "num:" + var1);
        }

        doo.this.This(id.tvLoading).setVisibility(8);
    }

    private void of() {
        try {
            String var1;
            if (doo.this.The) {
                var1 = "ae";
            } else {
                var1 = "mv";
            }

            String[] var2 = doo.this.getContext().getAssets().list(var1);
            String[] var3 = var2;
            int var4 = var2.length;

            for (int var5 = 0; var5 < var4; ++var5) {
                String var6 = var3[var5];
                if (var6.contains("zip")) {
                    String var7 = importt.thing("asset", var6);
                    CoreUtils.assetRes2File(doo.this.getContext().getAssets(), var1 + "/" + var6, var7);
                    doo.this.madness.add(com.rd.veuisdk.ae.doo.This(var7));
                }
            }
        } catch (IOException var8) {
            var8.printStackTrace();
        } catch (JSONException var9) {
            var9.printStackTrace();
        }

    }

    private void darkness() {
        doo.this.be.clear();

        try {
            String var2 = "mv";
            String[] var1 = doo.this.getContext().getAssets().list(var2);
            String[] var3 = var1;
            int var4 = var1.length;

            for (int var5 = 0; var5 < var4; ++var5) {
                String var6 = var3[var5];
                if (var6.contains("zip")) {
                    String var7 = importt.thing("asset", var6);
                    CoreUtils.assetRes2File(doo.this.getContext().getAssets(), var2 + "/" + var6, var7);
                    doo.this.be.add(RdVECore.registerMV(var7));
                }
            }
        } catch (IOException var8) {
            var8.printStackTrace();
        } catch (JSONException var9) {
            var9.printStackTrace();
        }

    }

    public void onDestroyView() {
        super.onDestroyView();
        if (null != doo.this.in) {
            DownLoadUtils.forceCancelAll();
            doo.this.in.clear();
        }

        if (null != doo.this.we) {
            doo.this.we.removeMessages(59);
            doo.this.we.removeMessages(54);
            doo.this.we.removeMessages(51);
            doo.this.we.removeMessages(53);
            doo.this.we.removeMessages(55);
            doo.this.we.removeMessages(56);
            doo.this.we.removeMessages(-58);
            doo.this.we = null;
        }

        if (null != doo.this.thiss) {
            doo.this.thiss.thing();
            doo.this.thiss = null;
        }

        doo.this.is = null;
    }

    public void onDestroy() {
        super.onDestroy();
        doo.this.we = null;
        doo.this.mine = true;
    }

    private void This(int var1, boolean var2) {
        if (doo.this.From) {
            if (doo.this.The) {
                if (var1 == 0) {
                    doo.this.i.This((AETemplateInfo) null);
                } else {
                    doo.this.i.This((AETemplateInfo) doo.this.madness.get(var1 - 1));
                }
            } else {
                doo.this.thiss.of(var1);
                if (var1 == 0) {
                    doo.this.i.of(0);
                } else {
                    doo.this.i.of(((MVInfo) doo.this.be.get(var1 - 1)).getId());
                }

                doo.this.i.This(false);
            }
        } else if (doo.this.The) {
            doo.this.Though = var1;
            if (var1 >= 1) {
                AETemplateInfo var3 = (AETemplateInfo) doo.this.madness.get(var1 - 1);
                if (!TextUtils.isEmpty(var3.i())) {
                    doo.this.i.This((AETemplateInfo) doo.this.madness.get(var1 - 1));
                    doo.this.there = var1;
                    doo.this.thiss.of(var1);
                } else if (CoreUtils.checkNetworkInfo(doo.this.V) == 0) {
                    doo.this.thiss.This(doo.this.there, true);
                    doo.this.thiss.thing(var1);
                    doo.this.thing(doo.this.getString(string.please_open_wifi));
                } else {
                    doo.this.yet = 0;
                    doo.this.This(var1, var3.From());
                    doo.this.thiss.of(var1);
                }
            } else {
                doo.this.i.This((AETemplateInfo) null);
                doo.this.thiss.of(var1);
            }
        } else {
            boolean var5 = true;
            doo.this.Though = var1;
            com.rd.veuisdk.elsee.This().This(doo.this.Though);
            if (var1 >= 1) {
                elsee var4 = (elsee) doo.this.Hamlet.get(var1 - 1);
                if (doo.this.yet != var4.This()) {
                    if (var4.This() != -1) {
                        doo.this.yet = var4.This();
                        com.rd.veuisdk.elsee.This().thing(var4.thing());
                        com.rd.veuisdk.elsee.This().of(var4.V());
                        doo.this.i.thisss().setMV(doo.this.yet);
                        doo.this.there = var1;
                        doo.this.thiss.of(var1);
                    } else {
                        var5 = false;
                        if (CoreUtils.checkNetworkInfo(doo.this.V) == 0) {
                            doo.this.thiss.This(doo.this.there, true);
                            doo.this.thiss.thing(var1);
                            doo.this.thing(doo.this.getString(string.please_open_wifi));
                        } else {
                            doo.this.yet = 0;
                            doo.this.This(var1, var4);
                            doo.this.thiss.of(var1);
                        }
                    }
                }
            } else {
                com.rd.veuisdk.elsee.This().thing(0);
                com.rd.veuisdk.elsee.This().of(0);
                doo.this.yet = 0;
                doo.this.i.thisss().setMV(0);
                doo.this.thiss.of(var1);
            }

            if (doo.this.mine) {
                doo.this.mine = false;
            } else {
                if (var2) {
                    doo.this.i.of(false);
                    if (var1 != 0) {
                        com.rd.veuisdk.elsee.This().i();
                    }
                }

                if (var5) {
                    doo.this.i.of(doo.this.yet);
                    doo.this.i.This(false);
                } else {
                    doo.this.i.thing(0);
                }

                if (!doo.this.i.I()) {
                    doo.this.i.This();
                }
            }
        }

    }

    private void I() {
        doo.this.is = new iff() {
            public void This(View var1, int var2, boolean var3) {
                doo.this.This(var2, var3);
            }

            public boolean This(View var1, int var2) {
                return false;
            }
        };
    }

    private String This(elsee var1) {
        return importt.Tempest() + "/" + MD5.getMD5(var1.of()) + ".zip";
    }

    public String This(String var1) {
        return importt.V() + "/" + MD5.getMD5(var1) + ".zip";
    }

    private void This(int var1, String var2) {
        if (null == doo.this.in) {
            doo.this.in = new ArrayList();
        }

        if (!doo.this.in.contains((long) var1)) {
            DownLoadUtils var3 = new DownLoadUtils(doo.this.getContext(), (long) var1, var2, doo.this.This(var2));
            var3.setConfig(0L, 50, 100);
            var3.DownFile(new IDownFileListener() {
                public void onProgress(long var1, int var3) {
                    if (doo.this.I && null != doo.this.we) {
                        doo.this.we.obtainMessage(54, (int) var1, var3).sendToTarget();
                    }

                }

                public void Finished(long var1, String var3) {
                    //LogUtil.i(doo.this.thing, "Finished : " + var3);
                    if (doo.this.I && null != doo.this.we) {
                        try {
                            doo.this.madness.set(doo.this.Though - 1, com.rd.veuisdk.ae.doo.This(var3));
                            doo.this.we.obtainMessage(56, (int) var1, 0).sendToTarget();
                        } catch (JSONException var5) {
                            var5.printStackTrace();
                        } catch (IOException var6) {
                            var6.printStackTrace();
                        }

                        doo.this.in.remove(var1);
                    }

                }

                public void Canceled(long var1) {
                    Log.e(doo.this.thing, "Canceled: " + var1);
                    if (doo.this.I && null != doo.this.we) {
                        doo.this.we.obtainMessage(-58, (int) var1, 0).sendToTarget();
                        doo.this.in.remove(var1);
                    }

                }
            });
            if (doo.this.I && null != doo.this.we) {
                doo.this.in.add((long) var1);
                doo.this.we.obtainMessage(55, var1, 0).sendToTarget();
            }
        } else {
            Log.e(doo.this.thing, "download " + var2 + "  is mDownloading");
        }

    }

    private void This(int var1, final elsee var2) {
        if (null == doo.this.in) {
            doo.this.in = new ArrayList();
        }

        if (!doo.this.in.contains((long) var1)) {
            DownLoadUtils var3 = new DownLoadUtils(doo.this.getContext(), (long) var1, var2.of(), doo.this.This(var2));
            var3.setConfig(0L, 50, 100);
            var3.DownFile(new IDownFileListener() {
                public void onProgress(long var1, int var3) {
                    if (doo.this.I && null != doo.this.we) {
                        doo.this.we.obtainMessage(54, (int) var1, var3).sendToTarget();
                    }

                }

                public void Finished(long var1, String var3) {
                    //LogUtil.i(doo.this.thing, "Finished : " + var3);
                    if (doo.this.I && null != doo.this.we) {
                        try {
                            MVInfo var4 = RdVECore.registerMV(var3);
                            if (null != var4) {
                                var2.This(var4.getId());
                                var2.thing(switchh.This(var4.getHeadDuration()));
                                var2.of(switchh.This(var4.getLastDuration()));
                            }

                            var2.of(var3);
                            bytee.This().This(var2);
                            doo.this.we.obtainMessage(56, (int) var1, 0).sendToTarget();
                        } catch (JSONException var5) {
                            var5.printStackTrace();
                        } catch (IOException var6) {
                            var6.printStackTrace();
                        }

                        doo.this.in.remove(var1);
                    }

                }

                public void Canceled(long var1) {
                    Log.e(doo.this.thing, "Canceled: " + var1);
                    if (doo.this.I && null != doo.this.we) {
                        doo.this.we.obtainMessage(-58, (int) var1, 0).sendToTarget();
                        doo.this.in.remove(var1);
                    }

                }
            });
            if (doo.this.I && null != doo.this.we) {
                doo.this.in.add((long) var1);
                doo.this.we.obtainMessage(55, var1, 0).sendToTarget();
            }
        } else {
            Log.e(doo.this.thing, "download " + var2.of() + "  is mDownloading");
        }

    }

    private void acknowledge() {
        doo.this.method = doo.this.V.getCacheDir();
        if (null != doo.this.we) {
            doo.this.we.obtainMessage(59).sendToTarget();
        }

        ThreadPoolUtils.execute(new Runnable() {
            public void run() {
                if (TextUtils.isEmpty(doo.this.acknowledge)) {
                    Log.e(doo.this.thing, "mv  config.getUrl()  is null");
                    if (null != doo.this.we) {
                        doo.this.we.obtainMessage(53).sendToTarget();
                    }
                } else {
                    doo.this.mine();
                    if (doo.this.I && null != doo.this.we) {
                        doo.this.we.obtainMessage(53).sendToTarget();
                    }
                }

            }
        });
    }

    private void mine() {
        String var1;
        if (doo.this.The) {
            var1 = "videoae";
        } else {
            var1 = "mvae";
        }

        File var2 = new File(doo.this.method, MD5.getMD5("AEFragment" + doo.this.acknowledge + var1));
        String var3;
        if (!doo.this.t && CoreUtils.checkNetworkInfo(doo.this.V) != 0) {
            var3 = superr.This(doo.this.acknowledge, var1);
            if (!TextUtils.isEmpty(var3)) {
                doo.this.of(var3);

                try {
                    String var4 = URLEncoder.encode(var3, "UTF-8");
                    voidd.writeText2File(var4, var2.getAbsolutePath());
                    doo.this.t = true;
                } catch (UnsupportedEncodingException var6) {
                    var6.printStackTrace();
                }
            }
        }

        if (!doo.this.t && null != var2 && var2.exists()) {
            var3 = voidd.readTxtFile(var2.getAbsolutePath());

            try {
                var3 = URLDecoder.decode(var3, "UTF-8");
                if (!TextUtils.isEmpty(var3)) {
                    doo.this.of(var3);
                }
            } catch (UnsupportedEncodingException var5) {
                var5.printStackTrace();
            }
        }

    }

    private void thing(String var1) {
        returnn.This(doo.this.V, "", var1, 0);
    }

    private void of(String var1) {
        try {
            JSONObject var2 = new JSONObject(var1);
            if (null != var2 && var2.optInt("code", -1) == 0) {
                JSONArray var3 = var2.optJSONArray("data");
                if (null != var3) {
                    int var4 = var3.length();
                    doo.this.Hamlet.clear();
                    doo.this.madness.clear();

                    for (int var6 = 0; var6 < var4; ++var6) {
                        JSONObject var5 = var3.getJSONObject(var6);
                        if (null != var5) {
                            String var7 = var5.getString("file");
                            String var8 = var5.getString("name");
                            String var9 = var5.getString("cover");
                            if (doo.this.The) {
                                AETemplateInfo var10 = new AETemplateInfo();
                                var10.I(var7);
                                File var11 = new File(doo.this.This(var7));
                                if (var11.exists()) {
                                    try {
                                        doo.this.madness.add(com.rd.veuisdk.ae.doo.This(var11.getAbsolutePath()));
                                    } catch (IOException var18) {
                                        var18.printStackTrace();
                                    }
                                } else {
                                    doo.this.madness.add(var10);
                                }
                            }

                            long var20 = var5.optLong("updatetime", 0L);
                            String var12 = "";
                            elsee var13 = bytee.This().This(var7);
                            boolean var14 = false;
                            if (null != var13 && var20 != var13.mine()) {
                                voidd.deleteAll(var13.From());
                                var14 = true;
                            }

                            if (var14) {
                                var13.This(-1);
                                var13.thing(var9);
                                var13.thing(0);
                                var13.of(0);
                                var13.of("");
                                var13.This(var8);
                                var13.This(var20);
                                doo.this.Hamlet.add(var13);
                                bytee.This().This(var13);
                            } else if (null != var13) {
                                var13.This(var20);
                                var12 = var13.From();
                                if (!TextUtils.isEmpty(var12)) {
                                    MVInfo var15 = null;

                                    try {
                                        var15 = RdVECore.registerMV(var12);
                                        if (null != var15) {
                                            var13.thing(switchh.This(var15.getHeadDuration()));
                                            var13.of(switchh.This(var15.getLastDuration()));
                                            var13.This(var15.getId());
                                            var13.thing(var9);
                                            doo.this.Hamlet.add(var13);
                                        } else {
                                            doo.this.Hamlet.add(new elsee(-1, var7, var9, var8, var12, var20));
                                        }
                                    } catch (IOException var17) {
                                        var17.printStackTrace();
                                        doo.this.Hamlet.add(new elsee(-1, var7, var9, var8, var12, var20));
                                    }
                                } else {
                                    doo.this.Hamlet.add(new elsee(-1, var7, var9, var8, var12, var20));
                                }
                            } else {
                                elsee var21 = new elsee(-1, var7, var9, var8, var12, var20);
                                doo.this.Hamlet.add(var21);
                            }
                        }
                    }
                }
            }
        } catch (JSONException var19) {
            var19.printStackTrace();
        }

    }

    @SuppressLint("HandlerLeak")
    private void The() {
        doo.this.we = new Handler() {
            int This = 0;

            @SuppressLint("WrongConstant")
            public void handleMessage(Message var1) {
                int var2;
                switch (var1.what) {
                    case -58:
                        var2 = var1.arg1;
                        if (null != doo.this.thiss) {
                            doo.this.thiss.acknowledge(var2);
                        }
                        break;
                    case 51:
                        returnn.This(doo.this.V.getApplicationContext(), string.prepareMV);
                        break;
                    case 53:
                        returnn.This();
                        var2 = doo.this.Hamlet.size();
                        if (null != doo.this.thiss) {
                            for (int var3 = 0; var3 < var2; ++var3) {
                                elsee var4 = (elsee) doo.this.Hamlet.get(var3);
                                doo.this.thiss.This(this.This, var4.acknowledge(), var4.darkness());
                                doo.this.thiss.thing(this.This, var4.This() != -1);
                                ++this.This;
                            }

                            doo.this.thiss.This(doo.this.Though);
                        }

                        doo.this.This(id.tvLoading).setVisibility(8);
                        break;
                    case 54:
                        var2 = var1.arg1;
                        if (null != doo.this.thiss) {
                            doo.this.thiss.This(var2, var1.arg2);
                        }
                        break;
                    case 55:
                        var2 = var1.arg1;
                        if (null != doo.this.thiss) {
                            doo.this.thiss.darkness(var2);
                        }
                        break;
                    case 56:
                        var2 = var1.arg1;
                        if (null != doo.this.thiss) {
                            doo.this.thiss.I(var2);
                            doo.this.thiss.This(var2);
                            doo.this.This(var2, false);
                        }
                        break;
                    case 59:
                        if (null != doo.this.thiss) {
                            doo.this.thiss.This();
                            this.This = 0;
                            doo.this.thiss.This(this.This, drawable.none_filter_n, doo.this.getString(string.none));
                        }

                        ++this.This;
                        break;
                    case 60:
                        if (doo.this.From) {
                            if (doo.this.The) {
                                doo.this.thing();
                            } else {
                                doo.this.This();
                            }
                        }
                }
            }
        };
    }
}
