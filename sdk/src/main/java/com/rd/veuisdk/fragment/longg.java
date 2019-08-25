package com.rd.veuisdk.fragment;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.DialogInterface.OnCancelListener;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.AbsListView.OnScrollListener;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView.OnItemLongClickListener;
import android.widget.CompoundButton.OnCheckedChangeListener;

import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.dooo.gotoo;
import com.rd.veuisdk.dooo.gotoo.forr;
import com.rd.veuisdk.hb.views.PinnedSectionListView;
import com.rd.veuisdk.ifff.casee;
import com.rd.veuisdk.ifff.tryy;
import com.rd.veuisdk.model.breakk;
import com.rd.veuisdk.model.nativee;
import com.rd.veuisdk.model.voidd;
import com.rd.veuisdk.utils.returnn;

import java.io.File;
import java.util.ArrayList;

public class longg extends intt {
    private longg.doo I;
    private View acknowledge;
    private CheckBox mine;
    private ArrayList<forr> From = new ArrayList();
    private String The = "";
    private PinnedSectionListView Tempest;
    private gotoo V;
    private voidd i;
    private voidd Though;
    private OnItemClickListener thiss;
    private OnItemLongClickListener be;
    private boolean madness;
    private String yet;
    private int there;
    private int is;
    private int method;
    private int in;
    private int t;
    private int Hamlet;
    private Handler II;
    private BroadcastReceiver ii;

    @SuppressLint("HandlerLeak")
    public longg() {
        longg.this.thiss = new OnItemClickListener() {
            public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
                longg.this.V.This(var2, var3, false);
            }
        };
        longg.this.be = new OnItemLongClickListener() {
            public boolean onItemLongClick(AdapterView<?> var1, View var2, int var3, long var4) {
                if (longg.this.method != -1 && longg.this.in != -1 && var3 >= longg.this.method && var3 <= longg.this.in) {
                    longg.this.thing(var3);
                }

                return true;
            }
        };
        longg.this.madness = false;
        longg.this.yet = "mymusicfragment";
        longg.this.there = 0;
        longg.this.is = 0;
        longg.this.method = -1;
        longg.this.in = -1;
        longg.this.t = 1;
        longg.this.Hamlet = 2;
        longg.this.II = new Handler() {
            public void handleMessage(Message var1) {
                switch (var1.what) {
                    case 1:
                        longg.this.V.This();
                        break;
                    case 2:
                        longg.this.V.This(false);
                        if (!TextUtils.isEmpty(longg.this.The) && !(new File(longg.this.The)).exists()) {
                            longg.this.The = "";
                        }

                        longg.this.V.This(longg.this.From, longg.this.The);
                        longg.this.V.This(longg.this.Tempest);
                }

            }
        };
        longg.this.ii = new BroadcastReceiver() {
            public void onReceive(Context var1, Intent var2) {
                if (var2.getBooleanExtra("siahtseeingUpdate", false)) {
                    longg.this.madness = true;
                    longg.this.thing();
                }

            }
        };
    }

    public void onCreate(Bundle var1) {
        super.onCreate(var1);
        casee.This().This(longg.this.getActivity());
        longg.this.i = new voidd();
        FragmentActivity var2 = longg.this.getActivity();
        longg.this.i.This(var2);
        longg.this.Though = new voidd(var2);
        longg.this.I = new longg.doo();
        longg.this.getActivity().registerReceiver(longg.this.I, new IntentFilter("action_show"));
    }

    public View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
        if (null == longg.this.thing) {
            longg.this.thing = var1.inflate(layout.rdveuisdk_historymusic_layout, (ViewGroup) null);
        }

        longg.this.This((Context) longg.this.getActivity());
        return longg.this.thing;
    }

    private void This(Context var1) {
        longg.this.acknowledge = longg.this.This(id.delete_history);
        longg.this.acknowledge.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                longg.this.This();
            }
        });
        longg.this.mine = (CheckBox) longg.this.This(id.cbSelectAll);
        longg.this.mine.setOnCheckedChangeListener(new OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton var1, boolean var2) {
                longg.this.This(var2);
            }
        });
        longg.this.Tempest = (PinnedSectionListView) longg.this.This(id.expandable_mymusic);
        var1.registerReceiver(longg.this.ii, new IntentFilter("intent_update"));
        longg.this.Tempest.setOnItemLongClickListener(longg.this.be);
        longg.this.Tempest.setOnItemClickListener(longg.this. thiss);
        longg.this.V = new gotoo(var1);
        longg.this.Tempest.setAdapter(longg.this.V);
        longg.this.Tempest.setOnScrollListener(new OnScrollListener() {
            public void onScrollStateChanged(AbsListView var1, int var2) {
                int var3 = var1.getFirstVisiblePosition() + var1.getChildCount();
                if (var3 - 1 != longg.this.V.The() && var3 - 2 == longg.this.V.The()) {
                }

            }

            public void onScroll(AbsListView var1, int var2, int var3, int var4) {
            }
        });
        longg.this.madness = true;
    }

    public void This(boolean var1) {
        longg.this.V.thing(var1);
    }

    public void This() {
        ArrayList var1 = tryy.This().thing();
        ArrayList var2 = longg.this.V.thing();

        for (int var3 = 1; var3 < var2.size(); ++var3) {
            forr var4 = (forr) var2.get(var3);
            if (var4.mine) {
                long var5 = ((com.rd.veuisdk.model.tryy) var1.get(var3 - 1)).darkness();
                tryy.This().This(var5);
            }
        }

        longg.this.madness = true;
        longg.this.thing();
    }

    private void of() {
        longg.this.II.sendEmptyMessage(1);
        longg.this.From.clear();
        longg.this.method = -1;
        longg.this.in = -1;
        ThreadPoolUtils.executeEx(new Runnable() {
            public void run() {
                longg.this.there = 3;
                longg.this.is = 0;
                forr var1 = new forr();
                var1.of = null;
                var1.This = 1;
                var1.thing = longg.this.getString(string.history_recently);
                var1.acknowledge = 3;
                var1.darkness = longg.this.there;
                var1.I = longg.this.is++;
                longg.this.V.This(var1, longg.this.there);
                longg.this.From.add(var1);
                longg.this.This(1, (ArrayList) null);
                longg.this.II.sendEmptyMessage(2);
            }
        });
    }

    private void This(nativee var1) {
        longg.this.V.darkness();
        String var2 = var1.darkness();

        try {
            (new File(var2)).delete();
        } catch (Exception var11) {
            var11.printStackTrace();
        }

        com.rd.veuisdk.ifff.thisss.This().This(var1.This());
        ArrayList var3 = longg.this.V.thing();
        longg.this.From.clear();
        int var4 = var3.size();
        longg.this.V.This();
        boolean var5 = ((forr) var3.get(2)).This == 1;
        int var6 = 0;
        int var7 = var5 ? 2 : 0;
        int var8 = 0;

        for (int var9 = var7; var9 < var4; ++var9) {
            forr var10 = (forr) var3.get(var9);
            if (var10.This != 0 || !var10.of.This().darkness().equals(var2)) {
                var10.I = var6;
                longg.this.V.This(var10, var8);
                longg.this.From.add(var10);
                ++var6;
                if (var10.This == 1) {
                    ++var8;
                }
            }
        }

        longg.this.II.sendEmptyMessage(2);
    }

    public void onStart() {
        super.onStart();
        longg.this.V.I();
    }

    public void onResume() {
        super.onResume();
        longg.this.thing();
    }

    public void thing() {
        if (longg.this.madness) {
            longg.this.madness = false;
            longg.this.of();
        }

    }

    public void onPause() {
        if (null != longg.this.V) {
            longg.this.V.darkness();
        }

        super.onPause();
    }

    public void onStop() {
        longg.this.V.mine();
        super.onStop();
    }

    public void onDestroy() {
        longg.this.V.This();
        longg.this.V.From();
        super.onDestroy();
        longg.this.getActivity().unregisterReceiver(longg.this.ii);
        longg.this.getActivity().unregisterReceiver(longg.this.I);
        longg.this.I = null;
    }

    private void This(int var1, ArrayList<String> var2) {
        ArrayList var3 = tryy.This().thing();
        int var4 = var3.size();

        for (int var9 = 0; var9 < var4; ++var9) {
            com.rd.veuisdk.model.tryy var7 = (com.rd.veuisdk.model. tryy)var3.get(var9);
            breakk var5 = new breakk();
            nativee var8 = new nativee();
            var8.of(var7.This());
            var8.This(var7.thing());
            var8.thing((long) var7.of());
            var5.This(var8);
            forr var6 = new forr();
            var6.of = var5;
            var6.acknowledge = 3;
            var6.This = 0;
            var6.darkness = longg.this.there;
            var6.I = longg.this.is++;
            longg.this.V.This(var6, longg.this.there);
            longg.this.From.add(var6);
        }

    }

    private void thing(int var1) {
        forr var2 = longg.this.V.thing(var1);
        if (null != var2) {
            final nativee var3 = var2.of.This();
            if (null == var3) {
                return;
            }

            returnn.This(longg.this.getActivity(), (String) null, longg.this.getString(string.sure_delete), longg.this.getString(string.cancel), new android.content.DialogInterface.OnClickListener() {
                public void onClick(DialogInterface var1, int var2) {
                    var1.dismiss();
                }
            }, longg.this.getString(string.sure), new android.content.DialogInterface.OnClickListener() {
                public void onClick(DialogInterface var1, int var2) {
                    var1.dismiss();
                    longg.this.This(var3);
                }
            }, false, (OnCancelListener) null).show();
        }

    }

    private class doo extends BroadcastReceiver {
        private doo() {
        }

        public void onReceive(Context var1, Intent var2) {
            String var3 = var2.getAction();
            if (TextUtils.equals("action_show", var3) && var2.getBooleanExtra("bcanshow", true)) {
            }

        }
    }
}
