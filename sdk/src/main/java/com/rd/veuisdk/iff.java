package com.rd.veuisdk;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.util.Log;

import com.rd.downfile.utils.DownLoadUtils;
import com.rd.downfile.utils.IDownFileListener;
import com.rd.http.MD5;
import com.rd.lib.utils.CoreUtils;
import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.dooo.casee;
import com.rd.veuisdk.ifff.intt;
import com.rd.veuisdk.model.importt;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.superr;
import com.rd.veuisdk.utils.voidd;

import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

class iff {
    private RecyclerView This;
    private Context thing;
    private String of = "CameraLookupHandler";
    private String darkness;
    private int I = 0;
    private com.rd.veuisdk.doo.dooo acknowledge;
    private casee mine;
    private boolean From = true;
    private boolean The = false;
    private int Tempest = 0;
    private boolean V = false;
    private File i;
    private ArrayList<Long> Though = null;
    private ArrayList<importt> thiss = new ArrayList();
    private final int be = 53;
    private final int madness = 54;
    private final int yet = 55;
    private final int there = 56;
    private final int is = -58;
    private Handler method = null;

    public iff(Context var1, String var2, com.rd.veuisdk.doo.dooo var3) {
        iff.this.thing = var1;
        iff.this.acknowledge = var3;
        intt.This().This(var1);
        iff.this.darkness = var2;
        iff.this.mine = new casee(var1);
        iff.this.mine.This(new com.rd.veuisdk.dooo.casee.doo() {
            public void This(int var1) {
                iff.this.darkness(var1);
            }
        });
        iff.this.mine();
    }

    public void This(RecyclerView var1) {
        iff.this.This = var1;
        iff.this.This.setLayoutManager(new LinearLayoutManager(var1.getContext(), 0, false));
        iff.this.This.setItemAnimator(new DefaultItemAnimator());
        iff.this.This.setAdapter(iff.this.mine);
    }

    public void This(boolean var1, int var2) {
        iff.this.From = var1;
        iff.this.I = var2;
        iff.this.I();
    }

    public void This(int var1) {
        if (null != iff.this.mine) {
            iff.this.mine.This(var1);
        }

    }

    public int This() {
        return null != iff.this.mine ? iff.this.mine.This() : 0;
    }

    public void This(boolean var1) {
        if (null != iff.this.mine) {
            iff.this.mine.This(var1);
            iff.this.mine.notifyDataSetChanged();
        }

    }

    private Context darkness() {
        return iff.this.thing;
    }

    public void thing() {
        iff.this.The = true;
    }

    public int of() {
        return iff.this.mine.getItemCount();
    }

    public String thing(int var1) {
        if (var1 >= 1) {
            importt var2 = iff.this.mine.I(var1);
            if (null != var2) {
                String var3 = var2.From();
                if (!TextUtils.isEmpty(var3) && voidd.isExist(var3)) {
                    return var3;
                }
            }
        }

        return "none";
    }

    private void of(int var1) {
        if (var1 > 0) {
            if (null != iff.this.acknowledge) {
                iff.this.acknowledge.This(var1, true);
            }
        } else if (null != iff.this.acknowledge) {
            iff.this.acknowledge.This(var1, true);
        }

    }

    private void darkness(int var1) {
        iff.this.I = var1;
        if (var1 >= 1) {
            importt var2 = iff.this.mine.I(var1);
            if (iff.this.Tempest != var1) {
                if (!TextUtils.isEmpty(var2.From()) && voidd.isExist(var2.From())) {
                    iff.this.of(var1);
                    iff.this.Tempest = var1;
                } else if (CoreUtils.checkNetworkInfo(iff.this.thing) == 0) {
                    iff.this.mine.This(iff.this.Tempest);
                    iff.this.This(iff.this.darkness().getString(string.please_open_wifi));
                } else {
                    iff.this.Tempest = 0;
                    iff.this.This(var1, var2);
                }
            }
        } else {
            iff.this.Tempest = var1;
            iff.this.of(var1);
        }

    }

    private String This(importt var1) {
        return com.rd.veuisdk.utils.importt.i() + "/" + MD5.getMD5(var1.of());
    }

    private void This(int var1, final importt var2) {
        if (null == iff.this.Though) {
            iff.this.Though = new ArrayList();
        }

        if (iff.this.Though.size() >= 1) {
            Log.e(iff.this.of, "down:  thread is downloading");
        } else if (!iff.this.Though.contains((long) var1)) {
            DownLoadUtils var3 = new DownLoadUtils(iff.this.darkness(), (long) var1, var2.of(), iff.this.This(var2));
            var3.setConfig(0L, 50, 100);
            var3.DownFile(new IDownFileListener() {
                public void onProgress(long var1, int var3) {
                    if (iff.this.The && null != iff.this.method) {
                        iff.this.method.obtainMessage(54, (int) var1, var3).sendToTarget();
                    }

                }

                public void Finished(long var1, String var3) {
                    if (iff.this.The && null != iff.this.method) {
                        var2.of(var3);
                        intt.This().This(var2);
                        iff.this.method.obtainMessage(56, (int) var1, 0).sendToTarget();
                        iff.this.Though.remove(var1);
                    }

                }

                public void Canceled(long var1) {
                    Log.e(iff.this.of, "Canceled: " + var1);
                    if (iff.this.The && null != iff.this.method) {
                        iff.this.method.obtainMessage(-58, (int) var1, 0).sendToTarget();
                    }

                    if (null != iff.this.Though) {
                        iff.this.Though.remove(var1);
                    }

                }
            });
            if (iff.this.The && null != iff.this.method) {
                iff.this.Though.add((long) var1);
                iff.this.method.obtainMessage(55, var1, 0).sendToTarget();
            }
        } else {
            Log.e(iff.this.of, "download " + var2.of() + "  is mDownloading");
        }

    }

    private void I() {
        iff.this.i = iff.this.thing.getCacheDir();
        ThreadPoolUtils.execute(new Runnable() {
            public void run() {
                if (TextUtils.isEmpty(iff.this.darkness)) {
                    iff.this.thiss.clear();
                    com.rd.veuisdk.fragment.dooo.intt var1 = new com.rd.veuisdk.fragment.dooo.intt(iff.this.thing);
                    iff.this.thiss.addAll(var1.This());
                    if (iff.this.The && null != iff.this.method) {
                        iff.this.method.obtainMessage(53).sendToTarget();
                    }
                } else {
                    iff.this.acknowledge();
                    if (iff.this.The && null != iff.this.method) {
                        iff.this.method.obtainMessage(53).sendToTarget();
                    }
                }

            }
        });
    }

    private void acknowledge() {
        File var1 = new File(iff.this.i, MD5.getMD5(iff.this.darkness + "filter"));
        String var2;
        if (!iff.this.V && CoreUtils.checkNetworkInfo(iff.this.thing) != 0) {
            var2 = superr.This(iff.this.darkness, "filter");
            if (!TextUtils.isEmpty(var2)) {
                iff.this.thing(var2);

                try {
                    String var3 = URLEncoder.encode(var2, "UTF-8");
                    voidd.writeText2File(var3, var1.getAbsolutePath());
                    iff.this.V = true;
                } catch (UnsupportedEncodingException var5) {
                    var5.printStackTrace();
                }
            }
        }

        if (!iff.this.V && null != var1 && var1.exists()) {
            var2 = voidd.readTxtFile(var1.getAbsolutePath());

            try {
                var2 = URLDecoder.decode(var2, "UTF-8");
                if (!TextUtils.isEmpty(var2)) {
                    iff.this.thing(var2);
                }
            } catch (UnsupportedEncodingException var4) {
                var4.printStackTrace();
            }
        }

    }

    private void This(String var1) {
        returnn.This(iff.this.thing, "", var1, 0);
    }

    private void thing(String var1) {
        iff.this.thiss.clear();
        iff.this.thiss.add(new importt("", drawable.camera_effect_0 + "", iff.this.darkness().getString(string.none), "", 0L));

        try {
            JSONObject var2 = new JSONObject(var1);
            if (null != var2 && var2.optInt("code", -1) == 0) {
                JSONArray var3 = var2.optJSONArray("data");
                if (null != var3) {
                    int var4 = var3.length();

                    for (int var6 = 0; var6 < var4; ++var6) {
                        JSONObject var5 = var3.getJSONObject(var6);
                        String var7 = var5.getString("file");
                        String var8 = var5.getString("name");
                        String var9 = var5.getString("cover");
                        long var10 = var5.getLong("updatetime");
                        importt var12 = intt.This().This(var7);
                        boolean var13 = false;
                        if (null != var12 && var10 != var12.mine()) {
                            voidd.deleteAll(var12.From());
                            var13 = true;
                        }

                        if (var13) {
                            var12.thing(var9);
                            var12.This(var8);
                            var12.of("");
                            var12.This(var10);
                            iff.this.thiss.add(var12);
                            intt.This().thing(var12.of());
                        } else if (null != var12) {
                            var12.This(var10);
                            String var16 = var12.From();
                            if (!TextUtils.isEmpty(var16) && voidd.isExist(var16)) {
                                var12.thing(var9);
                                iff.this.thiss.add(var12);
                            } else {
                                iff.this.thiss.add(new importt(0, var7, var9, var8, "", var10));
                            }
                        } else {
                            importt var14 = new importt(0, var7, var9, var8, "", var10);
                            iff.this.thiss.add(var14);
                        }
                    }
                }
            }
        } catch (JSONException var15) {
            var15.printStackTrace();
        }

    }

    private void mine() {
        iff.this.method = new Handler() {
            public void handleMessage(Message var1) {
                int var2;
                switch (var1.what) {
                    case -58:
                        var2 = var1.arg1;
                        if (null != iff.this.mine) {
                            iff.this.mine.darkness(var2);
                        }
                        break;
                    case 53:
                        iff.this.mine.This(iff.this.From, iff.this.thiss, iff.this.I);
                        break;
                    case 54:
                        var2 = var1.arg1;
                        if (null != iff.this.mine) {
                            iff.this.mine.This(var2, var1.arg2);
                        }
                        break;
                    case 55:
                        var2 = var1.arg1;
                        if (null != iff.this.mine) {
                            iff.this.mine.thing(var2);
                        }
                        break;
                    case 56:
                        var2 = var1.arg1;
                        if (null != iff.this.mine) {
                            iff.this.mine.of(var2);
                            iff.this.mine.This(var2);
                            iff.this.darkness(var2);
                        }
                }

            }
        };
    }
}
