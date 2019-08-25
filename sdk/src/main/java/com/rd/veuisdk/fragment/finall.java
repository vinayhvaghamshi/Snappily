package com.rd.veuisdk.fragment;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface.OnClickListener;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.AbsListView.OnScrollListener;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView.OnItemLongClickListener;

import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.net.JSONObjectEx;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.dooo.gotoo;
import com.rd.veuisdk.dooo.gotoo.forr;
import com.rd.veuisdk.hb.views.PinnedSectionListView;
import com.rd.veuisdk.ifff.casee;
import com.rd.veuisdk.model.breakk;
import com.rd.veuisdk.model.nativee;
import com.rd.veuisdk.model.thisss;
import com.rd.veuisdk.model.voidd;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.throww;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class finall extends intt {
    private finall.iff I;
    private View acknowledge;
    private ArrayList<forr> mine = new ArrayList();
    private String From = "";
    private String The = "";
    private PinnedSectionListView Tempest;
    private gotoo V;
    private voidd i;
    private voidd Though;
    private finall.doo thiss;
    private OnItemClickListener be;
    private String madness;
    private OnItemLongClickListener yet;
    private boolean there;
    private String is;
    private int method;
    private int in;
    private int t;
    private int Hamlet;
    private int II;
    private int ii;
    private Handler What;
    private BroadcastReceiver s;

    @SuppressLint("HandlerLeak")
    public finall() {
        finall.this.be = new OnItemClickListener() {
            public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
                finall.this.V.This(var2, var3, false);
            }
        };
        finall.this.madness = null;
        finall.this.yet = new OnItemLongClickListener() {
            public boolean onItemLongClick(AdapterView<?> var1, View var2, int var3, long var4) {
                if (finall.this.t != -1 && finall.this.Hamlet != -1 && var3 >= finall.this.t && var3 <= finall.this.Hamlet) {
                    finall.this.thing(var3);
                }

                return true;
            }
        };
        finall.this.there = false;
        finall.this.is = "mymusicfragment";
        finall.this.method = 0;
        finall.this.in = 0;
        finall.this.t = -1;
        finall.this.Hamlet = -1;
        finall.this.II = 1;
        finall.this.ii = 2;
        finall.this.What = new Handler() {
            public void handleMessage(Message var1) {
                switch (var1.what) {
                    case 1:
                        finall.this.V.This();
                        break;
                    case 2:
                        finall.this.V.This(false);
                        if (!TextUtils.isEmpty(finall.this.From) && !(new File(finall.this.From)).exists()) {
                            finall.this.From = "";
                        }

                        finall.this.V.This(finall.this.mine, finall.this.From);
                        finall.this.V.This(finall.this.Tempest);
                }

            }
        };
        finall.this.s = new BroadcastReceiver() {
            public void onReceive(Context var1, Intent var2) {
                if (var2.getBooleanExtra("siahtseeingUpdate", false)) {
                    finall.this.there = true;
                    finall.this.This();
                }

            }
        };
    }

    public void onCreate(Bundle var1) {
        super.onCreate(var1);
        finall.this.madness = finall.this.getString(string.internal_music);
        finall.this.The = finall.this.getString(string.downloaded);
        casee.This().This(finall.this.getActivity());
        finall.this.i = new voidd();
        FragmentActivity var2 = finall.this.getActivity();
        finall.this.i.This(var2);
        finall.this.Though = new voidd(var2);
        finall.this.I = new finall.iff();
        finall.this.getActivity().registerReceiver(finall.this.I, new IntentFilter("action_showscansd"));
    }

    public View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
        if (null == finall.this.thing) {
            finall.this.thing = var1.inflate(layout.rdveuisdk_mymusic_layout, (ViewGroup) null);
        }

        finall.this.This((Context) finall.this.getActivity());
        return finall.this.thing;
    }

    private void This(Context var1) {
        finall.this.acknowledge = finall.this.This(id.download);
        finall.this.Tempest = (PinnedSectionListView) finall.this.This(id.expandable_mymusic);
        var1.registerReceiver(finall.this.s, new IntentFilter("intent_update"));
        finall.this.Tempest.setOnItemLongClickListener(finall.this.yet);
        finall.this.Tempest.setOnItemClickListener(finall.this.be);
        finall.this.V = new gotoo(var1);
        finall.this.Tempest.setAdapter(finall.this.V);
        finall.this.Tempest.setOnScrollListener(new OnScrollListener() {
            public void onScrollStateChanged(AbsListView var1, int var2) {
                int var3 = var1.getFirstVisiblePosition() + var1.getChildCount();
                if (var3 - 1 != finall.this.V.The() && var3 - 2 == finall.this.V.The()) {
                }

            }

            public void onScroll(AbsListView var1, int var2, int var3, int var4) {
            }
        });
        finall.this.thiss = new finall.doo();
        finall.this.there = true;
        var1.registerReceiver(finall.this.thiss, new IntentFilter("action_download_music"));
    }

    private void thing() {
        finall.this.What.sendEmptyMessage(1);
        finall.this.mine.clear();
        finall.this.t = -1;
        finall.this.Hamlet = -1;
        ThreadPoolUtils.executeEx(new Runnable() {
            public void run() {
                finall.this.method = 0;
                finall.this.in = 0;
                finall.this.of();
                finall.this.method++;
                forr var1 = new forr();
                var1.of = null;
                var1.This = 1;
                var1.thing = finall.this.madness;
                var1.acknowledge = 1;
                var1.darkness = finall.this.method;
                var1.I = finall.this.in++;
                finall.this.V.This(var1, finall.this.method);
                finall.this.mine.add(var1);
                Iterator var5 = finall.this.i.iterator();

                while (var5.hasNext()) {
                    thisss var6 = (thisss) var5.next();
                    breakk var3 = new breakk();
                    nativee var2 = new nativee();
                    var2.of(var6.mine());
                    var2.This(var6.I());
                    var2.darkness(var6.of());
                    var2.thing(var6.thing());
                    var3.This(var2);
                    forr var4 = new forr();
                    var4.of = var3;
                    var4.This = 0;
                    var4.acknowledge = 1;
                    var4.darkness = finall.this.method;
                    var4.I = finall.this.in++;
                    finall.this.V.This(var4, finall.this.method);
                    finall.this.mine.add(var4);
                }

                finall.this.What.sendEmptyMessage(2);
            }
        });
    }

    private void This(nativee var1) {
        finall.this.V.darkness();
        String var2 = var1.darkness();

        try {
            (new File(var2)).delete();
        } catch (Exception var11) {
            var11.printStackTrace();
        }

        com.rd.veuisdk.ifff.thisss.This().This(var1.This());
        ArrayList var3 = finall.this.V.thing();
        finall.this.mine.clear();
        int var4 = var3.size();
        finall.this.V.This();
        boolean var5 = ((forr) var3.get(2)).This == 1;
        int var6 = 0;
        int var7 = var5 ? 2 : 0;
        int var8 = 0;

        for (int var9 = var7; var9 < var4; ++var9) {
            forr var10 = (forr) var3.get(var9);
            if (var10.This != 0 || !var10.of.This().darkness().equals(var2)) {
                var10.I = var6;
                finall.this.V.This(var10, var8);
                finall.this.mine.add(var10);
                ++var6;
                if (var10.This == 1) {
                    ++var8;
                }
            }
        }

        finall.this.What.sendEmptyMessage(2);
    }

    public void onStart() {
        super.onStart();
        finall.this.V.I();
    }

    public void onResume() {
        super.onResume();
        finall.this.This();
    }

    public void This() {
        if (finall.this.there) {
            finall.this.there = false;
            finall.this.thing();
        }

    }

    private void of() {
        ArrayList var1 = com.rd.veuisdk.ifff.thisss.This().thing();
        int var2 = var1.size();
        if (var2 > 0) {
            forr var3 = new forr();
            var3.This = 1;
            var3.of = null;
            var3.thing = finall.this.The;
            var3.acknowledge = 0;
            var3.darkness = finall.this.method;
            var3.I = finall.this.in++;
            finall.this.V.This(var3, finall.this.method);
            finall.this.mine.add(var3);
            StringBuilder var4 = new StringBuilder();

            for (int var5 = 0; var5 < var2; ++var5) {
                var4.append(((nativee) var1.get(var5)).This() + ",");
            }

            String var16 = var4.substring(0, var4.lastIndexOf(",")).toString().trim();
            String var6 = throww.This(var16);
            int var10;
            if (!TextUtils.isEmpty(var6)) {
                try {
                    JSONObjectEx var7 = new JSONObjectEx(var6);
                    if (1 == var7.getInt("result")) {
                        JSONArray var8 = var7.getJSONArray("data");
                        int var9 = var8.length();
                        finall.this.t = finall.this.in;
                        finall.this.Hamlet = -1;

                        for (var10 = 0; var10 < var9; ++var10) {
                            JSONObject var11 = var8.getJSONObject(var10);
                            breakk var12 = new breakk();
                            nativee var13 = (nativee) var1.get(var10);
                            var13.darkness(var11.optString("sid", var13.I()));
                            var12.This(var13);
                            var12.This(var11.getString("downcount"));
                            forr var14 = new forr();
                            var14.This = 0;
                            var14.of = var12;
                            var14.acknowledge = 0;
                            var14.darkness = finall.this.method;
                            var14.I = finall.this.in++;
                            finall.this.V.This(var14, finall.this.method);
                            finall.this.mine.add(var14);
                        }

                        finall.this.Hamlet = finall.this.in - 1;
                    }
                } catch (JSONException var15) {
                    var15.printStackTrace();
                }
            } else {
                for (var10 = 0; var10 < var2; ++var10) {
                    breakk var18 = new breakk();
                    nativee var17 = (nativee) var1.get(var10);
                    var18.This(var17);
                    forr var19 = new forr();
                    var19.This = 0;
                    var19.of = var18;
                    var19.acknowledge = 0;
                    var19.darkness = finall.this.method;
                    var19.I = finall.this.in++;
                    finall.this.V.This(var19, finall.this.method);
                    finall.this.mine.add(var19);
                }
            }
        }

    }

    public void onPause() {
        if (null != finall.this.V) {
            finall.this.V.darkness();
        }

        super.onPause();
    }

    public void onStop() {
        finall.this.V.mine();
        super.onStop();
    }

    public void onDestroy() {
        finall.this.V.From();
        super.onDestroy();
        finall.this.getActivity().unregisterReceiver(finall.this.thiss);
        finall.this.getActivity().unregisterReceiver(finall.this.s);
        finall.this.getActivity().unregisterReceiver(finall.this.I);
        finall.this.I = null;
    }

    private void thing(int var1) {
        forr var2 = finall.this.V.thing(var1);
        if (null != var2) {
            final nativee var3 = var2.of.This();
            if (null == var3) {
                return;
            }

            returnn.This(finall.this.getActivity(), (String) null, finall.this.getString(string.sure_delete), finall.this.getString(string.cancel), new OnClickListener() {
                public void onClick(DialogInterface var1, int var2) {
                    var1.dismiss();
                }
            }, finall.this.getString(string.sure), new OnClickListener() {
                public void onClick(DialogInterface var1, int var2) {
                    var1.dismiss();
                    finall.this.This(var3);
                }
            }, false, (OnCancelListener) null).show();
        }

    }

    private class iff extends BroadcastReceiver {
        private iff() {
        }

        public void onReceive(Context var1, Intent var2) {
            String var3 = var2.getAction();
            if (TextUtils.equals("action_showscansd", var3) && var2.getBooleanExtra("bcanshowvalue", true)) {
            }

        }
    }

    private class doo extends BroadcastReceiver {
        private doo() {
        }

        public void onReceive(Context var1, Intent var2) {
            finall.this.there = true;
        }
    }
}
