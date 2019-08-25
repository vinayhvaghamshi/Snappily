package com.rd.veuisdk.fragment;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.AbsListView.OnScrollListener;
import android.widget.AdapterView.OnItemClickListener;

import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.dooo.gotoo;
import com.rd.veuisdk.dooo.gotoo.forr;
import com.rd.veuisdk.hb.views.PinnedSectionListView;
import com.rd.veuisdk.ifff.casee;
import com.rd.veuisdk.ifff.thisss;
import com.rd.veuisdk.model.breakk;
import com.rd.veuisdk.model.bytee;
import com.rd.veuisdk.model.nativee;

import java.io.File;
import java.util.ArrayList;

public class neww extends intt {
    private View I;
    private ArrayList<forr> acknowledge = new ArrayList();
    private String mine = "";
    private String From = "";
    private PinnedSectionListView The;
    private gotoo Tempest;
    private OnItemClickListener V;
    private bytee i;
    private int Though;
    private int thiss;
    private int be;
    private int madness;
    private int yet;
    private int there;
    private Handler is;

    @SuppressLint("HandlerLeak")
    public neww() {
        neww.this.V = new OnItemClickListener() {
            public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
                neww.this.Tempest.This(var2, var3, false);
            }
        };
        neww.this.Though = 0;
        neww.this.thiss = 0;
        neww.this.be = -1;
        neww.this.madness = -1;
        neww.this.yet = 1;
        neww.this.there = 2;
        neww.this.is = new Handler() {
            public void handleMessage(Message var1) {
                switch (var1.what) {
                    case 1:
                        neww.this.Tempest.This();
                        break;
                    case 2:
                        neww.this.Tempest.This(false);
                        if (!TextUtils.isEmpty(neww.this.mine) && !(new File(neww.this.mine)).exists()) {
                            neww.this.mine = "";
                        }

                        neww.this.Tempest.This(neww.this.acknowledge, neww.this.mine);
                        neww.this.Tempest.This(neww.this.The);
                }

            }
        };
        neww.this.of = "CloudMusicFragment";
    }

    public void onCreate(Bundle var1) {
        super.onCreate(var1);
        neww.this.From = neww.this.getString(string.downloaded);
        com.rd.veuisdk.ifff.thisss.This().This(neww.this.getActivity());
        casee.This().This(neww.this.getActivity());
    }

    public View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
        neww.this.thing = var1.inflate(layout.rdveuisdk_mymusic_layout, (ViewGroup) null);
        neww.this.This((Context) neww.this.getActivity());
        return neww.this.thing;
    }

    @SuppressLint("WrongConstant")
    private void This(Context var1) {
        neww.this.This(id.llTitle).setVisibility(8);
        neww.this.I = neww.this.This(id.download);
        neww.this.I.setVisibility(8);
        neww.this.The = (PinnedSectionListView) neww.this.thing.findViewById(id.expandable_mymusic);
        neww.this.The.setOnItemClickListener(neww.this.V);
        neww.this.Tempest = new gotoo(var1);
        neww.this.The.setAdapter(neww.this.Tempest);
        neww.this.The.setOnScrollListener(new OnScrollListener() {
            public void onScrollStateChanged(AbsListView var1, int var2) {
                int var3 = var1.getFirstVisiblePosition() + var1.getChildCount();
                if (var3 - 1 != neww.this.Tempest.The() && var3 - 2 == neww.this.Tempest.The()) {
                }

            }

            public void onScroll(AbsListView var1, int var2, int var3, int var4) {
            }
        });
    }

    public void This(bytee var1) {
        neww.this.i = var1;
    }

    private void This() {
        neww.this.is.sendEmptyMessage(1);
        neww.this.acknowledge.clear();
        neww.this.be = -1;
        neww.this.madness = -1;
        neww.this.Though = 0;
        neww.this.thiss = 0;
        if (null != neww.this.i) {
            ArrayList var1 = neww.this.i.thing();
            if (null != var1) {
                for (int var3 = 0; var3 < var1.size(); ++var3) {
                    forr var2 = new forr();
                    breakk var4 = new breakk();
                    var4.This((nativee) var1.get(var3));
                    var2.of = var4;
                    var2.This = 0;
                    var2.acknowledge = 1;
                    var2.darkness = neww.this.Though;
                    var2.I = neww.this.thiss++;
                    neww.this.Tempest.This(var2, neww.this.Though);
                    neww.this.acknowledge.add(var2);
                }
            }
        }

        neww.this.is.sendEmptyMessage(2);
    }

    public void onStart() {
        super.onStart();
        neww.this.Tempest.I();
        neww.this.Tempest.acknowledge();
        neww.this.This();
    }

    public void onResume() {
        super.onResume();
        if (null != neww.this.Tempest) {
            neww.this.Tempest.of();
        }

    }

    public void onPause() {
        if (null != neww.this.Tempest) {
            neww.this.Tempest.darkness();
        }

        super.onPause();
    }

    public void onStop() {
        neww.this.Tempest.mine();
        super.onStop();
    }

    public void onDestroy() {
        neww.this.Tempest.From();
        super.onDestroy();
    }
}
