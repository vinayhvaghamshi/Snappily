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
import android.widget.AbsListView.OnScrollListener;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView.OnItemLongClickListener;

import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.veuisdk.R;
import com.rd.veuisdk.SightseeingFileActivity;
import com.rd.veuisdk.R.array;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.dooo.gotoo;
import com.rd.veuisdk.dooo.gotoo.forr;
import com.rd.veuisdk.hb.views.PinnedSectionListView;
import com.rd.veuisdk.ifff.casee;
import com.rd.veuisdk.model.breakk;
import com.rd.veuisdk.model.nativee;
import com.rd.veuisdk.utils.bytee;
import com.rd.veuisdk.utils.longg;
import com.rd.veuisdk.utils.returnn;

import java.io.File;
import java.util.ArrayList;

public class voidd extends intt {
    private voidd.iff I;
    private View acknowledge;
    private ArrayList<forr> mine = new ArrayList();
    private String From = "";
    private PinnedSectionListView The;
    private gotoo Tempest;
    private com.rd.veuisdk.model.voidd V;
    private voidd.doo i;
    private OnItemClickListener Though;
    private String thiss;
    private OnItemLongClickListener be;
    private boolean madness;
    private int yet;
    private int there;
    private int is;
    private int method;
    private int in;
    private int t;
    private Handler Hamlet;
    private BroadcastReceiver II;

    @SuppressLint("HandlerLeak")
    public voidd() {
        voidd.this.Though = new OnItemClickListener() {
            public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
                voidd.this.Tempest.This(var2, var3, false);
            }
        };
        voidd.this.thiss = null;
        voidd.this.be = new OnItemLongClickListener() {
            public boolean onItemLongClick(AdapterView<?> var1, View var2, int var3, long var4) {
                if (voidd.this.is != -1 && voidd.this.method != -1 && var3 >= voidd.this.is && var3 <= voidd.this.method) {
                    voidd.this.thing(var3);
                }

                return true;
            }
        };
        voidd.this.madness = false;
        voidd.this.yet = 0;
        voidd.this.there = 0;
        voidd.this.is = -1;
        voidd.this.method = -1;
        voidd.this.in = 1;
        voidd.this.t = 2;
        voidd.this.Hamlet = new Handler() {
            public void handleMessage(Message var1) {
                switch (var1.what) {
                    case 1:
                        voidd.this.Tempest.This();
                        break;
                    case 2:
                        voidd.this.Tempest.This(false);
                        if (!TextUtils.isEmpty(voidd.this.From) && !(new File(voidd.this.From)).exists()) {
                            voidd.this.From = "";
                        }

                        voidd.this.Tempest.This(voidd.this.mine, voidd.this.From);
                        voidd.this.Tempest.This(voidd.this.The);
                }

            }
        };
        voidd.this.II = new BroadcastReceiver() {
            public void onReceive(Context var1, Intent var2) {
                if (var2.getBooleanExtra("siahtseeingUpdate", false)) {
                    voidd.this.madness = true;
                    voidd.this.thing();
                }

            }
        };
    }

    public void onCreate(Bundle var1) {
        super.onCreate(var1);
        voidd.this.of = "LocalMusicFragment";
        voidd.this.thiss = voidd.this.getString(string.local_music);
        casee.This().This(voidd.this.getActivity());
        FragmentActivity var2 = voidd.this.getActivity();
        voidd.this.V = new com.rd.veuisdk.model.voidd(var2);
        voidd.this.I = new voidd.iff();
        voidd.this.getActivity().registerReceiver(voidd.this.I, new IntentFilter("action_show_scansd"));
    }

    public View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
        if (null == voidd.this.thing) {
            voidd.this.thing = var1.inflate(R.layout.rdveuisdk_localmusic_layout, (ViewGroup) null);
        }

        voidd.this.This((Context) voidd.this.getActivity());
        return voidd.this.thing;
    }

    private void This(Context var1) {
        voidd.this.acknowledge = voidd.this.This(id.scan_sd);
        voidd.this.acknowledge.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                voidd.this.This();
            }
        });
        voidd.this.The = (PinnedSectionListView) voidd.this.thing.findViewById(id.expandable_mymusic);
        var1.registerReceiver(voidd.this.II, new IntentFilter("intent_update"));
        voidd.this.The.setOnItemLongClickListener(voidd.this.be);
        voidd.this.The.setOnItemClickListener(voidd.this.Though);
        voidd.this.Tempest = new gotoo(var1);
        voidd.this.The.setAdapter(voidd.this.Tempest);
        voidd.this.The.setOnScrollListener(new OnScrollListener() {
            public void onScrollStateChanged(AbsListView var1, int var2) {
                int var3 = var1.getFirstVisiblePosition() + var1.getChildCount();
                if (var3 - 1 != voidd.this.Tempest.The() && var3 - 2 == voidd.this.Tempest.The()) {
                }

            }

            public void onScroll(AbsListView var1, int var2, int var3, int var4) {
            }
        });
        voidd.this.i = new voidd.doo();
        voidd.this.madness = true;
        var1.registerReceiver(voidd.this.i, new IntentFilter("action_download_music"));
    }

    public void This() {
        if (!bytee.This()) {
            returnn.This(voidd.this.getActivity(), "", voidd.this.getString(string.sd_umount), 1);
        } else {
            returnn.This(voidd.this.getActivity(), "", voidd.this.getResources().getStringArray(array.scan_sd_menu), new android.content.DialogInterface.OnClickListener() {
                public void onClick(DialogInterface var1, int var2) {
                    if (var2 == 0) {
                        longg var3 = new longg(voidd.this.getActivity());
                        var3.This(new com.rd.veuisdk.utils.longg.doo() {
                            public void This() {
                                voidd.this.V.This(true);
                            }

                            public void thing() {
                                voidd.this.madness = true;
                                voidd.this.thing();
                            }
                        });
                        voidd.this.V.This(var3);
                        var3.show();
                        ThreadPoolUtils.executeEx(new Runnable() {
                            public void run() {
                                voidd.this.This(2, (ArrayList) null);
                            }
                        });
                    } else {
                        voidd.this.startActivity(new Intent(voidd.this.getActivity(), SightseeingFileActivity.class));
                    }

                }
            });
        }
    }

    private void of() {
        voidd.this.Hamlet.sendEmptyMessage(1);
        voidd.this.mine.clear();
        voidd.this.is = -1;
        voidd.this.method = -1;
        ThreadPoolUtils.executeEx(new Runnable() {
            public void run() {
                voidd.this.yet = 0;
                voidd.this.there = 0;
                voidd.this.yet++;
                voidd.this.yet++;
                forr var1 = new forr();
                var1.of = null;
                var1.This = 1;
                var1.thing = voidd.this.thiss;
                var1.acknowledge = 2;
                var1.darkness = voidd.this.yet;
                var1.I = voidd.this.there++;
                voidd.this.Tempest.This(var1, voidd.this.yet);
                voidd.this.mine.add(var1);
                voidd.this.This(1, (ArrayList) null);
                voidd.this.Hamlet.sendEmptyMessage(2);
            }
        });
    }

    private void This(nativee var1) {
        voidd.this.Tempest.darkness();
        String var2 = var1.darkness();

        try {
            (new File(var2)).delete();
        } catch (Exception var11) {
            var11.printStackTrace();
        }

        com.rd.veuisdk.ifff.thisss.This().This(var1.This());
        ArrayList var3 = voidd.this.Tempest.thing();
        voidd.this.mine.clear();
        int var4 = var3.size();
        voidd.this.Tempest.This();
        boolean var5 = ((forr) var3.get(2)).This == 1;
        int var6 = 0;
        int var7 = var5 ? 2 : 0;
        int var8 = 0;

        for (int var9 = var7; var9 < var4; ++var9) {
            forr var10 = (forr) var3.get(var9);
            if (var10.This != 0 || !var10.of.This().darkness().equals(var2)) {
                var10.I = var6;
                voidd.this.Tempest.This(var10, var8);
                voidd.this.mine.add(var10);
                ++var6;
                if (var10.This == 1) {
                    ++var8;
                }
            }
        }

        voidd.this.Hamlet.sendEmptyMessage(2);
    }

    public void onStart() {
        super.onStart();
        voidd.this.Tempest.I();
    }

    public void onResume() {
        super.onResume();
        voidd.this.thing();
    }

    public void thing() {
        if (voidd.this.madness) {
            voidd.this.madness = false;
            voidd.this.of();
        }

    }

    public void onPause() {
        if (null != voidd.this.Tempest) {
            voidd.this.Tempest.darkness();
        }

        super.onPause();
    }

    public void onStop() {
        voidd.this.Tempest.mine();
        super.onStop();
    }

    public void onDestroyView() {
        super.onDestroyView();
        if (null != voidd.this.V) {
            voidd.this.V.This(true);
        }

    }

    public void onDestroy() {
        voidd.this.Tempest.From();
        super.onDestroy();
        voidd.this.getActivity().unregisterReceiver(voidd.this.i);
        voidd.this.getActivity().unregisterReceiver(voidd.this.II);
        voidd.this.getActivity().unregisterReceiver(voidd.this.I);
        voidd.this.I = null;
    }

    private void This(int var1, ArrayList<String> var2) {
        voidd.this.V.This(var1, var2);
        int var7 = voidd.this.V.size();

        for (int var9 = 0; var9 < var7; ++var9) {
            com.rd.veuisdk.model.thisss var4 = (com.rd.veuisdk.model.thisss) voidd.this.V.get(var9);
            File var5 = new File(var4.mine());
            if (!var5.exists()) {
                var5.delete();
                voidd.this.V.This(var9);
            } else {
                breakk var3 = new breakk();
                nativee var8 = new nativee();
                var8.of(var4.mine());
                var8.This(var4.I());
                var8.darkness(var4.This());
                var8.thing(var4.thing());
                var3.This(var8);
                forr var6 = new forr();
                var6.of = var3;
                var6.acknowledge = 2;
                var6.This = 0;
                var6.darkness = voidd.this.yet;
                var6.I = voidd.this.there++;
                voidd.this.Tempest.This(var6, voidd.this.yet);
                voidd.this.mine.add(var6);
            }
        }

    }

    private void thing(int var1) {
        forr var2 = voidd.this.Tempest.thing(var1);
        if (null != var2) {
            final nativee var3 = var2.of.This();
            if (null == var3) {
                return;
            }

            returnn.This(voidd.this.getActivity(), (String) null, voidd.this.getString(string.sure_delete), voidd.this.getString(string.cancel), new android.content.DialogInterface.OnClickListener() {
                public void onClick(DialogInterface var1, int var2) {
                    var1.dismiss();
                }
            }, voidd.this.getString(string.sure), new android.content.DialogInterface.OnClickListener() {
                public void onClick(DialogInterface var1, int var2) {
                    var1.dismiss();
                    voidd.this.This(var3);
                }
            }, false, (OnCancelListener) null).show();
        }

    }

    private class iff extends BroadcastReceiver {
        private iff() {
        }

        public void onReceive(Context var1, Intent var2) {
            String var3 = var2.getAction();
            if (TextUtils.equals("action_show_scansd", var3) && var2.getBooleanExtra("bcanshow_scansd_value", true)) {
            }

        }
    }

    private class doo extends BroadcastReceiver {
        private doo() {
        }

        public void onReceive(Context var1, Intent var2) {
            voidd.this.madness = true;
        }
    }
}
