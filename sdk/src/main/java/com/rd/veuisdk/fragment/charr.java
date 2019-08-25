package com.rd.veuisdk.fragment;

import android.annotation.SuppressLint;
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
import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.dooo.casee.doo;
import com.rd.veuisdk.ifff.intt;
import com.rd.veuisdk.model.importt;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.superr;
import com.rd.veuisdk.utils.voidd;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class charr extends elsee {
    private String i;
    private int Though = 0;
    private File thiss;
    private HashMap<Long, DownLoadUtils> be = null;
    private boolean madness = false;
    private ArrayList<importt> yet = new ArrayList();
    private final int there = 51;
    private final int is = 53;
    private final int method = 54;
    private final int in = 55;
    private final int t = 56;
    private final int Hamlet = -58;
    private Handler II = null;

    public charr() {
    }

    public static charr This(String var0) {
        charr var1 = new charr();
        Bundle var2 = new Bundle();
        String var3 = TextUtils.isEmpty(var0) ? "" : var0.trim();
        var2.putString("param_url", var3);
        var1.setArguments(var2);
        return var1;
    }

    public void onCreate(Bundle var1) {
        super.onCreate(var1);
        charr.this.This = charr.this.getString(string.filter);
        charr.this.i = charr.this.getArguments().getString("param_url");
    }

    public View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
        super.onCreateView(var1, var2, var3);
        charr.this.I();
        charr.this.II.removeMessages(51);
        charr.this.II.obtainMessage(51).sendToTarget();
        charr.this.of();
        return charr.this.of;
    }

    public void onDestroyView() {
        super.onDestroyView();
        if (null != charr.this.be) {
            DownLoadUtils.forceCancelAll();
            charr.this.be.clear();
        }

        if (null != charr.this.II) {
            charr.this.II.removeMessages(54);
            charr.this.II.removeMessages(51);
            charr.this.II.removeMessages(53);
            charr.this.II.removeMessages(55);
            charr.this.II.removeMessages(56);
            charr.this.II.removeMessages(-58);
            charr.this.II = null;
        }

        if (null != charr.this.Tempest) {
            charr.this.Tempest.This(( doo)null);
            charr.this.Tempest = null;
        }

        charr.this.of = null;
    }

    public void thing(int var1) {
        charr.this.mine = var1;
        if (var1 >= 1) {
            importt var2 = charr.this.Tempest.I(var1);
            if (charr.this.Though != var1) {
                if (!TextUtils.isEmpty(var2.From()) && voidd.isExist(var2.From())) {
                    charr.this.of(var1);
                    charr.this.Though = var1;
                    charr.this.Tempest.This(var1);
                } else if (CoreUtils.checkNetworkInfo(charr.this.darkness) == 0) {
                    charr.this.Tempest.This(charr.this.Though);
                    charr.this.thing(charr.this.getString(string.please_open_wifi));
                } else {
                    charr.this.Though = 0;
                    charr.this.This(var1, var2);
                }
            }
        } else {
            charr.this.Though = var1;
            charr.this.of(var1);
            charr.this.Tempest.This(charr.this.Though);
        }

        if (!charr.this.acknowledge.I()) {
            charr.this.acknowledge.This();
        }

    }

    private String This(importt var1) {
        return com.rd.veuisdk.utils.importt.i() + "/" + MD5.getMD5(var1.of());
    }

    private void This(int var1, final importt var2) {
        if (null == charr.this.be) {
            charr.this.be = new HashMap();
        }

        if (!charr.this.be.containsKey((long) var1)) {
            DownLoadUtils var3 = new DownLoadUtils(charr.this.getContext(), (long) var1, var2.of(), charr.this.This(var2));
            var3.setConfig(0L, 50, 100);
            var3.DownFile(new IDownFileListener() {
                public void onProgress(long var1, int var3) {
                    if (charr.this.I && null != charr.this.II) {
                        charr.this.II.obtainMessage(54, (int) var1, var3).sendToTarget();
                    }

                }

                public void Finished(long var1, String var3) {
                    if (charr.this.I && null != charr.this.II) {
                        var2.of(var3);
                        intt.This().This(var2);
                        charr.this.II.obtainMessage(56, (int) var1, 0).sendToTarget();
                        charr.this.be.remove(var1);
                    }

                }

                public void Canceled(long var1) {
                    Log.e(charr.this.thing, "Canceled: xxx" + var1);
                    if (charr.this.I && null != charr.this.II) {
                        charr.this.II.obtainMessage(-58, (int) var1, 0).sendToTarget();
                    }

                    if (null != charr.this.be) {
                        charr.this.be.remove(var1);
                    }

                }
            });
            if (charr.this.I && null != charr.this.II) {
                charr.this.be.put((long) var1, var3);
                charr.this.II.obtainMessage(55, var1, 0).sendToTarget();
            }
        } else {
            Log.e(charr.this.thing, "download " + var2.of() + "  is mDownloading");
        }

    }

    private void of() {
        charr.this. thiss = charr.this.darkness.getCacheDir();
        ThreadPoolUtils.execute(new Runnable() {
            public void run() {
                if (TextUtils.isEmpty(charr.this.i)) {
                    Log.e(charr.this.thing, "lookup  config.getUrl()  is null");
                    if (null != charr.this.II) {
                        charr.this.II.obtainMessage(53).sendToTarget();
                    }
                } else {
                    charr.this.darkness();
                    if (charr.this.I && null != charr.this.II) {
                        charr.this.II.obtainMessage(53).sendToTarget();
                    }
                }

            }
        });
    }

    private void darkness() {
        charr.this.yet.clear();
        charr.this.yet.add(new importt("", drawable.camera_effect_0 + "", charr.this.darkness.getString(string.none), "", 0L));
        List var1 = superr.This(charr.this.darkness, charr.this.i, "filter");
        if (null != var1) {
            charr.this.This((List) ((ArrayList) var1));
        }

    }

    private void thing(String var1) {
        returnn.This(charr.this.darkness, "", var1, 0);
    }

    private void This(List<importt> var1) {
        int var2 = var1.size();

        for (int var3 = 0; var3 < var2; ++var3) {
            importt var4 = (importt) var1.get(var3);
            String var5 = var4.of();
            String var6 = var4.darkness();
            String var7 = var4.acknowledge();
            long var8 = var4.mine();
            importt var10 = intt.This().This(var5);
            boolean var11 = false;
            if (null != var10 && var8 != var10.mine()) {
                voidd.deleteAll(var10.From());
                var11 = true;
            }

            if (var11) {
                var10.thing(var7);
                var10.This(var6);
                var10.of("");
                var10.This(var8);
                charr.this.yet.add(var10);
                intt.This().thing(var10.of());
            } else if (null != var10) {
                var10.This(var8);
                String var13 = var10.From();
                if (!TextUtils.isEmpty(var13) && voidd.isExist(var13)) {
                    var10.thing(var7);
                    charr.this.yet.add(var10);
                } else {
                    charr.this.yet.add(new importt(0, var5, var7, var6, "", var8));
                }
            } else {
                importt var12 = new importt(0, var5, var7, var6, "", var8);
                charr.this.yet.add(var12);
            }
        }

    }

    @SuppressLint("HandlerLeak")
    private void I() {
        charr.this.II = new Handler() {
            public void handleMessage(Message var1) {
                int var2;
                switch (var1.what) {
                    case -58:
                        var2 = var1.arg1;
                        if (null != charr.this.Tempest) {
                            charr.this.Tempest.darkness(var2);
                        }
                        break;
                    case 51:
                        returnn.This(charr.this.darkness, string.prepareFilter);
                        break;
                    case 53:
                        returnn.This();
                        charr.this.Tempest.This(true, charr.this.yet, charr.this.mine);
                        break;
                    case 54:
                        var2 = var1.arg1;
                        if (null != charr.this.Tempest) {
                            charr.this.Tempest.This(var2, var1.arg2);
                        }
                        break;
                    case 55:
                        var2 = var1.arg1;
                        if (null != charr.this.Tempest) {
                            charr.this.Tempest.thing(var2);
                        }
                        break;
                    case 56:
                        var2 = var1.arg1;
                        if (null != charr.this.Tempest) {
                            charr.this.Tempest.of(var2);
                            charr.this.thing(var2);
                        }
                }
            }
        };
    }
}
